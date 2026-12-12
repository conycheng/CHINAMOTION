/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageFilter.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include <vector>
#include "MessageFilter.h"
#include "MessageHandleResult.h"
#include "ErrorHandle.h"
#include "SMGAttrDef.h"
#include "SMGAttrValueDef.h"
#include "SMGTextFilter.h"
#include "FilterLogger.h"


MessageFilter::MessageFilter() {

}

MessageFilter::~MessageFilter() {

}

void MessageFilter::visitMessage(MessageHandleHelper* MsgHandleHelper) {
    MessageHandleResult* result = MsgHandleHelper->getHandleResult();

    // Add filter operation, Nov 5, 2002

    Message* msg = MsgHandleHelper->getMessage();

    MessageHeader* header = msg->getHeader();
    MessageBody* body = msg->getBody();

    UInt VSPSequence;
    VSPSequence = header->getSequence();

    SMGAttrValuePair* pair;
    Octet dataType = DTText;

    pair = body->getFieldByType(ATDataType);
    if (pair != NULL) {
	pair->getValue(dataType);

    }

    String content;
    string errString("Filter result: OK ");
    int errCode = SMG_OK;

    if (dataType == DTText) {
	// Filter text content only
	pair = body->getFieldByType(ATContent);
 	if (pair == NULL) {
    	    errCode = SMG_OK;
	    Logger::Debug("Message[%d]: NULL content", VSPSequence);
	} else {
            UInt ctLength = pair->getValueLength();
            pOctets cont = new Octet[ctLength+1];
            pair->getValue(cont);
            cont[ctLength] = '\0';

            content = (char *)cont;
            delete [] cont;
	    cont = NULL;

	    // do filtering ....
	    if (SMGTextFilter::doFilter(content) == true) {
		// content should be filtered
		errCode = SMG_EFILTER;
		errString = "Message Filtered!";

		// Log message
		FilterLogger::detailLog(msg);
	    }

	}
    }

    result->setErrorCode(errCode);
    result->setErrorString(
		ErrorHandle::getSysErrorText(errCode, errString));
}
