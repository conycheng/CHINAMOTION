/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "TUdp.h"

TUdp::TUdp(){}

TUdp::~TUdp()
{
	close(m_hSocket);
}

inline long TUdp::Read(char* buffer,long size)
{
	struct sockaddr addr;
	socklen_t addrlen = sizeof(addr);
	return	recvfrom(m_hSocket,buffer,size,0,
		(struct sockaddr*)&addr,&addrlen);
}

inline long TUdp::Write(char* buffer,long size)
{
	socklen_t addrlen = sizeof(m_addrPeer);
	return sendto(m_hSocket,buffer,size,0,
		(struct sockaddr*)&m_addrPeer,addrlen);
}

bool TUdp::CreateServer()
{
	struct sockaddr_in addr;

	m_hSocket = socket(AF_INET,SOCK_DGRAM,0);

	if(m_hSocket < 0)
	{
		fprintf(stderr,"Socket Error\n");
		return false;
	}

	bzero(&addr,sizeof(struct sockaddr));
	addr.sin_family = AF_INET;
	addr.sin_addr.s_addr = htonl(INADDR_ANY);
	addr.sin_port = htons(m_lPort);

	if(bind(m_hSocket,
		(struct sockaddr *)&addr,
		sizeof(struct sockaddr_in)) < 0 )
	{
		fprintf(stderr,"Bind Error\n");
		return false;
	}

	return true;
}

bool TUdp::CreateClient()
{
	m_hSocket = socket(AF_INET,SOCK_DGRAM,0);
	
	if(m_hSocket < 0)
	{
		fprintf(stderr,"Socket Error\n");
		return false;
	}

	bzero(&m_addrPeer,sizeof(struct sockaddr_in));
	m_addrPeer.sin_family = AF_INET;
	m_addrPeer.sin_port = htons(m_lPort);

	if(inet_aton(m_sHost.c_str(),&m_addrPeer.sin_addr)<0)
	{
		fprintf(stderr,"Ip error:\n");
		return false;
	}

	return true;
}
