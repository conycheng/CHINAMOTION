/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef __TUdp_H__
#define __TUdp_H__

#include "common.h"
 
class TUdp  
{
public:
	TUdp();
	virtual ~TUdp();

public:
	bool Readible();
	bool Writable();
	long Read(char* buffer,long size);
	long Write(char* buffer,long size);
	bool CreateServer();
	bool CreateClient();

public:	
	void setHost(string sHost){m_sHost = sHost;}
	string getHost(){return m_sHost;}
	void setPort(long lPort){m_lPort = lPort;}
	long getPort(){return m_lPort;}

private:
	string	m_sHost;
	long		m_lPort;

public:
	int getHandle(){return m_hSocket;}
private:
	int			m_hSocket;

	struct sockaddr_in m_addrPeer;
};

#endif 