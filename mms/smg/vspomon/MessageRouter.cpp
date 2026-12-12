/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageRouter.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "MessageRouter.h"
#include "SMGRoute.h"
#include "SMGRouteHelper.h"
#include "MessageHandleHelper.h"
#include "Message.h"
#include "MessageBody.h"
#include "SMGAttrDef.h"
#include "ErrorHandle.h"
#include "RouteLogger.h"

MessageRouter::MessageRouter() {

}

MessageRouter::~MessageRouter() {

}

void MessageRouter::visitMessage(MessageHandleHelper* MsgHandleHelper) {
    Message *pMsg = MsgHandleHelper->getMessage();

    MessageBody* pMsgBody = pMsg->getBody();

    //params
    String serviceId;
    SMGAttrValuePair* pair;

    pair = pMsgBody->getFieldByType(ATServiceId);
    if (pair != 0) {
        pair->getValue(serviceId);
    }
    
    String prefix; 
    pair = pMsgBody->getFieldByType(ATDestTerminalId);
    if (pair != 0) { 
        pair->getValue(prefix);
    }
	
    String feeType;
    pair = pMsgBody->getFieldByType(ATFeeType);
    if (pair != 0) {
        pair->getValue(feeType);
    }

    String sourceNo;
    pair = pMsgBody->getFieldByType(ATSrcTerminalId);
    if (pair != 0) {
        pair->getValue(sourceNo);
    }
    //Logger::Debug("MessageRouter.cpp:Routering sourceNo=%s",sourceNo.c_str());
    SMGRoute* pSMGRoute =
	SMGRouteHelper::routeSelect(serviceId, prefix, feeType, sourceNo);

    int iErrCode = SMG_OK;
    if (pSMGRoute == NULL) {
	// no route found
	iErrCode = SMG_ENOROUTE;
	Logger::Debug("No route found!");

	// Log no route message
	RouteLogger::detailLog(pMsg);
    } else {
	MsgHandleHelper->setRoute(pSMGRoute);
	Logger::Debug("Found route: %d", pSMGRoute->getId());
    }

    string err("MessageRouter: ");
    MessageHandleResult* result = MsgHandleHelper->getHandleResult();
    result->setErrorCode(iErrCode);
    result->setErrorString(ErrorHandle::getSysErrorText(iErrCode, err)); 

}
