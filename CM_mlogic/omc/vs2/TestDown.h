/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef __TD__
#define __TD__

#include "common.h"
#include "common/SMGDefs.h"
#include "TCPClient.h"
#include <string>
//using namespace std;
class TestDown  
{
public:
	TestDown();
	virtual ~TestDown();

public:
	static pthread_mutex_t mlock;
	static QBUFFER QBuffer;

public:
	void setTCP(CTCPClient* pTCP);
	
	void setServer(string HostDown,string PortDown);
		CTCPClient* getTCP(){return m_pTCP;}
	
public:
	static CTCPClient* m_pTCP;
public:
	static std::string  m_nHost;
	static std::string m_nPort;


private:
public:
	static void *WriteToSMG(void* pTCPLink);
	static pthread_t ptSMG;
private:
	static long seq;
};

#endif
