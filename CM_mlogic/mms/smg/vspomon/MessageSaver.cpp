/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageSaver.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "MessageHandleResult.h"
#include "MessageSaver.h"
#include "ErrorHandle.h"
#include "SMGAttrValueDef.h"

MessageSaver::MessageSaver() {

}

MessageSaver::~MessageSaver() {

}

void MessageSaver::visitMessage(MessageHandleHelper* pMsgHandleHelper) 
{
    // save message raw infomation to database

    _messageDAO = MessageDAOFactory::getDAO();

    // ...
    Message *pMsg = ((MessageHandleHelper*)pMsgHandleHelper)->getMessage();

    MessageHeader* pMsgHeader = pMsg->getHeader();
    MessageBody* pMsgBody = pMsg->getBody();

    //params
    // Changed by Linux, 2002/7/2
    // Sequence type change from UInt to long
    //UInt sequence ;//return value
//cwz change 0827
    UInt sequence ;//return value
	
    UInt gwSequence;//return value
	
    UInt msgType = pMsgHeader->getMsgType();
	
    UInt VSPSequence;
    VSPSequence = pMsgHeader->getSequence();
	
    SMGAttrValuePair* pair;

    String VSPId; 
    pair = pMsgBody->getFieldByType(ATVSPId);
    pair->getValue(VSPId);
	
    Logger::Debug(
"MessageSaver: message[%d] with type[%d], from VSP[%s]",
		VSPSequence, msgType, VSPId.c_str());

    String sourceNo;
    pMsgBody->getFieldByType(ATSrcTerminalId)->getValue(sourceNo);
	
    String destNo; 
    pMsgBody->getFieldByType(ATDestTerminalId)->getValue(destNo);
	
    String serviceId;
    pair = pMsgBody->getFieldByType(ATServiceId);
    if (pair != 0) {
        pair->getValue(serviceId);
    }
		
    Octet feeUserType = '\0';
    pair = pMsgBody->getFieldByType(ATFeeUserType);
    if (pair != 0) {
        pair->getValue(feeUserType);
    }
	
    String feeType;
    pair = pMsgBody->getFieldByType(ATFeeType);
    if (pair != 0) {
        pair->getValue(feeType);
    }
	
    String feeCode;
    pair = pMsgBody->getFieldByType(ATFeeCode);
    if (pair != 0) {
        pair->getValue(feeCode);
    }
	
    String feeUserId;
    pair = pMsgBody->getFieldByType(ATFeeTerminalId);
    if (pair != 0) {
        pair->getValue(feeUserId);
    }
	
    //Octet dataType = DTText & 0xFF;
    Octet dataType = DTText;
    pair = pMsgBody->getFieldByType(ATDataType);
    if (pair != 0) {
        pair->getValue(dataType);
    }
	
    Octet dataEncode = DETxtDefault & 0xFF;
    pair = pMsgBody->getFieldByType(ATDataEncode);
    if (pair != 0) {
        pair->getValue(dataEncode);
    }
	
    Octet regDelivery = '\0';
    pair = pMsgBody->getFieldByType(ATRegisteredDelivery);
    if (pair != 0) {
        pair->getValue(regDelivery);
    }
	
    // Added by Linux, 2002/7/2
    //-----------------------------------------------------------
    String content;
    if (dataType == DTText) {
 	// save text content additionally
	SMGAttrValuePair* pair = pMsgBody->getFieldByType(ATContent);
	if (pair == NULL) {
	    Logger::log(L_INFO, "Message[%d]: NULL content", sequence);
	} else {
	    UInt ctLength = pair->getValueLength();
	    pOctets cont = new Octet[ctLength+1];
	    pair->getValue(cont);
	    cont[ctLength] = '\0';

	    Logger::Debug("Text Content: %s", cont);
	    content = (char *)cont;

	    delete [] cont;
	}
    }

    //-----------------------------------------------------------

    int bodyLength = pMsgBody->getLength();
	
    pOctets body = new Octet[bodyLength];
    pMsgBody->getBodyString(body);
	
    // added by Linux, 2002/6/19
    String bodyEncoded = SMGUtility::base64Encode(body, bodyLength);
    bodyLength = bodyEncoded.length();

    int ret = _messageDAO->saveMessage(
		sequence,
		gwSequence,
		msgType,
		VSPSequence,
		VSPId,
		sourceNo,
		destNo,
		serviceId,
		feeUserType,
		feeType,
		feeCode, 
		feeUserId,
		dataType,
		dataEncode,
		regDelivery,
		content,
		bodyLength,
		bodyEncoded);

    delete [] body;
	

    string err("MessageSaver: ");

    if(ret == SMG_OK) {
	Logger::Debug("SaveMessage: return sequence: %d, gwSequence: %d",
			sequence, gwSequence);

	pMsgHandleHelper->setGWSequence(gwSequence);
	pMsgHandleHelper->setSequence(sequence);

	//log
	MessageHandleResult *pResult = pMsgHandleHelper->getHandleResult();
	int iErrCode = ret;
	pResult->setErrorCode(iErrCode);

	pResult->setErrorString(ErrorHandle::getSysErrorText(iErrCode,err));
		
    } else {
	MessageHandleResult *pResult = pMsgHandleHelper->getHandleResult(); 
	int iErrCode = ret;
	pResult->setErrorCode(iErrCode);
	pResult->setErrorString(ErrorHandle::getSysErrorText(iErrCode, err));
    }

}
