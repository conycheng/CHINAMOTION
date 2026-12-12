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


string GetUser(QUEBUF *pBuffer)
{
	MessageBody *pMsgBody = new MessageBody;
	CPunPack::UnpackDGram(
	&pBuffer->Data[12],
	pBuffer->lDataLen - 12,
	pMsgBody);

	SMGAttribute* attr = SMGAttrDict::getAttrByName("Src_Terminal_Id");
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
proxy (void *ptr)
{
	struct proxy_t *pt;
  int sd;
  int nbytes;
  fd_set rset;
  int selectval;
  int iMaxSocket;
	string MOSender;
 
  pt = (struct proxy_t *) ptr;
  sd = pt->fd;
	MOSender = pt->ip;
  free (ptr);

	cout << "SENDER : " << MOSender << endl;

#define MAXLEN 1024  
#define MAXSEQ 1 << 16
 	char *buffer = new char[MAXLEN];

	long iseq;
	
	iMaxSocket = GetLargestSocket (sd);
  for (;;)
  {
   	FD_SET (sd, &rset);
   	selectval = select (iMaxSocket, &rset, NULL, NULL, NULL);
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
			
			cout << "Robot Data Length is ( " << MsgLength << " ) " << endl;
			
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
				case SMDeliver:
				{
					QUEBUF *pBuffer = new QUEBUF;
					pBuffer->bDone = false;
					memset (pBuffer, 0, BUFLEN);
					memcpy (pBuffer->Data, buffer, MsgLength);
					pBuffer->lDataLen = MsgLength;
					pBuffer->trytimes = 0;
					pBuffer->lap = time(0L);


					pthread_mutex_lock (&mlock);
						gSEQ = gSEQ ++ % MAXSEQ;
						iseq = htonl(gSEQ);
						memcpy(&pBuffer->Data[8],&iseq,4);
						QBuffer.insert (make_pair (gSEQ, pBuffer));
					pthread_mutex_unlock (&mlock);
					
					
					USER user;
					user.login = time(0L);
					user.pageno = GetUser(pBuffer);
					user.ip = MOSender;

					cout	<< " " << user.login 
								<< " " << user.pageno 
								<< " " << user.ip << endl;


					pthread_mutex_lock (&glock);
						USERS::iterator it;
						for(it = users.begin();
								it != users.end();
								it++)
								{
									long h = ((*it).second).login;
									if (time(0L) - h > 60 * 60 * 24)
										users.erase(it);
								}

						it = users.find(user.pageno);
						if(it != users.end())
							users.insert(make_pair(user.pageno,user));
						else
						{
							users.erase(user.pageno);
							users.insert(make_pair(user.pageno,user));
						}
					pthread_mutex_unlock (&glock);
	
					MsgType = SMDeliverAck;
					MsgType = htonl(MsgType);
					memcpy(&buffer[4],&MsgType,4);
					send(sd,buffer,12,0);

					cout << "Get SMDeliver seq = " << MsgSeq << endl;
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
			continue;
		}

		cout << "Data Send End! " << endl;
	}
  
	delete []buffer;
  return NULL;
}


void *robot (void *ptr)
{
  PORT *pt;
	pt = (PORT *) ptr;
	int listenfd = pt->listenfd;	
	int addrlen = pt->addrlen;
	long port = pt->port;
	delete ptr;

	cout << "Cell Phone PORT : "<< port << endl;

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

    cout << "Cell Phone New Client Socket Id is " << connfd << endl;


    ptr1->fd = connfd;
		sockaddr_in * ff = (sockaddr_in *)cliaddr;

		sprintf(ptr1->ip,"%s", inet_ntoa(ff->sin_addr));
   

    if ((clientaddr = (struct sockaddr *) malloc (MAXSOCKADDR)) == NULL)
			syslog (LOG_ERR, "memory error %m");

    clientaddrlen = MAXSOCKADDR;

    if (getpeername (ptr1->fd, clientaddr, &clientaddrlen) < 0)
			syslog (LOG_ERR, "getpeername error %m");

    free (clientaddr);
    if (pthread_create (&ptConnection, NULL, proxy, (void *) ptr1) != 0)
		{
			syslog (LOG_ERR, "Thread creation problems %m");
			continue;
		}

    if ((pthread_detach (ptConnection)) != 0)
			syslog (LOG_ERR, "pthread_detach %m");
 	}

	free(cliaddr);
}

