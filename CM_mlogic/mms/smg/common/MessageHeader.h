/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageHeader.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGEHEADER_H
#define MESSAGEHEADER_H

#include "MessageDefs.h"

class MessageHeader {
public:
    /**
     * Constructors
     */
    MessageHeader();

    MessageHeader(UInt type, UInt sequence, int length);

    /**
     * Deconstructor
     */
    ~MessageHeader();

    /**
     * Get Message Type
     */
    UInt getMsgType();

    /**
     * Get Sequence
     */
    UInt getSequence();

    /**
     * Get Header Length
     */
    int getLength();

    /**
     * Set Message Type
     */
    void setMsgType(UInt type);

    /**
     * Set Sequence
     */
    void setSequence(UInt sequence);

    /**
     * Set length
     */
    void setLength(int length);

private:
    UInt		_msgType;
    UInt		_sequence;
    int			_length;

};

#endif
