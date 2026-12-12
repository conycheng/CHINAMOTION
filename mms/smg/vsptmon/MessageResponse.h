/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageResponse.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGERESPONSE_H
#define MESSAGERESPONSE_HRODUCER_H

#include <unistd.h>
#include "Logger.h"
#include "ThreadWorker.h"
#include "MessageQueue.h"
#include "MessageSource.h"
#include "SMGAttrValuePair.h"

typedef struct resParam {
    pid_t		ppid;
    int*		status;
    int			flow;
    string		serviceNo;
    MessageQueue*	queueIn;
//cwz
    MessageQueue*	queueOut;
    MessageSource*	source;
} ResponseParam;


class MessageResponse : public ThreadWorker {
public:
    /**
     * Constructor
     */
    MessageResponse(pid_t ppid, int* status,
			int flow, string serviceNo,
			MessageQueue* queueOut,
			MessageSource* source);

    /**
     * Deconstructor
     */
    virtual ~MessageResponse();

    /**
     * Start thread
     */
    virtual bool start();

    /**
     * Stop thread
     */
    virtual void stop();

    /**
     * This thread is going to fetch Message from database
     * and handle the Message.
     */
    static void* run(void* ptr);

    /**
     * Join thread
     */
    virtual bool join();

private:
    pthread_t 		_threadId;
    ResponseParam	_param;

    static void exitSignal(pid_t ppid, int* thStatus);

    static int sendMessage(MessageQueue* queue, string serviceNo);

    static int fetchResponse(Message** message, string serviceNo);

    static SMGAttrValuePair* newPair(Octet attrType, String value);

    static SMGAttrValuePair* newPair(Octet attrType,
			const pOctets value, UShort valuelen);

    static SMGAttrValuePair* newPair(Octet attrType, UInt value);

};

#endif
