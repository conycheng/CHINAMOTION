/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// UpThread.h: interface for the UpThread class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_UPTHREAD_H__3A23018F_A9D1_483F_A989_A26C4E31843B__INCLUDED_)
#define AFX_UPTHREAD_H__3A23018F_A9D1_483F_A989_A26C4E31843B__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "common.h"
#include "common/SMGDefs.h"
#include "TCPClient.h"

//void *ReadFromSMG(void* pTCPLink);

class UpThread  
{
public:
	UpThread(int id);
	virtual ~UpThread();

public:
	bool setTCP(CTCPClient* pTCP,int id){m_pTCP[id] = pTCP; return true;}
	void setServer(string Host,string Port);
public:
	static CTCPClient* m_pTCP[TMAX*2];
private:
	string m_nHost;
	string m_nPort;
public:

public:
	static void *ReadFromSMG(void* pTCPLink);
	static void *WriteToPipe(void* d);
	static pthread_t ptSMG[TMAX*2];
	static pthread_t ptPipe;
	
public:
	static pthread_mutex_t mlock;
	static QBUFFER QBuffer;
private:
public:
	static int GetAckMessage(
		bool bOk,long MsgType,long iseq,char* ack);
private:
		int threadid;
public:
	static long ID;
};

#endif // !defined(AFX_UPTHREAD_H__3A23018F_A9D1_483F_A989_A26C4E31843B__INCLUDED_)
