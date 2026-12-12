/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// PunPack.cpp: implementation of the CPunPack class.
//
//////////////////////////////////////////////////////////////////////

#include "PunPack.h"

#include "SMGAttrValuePair.h"
#include "SMGUtility.h"


bool CPunPack::PackDGram(MessageBody *pMsgBody, char *pData, long& len)
{
	len = pMsgBody->getBodyString(pData);
	return true;
}

bool CPunPack::UnpackDGram(char *pData, long len, MessageBody *pMsgBody)
{
	pMsgBody->setBodyFields(SMGUtility::octetsToPairs(pData,len));
	//get a certain field
//	SMGAttrValuePair* pPair = pMsgBody->getFieldByType();
//	pPair->getValue();

	return true;
}
