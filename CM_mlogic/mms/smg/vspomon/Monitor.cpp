/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: Monitor.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include <unistd.h>
#include <signal.h>
#include "MessageDAOFactory.h"
#include "SMGUtility.h"
#include "Monitor.h"

///////////////////////////////////////////////////////////////////
// extern global variables
///////////////////////////////////////////////////////////////////
extern char*	baseDir;
extern char*	attrDict;
extern char*	attrValueDict;

Monitor::Monitor(string confFile, int threadNum) {
    _confFile = confFile;

    // Two types of threads:
    // 1. MessageProducer
    // 2. MessageConsumer

    if (threadNum < 1) {
        // Can not less than 1 concurrent threads
        threadNum = 1;
    }

    // Only one for MessageProducer
    // the other are MessageConsumer
    _threadNum = 1 + threadNum;

    _threadStatus = new int*[_threadNum];

    for (int i=0; i < _threadNum; i++) {
	_threadStatus[i] = new int;
    }

    _threadTypes = new int*[_threadNum];
    for (int i = 0; i < _threadNum; i++) {
        _threadTypes[i] = new int;
    }

    _threads = new ThreadWorker*[_threadNum];
 
    _msgSource = NULL;
    _msgQueue = NULL;

}

Monitor::~Monitor() {
    delete [] _threadStatus;
    _threadStatus = NULL;

    delete [] _threadTypes;
    _threadTypes = NULL;

    delete [] _threads;
    _threads = NULL;

    delete _msgSource;
    _msgSource = NULL;

    delete _msgQueue;
    _msgQueue = NULL;

    Logger::log(L_INFO, "Monitor exit.");

}


int Monitor::init() {
    // monitor initlization
    //int rt;

    // Parse XML Config file, build MonitorConf object
    if (MonitorConf::parseConf(_confFile) != 0) {
	cerr << "Parse Monitor Config error" << endl;
	exit(SMG_EFATAL);
    }

    if (initRoute() != 0) {
	cerr << "init Route Set error" << endl;
	exit(SMG_EFATAL);
    }

    if (initDict() != 0) {
	cerr << "init Dictionary error" << endl;
	exit(SMG_EFATAL);
    }

    // set initilization finish
    _ifInit = true;

    return 0;
}


int Monitor::initRoute() {
    // Get RouteSet From Route Manager
    SMGRouteManager routeMan;

    string confFile;
    confFile  = confFile + baseDir + "/" + MonitorConf::getRouteSetSource();

    if (routeMan.buildRouteSetTable(confFile) != 0) {
	cerr << "Monitor: build route set error" << endl;
	return -1;
    } 

    SMGRouteVector* rSet = routeMan.getRouteSet(MonitorConf::getRouteSetId());
    if (rSet == NULL) {
	cerr << "Monitor: NULL route set" << endl;
	return SMG_ENOROUTE;
    }

    // Fix me!
    // No necessary??
    _routeSet = *rSet;

    SMGRouteHelper::setRouteSet(rSet);

    return 0;
}

int Monitor::initDict() {
    // Initialize Attribute/Value dictionary
    string dictFile;
    dictFile = dictFile + baseDir + "/" + attrDict;

    if (SMGAttrDict::init(dictFile) != 0) {
	cerr << "init Attributes dictionary " << dictFile << " error";
	return -1;
    }

    dictFile = "";
    dictFile = dictFile + baseDir + "/" + attrValueDict;

    if (SMGAttrValueDict::init(dictFile) != 0) {
	cerr << "init Attributes Value dictionary " << dictFile << " error";
	return -1;
    }

    return 0;
}

string Monitor::getVSPId() {
    return MonitorConf::getVSPId();
}

void Monitor::run() {
    // main process

    // Reset signal handlers
    signal(SIGQUIT, SIG_IGN);
    signal(SIGCHLD, SIG_IGN);
    signal(SIGINT, SIG_IGN);

    SIGHUPHandler sigHupHandler;
    SignalHandler::instance()->registerHandler(SIGHUP, &sigHupHandler);

    SIGPIPEHandler sigPipeHandler;
    SignalHandler::instance()->registerHandler(SIGPIPE, &sigPipeHandler);

    SIGTERMHandler sigTermHandler;
    SignalHandler::instance()->registerHandler(SIGTERM, &sigTermHandler);

    SIGUSR1Handler sigUsr1Handler;
    SignalHandler::instance()->registerHandler(SIGUSR1, &sigUsr1Handler);


    // Get process id
    _pid = getpid();

    // 1. Get MessageSource from MessageSourceFactory
    int msgSourceType = MonitorConf::getMessageSourceType();

    _msgSource = MessageSourceFactory::getMessageSource(msgSourceType);
    if (_msgSource == NULL) {
	Logger::log(L_ERR, "Monitor: get NULL MessageSource");
	exit(SMG_EFATAL);
    }

    // initialize Message Source
    string file = baseDir;
    file += "/" + MonitorConf::getDownLinkConf();

    // Logger::Debug("Init MessageSource");
    if (_msgSource->init(file) != 0) {
	Logger::log(L_ERR, "Monitor: init Message Source error");
	exit(SMG_EFATAL);
    }

    // 2. create Message Queue and DAO
    _msgQueue = new MessageQueue();

    if (_msgQueue == NULL) {
	Logger::log(L_ERR, "Monitor: no memory to create MessageQueue");
	exit(SMG_EFATAL);
    }

    // Logger::Debug("Init MessageQueue");
    // initialize Message Queue
    _msgQueue->init();

    // Get DAO
    MessageDAO* dao = MessageDAOFactory::getDAO();
    if (dao == NULL) {
        Logger::log(L_ERR, "Monitor: no memory");
        exit(SMG_EFATAL);
    }

    // 3. create one thread to get Message from client
    //    It is the first thread. 

    buildThreads();

    // 4. Start the threads
    int i;
    for (i = 0; i < _threadNum; i++) {
	//Logger::Debug("Start Thread: %d", i);
	if (!_threads[i]->start()) {
	    Logger::log(L_ERR, "Start thread[%d] failed", i);
	    exit(SMG_EFATAL);
	}
    }


    // 5. Monitor and maintain threads
    while (true) {

        // waiting signals
	// Logger::Debug("Child Process: main thread watching ...");

	pause();

	// Meets signals

	// Meets terminate signal
        if (sigTermHandler.isSignalTERM()) {
            // be asked to stop
	    Logger::log(L_ERR, "SIGTERM: Child going to quit ");
	    stop();
            exit(SMG_ESTOP);
        }
	
        if (sigPipeHandler.isSignalPIPE()) {
	    Logger::log(L_INFO, "Child meets signal PIPE");
	}

	if (sigUsr1Handler.isSignalUSR1()) {
	    // some thread stop
            for (i = 0; i < _threadNum; i++) {
	        if (*_threadStatus[i] != ThreadWorker::THDStop) {
		    continue;
	        }

		Logger::Debug("thread[%d] stoped", i);

	        _threads[i]->join();

                rebuildThread(i);

	        // start thread
	        if (!_threads[i]->start()) {
	            Logger::log(L_ERR, "Start thread[%d] error, exit", i);
		    exit(SMG_ECOM);
	        }
	    }	

	} // Process SIGUSR1 
    }

}

void Monitor::buildThreads() {
    int order = 0;

    // 1. Create one thread to get VSP original message
    int number = 1;
    int i;
    for (i = 0; i < number; i++) {
        MessageProducer* msgProducer =
		new MessageProducer(_pid, _threadStatus[order],
				_msgQueue, _msgSource);

        if (msgProducer == 0) {
            Logger::log(L_ERR, "Monitor: no memory to create MessageProducer");
            exit(SMG_EFATAL);
        }

        _threads[order] = (ThreadWorker*)msgProducer;

        *_threadTypes[order] = MSGProducer;

        order++;

    }

    // 2. create Threads to handle message.
    //    Save in database, queue table ...
    //    Start from the second thread.

    number = _threadNum - 1;
    for (i = 0; i < number; i++) {
        MessageConsumer* msgConsumer =
		new MessageConsumer(_pid, _threadStatus[order],
				_msgQueue, _msgSource);

        if (msgConsumer == NULL) {
            Logger::log(L_ERR, "Monitor: no memory to create MessageConsumer");
            exit(SMG_EFATAL);
        }
        _threads[order] = (ThreadWorker*)msgConsumer;

        *_threadTypes[order] = MSGConsumer;

        order++;

    }

    return;
}

void Monitor::rebuildThread(int i) {

    if (*(_threadTypes[i]) == MSGProducer) {
	Logger::log(L_ERR, "MessageProducer Thread[%d] stop", i);
	// MessageProducer stop
	delete _threads[i];
	MessageProducer* msgProducer =
		new MessageProducer(_pid, _threadStatus[i],
                                _msgQueue, _msgSource);

        if (msgProducer == NULL) {
            Logger::log(L_ERR, "Monitor: no memory to create MessageProducer");
            exit(SMG_EFATAL);
         }

	_threads[i] = msgProducer;

	return;
    }

    if (*(_threadTypes[i]) == MSGConsumer) {
	Logger::log(L_ERR, "MessageConsumer Thread[%d] stop", i);
	// MessageConsumer stop
        delete _threads[i];
        MessageConsumer* msgConsumer =
		new MessageConsumer(_pid, _threadStatus[i],
                                _msgQueue, _msgSource);

        if (msgConsumer == 0) {
            Logger::log(L_ERR, "Monitor: no memory to create MessageConsumer");
            exit(SMG_EFATAL);
        }

        _threads[i] = msgConsumer;

        return;

    }

}

int Monitor::stop() {

    // 1. stop Threads
    int i;

    for (i = 0; i < _threadNum; i++) {
	_threads[i]->stop();
    }

/****************************************************************
    int n = _threadNum;
    while (n > 0) {
        for (i = 0; i < _threadNum; i++) {
	    if (*_threadStatus[i] == ThreadWorker::THDStop) {
	        Logger::Debug("Monitor: joint thread[%d]", i);
	        _threads[i]->join();
		delete _threads[i];
		_threads[i] = NULL;
		n--;
	    }
	}	

    }

****************************************************************/
    // 2. delete Message Queue
    delete _msgQueue;

    // 3. end MessageSource
    _msgSource->end();
    delete _msgSource;

    return 0;
}

// private functions

