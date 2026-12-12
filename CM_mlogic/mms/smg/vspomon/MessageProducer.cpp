/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageProducer.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include <unistd.h>
#include <signal.h>
#include "MessageProducer.h"
#include "SMGDefs.h"
#include "DetailLogger.h"

MessageProducer::MessageProducer(pid_t ppid, int* status,
			MessageQueue* queue,
			MessageSource* source) {
    _param.ppid = ppid;
    _param.queue = queue;
    _param.source = source;
    _param.status = status;
}

MessageProducer::~MessageProducer() {

}

bool MessageProducer::start() {

    // create thread

    if (pthread_create(&_threadId, NULL, run, &_param) == 0) {
	*(_param.status) = THDStart;
	// Logger::Debug("Main thread: MessageProducer Start");
	return true;
    } else {
	return false;
    }
}

void MessageProducer::stop() {
    pthread_cancel(_threadId);
    *(_param.status) = THDStop;
    Logger::Debug("Main thread: Stop MessageProducer");
}

void* MessageProducer::run(void* ptr) {

    sigset_t    sig_mask;

    // Block All signals
    sigfillset(&sig_mask);

    // pthread_sigmask(SIG_SETMASK, &sig_mask, NULL);
    pthread_sigmask(SIG_BLOCK, &sig_mask, NULL);

    ProducerParam* param = (ProducerParam*)ptr;

    pid_t	ppid = param->ppid;
    int*	thStatus = param->status;
    MessageQueue* msgQueue = param->queue;
    MessageSource* msgSource = param->source;

    int rt;

    // Logger::Debug("MessageProducer running");

    // Begin 
    rt = msgSource->begin();
    if (rt == SMG_EFATAL) {
	Logger::log(L_ERR, "Fatal error, child exit");
	exit(SMG_EFATAL);
    }

    if (rt == SMG_ESOCK) {
	Logger::log(L_ERR,
		"MessageProducer: socket error, thread exit.");

	msgSource->end();

	exitSignal(ppid, thStatus);
	return (void*)rt;
    }


    // Fetch coming Message and put it into Queue
    for ( ; ; ) {
	Message** message = new (Message*);
	if (message == NULL) {
	    Logger::log(L_ERR, "MessageProducer: no memory");
	    break;
	}

        // Logger::Debug("MessageProducer: waiting message ");

	rt = msgSource->getMessage(message);

	if (rt == SMG_ECONTENT) {
	    // Message content error, get next
	    delete message;
	    message = NULL;

	    continue;

	} else if (rt == SMG_EREAD) {
	    // get Message failed, read error
	    Logger::log(L_ERR,
		"get Message failed. connection broken??");

	    // get next
	    delete message;
	    message = NULL;

	    continue;
	
	} else if (rt == SMG_ESOCK) {
	    // get Message failed,  socket error
	    Logger::log(L_ERR,
		"MessageProducer: get Message failed. socket error");

	    delete message;
	    message = NULL;

	    // thread should exit now
	    break;

	}

	// Log message details
	DetailLogger::detailLog(*message);

	msgQueue->lock();

	msgQueue->addMessage(*message);

	// Raise a signal to indicate a new message arrived
	msgQueue->condSignal();

	msgQueue->unlock();

    } 

    msgSource->end();

    exitSignal(ppid, thStatus);

    return (void*)rt;
}

void MessageProducer::exitSignal(pid_t ppid, int* thStatus) {

    *thStatus = THDStop;

    // send signal SIGUSR1 to owner process
//cwz modified: to exit child process, but not to exit this thread
   // kill(ppid, SIGUSR1);
    exit(SMG_ESOCK);
}

bool MessageProducer::join() {

    if (pthread_join(_threadId, NULL) == 0) {
	*(_param.status) = THDClean;
	return true;
    } else {
	return false;
    }
}

