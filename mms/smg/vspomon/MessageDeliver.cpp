/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageDeliver.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

/*
 * Get Message Info from Message Object,
 * write Message information to Database queue
 */

#include "MessageDeliver.h"

#include "SMGAttrDef.h"
#include "Message.h"
#include "MessageHeader.h"
#include "MessageBody.h"
#include "SMGUtility.h"
#include "SMGDefs.h"
#include "ErrorHandle.h"

#define MAX_CONTENT_LEN 65535

MessageDeliver::MessageDeliver() {

}

MessageDeliver::~MessageDeliver() {

}

void MessageDeliver::visitMessage(MessageHandleHelper* MsgHandleHelper) {

    // Check if this Message has been splited,
    // get message content from MessagePieceMap if splited,
    // otherwise get from the Message.

    _messageDAO = MessageDAOFactory::getDAO();

    Message *pMsg = MsgHandleHelper->getMessage(); 
    MessageHeader *pMsgHeader = pMsg->getHeader();
    MessageBody   *pMsgBody   = pMsg->getBody();


    // Changed by Linux, 2002/7/2
    // Sequence type change from UInt to long
    //UInt sequence = MsgHandleHelper->getSequence();

    long sequence = MsgHandleHelper->getSequence();
    UInt gwSequence = MsgHandleHelper->getGWSequence();


    SMGRoute* pSMGRoute = MsgHandleHelper->getRoute(); 

    int queue = pSMGRoute->getQueue();
    int routeId = pSMGRoute->getId();
   
    UInt msgType = pMsgHeader->getMsgType();
 
    UInt VSPSequence;
    VSPSequence = pMsgHeader->getSequence();

    SMGAttrValuePair* pair;

    String VSPId;
    pair = pMsgBody->getFieldByType(ATVSPId);
    if (pair != 0) {
        pair->getValue(VSPId);
    }

    String sourceNo;
    pair = pMsgBody->getFieldByType(ATSrcTerminalId);
    if (pair != 0) {
        pair->getValue(sourceNo);
    }
	
    String destNo; 
    pair = pMsgBody->getFieldByType(ATDestTerminalId);
    if (pair != 0) {
        pair->getValue(destNo);
    }

    String serviceId;
    pair = pMsgBody->getFieldByType(ATServiceId);
    if (pair != 0) {
	pair->getValue(serviceId);
    }

    //added by zhao
    String feeType;
    pair = pMsgBody->getFieldByType(ATFeeType);
    if (pair != 0) {
        pair->getValue(feeType);
    }
	
    Octet regDelivery = 0;
    pair = pMsgBody->getFieldByType(ATRegisteredDelivery);
    if (pair != 0) {
        pair->getValue(regDelivery);
    }
	
    //pOctets content = new Octet[MAX_CONTENT_LEN];//其他的重新写入
    String msgContent;
    int	   msgLength;

    int ifEncoded = 1; //是否经过2进制编码

    //get pure data
  
    int status = MSGReady;//初始状态为0

    int ret;
    int blockNo;

    int blockTotal = 1;

    if(!MsgHandleHelper->getSplited()) { //short content
	blockNo = 0;
        Logger::Debug("MessageDeliver: Short content...");

	RemoveRepeatedMsgAttr(msgContent, msgLength, pMsgBody);

 	ret = _messageDAO->addMessageSubmit(
		sequence,
		gwSequence,
		blockTotal,
    		blockNo,
		queue,
		routeId,
		msgType,
    		VSPSequence, 
		VSPId,
    		sourceNo, 
		destNo,
		serviceId,
		feeType,
    		regDelivery, 
		msgContent,
    		msgLength, 
		ifEncoded, 
		status);

        //Logger::Debug("MessageDeliver: ResultJudget ...");

	ResultJudge(ret, MsgHandleHelper);

    } else { //long content
        Logger::Debug("MessageDeliver: Long content...");

	SMGAttrValuePair* piece;
	
	// Get total blocks
	blockTotal = MsgHandleHelper->getMessagePieceSize();
	for(blockNo = 1; blockNo <= blockTotal; blockNo++) {
	    MsgHandleHelper->getMessagePiece(blockNo, &piece);
				
	    //1.delete old value
	    pMsgBody->removeFieldByType(ATContent);

	    //2.insert a new one
	    pMsgBody->addField(ATContent, piece);

	    //3.get required content

	    RemoveRepeatedMsgAttr(msgContent, msgLength, pMsgBody);


	    ret = _messageDAO->addMessageSubmit(
			sequence,
			gwSequence,
			blockTotal,
    			blockNo,
			queue,
			routeId, 
			msgType,
    			VSPSequence, 
			VSPId,
    			sourceNo, 
			destNo,
			serviceId,
			feeType,
    			regDelivery, 
			msgContent,
    			msgLength, 
			ifEncoded, 
			status);

	    ResultJudge(ret, MsgHandleHelper);
	}
    }
	
}

bool MessageDeliver::RemoveRepeatedMsgAttr(
	String& msgContent,int& msgLength,
	MessageBody  *pMsgBody) {

    //Logger::Debug("MessageDeliver: RemoveRepeatedMsgAttr ...");

    //delete redundant message
    pMsgBody->removeFieldByType(ATVSPId);
    pMsgBody->removeFieldByType(ATSrcTerminalId);
    pMsgBody->removeFieldByType(ATDestTerminalId);
    pMsgBody->removeFieldByType(ATServiceId);
    pMsgBody->removeFieldByType(ATFeeType);
    pMsgBody->removeFieldByType(ATRegisteredDelivery);

    Octet content[MAX_CONTENT_LEN];
    memset(content, 0, MAX_CONTENT_LEN);
	
    int contentLength; 

    // get pure data & length
    contentLength = SMGUtility::pairsToOctets(
		pMsgBody->getAllFields(), //MessageFields
		content,
		MAX_CONTENT_LEN);

    //Logger::Debug("MessageDeliver: pairsToOctest length: %d", contentLength);
 
#ifdef BASE64CODEC
    msgContent = SMGUtility::base64Encode(content, contentLength);
    msgLength = msgContent.length();
#else
    // other Encode
#endif

    return true;
}
   
void MessageDeliver::ResultJudge(int ret,
		MessageHandleHelper* MsgHandleHelper) {

    string err("MessageDeliver:");

    MessageHandleResult *pResult = MsgHandleHelper->getHandleResult();
    int iErrCode = ret;
    pResult->setErrorCode(iErrCode);

    pResult->setErrorString(ErrorHandle::getSysErrorText(iErrCode,err));
		
}
