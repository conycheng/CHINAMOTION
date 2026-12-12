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

void *
slave (void *ptr)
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
				case SMDeliverAck:
				{
					{
						pthread_mutex_lock(&mlock);
						QBUFFER::iterator it = QBuffer.find(MsgSeq);
						if(it != QBuffer.end())
						{
							delete (*it).second;
							QBuffer.erase (MsgSeq);
						}
						pthread_mutex_unlock (&mlock);
					}

	  			cout << "Get SMDeliverAck seq = " << MsgSeq << endl;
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

		if (FD_ISSET (sd, &wset))
	{
		pthread_mutex_lock(&mlock);
	  if(QBuffer.size () <= 0)
		{
			pthread_mutex_unlock (&mlock);
			usleep (100);
			continue;
		}

		cout << "Queue Data Length > 0" << endl;

		QBUFFER::iterator it = QBuffer.begin ();
		long id = (*it).first;
		pBuffer = (*it).second;

		if(pBuffer->trytimes >= MAXTRYS)
		{
			delete (*it).second;
			QBuffer.erase (id);
			pthread_mutex_unlock (&mlock);
			continue;
		}


		memset (pData, 0, BUFLEN);
		memcpy (pData, pBuffer->Data, BUFLEN);
		lDataLen = pBuffer->lDataLen;
		trys = pBuffer->trytimes;
		lag = pBuffer->lap;
		memcpy(&iseq,&pData[8],4);
		delete (*it).second;
		QBuffer.erase (id);
		pthread_mutex_unlock (&mlock);

		QUEBUF * pBuffer1 = new QUEBUF;
		pBuffer1->bDone = false;
		pBuffer1->lDataLen = lDataLen;
		pBuffer1->trytimes = trys + 1;
		pBuffer1->lap = lag;

		long now = time(0L);
		if(trys == 0 || trys > 0 && now - lag > TIMEOUT )
		{
			send(sd,pData,lDataLen,0);
			if(now - lag > TIMEOUT)
				pBuffer1->lap = now;
		}
	
		memcpy(pBuffer1->Data,pData,lDataLen);

		pthread_mutex_lock(&mlock);
		iseq = ntohl(gSEQ);
		QBuffer.insert(make_pair(iseq,pBuffer1));
		pthread_mutex_unlock (&mlock);
		if(now - lag > TIMEOUT && trys > 0)
			usleep(100);
			
		cout << "Data Send End! " << endl;
	}
	}
  
	delete []buffer;
  return NULL;
}


void *slavecontrol (void *ptr)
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
    if (pthread_create (&ptConnection, NULL, slave, (void *) ptr1) != 0)
		{
			syslog (LOG_ERR, "Thread creation problems %m");
			continue;
		}

    if ((pthread_detach (ptConnection)) != 0)
			syslog (LOG_ERR, "pthread_detach %m");
 	}

	free(cliaddr);
}

