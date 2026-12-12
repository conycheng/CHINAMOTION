/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// TCPClient.cpp: implementation of the CTCPClient class.
//
//////////////////////////////////////////////////////////////////////

#include "TCPClient.h"
#include "Logger.h"


#define PACK_MAXLEN 2048
#define SEND_MAX PACK_MAXLEN
#define RECV_MAX PACK_MAXLEN

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////
//int CTCPClient::m_nSocket = 0;
CTCPClient::CTCPClient ()
{

}

CTCPClient::~CTCPClient ()
{

}

bool
CTCPClient::Close ()
{
	struct linger ling;
	ling.l_onoff = 1;
	ling.l_linger = 0;

	setsockopt(m_nSocket,SOL_SOCKET,SO_LINGER,(char*)&ling,sizeof(ling));
  shutdown(m_nSocket,0);
	close (m_nSocket);
  return true;
}

bool
CTCPClient::Read (char *buffer, long length, long &rtcode)
{
	int m_len;
	if((rtcode = read(m_nSocket,&buffer[0],4)) != 4)
		return false;
	
	memcpy(&m_len,buffer,4);

  	m_len = ntohl (m_len);

	int ll = m_len - 4;

	int res = 0;
  	if ((res = read (m_nSocket, &buffer[4], ll)) != ll)
	{
		cout << "true value is " << res << endl;
    		return false;
	}

	rtcode = m_len;

  	return true;
}

bool
CTCPClient::Write (char *buffer, long length, long &rtcode)
{
	int num = length / SEND_MAX;
	int remit = length % SEND_MAX;
	rtcode = 0;
	long hh;
	int test;

	rtcode = write (m_nSocket, buffer, length);
	return true;

  	memcpy (&test, buffer, 4);
  	cout << "原来的长度 " << test ;
  	test = ntohl (test);
  	cout << "新的长度 " << test;
  	cout << "套接字编号 " << m_nSocket << endl;
	
  	for (int i = 0; i < num; i++)
    	{
      		hh = send (m_nSocket, &buffer[i * SEND_MAX], SEND_MAX, 0);
      		if (hh != SEND_MAX)
		return false;
      		rtcode += hh;
    	}
  	if (remit != 0)
    	{
      		hh = send (m_nSocket, &buffer[num * SEND_MAX], remit, 0);
      		rtcode = hh;
      		if (rtcode == remit)
		return true;
    	}
  	return false;
}

bool
CTCPClient::Connect (char *hostname, long lPort)
{
	struct sockaddr_in pin;
	struct hostent *server_host_name;

	server_host_name = gethostbyname (hostname);
	bzero (&pin, sizeof (pin));
	pin.sin_family = AF_INET;
	pin.sin_addr.s_addr = ((struct in_addr *)
			 (server_host_name->h_addr))->s_addr;

	pin.sin_port = htons (lPort);

	m_nSocket = socket (AF_INET, SOCK_STREAM, 0);
	fcntl(m_nSocket,F_SETFL,O_NONBLOCK);
//  cout << "connected Sock = " << m_nSocket << endl;
 	cout << "开始连接时间为：" << current() ;//<< endl;
   
  	if (connect (m_nSocket, (sockaddr *) & pin, sizeof (pin)) == 0)
	{
 	//	cout << "开始连接时间为：" << current() ;//<< endl;
  		return true;
	}
  	else
	{
		//		cout << "Fail:开始连接时间为：" << current();// << endl;
 
    		return false;
	}
}

bool
CTCPClient::IsReadable ()
{
  fd_set rset;
  FD_ZERO(&rset);
  FD_SET (m_nSocket, &rset);
  struct timeval tv;
  tv.tv_sec = 0;
  tv.tv_usec = 5;

//  cout << "开始读判断" ;
  int selectval = select (m_nSocket + 1,	//0
			  &rset, NULL, NULL, &tv);
  if (!selectval)
    {
//      CLogger::Log ("Socket Select read Wrong!");
      return false;
    }

//  cout << selectval  << "   " ;
  int hh = FD_ISSET (m_nSocket, &rset);//0
//  cout << hh << endl;
  return hh;
}

bool
CTCPClient::IsWritable ()
{
  fd_set rset;
  FD_ZERO(&rset);
  FD_SET (m_nSocket, &rset);
  struct timeval tv;
  tv.tv_sec = 0;
  tv.tv_usec = 5;

  int selectval = select (m_nSocket + 1,	//0
			  NULL, &rset, NULL, &tv);
  if (!selectval)
    {
//      CLogger::Log ("Sock select write wrong");
      return false;
    }

  return FD_ISSET (m_nSocket, &rset);//0
}

std::string 
CTCPClient::current(void)
{
	char mm[30];
	memset(mm,0,sizeof(mm));

	time_t tmi;
	time(&tmi);
	tm *tt = localtime(&tmi);
	sprintf(mm,"%04d-%02d-%02d %02d:%02d:%02d",
		tt->tm_year + 1900 ,tt->tm_mon + 1,tt->tm_mday,
		tt->tm_hour,tt->tm_min,tt->tm_sec);
	
	std::string ff ;
	ff = mm;
	return ff;
}

