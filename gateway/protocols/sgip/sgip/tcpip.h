/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef TCPIP_H
#define TCPIP_H
#include <sys/time.h>
#include <netdb.h>
#include <unistd.h>
#include <netinet/in.h>
#include <sys/types.h>
#include <sys/socket.h>

#define MAXLOG 100

class TcpBase{
	public:
		TcpBase(unsigned short Iport = 0);
		~TcpBase();
		void TcpSelect(int);
		void TcpSelectRead(int);
		void TcpSelectWrite(int);
		int TcpSend(const char *,const int);
		int TcpRecv(char *,const int);
		int TcpReadable();
		int TcpCloseSend();
		int TcpCloseRecv();
		int TcpWriteable();
		unsigned short GetPort(){return baseport;}
		void SetPort(unsigned short Iport){baseport = Iport;}
		void TcpOpen(int);
		int TcpGetfd() { return sock_fd; }
		int TcpClose();
		void Closefd();
	private:
		int sock_fd;
		fd_set rset;
		fd_set wset;
		unsigned short baseport;
		struct timeval tv;
};

class TcpServer:public TcpBase{
	public:
		TcpServer(unsigned short Iport);
		~TcpServer();
		int Listen();
		int Accept();
	private:
		struct sockaddr_in serv_addr;
		struct sockaddr_in clit_addr;
		int sin_size;
		int maxlog;
		int listen_fd;
		int listen_opt;
};

class TcpClient:public TcpBase{
	public:
		TcpClient();
		TcpClient(unsigned short Iport);
		~TcpClient();
		int Connect(const char *); //"xxx.xxx.xxx.xxx"
		int Connect(unsigned int,unsigned short); //IP,PORT
	private:
		struct sockaddr_in serv_addr;	
};

#endif
