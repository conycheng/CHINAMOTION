/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <iostream.h>
#include <fstream.h>
#include <stdio.h>
#include <strings.h>
#include <sys/types.h>
#include <sys/socket.h>
#include <netinet/in.h>
#include <arpa/inet.h>
#include <netdb.h>
#include <errno.h>
#include <unistd.h>
#include "tcpip.h"
#include "sgiptype.h"
extern char local_ip[16];
extern ofstream	ofs_ts;

TcpBase::TcpBase(unsigned short Iport)
{
	sock_fd = 0;
	baseport = Iport; 	
}

TcpBase::~TcpBase()	{}

void TcpBase::TcpSelect(int sec)
{
	FD_ZERO(&rset);	
	FD_ZERO(&wset);	
	FD_SET(sock_fd,&rset);	
	FD_SET(sock_fd,&wset);	
	tv.tv_sec = (long)sec;
	tv.tv_usec = (long)0;

	if( select(sock_fd+1,&rset,&wset,NULL,(struct timeval *)&tv) == -1 ){
		perror("Select");
	}
}

void TcpBase::TcpSelectRead(int sec)
{
	FD_ZERO(&rset);	
	FD_SET(sock_fd,&rset);	
	tv.tv_sec = (long)sec;
	tv.tv_usec = (long)0;

	select(sock_fd+1,&rset,NULL,NULL,(struct timeval *)&tv);
}

void TcpBase::TcpSelectWrite(int sec)
{
	FD_ZERO(&wset);	
	FD_SET(sock_fd,&wset);	
	tv.tv_sec = (long)sec;
	tv.tv_usec = (long)0;

	select(sock_fd+1,NULL,&wset,NULL,(struct timeval *)&tv);
}

int TcpBase::TcpReadable()
{
	return FD_ISSET(sock_fd,&rset);
}

int TcpBase::TcpWriteable()
{
	return FD_ISSET(sock_fd,&wset);
}

int TcpBase::TcpCloseRecv()
{
	return shutdown(sock_fd,0);
}

int TcpBase::TcpCloseSend()
{
	return shutdown(sock_fd,1);
}

int TcpBase::TcpSend(const char *buf,const int len)
{
	size_t nleft;
	size_t nsend;
	char *ptr;

	ptr = (char *)buf;
	nleft = len;
	while ( nleft > 0 )
	{
		nsend = send(sock_fd,ptr,nleft,MSG_DONTROUTE);
		if( nsend <= 0 )
		{
			if( errno == EINTR )
			{
				nsend = 0; /* and call send() again */
			}
			else if( errno != EWOULDBLOCK )
			{
				return -1;  /* connection error, must reconnect it */
			}
			return -3;
		}
		if ( nsend == 0xffffffff )
		{
			return -3;
		}	
		if (nleft != nsend)
		{
		}
		nleft = nleft - nsend;
		ptr   = ptr + nsend;
		break;
	}	
	return( len );
}

int TcpBase::TcpRecv(char *buf,const int len)
{
	return recv(sock_fd,buf,len,0);
}

void TcpBase::TcpOpen(int new_fd)
{
	sock_fd = new_fd;
}

int TcpBase::TcpClose()
{
		if (sock_fd <=0)
		{
			return 0;
		}
		else
		{
		shutdown(sock_fd,2);
		return close(sock_fd);
		}
}

TcpClient::TcpClient()	{}
TcpClient::TcpClient(unsigned short Iport):TcpBase(Iport)	{}
TcpClient::~TcpClient()	{}

int TcpClient::Connect(const char *hostname)
{
	struct hostent *serv;
	int listen_opt;
	int timeout = 120*1000;

	if( (serv=gethostbyname(hostname)) == NULL ){
		return -1;
	}

	int new_fd;
	if( (new_fd = socket(AF_INET,SOCK_STREAM,0)) == -1 ){
		return -1;
	}


	listen_opt = 1;
	setsockopt(new_fd,SOL_SOCKET,SO_REUSEADDR,(void *)&listen_opt,(int)sizeof(listen_opt));
	setsockopt(new_fd,SOL_SOCKET,SO_RCVTIMEO,(char*)&timeout,sizeof(timeout));
	setsockopt(new_fd,SOL_SOCKET,SO_SNDTIMEO,(char*)&timeout,sizeof(timeout));

	serv_addr.sin_family = AF_INET;
	serv_addr.sin_port = htons(GetPort());
	serv_addr.sin_addr.s_addr = inet_addr(local_ip);
	serv_addr.sin_addr = *((struct in_addr*)serv->h_addr);
	bzero( &(serv_addr.sin_zero),8 );

	if( connect(new_fd,(struct sockaddr*)&serv_addr,
		sizeof(struct sockaddr)) == -1 ){
		close(new_fd);
		return -1;
	}

	TcpBase::TcpOpen(new_fd);
	return 0;
}

int TcpClient::Connect(unsigned int ip,unsigned short port)
{

	TcpBase::SetPort(port);
	char *ips;
	int timeout = 120*1000;

	int listen_opt;

	ips = inet_ntoa(*(in_addr*)&ip);

	int new_fd;
	if( (new_fd = socket(AF_INET,SOCK_STREAM,0)) == -1 ){
		return -1;
	}



	listen_opt = 1;
	setsockopt(new_fd,SOL_SOCKET,SO_REUSEADDR,(void *)&listen_opt,(int)sizeof(listen_opt));
	setsockopt(new_fd,SOL_SOCKET,SO_RCVTIMEO,(char*)&timeout,sizeof(timeout));
	setsockopt(new_fd,SOL_SOCKET,SO_SNDTIMEO,(char*)&timeout,sizeof(timeout));

	serv_addr.sin_family = AF_INET;
	serv_addr.sin_port = htons(port);
	serv_addr.sin_addr.s_addr = inet_addr(local_ip);
	serv_addr.sin_addr.s_addr = ip;
	bzero( &(serv_addr.sin_zero),8);

	if( connect(new_fd,(struct sockaddr*)&serv_addr,
		sizeof(struct sockaddr)) == -1 ){
		close(new_fd);
		return -1;
	}

	TcpBase::TcpOpen(new_fd);
	return 0;
}

TcpServer::TcpServer(unsigned short Iport):TcpBase(Iport)
{
	maxlog = MAXLOG;
	listen_fd = -1;
	listen_opt = 1;
}

TcpServer::~TcpServer()	{}

int TcpServer::Listen()
{
	int timeout = 120*1000;
	if( ( listen_fd = socket(AF_INET,SOCK_STREAM,0) ) == -1 ){
		return -1;
	}
	setsockopt(listen_fd,SOL_SOCKET,SO_REUSEADDR,
		(void *)&listen_opt,(int)sizeof(listen_opt));
	setsockopt(listen_fd,SOL_SOCKET,SO_RCVTIMEO,
		(char*)&timeout,sizeof(timeout));
	setsockopt(listen_fd,SOL_SOCKET,SO_SNDTIMEO,
		(char*)&timeout,sizeof(timeout));
	serv_addr.sin_family = AF_INET;
	serv_addr.sin_port = htons(GetPort());
	serv_addr.sin_addr.s_addr = INADDR_ANY;
	bzero( &(serv_addr.sin_zero),8 );

	if( bind(listen_fd,(struct sockaddr*)&serv_addr,
		sizeof(struct sockaddr)) == -1 ){
		close(listen_fd);
		return -1;
	}
	if( listen(listen_fd,MAXLOG) == -1 ){
		close(listen_fd);
		return -1;
	}
	return 0;
}

int TcpServer::Accept()
{
	int new_fd;
	sin_size = sizeof(struct sockaddr_in);
	if( (new_fd = accept(listen_fd,(struct sockaddr*)&clit_addr,
		(socklen_t *)&sin_size)) == -1 ){
		close(new_fd);
		return -1;
	}
	TcpBase::TcpOpen(new_fd);

	return new_fd;
}

