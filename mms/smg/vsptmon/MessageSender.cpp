/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageSender.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include <signal.h>
#include "MessageSender.h"
#include "ErrorHandle.h"
#include "ServerConf.h"

MessageSender::MessageSender(pid_t ppid, int* status,
			MessageQueue* queueOut,
			MessageSource* source) {
    _param.ppid = ppid;
    _param.queueOut = queueOut;
    _param.source = source;
    _param.status = status;
}

MessageSender::~MessageSender() {

}

bool MessageSender::start() {

    // create thread

    if (pthread_create(&_threadId, NULL, run, &_param) == 0) {
	*(_param.status) = THDStart;
	// Logger::Debug("Main thread: MessageSender Start");
	return true;
    } else {
	return false;
    }
}

void MessageSender::stop() {
    pthread_cancel(_threadId);
    *(_param.status) = THDStop;
    Logger::Debug("Main thread: Stop MessageSender");
}

void* MessageSender::run(void* ptr) {

    sigset_t        sig_mask;

    // Block All signals
    sigfillset(&sig_mask);

    // pthread_sigmask(SIG_SETMASK, &sig_mask, NULL); 
    pthread_sigmask(SIG_BLOCK, &sig_mask, NULL);

    SenderParam* param = (SenderParam*)ptr;

//    pid_t	ppid = param->ppid;
//   int*	thStatus = param->status;
    MessageQueue* msgQueueOut = param->queueOut;
    MessageSource* msgSource = param->source;

     Logger::Debug("MessageSender running");

    int	rt = 0;

    // Begin MessageSource
	//wait until pthread Receiver to build the link to client
    while(1)
    {
   	if(!msgSource->isActive())
 		sleep(1);
	else
		break;
    }
    for( ; ; ) {
	// Get messages from queue and send to the client. 
	//judge whether the queue has message or not by lock mutex 
	rt = sendMessage(msgQueueOut, msgSource);

	if (rt != SMG_OK) {
            Logger::log(L_ERR, "MessageSender: send one message fail,
			 socket error or other errors.");
    		if(!msgSource->isActive())
			sleep(2); 
  	}
    }
//cwz modified: just loop but do nothing, all things left to Receiver to do. 
/*
    msgSource->end();
    exitSignal(ppid, thStatus);
*/
    return (void*)rt;
}

int MessageSender::sendMessage(MessageQueue* queue,
			MessageSource* source) {
    int rt = 0;

    queue->lock();
    if (!queue->hasMessage()) {
	// wait for new message arrival
        Logger::Debug("MessageSender: waiting message ...");
	queue->condWait();
    }

    Logger::Debug("MessageSender: new message arrived");
    Message* message = 0;
    message = queue->getMessage();

    queue->unlock();
	
    if (message == 0) {
	//Logger::Log(L_WARN, "MessageSender: NULL Message got");

	// Fix me: return OK?
	return SMG_ECOM;
    }

    rt = source->sendMessage(message);
    // delete the heap data from the queue
    delete message;
    message=0;	
    return rt;
}


bool MessageSender::join() {

    if (pthread_join(_threadId, NULL) == 0) {
	*(_param.status) = THDClean;
	return true;
    } else {
	return false;
    }
}

void MessageSender::exitSignal(pid_t ppid, int* thStatus) {

    *thStatus = THDStop;

    // send signal SIGUSR1 to owner process
    kill(ppid, SIGUSR1);
}

