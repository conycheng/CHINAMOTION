/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: VSPOMon.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

/*
 * VSP Original message Monitor
 * Main function
 */

#include <stdio.h>
#include <sys/types.h>
#include <sys/stat.h>
#include <sys/wait.h>
#include <unistd.h>
#include <strings.h>
#include <iostream>
#include <signal.h>
#include "VSPOMon.h"
#include "DetailLogger.h"
#include "SMGTextFilter.h"
#include "FilterLogger.h"
#include "RouteLogger.h"

//------------------------------------------------------------------
// Gloable Variables
//------------------------------------------------------------------
char*			baseDir		= "/etc/smg/conf";
char*			logDir		= "/var/smg";
//char*			detailDir	= "/var/smg/message";
char*			attrDict	= "attributes.xml";
char*			attrValueDict	= "attributevalues.xml";
char*			serverConf	= "server.xml";
char*			filterDict	= "tobefiltered";
bool			Debug		= false;
char*			progName;

//------------------------------------------------------------------
// Local Variables
//------------------------------------------------------------------
static int		threadNum	= 2; // default threads start
//static char*		logFile		= "vspomon.log";

//-------------------------------------------------------------------
// Local functions
//-------------------------------------------------------------------

static void daemon_init();
static pid_t Fork();
static int waitchild();

static void usage() {
    string progname = progName;

    cout << "Usage: \n"
	    "\t" + progname + " [Options] -f config-file\n\n"
	    "\t" + progname + " shutdown VSPID\n\n"
	    "Options: \n"
	    "    -d basedir		base configuration directory\n"
	    "    -t thread-number	concurrent handle threads\n"
	    "    -x			debug indicator\n\n"
	    "    shutdown VSPID		shutdown monitor instance of \"VSPID\"\n"
	 << endl;

    exit(1);
}

//--------------------------------------------------------------------
// Main Program
//--------------------------------------------------------------------

int main(int argC, char* argV[]) {

    int		argval;
    char	buffer[256];
    char*	conf = NULL;
    String	monConf, servConf, pidFile;
    string	instance;

    // get program name
    if ((progName = strrchr(argV[0], '/')) == NULL) {
	progName = argV[0];
    } else {
	progName++;
    }

    // Create detail directory
    sprintf(buffer, "%s/%s", logDir, DETAIL_DIR);
    if (SMGUtility::makedir(buffer) != 0) {
	cerr << "Make message detail log directory failed" << endl;
	exit(1);
    }

    // Added on 2002/11/05
    // Create filtered message directory
    sprintf(buffer, "%s/%s", logDir, FILTER_DIR);
    if (SMGUtility::makedir(buffer) != 0) {
	cerr << "Make filter log directory failed" << endl;
	exit(1);
    }

    // Added on 2003/05/22 
    // Create no route found message directory
    sprintf(buffer, "%s/%s", logDir, ROUTE_DIR);
    if (SMGUtility::makedir(buffer) != 0) {
        cerr << "Make no route log directory failed" << endl;
        exit(1);
    }
    string routeLog = "";
    routeLog = routeLog + buffer + "/" + FILTER_FILE;
    RouteLogger::setLogFile(routeLog.c_str());

    // Create pid directory
    sprintf(buffer, "%s/%s", logDir, PID_DIR);
    if (SMGUtility::makedir(buffer) != 0) {
	cerr << "Make pid log directory failed" << endl;
	exit(1);
    }

    pidFile = buffer;

    if (argC == 3) {
        if (!strcmp(argV[1], "shutdown")) {
	    // Ask to shutdown monitor instance
	    instance = argV[2];
	    if (instance == "") {
		usage();
	    }
    	    pidFile += "/" + instance + "_" + LOGSUF_DOWN + ".pid";

	    pid_t pid_run = 0;

	    // Shutdown process by sending signal SIGTERM 
	    if ((pid_run = SMGUtility::readpid(pidFile.c_str())) != -1) {
	        kill(pid_run, SIGTERM);

	        // Remove pid file
	        remove(pidFile.c_str());
	    }
	    exit(0);
	}
    }

    // parse program options
    while ((argval = getopt(argC, argV, "d:t:f:x")) != EOF) {
	switch (argval) {
	    case 'd':
		baseDir = optarg;
		break;
	    case 'f':
		conf = optarg;
		break;
	    case 't':
		threadNum = atoi(optarg);
		break;
	    case 'x':
		Debug = true;
		break;
	    case '?':
		usage();
	    default:
		usage();
	}

    }

    if (!conf) {
	usage();
    }

    // Set ignore signals 
    signal(SIGHUP, SIG_IGN);
    signal(SIGQUIT, SIG_IGN);
    signal(SIGINT, SIG_IGN);
    signal(SIGUSR1, SIG_IGN);

    // Set signals to catch
    SIGCHLDHandler sigChldHandler;
    SignalHandler::instance()->registerHandler(SIGCHLD, &sigChldHandler);

    SIGPIPEHandler sigPipeHandler;
    SignalHandler::instance()->registerHandler(SIGPIPE, &sigPipeHandler);

    SIGTERMHandler sigTermHandler;
    SignalHandler::instance()->registerHandler(SIGTERM, &sigTermHandler);


    // Get Server config file
    servConf = servConf + baseDir + "/" + serverConf;
    if (ServerConf::parseConf(servConf) != 0) {
	cerr << "Parse Server Config Error" << endl;
	exit(1);
    }


    // get config file
    monConf = monConf + baseDir + "/" + conf;
 
    // create message monitor
    Monitor* monitor = new Monitor(monConf, threadNum);

    // startup monitor

    // Initialize Monitor
    	monitor->init();

    // Get log file in accord with the VSPID
    Logger::setProgName(progName);
    Logger::setDebug(Debug);

    string monLog = logDir;
    instance = monitor->getVSPId();
    monLog += "/" + instance;
    if (SMGUtility::makedir(monLog.c_str()) != 0) {
        cerr << "Make monitor error log directory failed" << endl;
        exit(1);
    }

    monLog = monLog + "/" + LOGSUF_DOWN;
    Logger::setLogFile(monLog.c_str());

    Logger::log(L_INFO, "Start %s", progName);

    // Create Detail log dirctory and set detail log file
    string detailLog = logDir;
    detailLog = detailLog + "/" + DETAIL_DIR + "/" + instance;
    if (SMGUtility::makedir(detailLog.c_str()) != 0) {
        cerr << "Make detail log directory failed" << endl;
        exit(1);
    }

    detailLog = detailLog + "/" + DETAIL_FILE + "_" + LOGSUF_DOWN;
    DetailLogger::setLogFile(detailLog.c_str());

    // Added on Nov. 5, 2002
    // For filtering contents
    string filterLog = logDir;

    // Change filter log to a total dir
    // on 2003/05/22
    // filterLog = filterLog + "/" + FILTER_DIR + "/" + instance;

    filterLog = filterLog + "/" + FILTER_DIR;
    if (MonitorConf::getFilter()) {
        //if (SMGUtility::makedir(filterLog.c_str()) != 0) {
        //    cerr << "Make filter details log directory failed" << endl;
        //    exit(1);
	//}

	filterLog = filterLog + "/" + FILTER_FILE;
        FilterLogger::setLogFile(filterLog.c_str());

	// Initialize filter dictionary
	string file = baseDir;
	file = file + "/" + filterDict;
	if (SMGTextFilter::initDict(file) != 0) {
	    cerr << "Initialize filter dictionary error" << endl;
	    exit(1);
	}
    }

    // run as daemon
    if (!Debug) {
	// Runing as daemon at normal mode
    	daemon_init();
    }

    // Write down parent process id
    pidFile += "/" + monitor->getVSPId() + "_" + LOGSUF_DOWN + ".pid";
    if (SMGUtility::writepid(getpid(), pidFile.c_str()) != 0) {
	Logger::log(L_ERR, "Write pid error");
	exit(1);
    }

    // fork child process
    pid_t pid = Fork();
    if (pid == 0) {

	// Child runs monitor
	Logger::Debug("Child process starts monitor ...");
        monitor->run();
	exit(0);
    }


    // Parent doing nothing but waiting signals
    //
    for ( ; ;) {
	Logger::Debug("Parent process pause ...");

	pause();

	// Meets signal

	if (sigTermHandler.isSignalTERM()) {
	    // Be asked to stop
	    // Ask child process to stop by sending a SIGTERM
 	    // before parent exit.

	    kill(pid, SIGTERM);

	    exit(1);
	}

	// Meets SIGPIPE
	// That must caused by socket read/write.
	if (sigPipeHandler.isSignalPIPE()) {
	    // Fix me: how to handle SIGPIPE???
	    // ...
	    Logger::log(L_INFO, "Master: meets signal PIPE");
	}

	// Note: check SIGCHLD at the end.
	if (sigChldHandler.isSignalCHLD()) {
	    // Child process exit
	    Logger::log(L_ERR, "Child process exit");

	    int todo = waitchild();

	    if (todo == PFORK) {
		Logger::log(L_INFO, "Master: Fork new child");
	        // wait 2 seconds before forking new child
		sleep(2);

	        pid = Fork();
	        if (pid == 0) {
		    // Child process running monitor again
		    monitor->run();
		    exit(0);
	        }
	    }

	    if (todo == PEXIT) {
		Logger::log(L_INFO, "Master: exit.");
		exit(0);
	    }

	}
    }

    return 0; 

}

pid_t Fork() {
    pid_t	pid;

    pid = fork();
    if (pid < 0) {
	Logger::log(L_CON|L_ERR, "Can't fork");
 	exit(1);
    }
    return pid;
}

// run as daemon
void daemon_init() {
    int		i;
    pid_t	pid;

    pid = Fork();
    if (pid > 0) {
	// parent terminates 
	exit(0);
    }

    // 1st child continues
    // become session leader
    setsid();

    // Signal(SIGHUP, SIG_IGN);

    // 2nd child continues
    // change working directory
    chdir("/");

    // clear our file mode creation
    umask(0);

    for (i = 3; i < MAXFD; i++) {
        close(i);
    }

}


int waitchild() {
    int status;

    if (wait(&status) > 0) {
	if (WIFEXITED(status)) {
	    switch (WEXITSTATUS(status)) {
		case SMG_EFATAL:
		    Logger::log(L_ERR, "Child exit for fatal error.");
		    return PEXIT;
		case SMG_ESTOP:
		    Logger::log(L_ERR, "Child exit on request.");
		    return PEXIT;
		default:
		    Logger::log(L_ERR, "Child exit with: %d",
				WEXITSTATUS(status));
		    return PFORK;
	    }
	} else if (WIFSIGNALED(status)) {
	    Logger::log(L_ERR, "Child abnormal termination, singal = %d",
				WTERMSIG(status));
	    // Changed by Linux, 2002/10/8
	    // return PEXIT;

	    return PFORK;
	} else if (WIFSTOPPED(status)) {
	    Logger::log(L_ERR, "Child stopped, signal = %d",
				WSTOPSIG(status));

	    //return PEXIT;
	    return PFORK;
	}
    }

    Logger::log(L_ERR, "Master: wait child exit error");
    return PEXIT;
}
