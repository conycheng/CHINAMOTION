/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// DownThread.cpp: implementation of the TestDown class.
//
//////////////////////////////////////////////////////////////////////

#include "common.h"
#include "TestDown.h"
#include "smspipe.h"
#include "TCPClient.h"

#include "common/MessageBody.h"
#include "common/PunPack.h"
#include <stdio.h>

#include "../console/common/log.h"

#define SEQMAX 1 << 16

#define MAXTRYTIMES 1

#define _debug_queue
#define _debug

#undef _debug_queue

#define MAXSEQ 1 << 16

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////
pthread_mutex_t
  TestDown::mlock = PTHREAD_MUTEX_INITIALIZER;
QBUFFER
  TestDown::QBuffer;
CTCPClient *
  TestDown::m_pTCP = NULL;
long
  TestDown::seq = 0;

pthread_t
  TestDown::ptSMG;

std::string TestDown::m_nHost;
std::string TestDown::m_nPort;
TestDown::TestDown ()
{
  seq = 0;
}

TestDown::~TestDown ()
{
  pthread_mutex_destroy (&mlock);
}

void TestDown::setTCP(CTCPClient* pTCP)
{
	m_pTCP = pTCP;
}

void TestDown::setServer(std::string HostDown,std::string PortDown)
{
	m_nHost = HostDown;
	m_nPort = PortDown;
}


void *
TestDown::WriteToSMG (void *parm)
{
 // cout << "==DOWN PATH STARTING..." << endl;
  bool bRunning = true;

  long ALIVE = rTime;
  if( ALIVE < 20) ALIVE = 20;

  QUEBUF *pBuffer = new QUEBUF;
  long rtcode;

  char buffer[BUFLEN];
	char bb[BUFLEN];
//  long buflen;

//  TestDown::seq = 0;
#define _KeppAlive
#ifdef _KeppAlive
	time_t cur = time(0L);
	time_t expire = cur;

	int test_seq = 0;
	long KeepAlive = rTime;//60s

#endif

  while (bRunning)
  {
//link test
		cur = time(0L);
#define _KeepAlive
#ifdef _KeepAlive
		if(cur - expire > KeepAlive)
		{
			expire = cur;
			memset(bb,0,BUFLEN);
			long len1,len2;
			int type = htonl(SMQueryLink);
			memcpy(&bb[4], &type, sizeof (UInt));

			test_seq %= MAXSEQ;	
			test_seq ++;

			int mseq = htonl(test_seq);
			memcpy(&bb[8], &mseq ,sizeof(UInt));
			len1 = 12;
			len2 = htonl(len1);
			memcpy(&bb[0],&len2,sizeof(UInt));

pthread_mutex_lock(&g_lock);
sig = "TestD";
pthread_mutex_unlock(&g_lock);
			cout << "下行通道链路测试" ;
			expire = time(0L);
			TestDown::m_pTCP->Write(bb,len1,len2);


 

			cout << "(down)write seq is : " << test_seq  << endl;
			if(len2 < 0)
			{
				cout << 
				"(Link test)下行通道与网关断开，需要重连！" << endl;
				TestDown::m_pTCP->Close();
				if(TestDown::m_pTCP->Connect(
					(char*)TestDown::m_nHost.c_str(),
					atol((char*)TestDown::m_nPort.c_str())))
					cout << "下行通道重新连接成功！" << endl;
				else
				{
					cout << "下行通道重新连接失败，稍后再试！" << endl;
					sleep(10);
			//		continue;
				}
			}
			
			long tm_start0 =  time(NULL);
			long tm_cur0 ;

//#define ALIVE 300 //2002-12-10
//	long ALIVE = 60 * rTime;

			while(1)
		  {
				tm_cur0 = time(NULL);

				if(tm_cur0 - tm_start0 > ALIVE)
				{
					//如果超时，可能是系统断开

						cout << "下行通道与网关断开，需要重连！" << rtcode << endl;
						TestDown::m_pTCP->Close();
						cout << "关闭成功!" << endl;

						cout << "Host " << TestDown::m_nHost 
							<< " Port "<<TestDown::m_nPort << endl;
						TestDown::m_pTCP->Connect(
							(char*)TestDown::m_nHost.c_str(),
							atol(TestDown::m_nPort.c_str()));
						sleep(1);
						break;
				}
				TestDown::m_pTCP->Read(bb,len1,len2);
				if(len2 > 0)
				{
				long jj;
				memcpy(&jj,&bb[8],4);
				jj = ntohl(jj);
				cout << "下行通道测试序列号 seq = " << jj << endl;
				break;
				}
			}
		}
#endif
//

		pthread_mutex_lock (&TestDown::mlock);
    if (QBuffer.size () <= 0)
		{			//no data, sleep and resume 0.1s later
			pthread_mutex_unlock (&TestDown::mlock);
			sleep (1);
			continue;
		}
	  
    QBUFFER::iterator it = TestDown::QBuffer.begin ();
    memcpy (pBuffer, (*it).second, sizeof (QUEBUF));
	  long seqID = (*it).first;

    if (pBuffer->trytimes >= MAXTRYTIMES)
		{			//exceed max try times
			long pseq = (*it).first;
#ifdef _debug_queue
			cout << CTCPClient::current()
				<<"\tTry times excceed the limit,the item " 
				<< pseq<< " was deleted!" << endl;
#endif
			delete (*it).second;
			TestDown::QBuffer.erase (pseq);
#ifdef _debug_queue
			cout << CTCPClient::current()
			<<"\tCurrent Queue Length(SMG Time Out Delete) = " 
		  << TestDown::QBuffer.size() 
		  << endl;
#endif
		  pthread_mutex_unlock (&TestDown::mlock);
			continue;
		}

    pthread_mutex_unlock (&TestDown::mlock);
//padding package               
    UInt msgtype = htonl (SMSubmit);
    memcpy (&pBuffer->Data[4], &msgtype, sizeof (UInt));
    UInt msgseq = htonl (seqID);
    memcpy (&pBuffer->Data[8], &msgseq, sizeof (UInt));

#ifdef _debug
    cout << CTCPClient::current() <<"数据打包seq:" << seqID << "(Submit)" ;
#endif
	  if (pBuffer->trytimes < MAXTRYTIMES)
		{
	    {
pthread_mutex_lock(&g_lock);
sig = "testD";
pthread_mutex_unlock(&g_lock);
rtcode = 0;
				if (!TestDown::m_pTCP->
				Write (pBuffer->Data, pBuffer->lDataLen, rtcode))
				{
#ifdef _debug
				  cout << "Sock:Write Error" << endl;
#endif
				  usleep(100);
				  continue;
				}
//re connect

				char msg1[1024];

				memset(msg1,0,sizeof(msg1));

				sprintf(msg1,"TCP MT = %d",rtcode);

				Log::log("test-mt-tcp",msg1);

				if(rtcode < 0)
				{
					cout << "下行通道与网关断开，需要重连！" << rtcode << endl;
						TestDown::m_pTCP->Close();
						cout << "关闭成功!" << endl;

						cout << "Host " << TestDown::m_nHost 
							<< " Port "<<TestDown::m_nPort << endl;
						if(TestDown::m_pTCP->Connect(
							(char*)TestDown::m_nHost.c_str(),
							atol(TestDown::m_nPort.c_str())
							))
						{
							cout << "下行通道重新连接成功！" << endl;
							continue;
						}
						else
						{
							cout << "下行通道重新连接失败！" << endl;
							sleep(10);
							continue;
						}
				}
//reconnect
				pthread_mutex_lock (&TestDown::mlock);
	      if (QBuffer.size () <= 0)
				{
					pthread_mutex_unlock (&TestDown::mlock);
					usleep (100);
					continue;
				}
	      QBUFFER::iterator it = TestDown::QBuffer.begin ();
	      QUEBUF *localBuffer = (*it).second;
	      localBuffer->trytimes++;	
				QUEBUF *pBuffer1 = new QUEBUF;
				pBuffer1->bDone = false;
				pBuffer1->trytimes = localBuffer->trytimes;
				pBuffer1->lDataLen = localBuffer->lDataLen;
				memcpy (pBuffer1->Data, localBuffer->Data, 
					localBuffer->lDataLen);
				delete (*it).second;
				TestDown::QBuffer.erase((*it).first);
				seq++;
				seq %= SEQMAX;
				TestDown::QBuffer.insert (make_pair (seq, pBuffer1));
#ifdef _debug_queue
				cout << CTCPClient::current()
				<<"\tCurrent Queue Length(SMG new Queue) = " 
		  << TestDown::QBuffer.size() 
		  << endl;
#endif
				pthread_mutex_unlock (&TestDown::mlock);
	    }
			long tm_start =  time(NULL);
			long tm_cur ;


			while(1)
		  {
				tm_cur = time(NULL);

				if(tm_cur - tm_start > ALIVE)
				{
					//如果超时，可能是系统断开

#define RECONNECT_TO_SMG
#ifdef RECONNECT_TO_SMG
						cout << "下行通道与网关断开，需要重连！" << rtcode << endl;
						TestDown::m_pTCP->Close();
						cout << "关闭成功!" << endl;

						cout << "Host " << TestDown::m_nHost 
							<< " Port "<<TestDown::m_nPort << endl;
						TestDown::m_pTCP->Connect(
							(char*)TestDown::m_nHost.c_str(),
							atol(TestDown::m_nPort.c_str()));
#endif
						break;
				}

				memset(buffer,0,BUFLEN);
	      if (!TestDown::m_pTCP->Read (buffer, BUFLEN, rtcode))
				{
					if(rtcode < 0)
					{
#ifdef _Link
						cout << "下行通道与网关断开，需要重连！" << rtcode << endl;
						TestDown::m_pTCP->Close();
						cout << "关闭成功!" << endl;

						cout << "Host " << TestDown::m_nHost 
							<< " Port "<<TestDown::m_nPort << endl;
						if(TestDown::m_pTCP->Connect(
							TestDown::m_nHost.c_str(),
							atol(TestDown::m_nPort.c_str())
							))
						{
							cout << "下行通道重新连接成功！" << endl;
							break;
						}
						else
						{
							cout << "下行通道重新连接失败！" << endl;
							sleep(10);
							continue;
						}
#endif
					}
					usleep(100);
					continue;
				}
	      else
				{
				if(rtcode < 0)
				{
#ifdef _Link
					cout << "(E)下行通道与网关断开，需要重连！" << endl;
					TestDown::m_pTCP->Close();


					if(TestDown::m_pTCP->Connect(
						TestDown::m_nHost.c_str(),
						atol(TestDown::m_nPort.c_str())
						))
					{
						cout << "下行通道重新连接成功！" << endl;
						break;
					}
					else
					{
						cout << "下行通道重新连接失败！" << endl;
						sleep(10);
						continue;
					}
#endif
				}
			  if(rtcode == 0)
				  {
					  usleep(100);
					  continue;
					}
					if(rtcode >0)
					{
						UInt MsgType;
						memcpy (&MsgType, &buffer[4], 4);
						MsgType = ntohl (MsgType);
						
					cout << "RtCode"<< rtcode << endl;
				UInt MsgSeq;
						memcpy (&MsgSeq, &buffer[8], 4);
						int iseq = ntohl (MsgSeq);
						MessageBody *pMsgBody = new MessageBody;
						cout <<"Unix "<< endl;
CPunPack::UnpackDGram(&buffer[12],rtcode - 12,pMsgBody);
						{
							string msgbox;
							
cout << "ZZZZ"<< endl;
pMsgBody->getFieldByType(ATReplyMessage)->getValue(msgbox);
#ifdef _debug
							cout << "\t\t下行得到的网关信息是 "<<msgbox ;
							cout << "Sequence:"<< iseq << " Type:" << MsgType << endl;
#endif
						}
						delete pMsgBody;
		  		  if (MsgType == SMSubmitAck)
						{
							pthread_mutex_lock (&TestDown::mlock);
							if(QBuffer.size () <= 0)
							{
								pthread_mutex_unlock (&TestDown::mlock);
								usleep (100);
								continue;
							}
				      QBUFFER::iterator it;
				      it = TestDown::QBuffer.find (iseq);
						  if(it != QBuffer.end ())
							{
							  delete (*it).second;
							  TestDown::QBuffer.erase (iseq);
							}
							pthread_mutex_unlock (&TestDown::mlock);
						}
						break;
					}
				}
			}
		}
	}
  delete pBuffer;

#ifdef _debug
  cout << "==DOWN PATH ENDING..." << endl;
#endif
}
