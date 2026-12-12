/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "MessageBody.h"
class CPunPack  
{
public:
	static bool UnpackDGram(char* pData,long len,MessageBody* pMsg);
	static bool PackDGram(MessageBody* pMsg,char* pData,long& len);
};

