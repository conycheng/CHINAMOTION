/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: Cleaner.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

/*
 * Message Cleaner
 * Main function
 */

#include <sys/types.h>
#include <sys/wait.h>
#include <sys/stat.h>
#include <unistd.h>
#include <strings.h>
#include <iostream>
#include <signal.h>
#include "SMGUtility.h"
#include "Cleaner.h"

//------------------------------------------------------------------
// Gloable Variables
//------------------------------------------------------------------
char*			baseDir		= "/etc/smg/conf";
char*			logDir		= "/var/smg";
char*                   serverConf      = "server.xml";
bool			Debug		= false;
char*			progName;

//------------------------------------------------------------------
// Local Variables
//------------------------------------------------------------------
static char*		logFile		= "cleaner.log";

//-------------------------------------------------------------------
// Local functions
//-------------------------------------------------------------------

static void daemon_init();
static pid_t Fork();
static int waitchild();

static void usage() {
    string progname = progName;

    cout << "Usage: \n"
	    "\t" + progname + " [Options] -f [0|1|2|3|4] \n\n"
            "\t" + progname + " shutdown [0|1|2|3|4]\n\n"
	    "    -f [0|1|2|3|4]		cleaner function\n"
	    "	    0: clean all messages\n"
	    "	    1: clean message of submit\n"
	    "	    2: clean message of deliver\n"
	    "	    3: clean message of submit session\n"
	    "	    4: clean message of deliver session\n"
	    "Options: \n"
	    "    -d basedir		base configuration directory\n"
	    "    -x			debug indicator\n"
            "    shutdown N             shutdown cleaner of function \"N\"\n"
	 << endl;

    exit(1);
}

//--------------------------------------------------------------------
// Main Program
//--------------------------------------------------------------------

int main(int argC, char* argV[]) {

    int		argval;
    char	logfile[256], buffer[256];
    string      servConf, pidFile;
    int		func = -1;

    // get program name
    if ((progName = strrchr(argV[0], '/')) == NULL) {
	progName = argV[0];
    } else {
	progName++;
    }

    sprintf(buffer, "%s/%s", logDir, PID_DIR);
    if (SMGUtility::makedir(buffer) != 0) {
        cerr << "Make pid log directory failed" << endl;
        exit(1);
    }

    pidFile = buffer;
    pidFile = pidFile + "/" + PID_CLEAN + "_";

    if (argC == 3) {
        if (!strcmp(argV[1], "shutdown")) {
            // Ask to shutdown cleaner

    	    pidFile = pidFile + argV[2] + ".pid";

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
    while ((argval = getopt(argC, argV, "d:f:x")) != EOF) {
	switch (argval) {
	    case 'd':
		baseDir = optarg;
		break;
	    case 'f':
    	        pidFile = pidFile + optarg + ".pid";
		func = atoi(optarg);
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

    if (func == -1) {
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

    // get log file
    sprintf(logfile, "%s/%s", logDir, logFile);
    Logger::setLogFile(logfile);
    Logger::setProgName(progName);
    Logger::setDebug(Debug);

    Logger::log(L_INFO, "Start %s", progName);

    // Get Server config file
    servConf = servConf + baseDir + "/" + serverConf;
    if (ServerConf::parseConf(servConf) != 0) {
        cerr << "Parse Server Config Error" << endl;
        exit(1);
    }

    // Create message cleaner
    MessageCleaner* cleaner = new MessageCleaner(func);

    // Startup Cleaner

    // run as daemon
    if (!Debug) {
	// Runing as daemon at normal mode
    	daemon_init();
    }

    // Write down process id
    if (SMGUtility::writepid(getpid(), pidFile.c_str()) != 0) {
        Logger::log(L_ERR, "Write pid error");
        exit(1);
    }

    // fork child process
    pid_t pid = Fork();
    if (pid == 0) {

	// Child runs cleaner
	Logger::Debug("Child process starts cleaner ...");
        cleaner->run();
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
	}

	// Note: check SIGCHLD at the end.
	if (sigChldHandler.isSignalCHLD()) {
	    // Child process exit

            int todo = waitchild();

            if (todo == PFORK) {
                Logger::log(L_INFO, "Master: Fork new child");
                // wait 2 seconds before forking new child
		sleep(2);

                pid = Fork();
                if (pid == 0) {
                    // Child process running cleaner again
                    cleaner->run();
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

	    // Changed on 2002/08/28
            // return PEXIT;
            return PFORK;
        } else if (WIFSTOPPED(status)) {
            Logger::log(L_ERR, "Child stopped, signal = %d",
                                WSTOPSIG(status));
            // return PEXIT;
            return PFORK;
        }
    }

    Logger::log(L_ERR, "Master: wait child exit error");
    return PEXIT;
}

