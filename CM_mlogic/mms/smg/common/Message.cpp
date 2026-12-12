/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: Message.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "Message.h"
#include "Logger.h"

Message::Message() {
    _header = NULL;
    _body = NULL;
}

Message::Message(MessageHeader* header, MessageBody* body) {

    _header = header;
    _body =  body;
}

Message::~Message() {
    if (_header != (MessageHeader *)NULL) {
	delete _header;
	_header = NULL;
    }
    if (_body != (MessageBody *)NULL) {
	delete _body;
	_body = NULL;
    }
}

Message::Message(const Message& message) {

    _header = new MessageHeader;

    *_header = *(message._header);

    _body = new MessageBody;

    *_body = *(message._body);
}

MessageHeader* Message::getHeader() {

    return _header;

}

MessageBody* Message::getBody() {

    return _body;

}
