/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageQueue.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "MessageQueue.h"
#include "Logger.h"

MessageQueue::MessageQueue() {

    _count = 0;

    _messages.clear();
    // Initializaton pthread mutex and condition

    pthread_mutex_init(&_listMutex, NULL);

    pthread_cond_init(&_listCond, NULL);

}

MessageQueue::~MessageQueue() {
    MessageList::iterator iter = _messages.begin();
    while (iter != _messages.end()) {
        // clear Message in queue first
	Logger::Debug("MessageQueue Destruction");	
	delete (*iter);
	//_messages.erase(iter);
	iter++;
    }
    _messages.clear();
}

void MessageQueue::init() {
    // Initializaton pthread mutex and condition

    pthread_mutex_init(&_listMutex, NULL);

    pthread_cond_init(&_listCond, NULL);
}

int MessageQueue::getCount() const {
    // Get current messages ammount

    return _count;
}

int MessageQueue::lock() {
    // Lock Message Queue
    return pthread_mutex_lock(&_listMutex);

}

int MessageQueue::unlock() {
    // Unlock Message queue
    
   return pthread_mutex_unlock(&_listMutex);

}

bool MessageQueue::hasMessage() {
    // Chech if there is message in queue

    if (_count <= 0) {
	//Logger::Debug("Now %d Messages in queue", _count);
	return false;
    }

    return true;
}

Message* MessageQueue::getMessage() {
    // Pop out the first front the message in queue
    
    if (!_messages.empty()) {
        Message* msgPtr = _messages.front();

        _messages.pop_front();

        _count--;

        return msgPtr;
    }

    return NULL;
}

int MessageQueue::addMessage(Message* message) {
     // Push new message into the queue back

    if (message == 0) {
	return 0;
    }
     _messages.push_back(message);

     _count++;

     return 0;
}

int MessageQueue::condWait() {

    // To be finished...

    return pthread_cond_wait(&_listCond, &_listMutex);

}

int MessageQueue::condSignal() {

     // To be finished...

    return pthread_cond_signal(&_listCond);
}

int MessageQueue::condBroadcast() {
    // To be finished...

    return pthread_cond_broadcast(&_listCond);
}
