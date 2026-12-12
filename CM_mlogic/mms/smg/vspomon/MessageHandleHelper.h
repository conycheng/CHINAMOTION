/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageHandleHelper.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGEHANDLEHELPER_H
#define MESSAGEHANDLEHELPER_H

#include <map>
#include "MessageDefs.h"
#include "Message.h"
#include "MessageHandleResult.h"
#include "SMGRoute.h"
#include "MessageVisitor.h"

/* Message Picecs Map */
typedef std::map<int, SMGAttrValuePair*> MessagePieceMap;

class MessageHandleHelper {
public:
    /*
     * Constructors
     */
    MessageHandleHelper();

    /*
     * Deconstructor
     */
    ~MessageHandleHelper();

    /*
     * Set Message Item
     */
    void setMessage(Message* messageItem);

    /*
     * Get Message Item
     */
    Message* getMessage();

    /*
     * Get Handle Result
     */
    MessageHandleResult* getHandleResult();

    /*
     * Get GW Sequence
     */
    UInt getGWSequence();

    /*
     * Set GW Sequence
     */
    void setGWSequence(UInt sequence);


    /*
     * Set Splited flag
     */
    void setSplited();

    /*
     * Set Message Pieces
     */
    //void setMessagePieceMap(MessagePieceMap& messagePieces);

    /*
     * Add Message Piece
     */
    void addMessagePiece(int blockId, SMGAttrValuePair* piece);
    

    /*
     * Accept Message Visitor
     */
    void acceptVisitor(MessageVisitor& visitor);

    /**
     * Set Route Item for message delivery
     */
    void setRoute(SMGRoute* route);

    /**
     * Get Route Item for message deliery
     */
    SMGRoute* getRoute() const;

private:
    Message* 			_messageItem;
    MessageHandleResult		_handleResult;
    UInt			_gwSequence;
    bool			_ifSplited;
    MessagePieceMap		_messagePieces;
    SMGRoute*			_routeItem;

    /* !!! To be defined */
    int				_handlerList;


//-- added by zhao
public:
    /*
     * Get Sequence
     */
    UInt getSequence();

    /*
     * Set Sequence
     */
    void setSequence(long sequence);

	/* 
	 * Get a certain attr value piece block from content list
	 */
	void getMessagePiece(int blockId, SMGAttrValuePair** piece);
	
	/* 
	 * get total size of Message Map size 
	 */

	int  getMessagePieceSize(void);

    /*
	 * see if the original Message was splitted into several piece
	 */
	bool getSplited(){return _ifSplited;};

private:
	long			_sequence;


};

#endif
