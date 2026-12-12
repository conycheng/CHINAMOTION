/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageResponse.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include <time.h>
#include <unistd.h>
#include <signal.h>
#include "MessageResponse.h"
#include "SMGDefs.h"
#include "SMGAttrDef.h"
#include "MessageDefs.h"
#include "SMGAttrValueDef.h"
#include "SMGMsgTypeDef.h"
#include "MessageDAOFactory.h"
#include "SMGUtility.h"
#include "ServerConf.h"
#include "DetailLogger.h"

MessageResponse::MessageResponse(pid_t ppid, int* status,
			int flow, string serviceNo,
			MessageQueue* queueOut,
			MessageSource* source) {
    _param.ppid = ppid;
    _param.queueOut = queueOut;
    _param.status = status;
    _param.flow = flow;
    _param.serviceNo = serviceNo;
    _param.source = source;
}

MessageResponse::~MessageResponse() {

}

bool MessageResponse::start() {

    // create thread

    if (pthread_create(&_threadId, NULL, run, &_param) == 0) {
        // Logger::Debug("MessageResponse thread created");
	*(_param.status) = THDStart;
	// Logger::Debug("Main thread: MessageResponse Start");
	return true;
    } else {
	return false;
    }
}

void MessageResponse::stop() {
    pthread_cancel(_threadId);
    *(_param.status) = THDStop;
    Logger::Debug("Main thread: Stop MessageResponse");
}

void* MessageResponse::run(void* ptr) {

    sigset_t    sig_mask;

    // Block All signals
    sigfillset(&sig_mask);

    // pthread_sigmask(SIG_SETMASK, &sig_mask, NULL);
    pthread_sigmask(SIG_BLOCK, &sig_mask, NULL);

    ResponseParam* param = (ResponseParam*)ptr;

    pid_t	ppid = param->ppid;
    int*	thStatus = param->status;
    MessageQueue* msgQueueOut = param->queueOut;
    MessageSource* msgSource = param->source;
    //int		flow = param->flow;
    string 	serviceNo = param->serviceNo;

    int rt = 0;
    //int round = 1;
    Logger::Debug("MessageResponse running");

    // Fetch coming Message and put it into Queue
    for ( ; ; ) {
	// Check if MessageSource has actived before 
        if (!msgSource->isActive()) {
         //   Logger::Debug("Response:MessageSource inActived, sleep 5 seconds ...");

	    sleep(5);
	    continue;
	}

	// Get one Message
	//cwz modified on 2003/09/09
	//rt = sendMessage(msgQueueOut, serviceNo);
	rt = SMG_EDBNFD;
	//end modified
	if (rt == SMG_EDB) {
	    // Database error, not fatal
	    Logger::log(L_ERR, "Meet Database Error");
	} else if (rt == SMG_EDBNFD) {
	    // No data found currently, sleep 1 second
	    sleep(1);
	}

    } //end for

    exitSignal(ppid, thStatus);
    return (void*)rt;
}

int MessageResponse::sendMessage(MessageQueue* queue,
			string serviceNo) {


    Message* message = 0;

    int rt = 0;

    for ( ; ; ) {
	    // For Debug, 2003-04-01
	    // return SMG_OK;
	    Logger::Debug("Fetch Response message ...");
	    rt = fetchResponse(&message, serviceNo);


        if (rt == SMG_OK) {
            Logger::Debug("Response:message fetched");
            // Log message detail
            DetailLogger::detailLog(message);
     	    // put message into queueOut
       	     queue->lock();
             queue->addMessage(message);
             queue->condSignal();
             queue->unlock();
    	// Raise a signal to indicate new message arrived
    	// or timeout.
//That is all, the others are left to thread MessageAck and MessageSender to do
	     break;

	} else if (rt == SMG_EDBNFD) {
	    // currently no required Message found
	    break;
	
	} else {
	    // get Message failed,  database error
	    Logger::log(L_ERR,
		"MessageResponse: get Message failed.");
	    // Fix me: How to do???
	    break; 
	}

    }

    return rt;

}

int MessageResponse::fetchResponse(Message** message, string serviceNo) {

    // Logger::Debug("MessageResponse::fetchResponse");

    // int timeoutSeconds = TIMEOUTSECONDS;
    int timeoutSeconds = ServerConf::getDeliverTOSec();

    // int retryTimes = DELRETRYTIMES;
    int retryTimes = ServerConf::getDeliverRetry();

    char	line[64];

    // Check timeout for message on ready status.
    // now: 0
    sprintf(line, "%d", MSGReady);

    string timeoutStatus = line; 

    // Check timeout and retry times for message on
    // temporary failed status.
    // Now: 21
    // Fix me!

    sprintf(line, "%d", MSGRespFail);
    string retryToutStatus = line;

    string sourceNo = serviceNo;

    UInt	dbSequence, vspSequence;
    UInt	gwSequence;
    int		returnType;
    int		status, rtCode;

    *message = 0;

    MessageDAO* dao = MessageDAOFactory::getDAO();

    if (dao == 0) {
	Logger::log(L_ERR, "MessageResponse: can not get DAO");
	// Fatal error
	exit(SMG_EFATAL);
    }

    //Logger::Debug("sourceNo:%s", sourceNo.c_str());

    // Fetch one message from session queue table
    int rt = 0;
    rt = dao->fetchMessageSession(
			timeoutStatus,	// Check Timeout
			retryToutStatus, // Check Retry and Timeout
			timeoutSeconds,
			retryTimes,
			sourceNo,
			dbSequence, // long db sequence
			gwSequence,
			status,
			rtCode,
			vspSequence,
			returnType);
    // build message ...
    if (rt != SMG_OK) {
	// Logger::Debug("fetchMessageSession return: %d", rt);
	return rt;
    }

    if (dbSequence <= 0) {
	// unusual sequence
	Logger::log(L_WARN, "Response: got unusual sequence: %d", dbSequence);
	return SMG_EDBNFD;
    }

    UInt sequence = (UInt)dbSequence;
    UInt msgType = SMSubmitResp;

//cwz
	Logger::Debug("fetchResponse:sequence=[%d]", sequence);
    MessageHeader* header = new MessageHeader(msgType, sequence, 8);

    if (header == 0) {
	Logger::log(L_ERR, "MessageResponse: no memory");
	exit(SMG_EFATAL);
    }
 
    MessageBody* body = new MessageBody();

    // Add GW_Message_Id
    // SMGAttrValuePair* pair = newPair(ATGWMessageId, (UInt)gwSequence);
    // Changed on 2003/05/21
    // Replace gwSequence with vspSequence
    SMGAttrValuePair* pair = newPair(ATGWMessageId, (UInt)vspSequence);
    if (pair == 0) {
        // No ATGWMessageId configed???
        Logger::log(L_ERR, "fetchResponse: no GW_Message_Id configed!");
        exit(SMG_EFATAL);
    }

    body->addField(ATGWMessageId, pair);

    UInt errCode = (UInt)rtCode;
    switch (status) {
	case MSGDelivered:
	    errCode = EC_OK;
	    break;
	case MSGDelTimeout:
	case MSGDelOverTimes:
	    errCode = EC_TIMEOUT;
	    break;
    }

    // Add Error_Code
    pair = newPair(ATErrorCode, errCode);
    if (pair == 0) {
        // No Error_Code configed???
        Logger::log(L_ERR, "fetchResponse: no Error_Code configed!");
        exit(SMG_EFATAL);
    }

    body->addField(ATErrorCode, pair);

    *message = new Message(header, body);

    return 0;
}

SMGAttrValuePair* MessageResponse::newPair(Octet attrType, String value) {
    // Create a String value pair

    String attrName;
    AVType valueType;

    SMGAttribute* attr = SMGAttrDict::getAttrByType(attrType);
    if (attr != 0) {
        attrName = attr->getName();
        valueType = attr->getValueType();
    } else {
        // No this Attribute configed!?
	return NULL;
    }

    SMGAttrValuePair* pair = new SMGAttrValuePair(attrName, attrType,
                valueType, value.length(), value);

    if (pair == 0) {
	Logger::log(L_ERR, "newPair: no memory");
	exit(SMG_EFATAL);
    }

    return pair;
}

SMGAttrValuePair* MessageResponse::newPair(Octet attrType,
			const pOctets value, UShort valuelen) {
    // Create a Octets value pair

    String attrName;
    AVType valueType;

    SMGAttribute* attr = SMGAttrDict::getAttrByType(attrType);
    if (attr != 0) {
        attrName = attr->getName();
        valueType = attr->getValueType();
    } else {
        // No this Attribute configed!?
	return NULL;
    }

    SMGAttrValuePair* pair = new SMGAttrValuePair(attrName, attrType,
                valueType, valuelen, value);

    if (pair == 0) {
	Logger::log(L_ERR, "newPair: no memory");
	exit(SMG_EFATAL);
    }

    return pair;
}

SMGAttrValuePair* MessageResponse::newPair(Octet attrType, UInt value) {
    // Create a UInt value pair

    String attrName;
    AVType valueType;

    SMGAttribute* attr = SMGAttrDict::getAttrByType(attrType);
    if (attr != 0) {
        attrName = attr->getName();
        valueType = attr->getValueType();
    } else {
        // No this Attribute configed!?
	return NULL;
    }

    SMGAttrValuePair* pair = new SMGAttrValuePair(attrName, attrType,
                valueType, sizeof(value), value);

    if (pair == 0) {
	Logger::log(L_ERR, "newPair: no memory");
	exit(SMG_EFATAL);
    }

    return pair;
}

void MessageResponse::exitSignal(pid_t ppid, int* thStatus) {

    *thStatus = THDStop;

    // send signal SIGUSR1 to owner process

    kill(ppid, SIGUSR1);
}

bool MessageResponse::join() {

    if (pthread_join(_threadId, NULL) == 0) {
	*(_param.status) = THDClean;
	return true;
    } else {
	return false;
    }
}

