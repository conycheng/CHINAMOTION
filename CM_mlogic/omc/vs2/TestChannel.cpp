/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// TestChannel.cpp: implementation of the TestChannel class.
//
//////////////////////////////////////////////////////////////////////
#include "common.h"
#include "smspipe.h"
#include "TCPClient.h"
#include "TestChannel.h"

#include<pthread.h>
#include<stdio.h>
#include "common/MessageBody.h"
#include "common/PunPack.h"
#include "common/SMGAttrValuePair.h"
#include "../console/common/log.h"
#include "UpThread.h"

#define MAXSEQ 1 << 16

char TestChannel::pri_seq[10];
string TestChannel::m_nHost;
string TestChannel::m_nPort;
CTCPClient *
  TestChannel::m_pTCP = NULL;

pthread_t TestChannel::ptTestChannel;

#undef _debug

void *
TestChannel::ReadFromSMG (void *parm)
{
 // cout << "SMG Up Path STARTING... " << endl;

  bool bRunning = true;
  long iseq;
  char buffer[BUFLEN];
  long buflen = 0,rtcode;
  char ack[BUFLEN];

	UInt MsgType;
	UInt MsgSeq;
			
	time_t cur = time(0L);
	time_t expire = cur;

	int test_seq = 0;
	long KeepAlive = rTime;//300;//60s//2002-12-10
  while (bRunning)
  {
		cur = time(0L);
#define _KeepAlive
#ifdef _KeepAlive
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
sig = "Test";
pthread_mutex_unlock(&g_lock);
			cout << "(测试)链路测试" ;
			expire = time(0L);
			TestChannel::m_pTCP->Write(buffer,len1,len2);
			if(len2 < 0)
			{
				cout << 
				"(测试)上行通道与网关断开，需要重连！" << endl;

				TestChannel::m_pTCP->Close();

				cout << "HOST:PORT = " <<TestChannel::m_nHost <<
					":" << TestChannel::m_nPort << endl;

				if(TestChannel::m_pTCP->Connect(
					(char*)TestChannel::m_nHost.c_str(),
					atol((char*)TestChannel::m_nPort.c_str())))
					cout << "(测试)上行通道重新连接成功！" << endl;
				else
				{
					cout << "(测试)上行通道重新连接失败，稍后再试！" << endl;
					sleep(10);
			//		continue;
				}
			}
		}
#endif
//	  if (TestChannel::m_pTCP->IsReadable ())
		{

			memset(buffer,0,BUFLEN);

#ifndef _debug
			if (!TestChannel::m_pTCP->Read (buffer, BUFLEN, buflen))
			{
#ifdef _Link
				if(buflen < 0)
					cout << "(E)(测试)上行通道与网关断开，需要重连！"  
		<< buflen << endl;

				TestChannel::m_pTCP->Close();

				cout << "HOST:PORT = " <<TestChannel::m_nHost <<
					":" << TestChannel::m_nPort << endl;

				if(TestChannel::m_pTCP->Connect(
					TestChannel::m_nHost.c_str(),
					atol(TestChannel::m_nPort.c_str()))
				)
					cout << "(测试)上行通道重新连接成功！" << endl;
				else
				{
					cout << "(测试)上行通道重新连接失败，稍后再试！" << endl;
					sleep(10);
			//		continue;
				}
#endif
				usleep (100);
				continue;
			}
			else
	    {

				if(buflen <= 0)
				{
#ifdef _Link
					if(buflen < 0)
						cout <<"(测试)上行通道与网关断开，系统需要重连" << endl;
					  TestChannel::m_pTCP->Close();

					cout << "HOST:PORT = " <<TestChannel::m_nHost <<
					":" << TestChannel::m_nPort << endl;

					if(TestChannel::m_pTCP->Connect(
            TestChannel::m_nHost.c_str(),
            atol(TestChannel::m_nPort.c_str())))
					{
            cout << "(测试)上行通道重新连接成功！" << endl;
					}
          else
          {
           	cout << "(测试)上行通道重新连接失败，稍后再试！" << endl;
           	sleep(10);
          }
#endif
					usleep(100);
					continue;
				}

				long df;
				memcpy(&df,buffer,4);

				memcpy (&MsgType, &buffer[4], 4);
				MsgType = ntohl (MsgType);
				memcpy (&MsgSeq, &buffer[8], 4);
				//int iseq = ntohl (MsgSeq);
				memset(pri_seq,0,sizeof(pri_seq));
				memcpy(pri_seq,&buffer[8],4);

				int hhh ;
				memcpy(&hhh,pri_seq,4);
				hhh = ntohl(hhh);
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
						
				cout << "MsgType = " << MsgType << endl;
				switch(MsgType)
				{
				//case SMSubmit:
				//case SMSubmitAck:
				//case SMDeliverAck:
				case SMDeliver:
					{
						/*
						QUEBUF *pBuffer = new QUEBUF;
						pBuffer->bDone = false;
						memset (pBuffer, 0, BUFLEN);
						memcpy (pBuffer->Data, buffer, buflen);
						pBuffer->lDataLen = buflen;
						pBuffer->trytimes = 0;
						*/
						cout << "得到数据的序列号码SMDeliver" << endl;
						char tmp[10];
						memset (tmp, 0, sizeof (tmp));
				//		memcpy (&iseq, &buffer[8], 4);
						iseq = ntohl(iseq);

		//				cout << "得到数据的序列号码:" << iseq << endl;
						char pData[BUFLEN];
						long lDataLen = 0;
						memset (pData, 0, BUFLEN);
						memcpy (pData, buffer, buflen);
						lDataLen = buflen;

						char msg1[1024];

						memset(msg1,0,sizeof(msg1));

						sprintf(msg1,"TCP MO = %d",lDataLen);

						Log::log("test-mo-tcp",msg1);
						pthread_mutex_lock (&UpThread::mlock);
				//		UpThread::QBuffer.insert (make_pair (iseq, pBuffer));
						cout << "Queue Inserted!" << endl;
						//if(!
							CSmsPipe::getSmsPipe ()->
						 SendMsg(pData, lDataLen);//)
						pthread_mutex_unlock (&UpThread::mlock);

					}
					break;
				case SMSubmitResp:
				case SMSubmitRecp:
					break;
				case SMQueryLinkAck:
					continue;
				}
			}
#endif			

			cout << "从(测试)上行通道得到数据!" << endl;

			for (;;)
			{
			//	if (TestChannel::m_pTCP->IsWritable ())
				{
					//MessageBody *pMsgBody = new MessageBody;
					//SMGAttrValuePair *pPair = new SMGAttrValuePair;
					//pPair->setAttrType(ATErrorCode);
					//pPair->setValue(
					//pMsgBody->addField(

					int acklen = TestChannel::GetAckMessage(true,MsgType,iseq,ack);
pthread_mutex_lock(&g_lock);
sig = "Test";
pthread_mutex_unlock(&g_lock);
					
					if (!TestChannel::m_pTCP->Write (ack, acklen, rtcode))
					{
					}
//relink
					cout << "Result is " << rtcode << endl;
					if(rtcode < 0)
					{
						cout <<"(测试)上行通道与网关断开，系统需要重连" << rtcode << endl;
					  TestChannel::m_pTCP->Close();

						cout << "HOST:PORT = " <<TestChannel::m_nHost <<
						":" << TestChannel::m_nPort << endl;

						if(TestChannel::m_pTCP->Connect(
							(char*)TestChannel::m_nHost.c_str(),
							atol(TestChannel::m_nPort.c_str())))
						{
							cout << "(测试)上行通道重新连接成功！" << endl;
						}
						else
						{
           		cout << "(测试)上行通道重新连接失败，稍后再试！" << endl;
           		sleep(10);
						}
					}
//relink
					break;
				}
				usleep (100);
			}
		}

		cout << "ok" << endl;

#ifdef _debug
		break;
#endif
	}
  cout << "SMG Up Path END!" << endl;
}

int
TestChannel::GetAckMessage(
		bool bOk,UInt MsgType,int iseq,char* ack)
{
		UInt msgLength  = 12;
		
//<<<<<<<<<<<<<<<<<<<START OF FILL MSG HEADER >>>>>>>>>>>>>>>
//1:message ack type 
		UInt msgType;
		cout << "(测试)上行写给网关的数据是:";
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
		UInt msgSeq = htonl(iseq);
		
		memcpy(&ack[8],pri_seq,4);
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

