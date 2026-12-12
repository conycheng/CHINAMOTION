/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageSpliter.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "MessageSpliter.h"
#include "Message.h"
#include "MessageBody.h"
#include "MessageHandleHelper.h"
#include "SMGAttrDef.h"
#include "SMGUtility.h"
#include "ServerConf.h"

MessageSpliter::MessageSpliter() {

}

MessageSpliter::~MessageSpliter() {

}

void MessageSpliter::visitMessage(MessageHandleHelper* pMsgHandleHelper) 
{
    Message *pMessage = pMsgHandleHelper->getMessage();

    MessageBody *pMsgBody = pMessage->getBody();

    //-- get body content
    SMGAttrValuePair* pair = pMsgBody->getFieldByType(ATContent);

    //-- get content length
    UShort usLenContent = pair->getValueLength();

    Logger::Debug("Content length: %d", usLenContent);
    //-- 

    int maxLength = ServerConf::getMaxContentLength();

    UShort usRatio = usLenContent / maxLength;
    UShort usRemain = usLenContent % maxLength;

    //-- if content length < MAX ,then return 
    if(usRatio == 0 || usRatio == 1 && usRemain == 0)
	return;

    //else split content into a few small package
    //-- set split flag
    pMsgHandleHelper->setSplited();

    String attrName = pair->getAttrName();
    Octet attrType = pair->getAttrType();
    AVType valueType = pair->getValueType();
    UShort valueLength;

    pOctets shortOcts;
    pOctets longOcts = new Octet[usLenContent];

    pair->getValue(longOcts);

    int blockId;
    for(blockId = 1; blockId <= (int)usRatio; blockId++) {
	valueLength = maxLength;
	shortOcts = longOcts + blockId * maxLength;

	SMGAttrValuePair *pPiece = 
			new SMGAttrValuePair(
			attrName,
			attrType,
			valueType,
			valueLength,
			shortOcts);
		
	if (pPiece == 0) {
	    Logger::log(L_ERR, "MessageSpliter: no memory");
	    exit(SMG_EFATAL);
	}

	SMGUtility::pairPrint(pPiece);

	pMsgHandleHelper->addMessagePiece(blockId, pPiece);
    }
	
    if(usRemain > 0) {
	valueLength = usRemain;
	shortOcts = longOcts + blockId * maxLength;

	SMGAttrValuePair *pPiece = 
			new SMGAttrValuePair(
			attrName,
			attrType,
			valueType,
			valueLength,
			shortOcts);

	if (pPiece == 0) {
	    Logger::log(L_ERR, "MessageSpliter: no memory");
	    exit(SMG_EFATAL);
	}

	SMGUtility::pairPrint(pPiece);

	pMsgHandleHelper->addMessagePiece(blockId, pPiece);
    }

    delete [] longOcts;

    pMsgHandleHelper->getHandleResult()->setErrorCode(SMG_OK);
    pMsgHandleHelper->getHandleResult()->setErrorString("OK");

    return;
}
