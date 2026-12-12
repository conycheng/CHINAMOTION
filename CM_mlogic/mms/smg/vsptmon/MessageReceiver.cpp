/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageReceiver.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include <signal.h>
#include "MessageReceiver.h"
#include "ErrorHandle.h"
#include "ServerConf.h"

MessageReceiver::MessageReceiver(pid_t ppid, int* status,
			MessageQueue* queueIn,
			MessageSource* source) {
    _param.ppid = ppid;
    _param.queueIn = queueIn;
    _param.source = source;
    _param.status = status;

}

MessageReceiver::~MessageReceiver() {

}

bool MessageReceiver::start() {

    // create thread

    if (pthread_create(&_threadId, NULL, run, &_param) == 0) {
	*(_param.status) = THDStart;
	// Logger::Debug("Main thread: MessageReceiver Start");
	return true;
    } else {
	return false;
    }
}

void MessageReceiver::stop() {
    pthread_cancel(_threadId);
    *(_param.status) = THDStop;
    Logger::Debug("Main thread: Stop MessageReceiver");
}

void* MessageReceiver::run(void* ptr) {

    sigset_t        sig_mask;

    // Block All signals
    sigfillset(&sig_mask);

    // pthread_sigmask(SIG_SETMASK, &sig_mask, NULL); 
    pthread_sigmask(SIG_BLOCK, &sig_mask, NULL);

    ReceiverParam* param = (ReceiverParam*)ptr;

    pid_t	ppid = param->ppid;
    int*	thStatus = param->status;
    MessageQueue* msgQueueIn = param->queueIn;
    MessageSource* msgSource = param->source;

     Logger::Debug("MessageReceiver running");

    int	rt = 0;

    // Begin MessageSource
    if(!msgSource->isActive())
    {
    	rt = msgSource->begin();
    	if (rt == SMG_EFATAL) {
        	Logger::log(L_ERR, "Fatal error, child exit");
        	exit(SMG_EFATAL);
    	}
    	if (rt == SMG_ESOCK) {
       	 	Logger::log(L_ERR,
                "MessageReceiver: socket error, thread exit.");
        	msgSource->end();
        	exitSignal(ppid, thStatus);
        	return (void*)rt;
    	}
     }
     
     for( ; ; ) {

	// Get reply message and put into queueIn
	rt = getReply(msgQueueIn, msgSource);
	if( rt == SMG_OK)
		continue;
        else if (rt == SMG_ECONTENT) {
	// message content error
     	//	Logger::Debug("MessageReceiver: SMG_ECONTENT ");
		//cwz
		continue;
        } else if (rt == SMG_EREAD || rt ==  SMG_ESOCK) {
        // get Message failed, read error
        	Logger::log(L_ERR,
                "MessageReceiver: get Message failed. connection closed.");
	//cwz  modified: to relink
    	//	msgSource->end();
    		rt = msgSource->begin();
    		if (rt == SMG_EFATAL) {
       			Logger::log(L_ERR, "Fatal error, all process exit");
        		exit(SMG_EFATAL);
		}
    		if (rt == SMG_ESOCK) {
       	 		Logger::log(L_ERR,
               		 "MessageReceiver: socket error, process exit.");
			break;
    		}
        } 
	//if SMG_ESOCK, relink but not exit process 
	/*
	else if (rt == SMG_ESOCK) {
     		Logger::Debug("MessageReceiver: SMG_ESOCK ");
        // get Message failed,  socket error
        	Logger::log(L_ERR,
                "MessageReceiver: get Message failed. socket error");
		//do nothing or relink to the client ??? 	
		break;
    	}
	*/
	else  //other errors
		break;
    } //end for

    msgSource->end();
    exitSignal(ppid, thStatus);
    return (void*)rt;
}

int MessageReceiver::getReply(MessageQueue* queue,
                        MessageSource* source) {

	int rt;

    // Fetch coming Message and put it into Queue
    Message** message = new (Message*);

    if (message == NULL) {
        Logger::log(L_ERR, "MessageReceiver: no memory");
        exit(SMG_EFATAL);
    }

    //int timeosec = ServerConf::getSourceTOSec();
	//block until message come from client 
    int timeosec = 0; 

    while(1)
    {
   	rt = source->getMessage(message, timeosec);
    	if(rt == SMG_ETIMEO) 
    	{
        // Timeout
	//do nothing ?
  		Logger::Debug("MessageReceiver: SMG_ETIMEO ");
		continue;
    	}
    	else if (rt == SMG_OK) 
    	{
		if(message != 0)
       		{
			queue->lock();
       			queue->addMessage(*message);
    			// Raise a signal to indicate new message arrived
		//cwz modified at 08/14
   		//	queue->condSignal(); 
			queue->condBroadcast();
			queue->unlock();
			break;
		}
		//else continue
    	}
    	else //other errors 
		break;
    }//end while

    delete message;//only delete the pointer to the heap but not the data
			//and the heap data has been re-pointed by the queue
    message = NULL;
    return rt; 
}
bool MessageReceiver::join() {

    if (pthread_join(_threadId, NULL) == 0) {
	*(_param.status) = THDClean;
	return true;
    } else {
	return false;
    }
}

void MessageReceiver::exitSignal(pid_t ppid, int* thStatus) {

    *thStatus = THDStop;

    // send signal SIGUSR1 to owner process
//cwz modified: to exit child process, but not to exit this thread 
//    kill(ppid, SIGUSR1);
    exit(SMG_ESOCK);
}

