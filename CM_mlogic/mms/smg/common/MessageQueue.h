/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageQueue.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGEQUEUE_H
#define MESSAGEQUEUE_H

#include <pthread.h>
#include <list>
#include "Message.h"

typedef std::list<Message*>	MessageList;

class MessageQueue {
public:
    /*
     * Constructors
     */
    MessageQueue();

    /*
     * Deconstructor
     */
    ~MessageQueue();

    /*
     * Initialization
     */
    void init();

    /*
     * Get Messages count
     */
    int getCount() const;

    /*
     * Lock Message Queue for Reading or Writing
     */
    int lock();

    /*
     * Unlock after finishing reading or writing
     */
    int unlock();

    /*
     * Check if Message Queue is empty
     */
    bool hasMessage();

    /*
     * Get one Message from queue
     */
    Message* getMessage();

    /*
     * Add one Message into Queue
     */
    int addMessage(Message* message);

    /*
     * Message available condition wait
     */
    int condWait();

    /*
     * Message available condition signaling
     */
    int condSignal();

    /*
     * Message available condition broadcasting
     */
    int condBroadcast();

private:
    int			_count;
    MessageList		_messages;
    pthread_mutex_t	_listMutex;
    pthread_cond_t	_listCond;

};

#endif
