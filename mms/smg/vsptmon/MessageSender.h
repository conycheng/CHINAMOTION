/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageSender.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGESENDER_H
#define MESSAGESENDER_H

#include <unistd.h>
#include "SMGMsgTypeDef.h"
#include "SMGAttrValueDef.h"
#include "Logger.h"
#include "ThreadWorker.h"
#include "MessageQueue.h"
#include "MessageSource.h"

typedef struct sendParam {
    pid_t		ppid;
    int*		status;
    MessageQueue*	queueOut;
    MessageSource*	source;
} SenderParam;

class MessageSender : public ThreadWorker {
public:
    /**
     * Constructor
     */
    MessageSender(pid_t ppid, int* status,
		MessageQueue* queueOut,
		MessageSource* source);

    /**
     * Deconstructor
     */
    virtual ~MessageSender();

    /**
     * Start thread
     */
    virtual bool start();

    /**
     * Stop thread
     */
    virtual void stop();

    /**
     * This thread is going to fetch Message from MessageQueue
     * and handle the Message.
     */
    static void* run(void* ptr);

    /**
     * Join thread
     */
    virtual bool join();

private:
    pthread_t 		_threadId;
    SenderParam	_param;

    /**
     * Raise exit signal
     */
    static void exitSignal(pid_t ppid, int* thStatus);

    /**
     *	Fetch one message from <queue>,
     * and send out to client by <source>.
     */
    static int sendMessage(MessageQueue* queue, MessageSource* source);

};

#endif
