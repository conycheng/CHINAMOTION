/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageCleaner.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include <unistd.h>
#include <signal.h>
#include "MessageCleaner.h"
#include "MessageDefs.h"
#include "SMGAttrValueDef.h"
#include "MessageDAOFactory.h"
#include "ServerConf.h"


///////////////////////////////////////////////////////////////////
// extern global variables
///////////////////////////////////////////////////////////////////
extern bool	Debug;

MessageCleaner::MessageCleaner(int function) {
    _function = function;

}

MessageCleaner::~MessageCleaner() {
    Logger::log(L_INFO, "Cleaner exit.");
}

int MessageCleaner::init() {
    // Cleaner initlization

    // Do nothing currently.

    return 0;
}

void MessageCleaner::run() {
    // main process

    // Reset signal handlers
    signal(SIGQUIT, SIG_IGN);
    signal(SIGCHLD, SIG_IGN);

    SIGINTHandler sigIntHandler;
    SignalHandler::instance()->registerHandler(SIGINT, &sigIntHandler);

    SIGHUPHandler sigHupHandler;
    SignalHandler::instance()->registerHandler(SIGHUP, &sigHupHandler);

    SIGPIPEHandler sigPipeHandler;
    SignalHandler::instance()->registerHandler(SIGPIPE, &sigPipeHandler);

    SIGTERMHandler sigTermHandler;
    SignalHandler::instance()->registerHandler(SIGTERM, &sigTermHandler);

    if (!Debug) {
	// Ignore SIGINT on normal running
        signal(SIGINT, SIG_IGN);
    }

    // Get process id
    _pid = getpid();

    // Get DAO 
    MessageDAO* dao = MessageDAOFactory::getDAO();
    if (dao == NULL) {
	Logger::log(L_ERR, "MessageCleaner: no memory");
	exit(SMG_EFATAL);
    }

    int interval;

    interval = ServerConf::getCleanInterval();

    // Running cleaner and monitoring signals
    for ( ; ; ) {
	// Check signals

	// Meets interrupt signal when runing in Debug mode
        if (sigIntHandler.isSignalINT()) {
            // be asked to stop
	    Logger::Debug("SIGINT: Child going to quit ");
            exit(SMG_ESTOP);
        }

	// Meets terminate signal
        if (sigTermHandler.isSignalTERM()) {
            // be asked to stop
	    Logger::log(L_ERR, "SIGTERM: Child going to quit ");
            exit(SMG_ESTOP);
        }
	
	// Do miscellaneous cleaning
	doClean();

	// Pause Interval
	sleep(interval);

    }

}

int MessageCleaner::doClean() {
    int rt = 0;

    // Clean Queue Submit 
    if (_function == CLAll || _function == CLSubmit) {
	rt = cleanSubmit();
    }

    // Clean Queue Deliver
    if (_function == CLAll || _function == CLDeliver) {
	rt = cleanDeliver();
    }

    // Clean Submit Session
    if (_function == CLAll || _function == CLSubmitSession) {
	rt = cleanSubSession();
    }

    // Clean Deliver Session
    if (_function == CLAll || _function == CLDeliverSession) {
        rt = cleanDelSession();
    }

    return rt;
}

int MessageCleaner::cleanSubmit() {
    string	cleanList;
    int		count = 0;
    char	line[64];
	   
    // Clean statuses
    // 10,13,14,15
    //cwz modifide on 2003/09/11 for deleting status of MSGDelivered
    sprintf(line, "%d,%d,%d", MSGDelTimeout,
		MSGDelOverTimes, MSGDelFailed);
    
    cleanList = line;

    int rt = 0;

    MessageDAO* dao = MessageDAOFactory::getDAO();
    if (dao == NULL) {
        Logger::log(L_ERR, "MessageCleaner: get DAO error");
        exit(SMG_ECOM);
    }

    rt = dao->cleanQueueSubmit(cleanList, count);

    Logger::Debug("Clean Queue Submit: total: %d", count);

    return rt;
}

int MessageCleaner::cleanDeliver() {
    string	cleanList, timeoutList, retryList;
    int		timeoutSeconds, retryLimit;
    int		count = 0;

    char	line[64];

    // Unconditional Clean statuses
    // 10,12,13,14,15
    sprintf(line, "%d,%d,%d,%d,%d",
	MSGDelivered, MSGDelPermFail, MSGDelTimeout, MSGDelOverTimes, MSGDelFailed);
    cleanList = line;

    // Timeout statuses
    // now 0,11
    sprintf(line, "%d,%d", MSGReady, MSGDelTempFail);
    timeoutList = line;
    timeoutSeconds = ServerConf::getDeliverTOSec();

    // Over Retry statues
    // now 11
    sprintf(line, "%d", MSGDelTempFail);
    retryList = line;
    retryLimit = ServerConf::getDeliverRetry();

    // 13
    int	timeoutStatus = MSGDelTimeout;
    // 14
    int retryStatus = MSGDelOverTimes;

    int rt = 0;

    MessageDAO* dao = MessageDAOFactory::getDAO();
    if (dao == NULL) {
        Logger::log(L_ERR, "MessageCleaner: get DAO error");
        exit(SMG_ECOM);
    }

    rt = dao->cleanQueueDeliver(
			cleanList,
			timeoutList,
			timeoutSeconds,
			retryList,
			retryLimit,
			timeoutStatus,
			retryStatus,
			count);
			
    Logger::Debug("Clean Queue Deliver: total: %d", count);

    return rt;
}

int MessageCleaner::cleanSubSession() {
    string	uncondList, noRecpList, timeoutList;
    int		timeoutSeconds;
    string	noRecpFlag;
    int		count = 0;

    char	line[64];

    // Unconditional Clean statuses
    // now: 30
    sprintf(line, "%d", MSGReceipted);
    uncondList = line;

    // Clean statuses
    // when no Receipt required.
    // now: 20
    sprintf(line, "%d", MSGResponded);
    noRecpList = line;

    // RegDeliver Flag
    sprintf(line, "%d", RGNotRequired);
    noRecpFlag = line;

    // Timeout statuses
    // 20 when Receipt required.
    // now: 0,20,21
    sprintf(line, "%d,%d,%d", MSGReady, MSGResponded, MSGRespFail);
    timeoutList = line;

    timeoutSeconds = ServerConf::getCleanTimeout();

    int timeoutStatus = MSGRespTimeout;

    int rt = 0;

    MessageDAO* dao = MessageDAOFactory::getDAO();
    if (dao == NULL) {
        Logger::log(L_ERR, "MessageCleaner: get DAO error");
        exit(SMG_ECOM);
    }

    rt = dao->cleanSessionSubmit(
			uncondList,
			noRecpList,
			noRecpFlag,
			timeoutList,
			timeoutSeconds,
			timeoutStatus,
			count);
			
    Logger::Debug("Clean Session Submit: total: %d", count);

    return rt;
}

int MessageCleaner::cleanDelSession() {
    int		count = 0;

    int		MaxTime = ServerConf::getCleanTimeout();

    int rt = 0;

    MessageDAO* dao = MessageDAOFactory::getDAO();
    if (dao == NULL) {
        Logger::log(L_ERR, "MessageCleaner: get DAO error");
        exit(SMG_ECOM);
    }

    rt = dao->cleanSessionDeliver(MaxTime, count);

    Logger::Debug("Clean Session Deliver: total: %d", count);

    return rt;
}

int MessageCleaner::stop() {

    exit(0);
}

// private functions

