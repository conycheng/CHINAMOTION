/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// DownThread.h: interface for the CDownThread class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_DOWNTHREAD_H__FE13B7EE_DD95_4F10_9EC2_E730D6255F5C__INCLUDED_)
#define AFX_DOWNTHREAD_H__FE13B7EE_DD95_4F10_9EC2_E730D6255F5C__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "common.h"
#include "common/SMGDefs.h"
#include "TCPClient.h"
#include <string>
using namespace std;
class CDownThread  
{
public:
	CDownThread(int id);
	virtual ~CDownThread();

public:
	static pthread_mutex_t mlock;
	static QBUFFER QBuffer[TMAX*2];

public:
	void setTCP(CTCPClient* pTCP,int id);
	
	void setServer(string HostDown,string PortDown);
	CTCPClient* getTCP(int id){return m_pTCP[id];}
	
public:
	static CTCPClient* m_pTCP[TMAX*2];
public:
	std::string  m_nHost;
	std::string m_nPort;


private:
public:
	static void *WriteToSMG(void* pTCPLink);
	static void *ReadPipeRun(void * d);
	static pthread_t ptSMG[TMAX*2];
	static pthread_t ptPipe;
	int get(){return 100;};
private:
	int threadid;
public:
	static long seq;
public:
	static long ID;
};

#endif // !defined(AFX_DOWNTHREAD_H__FE13B7EE_DD95_4F10_9EC2_E730D6255F5C__INCLUDED_)
