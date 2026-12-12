/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: Message.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGE_H
#define MESSAGE_H

#include "MessageHeader.h"
#include "MessageBody.h"

class Message {
public:
    /*
     * Constructors
     */
    Message();

    Message(MessageHeader* header, MessageBody* body);

    /*
     * Deconstructor
     */
    ~Message();
    
    /*
     * Copy constructor
     */
    Message::Message(const Message& message);

    /*
     * Get Message Header
     */
    MessageHeader* getHeader();

    /*
     * Get Message Body
     */
    MessageBody* getBody();

private:
    MessageHeader* 	_header;
    MessageBody*	_body;

};

#endif
