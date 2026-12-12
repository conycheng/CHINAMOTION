/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageScheduler.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include <unistd.h>
#include <signal.h>
#include "MessageScheduler.h"
#include "MessageDefs.h"
#include "MessageDAOFactory.h"
#include "ServerConf.h"


///////////////////////////////////////////////////////////////////
// extern global variables
///////////////////////////////////////////////////////////////////
extern bool	Debug;

MessageScheduler::MessageScheduler(string routeConf) {
    _routeset = routeConf;

}

MessageScheduler::~MessageScheduler() {
    Logger::log(L_INFO, "Scheduler exit.");
}

int MessageScheduler::init() {
    // Scheduler initlization

    // Build Route set table
    if (_routeMan.buildRouteSetTable(_routeset) != 0) {
        cerr << "MessageScheduler: build route set error" << endl;
        return -1;
    }

    // set initilization finish
    _ifInit = true;

    return 0;
}

void MessageScheduler::run() {
    // main process

    // Reset signal handlers
    signal(SIGQUIT, SIG_IGN);
    signal(SIGINT, SIG_IGN);
    signal(SIGCHLD, SIG_IGN);

    SIGHUPHandler sigHupHandler;
    SignalHandler::instance()->registerHandler(SIGHUP, &sigHupHandler);

    SIGPIPEHandler sigPipeHandler;
    SignalHandler::instance()->registerHandler(SIGPIPE, &sigPipeHandler);

    SIGTERMHandler sigTermHandler;
    SignalHandler::instance()->registerHandler(SIGTERM, &sigTermHandler);

    // Get process id
    _pid = getpid();

    // Get DAO 
    MessageDAO* dao = MessageDAOFactory::getDAO();
    if (dao == NULL) {
	Logger::log(L_ERR, "MessageScheduler: no memory");
	exit(SMG_EFATAL);
    }


    int rt = 0;
    // Running scheduler and monitoring signals
    for ( ; ; ) {
	// Check signals

	// Meets interrupt signal when runing in Debug mode

	// Meets terminate signal
        if (sigTermHandler.isSignalTERM()) {
            // be asked to stop
	    Logger::log(L_ERR, "SIGTERM: Child going to quit ");
            exit(SMG_ESTOP);
        }
	
	// Reset messages with status ONProcess to Ready again.
 	// ONProcess: 9
	// Ready    : 0

	Logger::Debug("Reset message");
	rt = resetMessage();

	// Rerouting message when other routes available
	rt = reRoute();

	if (rt == SMG_EDBNFD) {
	    // currently no data found, sleep 10 seconds
	    sleep(10);
	}

    }

}

int MessageScheduler::reRoute() {

    int timeoutSeconds = ServerConf::getSubmitTOSec();
    // Logger::Debug("TimeoutSeconds: %d", timeoutSeconds);

    int retryTimes = ServerConf::getSubmitRetry();
    // Logger::Debug("RetryTimes: %d", retryTimes);

    char        line[64];

    // Check timeout for message on ready status.
    sprintf(line, "%d,%d", MSGReady, MSGDelTempFail);
    string timeoutStatus = line;

    // Check timeout and retry times for message on
    // temporary failed status.
    sprintf(line, "%d", MSGDelTempFail);
    string retryStatus = line;

    // Check for Permanent Fail message
    sprintf(line, "%d", MSGDelPermFail);
    string uncondStatus = line;

    UInt	sequence;
    int		queue, routeid;
    string	VSPId, sourceNo, destNo, serviceId, feeType;
    int		status, rtCode;
    int		handleTimes, keptTime, rtType = 0;
    
    MessageDAO* dao = MessageDAOFactory::getDAO();
    if (dao == NULL) {
	Logger::log(L_ERR, "MessageScheduler: get DAO error");
	exit(SMG_ECOM);
    }

    int rt = 0;
    // Fetch one message from Submit table for rerouting
    rt = dao->fetchMessageSubmit(
			timeoutStatus,
			timeoutSeconds,
			retryStatus,
			retryTimes,
			uncondStatus,
			sequence,
			queue,
			routeid,
			VSPId,
			sourceNo,
			destNo,
			serviceId,
			status,
			rtCode,
			handleTimes,
			feeType,
			keptTime,
			rtType);

    if (rt == SMG_EDBNFD) {
	Logger::Debug("No message matched");
	return rt;
    }

    if (rt == SMG_EDB || rt == SMG_ECOM) {
	// Meets error
	return rt;
    }

    // Message found
    // Look for the next route item.

    Logger::Debug(
	"VSPId: %s, destNo: %s, serviceId: %s, feeType: %s, routeid: %d",
		VSPId.c_str(), destNo.c_str(), serviceId.c_str(),
		feeType.c_str(), routeid);

    SMGRoute* route = _routeMan.getNextRoute(VSPId, serviceId,
				destNo, feeType, sourceNo, routeid);

    // Integer fields initial to -1,
    // means no update requirement.
    int	newqueue = -1, newrouteid = -1, errCode = -1;
    int newstatus = -1, newtimes = -1;

    if (route == NULL) {
	// No route available
	// Mark message failed.

	switch (rtType) {
	    case RTTimeout:
	        newstatus = MSGDelTimeout;
		break;
	    case RTOverRetry:
		newstatus = MSGDelOverTimes;
	   	break;
	    case RTFailed:
		newstatus = MSGDelFailed;
		break;
	    default:
		newstatus = MSGDelFailed;
		Logger::log(L_WARN, "Unknown Message RTType: %d", rtType);
	}

    } else {
        // New route available
        newqueue = route->getQueue();
        newrouteid = route->getId();

        newstatus = MSGReady;

	newtimes = 0;
    }

    rt = dao->updateMessageSubmit(
			sequence,
			newqueue,	// -1 means no modification
			newrouteid,	// -1 means no modification
			newstatus,
			errCode,	// -1 means no modification
			newtimes);	// -1 means no modification

    return rt;

}

int MessageScheduler::resetMessage() {
    // 9
    int fromStatus = MSGONProcess;

    // Change from 0 to 11, 2003-04-01
    // int toStatus = MSGReady;
    // 11
    int toStatus = MSGDelTempFail;
    int count = 0;

    MessageDAO* dao = MessageDAOFactory::getDAO();
    if (dao == NULL) {
        Logger::log(L_ERR, "MessageScheduler: get DAO error");
        exit(SMG_ECOM);
    }

    int rt = 0;

    // Reset message submited
    int interval = ServerConf::getSubmitRstSec();
    Logger::Debug("Reset submit interval: %d", interval);

    rt = dao->resetMessageSubmit(fromStatus, interval, toStatus, count);

    if (rt == SMG_EDB || rt == SMG_ECOM) {
        // Meets error
        return rt;
    }

    if (count > 0) {
	Logger::log(L_WARN, "%d submit messages on processing error", count);
    }

    // Reset message deliver
    interval = ServerConf::getDeliverRstSec();
    Logger::Debug("Reset deliver interval: %d", interval);

    rt = dao->resetMessageDeliver(fromStatus, interval, toStatus, count);
    if (rt == SMG_EDB || rt == SMG_ECOM) {
        // Meets error
        return rt;
    }

    if (count > 0) {
	Logger::log(L_WARN, "%d deliver messages on processing error", count);
    }

    // Reset message response
    rt = dao->resetMessageResponse(fromStatus, interval, toStatus, count);

    if (rt == SMG_EDB || rt == SMG_ECOM) {
        // Meets error
        return rt;
    }

    if (count > 0) {
	Logger::log(L_WARN, "%d response messages on processing error", count);
    }

    return rt;
}

int MessageScheduler::stop() {

    exit(0);
}

// private functions

