/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef __TEST_CHANNEL_H__
#define __TEST_CHANNEL_H__

#include "common.h"
#include "common/SMGDefs.h"
#include "TCPClient.h"

class TestChannel 
{
public:
	static int
	GetAckMessage(bool bOk,UInt MsgType,int iseq,char* ack);

	static void *
	ReadFromSMG (void *parm);

	static char pri_seq[10];

public:
	static string m_nHost;
	static string m_nPort;
public:
	static CTCPClient* m_pTCP;

	static pthread_t ptTestChannel;
};

#endif