/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageAck.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include <time.h>
#include <unistd.h>
#include <signal.h>
#include "MessageAck.h"
#include "SMGDefs.h"
#include "SMGAttrDef.h"
#include "MessageDefs.h"
#include "SMGAttrValueDef.h"
#include "SMGMsgTypeDef.h"
#include "MessageDAOFactory.h"
#include "SMGUtility.h"
#include "ServerConf.h"
#include "DetailLogger.h"

MessageAck::MessageAck(pid_t ppid, int* status,
			MessageQueue* queueIn) {
    _param.ppid = ppid;
    _param.queueIn = queueIn;
    _param.status = status;
}

MessageAck::~MessageAck() {

}

bool MessageAck::start() {

    // create thread

    if (pthread_create(&_threadId, NULL, run, &_param) == 0) {
        // Logger::Debug("MessageAck thread created");
	*(_param.status) = THDStart;
	// Logger::Debug("Main thread: MessageAck Start");
	return true;
    } else {
	return false;
    }
}

void MessageAck::stop() {
    pthread_cancel(_threadId);
    *(_param.status) = THDStop;
    Logger::Debug("Main thread: Stop MessageAck");
}

void* MessageAck::run(void* ptr) {

    sigset_t    sig_mask;

    // Block All signals
    sigfillset(&sig_mask);

    // pthread_sigmask(SIG_SETMASK, &sig_mask, NULL);
    pthread_sigmask(SIG_BLOCK, &sig_mask, NULL);

    AckParam* param = (AckParam*)ptr;

    pid_t	ppid = param->ppid;
    int*	thStatus = param->status;
    MessageQueue* msgQueueIn = param->queueIn;

    int rt = 0;

    Logger::Debug("MessageAck running");

    // Waiting the coming Messages from the client
    for ( ; ; ) {
	//to get one Message
	rt = getReply(msgQueueIn);
	if(rt != 0)
	{
	    Logger::Debug("MessageAck : No reply or Update database error!");
            sleep(1);
	}
    } //end for 

    exitSignal(ppid, thStatus);

    return (void*)rt;
}

int MessageAck::getReply(MessageQueue* queue) {

    int rt = 0;
    UInt msgType=0;

    Message* message = 0;
    MessageHeader* header = 0;
    UInt nsequence = 0;

    queue->lock();
	//wait for signal from MessageReceiver to get one message 
    if (!queue->hasMessage()) {
	    // Wait for reply message arrival
	    queue->condWait();
    }

    message = queue->getMessage();
    queue->unlock();

    if (message == 0) {
	//if no message , continue
       	Logger::Debug("MessageAck:  got one null reply message");
	return -1;   //??? cwz to modify
    }

    //if message != 0

    UInt errCode;
    int type = 0, status = 0;

    header = message->getHeader();

    nsequence = header->getSequence();
    msgType = header->getMsgType();

    MessageBody* body = message->getBody();

    SMGAttrValuePair* attr;
    attr = body->getFieldByType(ATErrorCode);

    if (attr == 0) {
	// Reply message without Error_Code Attribute
	Logger::log(L_WARN, "Reply Message has no Error_Code Attribute");
//   free the message heap
	delete message;
	return SMG_ECONTENT;
    }

    attr->getValue(errCode);

    // Update database according to the reply code
    if (msgType == SMDeliverAck || msgType == SMSubmitRecpAck) 
    {
	type = UDDeliver;
    	switch (errCode) {
	    case EC_OK:
	        status = MSGDelivered;
	        break;
	    default:
	        status = MSGDelTempFail;
		break;
	}
    }

    if (msgType == SMSubmitRespAck) 
    {
 	type = UDResponse;
        switch (errCode) {
      	    case EC_OK:
         	status = MSGResponded;
         	break;
     	    default:
                status = MSGRespFail;
		break;
	}
    }
//   free the message heap
	delete message;
	message=0;

    rt = updateMessage(type, nsequence, status, errCode);
	//sleep(1);

    return rt;

}

int MessageAck::updateMessage(int type,
	UInt sequence, UInt status, UInt errCode) {

    int rt = 0;

    MessageDAO* dao = MessageDAOFactory::getDAO();
    if (dao == NULL) {
        // Can not get DAO
        Logger::log(L_ERR, "Can not get DAO");
        exit(SMG_EFATAL);
    }

    switch (type) {
        case UDDeliver:
            Logger::Debug(
"MessageAck: updateMessageDeliver: seq: %d, status: %d, errCode: %d",
                        sequence, status, errCode);
            rt = dao->updateMessageDeliver((long)sequence,
			status, (int)errCode);
	    break;
        case UDResponse:

            Logger::Debug(
"MessageAck: updateMessageSession: seq: %d, status: %d, errCode: %d",
                        sequence, status, errCode);
            rt = dao->updateMessageSession((long)sequence,
			status, (int)errCode);
	    break;
	default:
            Logger::Debug("updateMessage: unkown type: %d", type);
    }

    return rt;
}

void MessageAck::exitSignal(pid_t ppid, int* thStatus) {

    *thStatus = THDStop;

    // send signal SIGUSR1 to owner process

    kill(ppid, SIGUSR1);
}

bool MessageAck::join() {

    if (pthread_join(_threadId, NULL) == 0) {
	*(_param.status) = THDClean;
	return true;
    } else {
	return false;
    }
}

