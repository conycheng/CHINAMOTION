/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageProducer.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGEPRODUCER_H
#define MESSAGEPRODUCER_H

#include <unistd.h>
#include "Logger.h"
#include "ThreadWorker.h"
#include "MessageQueue.h"
#include "MessageSource.h"

typedef struct proParam {
    pid_t		ppid;
    int*		status;
    MessageQueue*	queue;
    MessageSource*	source;
} ProducerParam;

class MessageProducer : public ThreadWorker {
public:
    /**
     * Constructor
     */
    MessageProducer(pid_t ppid, int* status,
		MessageQueue* queue, MessageSource* msgSource);

    /**
     * Deconstructor
     */
    virtual ~MessageProducer();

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
    ProducerParam	_param;

    static void exitSignal(pid_t ppid, int* thStatus);

};

#endif
