/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: ThreadWorker.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef THREADWORKER_H
#define THREADWORKER_H

#include <pthread.h>

class ThreadWorker {
public:
    enum THDST {
	THDNone = 0,
	THDStart = 1,
	THDStop = 2,
	THDToStop = 3,
	THDClean = 9
    };

    ThreadWorker();

    ThreadWorker(int* status);

    virtual ~ThreadWorker();

    virtual bool start();

    virtual void stop();

    static void* run(void* ptr);

    virtual bool join();

private:
    int*	_status;
    pthread_t	_threadId;

};

#endif
