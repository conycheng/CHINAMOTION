/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageSource.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGESOURCE_H
#define MESSAGESOURCE_H

#include "Message.h"

class MessageSource {
public:
    /*
     * Constructors
     */
    MessageSource() { };

    /*
     * Deconstructor
     */
    virtual ~MessageSource() { };
    
    /*
     * Doing initilization work
     */
    virtual int init(string confFile) = 0;

    /*
     * Mark message get/send ready
     */
    virtual int begin() = 0;
    
    /*
     * Mark message get/send end
     */
    virtual int end() = 0;

    /*
     * Get one Message
     * block until message arrived when no timeout <timeosec> set,
     * otherwise return when timeout reach.
     */
    virtual int getMessage(Message** message, int timeosec = 0) = 0;

    /*
     * Send one Message
     */
    virtual int sendMessage(Message* message) = 0;

    /**
     * Check if actived.
     */
    virtual bool isActive() = 0;

private:

};

#endif
