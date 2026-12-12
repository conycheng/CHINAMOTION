/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageConsumer.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGECONSUMER_H
#define MESSAGECONSUMER_H

#include <unistd.h>
#include "SMGMsgTypeDef.h"
#include "SMGAttrValueDef.h"
#include "Logger.h"
#include "ThreadWorker.h"
#include "MessageQueue.h"
#include "MessageSource.h"
#include "MessageHandleHelper.h"
#include "MessageSaver.h"
#include "MessageSpliter.h"
#include "MessageFilter.h"
#include "MessageRouter.h"
#include "MessageDeliver.h"

typedef struct conParam {
    pid_t		ppid;
    int*		status;
    MessageQueue*	queue;
    MessageSource*	source;
} ConsumerParam;

class MessageConsumer : public ThreadWorker {
public:
    /**
     * Constructor
     */
    MessageConsumer(pid_t ppid, int* status,
		MessageQueue* queue, MessageSource* source);

    /**
     * Deconstructor
     */
    virtual ~MessageConsumer();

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
    ConsumerParam	_param;

    /**
     * process Message
     */
    static int handleMessage(MessageHandleHelper* helper,
				MessageSource* source);

    /**
     * Reply a message by <source>
     */
    static int sendReply(MessageSource* source, Message* msgIn,
                UInt errCode, string moreMsg = "", UInt gwSequence = 0);

    /**
     * Raise exit signal
     */
    static void exitSignal(pid_t ppid, int* thStatus);

};

#endif
