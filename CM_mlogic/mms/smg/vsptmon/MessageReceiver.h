/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageReceiver.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGERECEIVER_H
#define MESSAGERECEIVER_H

#include <unistd.h>
#include "SMGMsgTypeDef.h"
#include "SMGAttrValueDef.h"
#include "Logger.h"
#include "ThreadWorker.h"
#include "MessageQueue.h"
#include "MessageSource.h"

typedef struct recParam {
    pid_t		ppid;
    int*		status;
    MessageQueue*	queueIn;
    MessageSource*	source;
} ReceiverParam;

class MessageReceiver : public ThreadWorker {
public:
    /**
     * Constructor
     */
    MessageReceiver(pid_t ppid, int* status,
		MessageQueue* queueIn,
		MessageSource* source);

    /**
     * Deconstructor
     */
    virtual ~MessageReceiver();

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
    ReceiverParam	_param;

    /**
     * Raise exit signal
     */
    static void exitSignal(pid_t ppid, int* thStatus);

    /**
     * Get message from <source>,
     * and push into <queue>.
     */
    static int getReply(MessageQueue* queue, MessageSource* source);

};

#endif
