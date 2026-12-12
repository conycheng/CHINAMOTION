/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageConsumer.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include <signal.h>
#include "MonitorConf.h"
#include "MessageConsumer.h"
#include "ErrorHandle.h"

MessageConsumer::MessageConsumer(pid_t ppid, int* status,
			MessageQueue* queue,
			MessageSource* source) {
    _param.ppid = ppid;
    _param.queue = queue;

    _param.source = source;
    _param.status = status;

}

MessageConsumer::~MessageConsumer() {

}

bool MessageConsumer::start() {

    // create thread

    if (pthread_create(&_threadId, NULL, run, &_param) == 0) {
	*(_param.status) = THDStart;
	//Logger::Debug("Main thread: MessageConsumer Start");
	return true;
    } else {
	return false;
    }
}

void MessageConsumer::stop() {
    pthread_cancel(_threadId);
    *(_param.status) = THDStop;
    //Logger::Debug("Main thread: Stop MessageConsumer");
}

void* MessageConsumer::run(void* ptr) {

    sigset_t        sig_mask;

    // Block All signals
    sigfillset(&sig_mask);

    // pthread_sigmask(SIG_SETMASK, &sig_mask, NULL); 
    pthread_sigmask(SIG_BLOCK, &sig_mask, NULL);

    ConsumerParam* param = (ConsumerParam*)ptr;

    pid_t	ppid = param->ppid;
    int*	thStatus = param->status;
    MessageQueue* msgQueue = param->queue;
    MessageSource* msgSource = param->source;

    Message* message;
    int	result;


    //Logger::Debug("MessageConsumer running");
    for( ; ; ) {
	// Fetch one Message from Message Queue and handle it
	msgQueue->lock();

	if (!msgQueue->hasMessage()) {
	    // wait for new message arrival
            //Logger::Debug("MessageConsumer: waiting message ...");
	    msgQueue->condWait();
	}
        //Logger::Debug("MessageConsumer: new message arrived");
	message = msgQueue->getMessage();

	msgQueue->unlock();
	
	if (message == 0) {
	    Logger::log(L_WARN, "MessageConsumer: NULL Message got");
	    continue;
	}

	MessageHandleHelper* helper = new MessageHandleHelper;
	helper->setMessage(message);

 	// Handle Message step by step
	result = handleMessage(helper, msgSource);

        delete helper;	
	helper = 0;


	if (result == SMG_EDB) {
	    // Meet Database error, not fatal
            Logger::log(L_INFO, "Meet Database Error");
	    continue;
  	}

    }

    exitSignal(ppid, thStatus);

    // Logger::Debug("MessageConsumer: going to stop");

    return (void*)result;
}

int MessageConsumer::handleMessage(MessageHandleHelper* helper,
			MessageSource* source) {

    MessageHandleResult* hdResult;

    // send reply Message
    Message* msgIn = helper->getMessage();

    UInt 	errCode = 0, msgErrCode = 0;

    MessageSaver saver;

    Logger::Debug("MessageConsumer: saving message");
    helper->acceptVisitor(saver);

    //Logger::Debug("MessageConsumer: check result");

    // check Saver handle result
    hdResult = helper->getHandleResult();
    errCode = hdResult->getErrorCode();

    // Logger::Debug("Result code: %d", errCode);
    if (errCode != SMG_OK) {
	msgErrCode = EC_SYSERR;
	sendReply(source, msgIn, msgErrCode);
	return errCode;
    }

    // Added filter operation, Nov 10, 2002

    if (MonitorConf::getFilter()) {
        MessageFilter filter;

        Logger::Debug("MessageConsumer: filtering message");
        helper->acceptVisitor(filter);

        // check Filter handle result
        errCode = hdResult->getErrorCode();

        // Logger::Debug("Result code: %d", errCode);

        if (errCode == SMG_EFILTER) {
	    Logger::log(L_INFO, "Filtered: message[%d]",
		    helper->getSequence());
	    msgErrCode = EC_FILTERED;
	    sendReply(source, msgIn, msgErrCode);
	    return errCode;

        } else if (errCode != SMG_OK) {
	    msgErrCode = EC_UNKNOWNERR;
	    sendReply(source, msgIn, msgErrCode);
	    return errCode;
        }

    } // filtering

    Logger::Debug("MessageConsumer: Splitering message");

    MessageSpliter spliter;
    helper->acceptVisitor(spliter);

    //Logger::Debug("MessageConsumer: check result");

    // check Spliter handle result
    errCode = hdResult->getErrorCode();

    // Logger::Debug("Result code: %d", errCode);

    if (errCode != SMG_OK) {
	msgErrCode = EC_SYSERR;
	sendReply(source, msgIn, msgErrCode);
	return errCode;
    }

    Logger::Debug("MessageConsumer: Routering message");

    MessageRouter router;
    helper->acceptVisitor(router);
    
    //Logger::Debug("MessageConsumer: check result");

    // check Router handle result
    errCode = hdResult->getErrorCode();

    // Logger::Debug("Result code: %d", errCode);

    if (errCode == SMG_ENOROUTE) {
	Logger::log(L_WARN, "No route: message[%d]",
			helper->getSequence());

	msgErrCode = EC_NOROUTE;
	sendReply(source, msgIn, msgErrCode);
	return errCode;

    } else if (errCode != SMG_OK) {
	msgErrCode = EC_SYSERR;
	sendReply(source, msgIn, msgErrCode);
	return errCode;
    }

    Logger::Debug("MessageConsumer: Delivering message");

    MessageDeliver deliver;
    helper->acceptVisitor(deliver);

    //Logger::Debug("MessageConsumer: check result");

    // check Deliver handle result
    errCode = hdResult->getErrorCode();

    // Logger::Debug("Result code: %d", errCode);

    if (errCode != SMG_OK) {
	msgErrCode = EC_SYSERR;
	sendReply(source, msgIn, msgErrCode);
	return errCode;
    }

    // everything is OK
    UInt gwSequence = helper->getGWSequence();


    msgErrCode = EC_OK;
    string msg;

    Logger::Debug("MessageConsumer: sendReply");

    sendReply(source, msgIn, msgErrCode, msg, gwSequence);

    // Logger::Debug("... Done.");

    return SMG_OK;
}

int MessageConsumer::sendReply(MessageSource* source, Message* msgIn,
		UInt errCode, string moreMsg, UInt gwSequence) {


    MessageHeader* header = msgIn->getHeader();

    UInt sequence = header->getSequence();
    UInt msgType = header->getMsgType();

    switch (msgType) {
	case SMSubmit:
	    msgType = SMSubmitAck;
	    break;
	default:
	    Logger::log(L_WARN,
		"sendReply: unknown message type [%d], give up reply",
				msgType);	
	    return SMG_EUNMSGT;
	    break;
    }

    int length = sizeof(UInt) + sizeof(UInt);
    header = new MessageHeader(msgType, sequence, length);

    if (header == 0) {
	Logger::log(L_ERR, "MessageConsumer: no memory");
	exit(SMG_EFATAL);
    }

    MessageBody* body = new MessageBody();

    if (body == 0) {
	Logger::log(L_ERR, "MessageConsumer: no memory");
	exit(SMG_EFATAL);
    }

    String      attrName;
    AVType      valueType;

    // build body fileds
    // Error_Code
    SMGAttribute* attr = SMGAttrDict::getAttrByType(ATErrorCode);

    if (attr != 0) {
        attrName = attr->getName();
        valueType = attr->getValueType();
    } else {
        // No Error_Code configed!?
        attrName = "Error_Code";
        valueType = AVInt;
    }

    SMGAttrValuePair* pair = new SMGAttrValuePair(attrName, ATErrorCode,
			valueType, sizeof(UInt), errCode);
		
    body->addField(ATErrorCode, pair); 

    // Reply_Message
    
    String replyMsg = ErrorHandle::getMsgErrorText(errCode, moreMsg);

    attr = SMGAttrDict::getAttrByType(ATReplyMessage);
    if (attr != 0) {
        attrName = attr->getName();
        valueType = attr->getValueType();
    } else {
        // No Reply_Message configed!?
        attrName = "Reply_Message";
        valueType = AVString;
    }

    pair = new SMGAttrValuePair(attrName, ATReplyMessage,
		valueType, replyMsg.length(), replyMsg);

    body->addField(ATReplyMessage, pair); 

    // GW_Message_Id if any
    if (gwSequence != 0) {
        attr = SMGAttrDict::getAttrByType(ATGWMessageId);
	    if (attr != 0) {
        	attrName = attr->getName();
        	valueType = attr->getValueType();
    	    } else {
        	// No GW_Message_Id configed!?
        	attrName = "GW_Message_Id";
        	valueType = AVInt;
	    }

        pair = new SMGAttrValuePair(attrName, ATGWMessageId,
		valueType, sizeof(UInt), gwSequence);

        body->addField(ATGWMessageId, pair); 
    }

    Message message(header, body);

    int rt;
    rt = source->sendMessage(&message);

    return rt;

}

bool MessageConsumer::join() {

    if (pthread_join(_threadId, NULL) == 0) {
	*(_param.status) = THDClean;
	return true;
    } else {
	return false;
    }
}

void MessageConsumer::exitSignal(pid_t ppid, int* thStatus) {

    *thStatus = THDStop;

    // send signal SIGUSR1 to owner process
    kill(ppid, SIGUSR1);
}

