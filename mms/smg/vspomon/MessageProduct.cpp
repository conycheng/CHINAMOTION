/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageProduct.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

/*
 * Message is converted to MessageProducts at the end, and
 * write into database by MessageDeliver.
 */

#include "MessageProduct.h"

MessageProduct::MessageProduct() {
    _content = NULL;
}

MessageProduct::~MessageProduct() {
    if (_content != NULL) {
	delete [] _content;
    }
}

void MessageProduct::setSequence(UInt sequence) {
    _sequence = sequence;
}

UInt MessageProduct::getSequence() {
    return _sequence;
}

void MessageProduct::setGWSequence(UInt gwSequence) {
    _gwSequence = gwSequence;
}

UInt MessageProduct::getGWSequence() {
    return _gwSequence;
}

void MessageProduct::setBlockNo(int blockNo) {
    _blockNo = blockNo;
}

int MessageProduct::getBlockNo() {
    return _blockNo;
}

void MessageProduct::setQueue(int queue) {
    _queue = queue;
}

int MessageProduct::getQueue() {
    return _queue; 
}

void MessageProduct::setRouteId(int id) {
    _routeId = id;
}

int MessageProduct::getRouteId(int id) {
    return _routeId;
}

void MessageProduct::setMessageType(UInt msgType) {
    _msgType = msgType;
}

UInt MessageProduct::getMessageType() {
    return _msgType;
}

void MessageProduct::setVSPSequence(UInt sequence) {
    _VSPSequence = sequence;
}

UInt MessageProduct::getVSPSequence() {
    return _VSPSequence;
}

void MessageProduct::setVSPId(String vspid) {
    _VSPId = vspid;
}

String MessageProduct::getVSPId() {
    return _VSPId;
}

void MessageProduct::setSourceNo(String sourceNo) {
    _sourceNo = sourceNo;
}

String MessageProduct::getSourceNo() {
    return _sourceNo;
}

void MessageProduct::setDestNo(String destNo) {
    _destNo = destNo;
}

String MessageProduct::getDestNo() {
    return _destNo;
}

void MessageProduct::setRegDelivery(Octet regDelivery) {
    _regDelivery = regDelivery;
}
    
Octet MessageProduct::getRegDelivery() {
    return _regDelivery;
}

int MessageProduct::setContent(pOctets content,
		UShort length) {

    _contentLength = length;
    _content = new char[length];

    if (_content == NULL) {
	return -1;
    }

    memcpy(_content, content, length);

    return 0;
}

UShort MessageProduct::getContentLength() {
    return _contentLength;

}

pOctets MessageProduct::getContent() {
    return _content;
}
