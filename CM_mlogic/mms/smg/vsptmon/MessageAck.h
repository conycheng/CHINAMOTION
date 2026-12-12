/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageAck.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGEACK_H
#define MESSAGEACK_H

#include <unistd.h>
#include "Logger.h"
#include "ThreadWorker.h"
#include "MessageQueue.h"
#include "MessageSource.h"
#include "SMGAttrValuePair.h"

typedef struct proParam {
    pid_t		ppid;
    int*		status;
    MessageQueue*	queueIn;
//    MessageSource*	source;
} AckParam;


class MessageAck : public ThreadWorker {
public:
    enum UDType {
	UDDeliver,
	UDResponse
    };

    /**
     * Constructor
     */
    MessageAck(pid_t ppid, int* status,
			MessageQueue* queueIn);

    /**
     * Deconstructor
     */
    virtual ~MessageAck();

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
    AckParam	_param;

    static void exitSignal(pid_t ppid, int* thStatus);

    static int getReply(MessageQueue* queue);

    static int updateMessage(int type,
        	UInt sequence, UInt status, UInt errCode);
};

#endif
