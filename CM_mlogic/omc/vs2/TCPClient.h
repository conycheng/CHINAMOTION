/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// TCPClient.h: interface for the CTCPClient class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TCPCLIENT_H__E0F91338_1520_4462_A6E5_2A00AC806D33__INCLUDED_)
#define AFX_TCPCLIENT_H__E0F91338_1520_4462_A6E5_2A00AC806D33__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
#include <unistd.h>
#include<sys/socket.h>
#include<netinet/in.h>
#include<arpa/inet.h>
#include<netdb.h>
#include<string.h>
#include <sys/time.h>
#include <sys/types.h>
//#include <unistd.h>
#include <stdio.h>
//#include <unistd.h>
#include <fcntl.h>
#include <string>

class CTCPClient  
{
public:
	bool Connect(char* hostname,long lPort);
	bool Write(char* buffer,long length,long& rtcode);
	bool Read(char* buffer,long length,long& rtcode);
	bool IsReadable();
	bool IsWritable();
	bool Close();
	CTCPClient();
	virtual ~CTCPClient();
public:
	static std::string current();
private:
	int m_nSocket;
};

#endif // !defined(AFX_TCPCLIENT_H__E0F91338_1520_4462_A6E5_2A00AC806D33__INCLUDED_)
