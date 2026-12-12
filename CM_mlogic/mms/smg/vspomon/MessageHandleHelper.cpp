/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageHandleHelper.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "MessageHandleHelper.h"

MessageHandleHelper::MessageHandleHelper() {

    _messageItem = (Message *)NULL;
    _gwSequence = 0;
    _ifSplited = false;

}

MessageHandleHelper::~MessageHandleHelper() {

    delete _messageItem;
    _messageItem = NULL;
    
    // Note!
    // Pairs in _messagePieces have been released by MessageDeliver,
    // don't release once more.
/*

    MessagePieceMap::iterator iter = _messagePieces.begin();
    while (iter != _messagePieces.end()) {
	delete iter->second;
	iter->second = 0;

	iter++;
    }
*/
    _messagePieces.clear();

}

void MessageHandleHelper::setMessage(Message* messageItem) {
    _messageItem = messageItem;
}

Message* MessageHandleHelper::getMessage() {
    return _messageItem;

}

MessageHandleResult* MessageHandleHelper::getHandleResult() {
    return &_handleResult;
}

UInt MessageHandleHelper::getGWSequence() {
    return _gwSequence;

}

void MessageHandleHelper::setGWSequence(UInt sequence) {
    _gwSequence = sequence;

}

void MessageHandleHelper::setSplited() {
    _ifSplited = true;
}

void MessageHandleHelper::addMessagePiece(int blockId,
			SMGAttrValuePair* piece) {
    _messagePieces.insert(make_pair(blockId, piece));

}
   
void MessageHandleHelper::acceptVisitor(MessageVisitor& visitor) {
    visitor.visitMessage(this);
}

void MessageHandleHelper::setRoute(SMGRoute* route) {
    _routeItem = route;
}

SMGRoute* MessageHandleHelper::getRoute() const {
    return _routeItem;
}

//-- 
//-- (begin)add by zhao
//--    
void MessageHandleHelper::getMessagePiece(
	int blockId, SMGAttrValuePair** piece) 
{
    // updated by Linux, 2002/6/18

    *piece = _messagePieces[blockId];

    /*
    MessagePieceMap::iterator iter = _messagePieces.begin();
    while (iter != _messagePieces.end()) {
	if ((*iter).first == blockId) {
	    *piece = (*iter).second;
	    return;
	}
	iter++;
    }
    */
}

// update by Linux, 2002/6/18
int MessageHandleHelper::getMessagePieceSize(void) {
    int size;

    size = (int)_messagePieces.size();

    return size;
}
UInt MessageHandleHelper::getSequence() {
    return _sequence;

}

void MessageHandleHelper::setSequence(long sequence) {
    _sequence = sequence;

}
//-- 
//-- (end) add by zhao
//--
