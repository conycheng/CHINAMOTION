/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: ThreadWorker.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "ThreadWorker.h"

ThreadWorker::ThreadWorker() {
    _status = NULL;
}

ThreadWorker::ThreadWorker(int* status) {
    _status = status;
}

ThreadWorker::~ThreadWorker() {

}

bool ThreadWorker::start() {

    if (pthread_create(&_threadId, NULL, run, _status) == 0) {
	*_status = THDStart;
	return true;
    } else {
	return false;
    }

}

void ThreadWorker::stop() {
    *_status = THDToStop;
}

void* ThreadWorker::run(void* ptr) {
    int* status = (int*)ptr;

    *status = THDStop;

    return 0;
}

bool ThreadWorker::join() {
    if (pthread_join(_threadId, NULL) == 0) {
	return true;
    } else {
	return false;
    }
}
