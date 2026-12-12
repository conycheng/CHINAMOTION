/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "server.h"
#include <iostream.h>
#include<sys/param.h>
#include<sys/types.h>
#include<sys/param.h>

#include "common.h"


#include "../../vslink/common/MessageBody.h"
#include "../../vslink/common/PunPack.h"
#include "../../vslink/common/SMGAttrDict.h"
#include "../../vslink/common/SMGAttribute.h"

string GetSender(char* buffer,long length)
{
	MessageBody *pMsgBody = new MessageBody;
	CPunPack::UnpackDGram(
	&buffer[12],
	length - 12,
	pMsgBody);

	SMGAttribute* attr = SMGAttrDict::getAttrByName("Dest_Terminal_Id");
	UInt IVal;
	string SVal;
	char tmp[64];
	char Ocet[2];
	char Ocets[1024];
	string msgbox;

	switch(attr->getValueType())
	{
	case  AVInt:
		pMsgBody->getFieldByType(attr->getType())->getValue(IVal);
		IVal = ntohl(IVal);
		sprintf(tmp,"%d",IVal);
		msgbox = tmp;
		break;
	case AVString:
		pMsgBody->getFieldByType(attr->getType())->getValue(msgbox);
		break;
	case AVOctet:
		pMsgBody->getFieldByType(attr->getType())->getValue(Ocet[0]);
		Ocet[1] = 0;
		msgbox = Ocet;
		break;
	case AVOctets:
		memset(Ocets,0,sizeof(Ocets));
		pMsgBody->getFieldByType(attr->getType())->getValue(Ocets);
		msgbox = Ocets;
		break;
	}

	delete pMsgBody;
	return msgbox;
}


void *
MTRobot (void *ptr)
{
  struct proxy_t *pt;
  int sd;
  int nbytes;
  fd_set rset,wset;
  int selectval;
  int iMaxSocket;
 
  pt = (struct proxy_t *) ptr;
  sd = pt->fd;
  free (ptr);

#define MAXLEN 1024

 	char *buffer = new char[MAXLEN];
	char pData[BUFLEN];
	long lDataLen;
	long trys;
	long lag;

#define MAXTRYS 3
#define TIMEOUT 1000 * 60

	QUEBUF* pBuffer;
	
	iMaxSocket = GetLargestSocket (sd);

	fcntl(sd,F_SETFL,O_NONBLOCK);
	long iseq;

  for (;;)
  {
   	FD_SET (sd, &rset);
		FD_SET (sd, &wset);
   	selectval = select (iMaxSocket, &rset,&wset, //NULL,
		 NULL, NULL);
   	if (selectval == -1)
		{
			syslog (LOG_ERR, "select(): %m");
			break;
		}

    if (FD_ISSET (sd, &rset))
		{
			memset(buffer,0,MAXLEN);

			nbytes = read(sd,buffer,12);

	  	if (nbytes <= 0)
	    {
	    	Close (sd);
	    	break;
	    }

			long MsgSeq,MsgType,MsgLength;
			memcpy(&MsgLength,buffer,4);
			memcpy(&MsgType, &buffer[4], 4);
			memcpy(&MsgSeq, &buffer[8], 4);

			MsgSeq = ntohl(MsgSeq);
			MsgType = ntohl(MsgType);
			MsgLength = ntohl(MsgLength);
			
			cout << "Data Length is ( " << MsgLength << " ) " << endl;
			
			if(MsgLength -12 > 0)
			{
				nbytes = read(sd,&buffer[12],MsgLength - 12);

				if (nbytes <= 0)
 				{
 					Close (sd);
 					break;
				}
			}
			//
			switch(MsgType)
			{
				case SMSubmit:
				{
					char buf[12];
					memcpy(buf,buffer,12);
					
					MsgType = SMSubmitAck;
					MsgType = htonl(MsgType);
					memcpy(&buffer[4],&MsgType,4);
					send(sd,buf,12,0);
					
					string MOSender = GetSender(buffer,MsgLength);
					//
					USER user;
					bool b =false;
					pthread_mutex_lock (&glock);
						USERS::iterator it = users.find(MOSender);
						if(it != users.end())
						{
							user = (*it).second;					
							b = true;
						}
					pthread_mutex_unlock (&glock);
					
					cout << "-------" << MOSender << "---"<< endl;
					if(b)
					{
						cout << "OK" << endl;
						
						struct sockaddr_in pin;
						struct hostent *server_host_name;

						server_host_name = gethostbyname ((char*)user.ip.c_str());//"192.168.100.90");
						bzero (&pin, sizeof (pin));
						pin.sin_family = AF_INET;
						pin.sin_addr.s_addr = ((struct in_addr *)
						(server_host_name->h_addr))->s_addr;

						pin.sin_port = htons (atol((char*)mtcell.c_str()));

						int sock1 = socket (AF_INET, SOCK_STREAM, 0);
						cout << "开始连接时间为：" << sock1 << endl;
						cout << "IP = " << user.ip << endl;
						cout << "POrt = " << mtcell << endl;
   
						if(connect (sock1, (sockaddr *) & pin, sizeof (pin)) == 0)
								cout << "ok" << endl;
						else
							break;
						
						cout << "d" << sock1<< endl;

						int y = send(sock1,buffer,MsgLength,0);
						
						cout << "To Cell:len = " << y << endl;
						struct linger ling;
						ling.l_onoff = 1;
						ling.l_linger = 0;

						setsockopt(sock1,SOL_SOCKET,SO_LINGER,(char*)&ling,sizeof(ling));
						usleep(1000*100);
						shutdown(sock1,0);
						close(sock1);
					}

					//
	  			cout << "Set SMSubmitAck seq = " << MsgSeq << endl;
					break;
				}
				case SMQueryLink:
				{
					MsgType = SMQueryLinkAck;
					MsgType = htonl(MsgType);
					memcpy(&buffer[4],&MsgType,4);
					send(sd,buffer,12,0);

					cout << "Get Link Test seq = " << MsgSeq << endl;
					break;
				}
				default:
				{
					cout << endl;
					for(int i=0;i<12;i++)
						printf("%d",buffer[i]);
					delete []buffer;
					cout << endl;
					Close(sd);
					return NULL;
				}
			}
			//
		//	continue;
		}

	}
  
	delete []buffer;
  return NULL;
}


void *MTCenter (void *ptr)
{
  PORT *pt;
	pt = (PORT *) ptr;
	int listenfd = pt->listenfd;	
	int addrlen = pt->addrlen;
	long port = pt->port;
	delete ptr;

	cout << "SM Linker PORT : " << port << endl;

  socklen_t clilen, clientaddrlen;
	
	int connfd;
  struct sockaddr *cliaddr;
  struct sockaddr *clientaddr;

  if ((cliaddr = (struct sockaddr *) malloc (addrlen)) == NULL)
    syslog (LOG_ERR, "memory error %m");

	proxy_t * ptr1;
	pthread_t ptConnection;

  for (;;)
  {
    ptr1 = (struct proxy_t *) malloc (sizeof (struct proxy_t));

    clilen = addrlen;
    connfd = accept (listenfd, cliaddr, &clilen);

    if (connfd == -1)
			continue;

    cout << "SM Linker New Client Socket Id is " << connfd << endl;


    ptr1->fd = connfd;

    if ((clientaddr = (struct sockaddr *) malloc (MAXSOCKADDR)) == NULL)
			syslog (LOG_ERR, "memory error %m");

    clientaddrlen = MAXSOCKADDR;

    if (getpeername (ptr1->fd, clientaddr, &clientaddrlen) < 0)
			syslog (LOG_ERR, "getpeername error %m");

    free (clientaddr);
    if (pthread_create (&ptConnection, NULL, MTRobot, (void *) ptr1) != 0)
		{
			syslog (LOG_ERR, "Thread creation problems %m");
			continue;
		}

    if ((pthread_detach (ptConnection)) != 0)
			syslog (LOG_ERR, "pthread_detach %m");
 	}

	free(cliaddr);
}

