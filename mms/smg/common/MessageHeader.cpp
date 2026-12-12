/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageHeader.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "MessageHeader.h"

MessageHeader::MessageHeader() {
    _msgType = 0;
    _sequence = 0;
    _length = 0;

}

MessageHeader::MessageHeader(UInt type, UInt sequence,
			int length) {
    _msgType = type;
    _sequence = sequence;
    _length = length;
}

MessageHeader::~MessageHeader() {
}

UInt MessageHeader::getMsgType() {
    return _msgType;
}

UInt MessageHeader::getSequence() {
    return _sequence;
}

int MessageHeader::getLength() {
    return _length;
}

void MessageHeader::setMsgType(UInt type) {
    _msgType = type;
}

void MessageHeader::setSequence(UInt sequence) {
    _sequence = sequence;
}

void MessageHeader::setLength(int length) {
    _length = length;
}
