/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// UpThread.cpp: implementation of the UpThread class.
//
//////////////////////////////////////////////////////////////////////
#include "common.h"
#include "smspipe.h"
#include "TCPClient.h"
#include "UpThread.h"

#include<pthread.h>
#include<stdio.h>
#include "common/MessageBody.h"
#include "common/PunPack.h"
#include "common/SMGAttrValuePair.h"
#include "../console/common/log.h"

#include  "omclog/sShm.h"

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////
pthread_mutex_t
  UpThread::mlock = PTHREAD_MUTEX_INITIALIZER;
QBUFFER
  UpThread::QBuffer;
CTCPClient *
  UpThread::m_pTCP[TMAX*2];
pthread_t
  UpThread::ptSMG[TMAX*2];
pthread_t
  UpThread::ptPipe;
long 
UpThread::ID = -9;
//string UpThread::m_nHost;
//string UpThread::m_nPort;

#define MAXSEQ 1 << 16;

UpThread::UpThread (int id)
{
	threadid = id;
}

UpThread::~UpThread ()
{
  pthread_mutex_destroy (&mlock);
}
#define Z1
void UpThread::setServer(string Host,string Port)
{
	m_nHost = Host;
	m_nPort = Port;
#ifdef Z1 
	cout << m_nHost << "  " << m_nPort << endl;
#endif
}

#define _debug
#undef _debug
#undef _debug
void *
UpThread::
ReadFromSMG (void *parm)
{
  int id = ID;//((param*)parm)->id;
	delete parm;

	char moname[128];
	sprintf(moname,"mo-tcp%d",id);

	cout << "SMG Up Path STARTING... "<< id << endl;
	
	id = UpThread::ID;	

  bool bRunning = true;
  long iseq;
  char buffer[BUFLEN];
  long buflen = 0,rtcode;
  char ack[BUFLEN];

	long MsgType;
	long MsgSeq;
			
	time_t cur = time(0L);
	time_t expire = cur;

	int test_seq = 0;
	long KeepAlive = rTime;

	string host = LINKS[id].hostname;
	string port = LINKS[id].port;

	cout << "up:host = " << host << ":" << port << endl;

	long cShm = 0;
 	sShm shm;
 	long MAXSHM = 1 << 16;

 	long _co = co_shm ++;

 	while (bRunning)
 	{
 		shm.SetShm(_co,cShm);
 		cShm %= MAXSHM;
		cShm ++;

		cur = time(0L);
		if(cur - expire > KeepAlive)
		{
			expire = cur;
			memset(buffer,0,BUFLEN);
			long len1,len2;
			int type = htonl(SMQueryLink);
			memcpy(&buffer[4], &type, sizeof (UInt));

			test_seq %= MAXSEQ;	
			test_seq ++;

			int mseq = htonl(test_seq);
			memcpy(&buffer[8], &mseq ,sizeof(UInt));
			len1 = 12;
			len2 = htonl(len1);
			memcpy(&buffer[0],&len2,sizeof(UInt));

pthread_mutex_lock(&g_lock);
sig = "up";
tcpid = id;
pthread_mutex_unlock(&g_lock);
	
			cout << "链路测试" ;
			expire = time(0L);
			UpThread::m_pTCP[id]->Write(buffer,len1,len2);
			if(len2 < 0)
			{
				cout << 
				"(Link test)上行通道与网关断开，需要重连！" << endl;
				UpThread::m_pTCP[id]->Close();
				if(UpThread::m_pTCP[id]->Connect(
					(char*)host.c_str(),atol(port.c_str())))
					cout << "上行通道重新连接成功！" << endl;
				else
				{
					cout << "上行通道重新连接失败，稍后再试！" << endl;
					sleep(10);
				}
			}
		}
		{

			memset(buffer,0,BUFLEN);

#ifndef _debug
			if (!UpThread::m_pTCP[id]->Read (buffer, BUFLEN, buflen))
			{
				usleep (100);
				continue;
			}
			else
	    {

				if(buflen <= 0)
				{
					usleep(100);
					continue;
				}

				long df;
				memcpy(&df,buffer,4);

				memcpy (&MsgType, &buffer[4], 4);
				MsgType = ntohl (MsgType);
				memcpy (&MsgSeq, &buffer[8], 4);
				//int iseq = ntohl (MsgSeq);
				//memset(bu,0,sizeof(bu));
				//memcpy(bu,&buffer[8],4);

				int hhh ;
				hhh = ntohl(MsgSeq);
				time_t cur_time;
				cur_time = time(0L);
				tm *start = localtime(&cur_time);
				char tmp[20];
				memset(tmp,0,sizeof(tmp));
				sprintf(tmp,"%04d-%02d-%02d %02d:%02d:%02d\n",
				start->tm_year + 1900,
				start->tm_mon + 1,
				start->tm_mday,
				start->tm_hour,start->tm_min,start->tm_sec);
				
				cout << "Time:" <<tmp <<" Get seq is :"<< hhh << endl;
						
				switch(MsgType)
				{
				case SMDeliver:
        			case SMSubmitResp:
                                case SMSubmitRecp:


					{
						QUEBUF *pBuffer = new QUEBUF;
						pBuffer->bDone = false;
						memset (pBuffer, 0, BUFLEN);
						memcpy (pBuffer->Data, buffer, buflen);
						pBuffer->lDataLen = buflen;
						pBuffer->trytimes = 0;

						char tmp[10];
						memset (tmp, 0, sizeof (tmp));
				//		memcpy (&iseq, &buffer[8], 4);
						iseq = ntohl(iseq);
						
						char msg1[1024];
						memset(msg1,0,sizeof(msg1));
						sprintf(msg1,"TCP MO = %d",buflen);
						//"mo-tcp"
						Log::log(moname,msg1);

						pthread_mutex_lock (&UpThread::mlock);
						//UpThread::QBuffer.insert (make_pair (iseq, pBuffer));
						CSmsPipe::getSmsPipe ()->SendMsg (pBuffer->Data, pBuffer->lDataLen);
						pthread_mutex_unlock (&UpThread::mlock);

						delete pBuffer;
					}
					break;
			//	case SMSubmitResp:
			//	case SMSubmitRecp:
					break;
				case SMQueryLinkAck:
					continue;
				}
			}
#endif			

			cout << "从上行通道得到数据!" << endl;

			for (;;)
			{
				{
					int acklen = UpThread::GetAckMessage(true,MsgType,MsgSeq,ack);
pthread_mutex_lock(&g_lock);
sig = "up";
tcpid = id;
pthread_mutex_unlock(&g_lock);
					
					if (!UpThread::m_pTCP[id]->Write (ack, acklen, rtcode))
					{
					}
//relink
					
					if(rtcode < 0)
					{
						cout <<"上行通道与网关断开，系统需要重连" << rtcode << endl;
					  UpThread::m_pTCP[id]->Close();
						if(UpThread::m_pTCP[id]->Connect(
							(char*)host.c_str(),atol(port.c_str())))
						{
							cout << "上行通道重新连接成功！" << endl;
						}
						else
						{
           		cout << "上行通道重新连接失败，稍后再试！" << endl;
           		sleep(10);
						}
					}
//relink
					break;
				}
				usleep (100);
			}
		}
#ifdef _debug
		break;
#endif
	}
  cout << "SMG Up Path END!" << endl;
}

void *
UpThread::WriteToPipe (void *d)
{
	cout << "Write To Pipe Begin! " << endl;
  bool bRunning = true;
  QUEBUF *pBuffer;

  char pData[BUFLEN];
  long lDataLen = 0;

  while (bRunning)
  {
	  pthread_mutex_lock (&UpThread::mlock);
    if (UpThread::QBuffer.size () <= 0)
		{			//no data
			pthread_mutex_unlock (&UpThread::mlock);
			usleep (100);		//
			continue;
		}
    QBUFFER::iterator it = UpThread::QBuffer.begin ();
    long iid = (*it).first;
    pBuffer = (*it).second;
    memset (pData, 0, BUFLEN);
    memcpy (pData, pBuffer->Data, BUFLEN);
		lDataLen = pBuffer->lDataLen;
    delete (*it).second;
    UpThread::QBuffer.erase (iid);
    pthread_mutex_unlock (&UpThread::mlock);

    if(!CSmsPipe::getSmsPipe ()->SendMsg (pData, lDataLen))
			usleep (100);
  }
}


int
UpThread::
GetAckMessage(
		bool bOk,long MsgType,long MsgSeq,char* ack)
{
		UInt msgLength  = 12;
		
//<<<<<<<<<<<<<<<<<<<START OF FILL MSG HEADER >>>>>>>>>>>>>>>
//1:message ack type 
		UInt msgType;
		cout << "上行写给网关的数据是:";
		switch(MsgType)
		{
		case SMDeliver:
				msgType = htonl(SMDeliverAck);
				cout << "(ack for Deliver)" << endl;
				break;
		case SMSubmitResp:
				msgType = htonl(SMSubmitRespAck);
				cout << "(ack for SubmitResp)" << endl;
				break;
		case SMSubmitRecp:
				msgType = htonl(SMSubmitRecpAck);
				cout << "(ack for SubmitRecp)" << endl;
				break;
		case SMQueryLink:
				msgType = htonl(SMQueryLinkAck);
				cout << "(ack for SMQueryLink)" << endl;
				break;

		}
		memcpy(&ack[4], &msgType, sizeof (UInt));

//2:message seq
		memcpy(&ack[8],&MsgSeq,4);
//<<<<<<<<<<<<<<<<<<<<<<<END OF FILLING MSG HEADER >>>>>>>>
		if(MsgType == SMQueryLink)
		{
			long bbg = htonl(msgLength);
			memcpy(&ack[0],&bbg,sizeof(long));

			return 12;
		}

		int hhh ;
		memcpy(&hhh,&ack[8],4);
		hhh = ntohl(hhh);

		cout << "write seq is :"<< hhh << endl;
				
//start :ATErrorCode
		int index = 12;
		//31:type
		msgType = ATErrorCode;
		memcpy(&ack[index],&msgType,1);
		index += sizeof(Octet);
				
					
		//32:length
		UShort msgLen = sizeof(Octet) + sizeof(UShort) + sizeof(UInt);
		msgLen = htons(msgLen);
		memcpy(&ack[index],&msgLen,sizeof(UShort));
		index += sizeof(UShort);


		//33:content
		UInt content = 0;

		if(bOk) content = 0;
		else content = 1;

		content = htonl(content);
		memcpy(&ack[index],&content,sizeof(UInt));
		index += sizeof(UInt);
		msgLength += ntohs(msgLen);
//End:ATErrorCode				

//Start:ATReplyMessage
    //41:type
		Octet* pContent = new Octet[80];
		memset(pContent,0,80);
		if(bOk) 
			memcpy(pContent,"Message Deliver Received OK",
			strlen("Message Deliver Received OK"));
		else
			memcpy(pContent,"Message Deliver Received Wrong",
			strlen("Message Deliver Received Wrong"));
		

		msgType = ATReplyMessage;
		memcpy(&ack[index],&msgType,1);
		index += sizeof(Octet);

		//42:length
		msgLen = sizeof(Octet) + sizeof(UShort) + strlen(pContent);
#ifdef _debug
					cout << "Msg Length:" << msgLen<< endl;
#endif
		msgLen = htons(msgLen);
		memcpy(&ack[index],&msgLen,sizeof(UShort));
		index += sizeof(UShort);

		//43:content
		memcpy(&ack[index],pContent,strlen(pContent));
		index += strlen(pContent);
				
		msgLength += ntohs(msgLen);
//End:ATReplayMessage

//Start of RePadding length
		int acklen = msgLength;
    msgLength = htonl(msgLength);
   memcpy(&ack[0], &msgLength, sizeof (UInt));


		delete []pContent;

	 return acklen;
}
