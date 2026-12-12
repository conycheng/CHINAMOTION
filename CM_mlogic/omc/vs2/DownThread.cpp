/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// DownThread.cpp: implementation of the CDownThread class.
//
//////////////////////////////////////////////////////////////////////

#include "common.h"
#include "DownThread.h"
#include "smspipe.h"
#include "TCPClient.h"
#include "TestDown.h"
#include "common/MessageBody.h"
#include "common/PunPack.h"
#include "common/SMGAttrDict.h"
#include "common/SMGAttribute.h"
#include <stdio.h>
#include "../console/common/log.h"

#include "omclog/sShm.h"

#define SEQMAX 1 << 16

#define MAXTRYTIMES 1

#define _debug_queue
#define _debug

#undef _debug_queue

#define MAXSEQ 1 << 16

pthread_mutex_t
  CDownThread::mlock = PTHREAD_MUTEX_INITIALIZER;
pthread_t
  CDownThread::ptPipe;
CTCPClient *
  CDownThread::m_pTCP[TMAX*2];
pthread_t 
CDownThread::ptSMG[TMAX*2];
QBUFFER
  CDownThread::QBuffer[TMAX*2];

long CDownThread::seq = 0;
long CDownThread::ID = -9;
//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CDownThread::CDownThread (int id)
{
	pthread_mutex_init(&CDownThread::mlock,NULL);
 	threadid = id;
	
	cout << "TID " << threadid << endl;
}

CDownThread::~CDownThread ()
{
  pthread_mutex_destroy (&CDownThread::mlock);
}

void CDownThread::setTCP(CTCPClient* pTCP,int id)
{
	m_pTCP[id] = pTCP;
}

void CDownThread::setServer(std::string HostDown,std::string PortDown)
{
	m_nHost = HostDown;
	m_nPort = PortDown;
	cout << "下行数据" << m_nHost << m_nPort << endl;
}



void *
CDownThread::ReadPipeRun (void *d)
{
	bool bRunning = true;

  char *pData = new char[BUFLEN];
  int lDataLen = 0;

	int ThreadId;
	int g;
  	long cShm = 0;
  	sShm shm;
  	long MAXSHM = 1 << 16;

	long _co = co_shm ++;

  while (bRunning)
  {
        shm.SetShm(_co,cShm);
        cShm %= MAXSHM;
        cShm ++;
	
	//enclosed by zhst,2002-12-18

    pthread_mutex_lock (&CDownThread::mlock);
		for(g = 0 ;g < links ;g ++)
		{
			if (CDownThread::QBuffer[g].size () > 50)
			{
				pthread_mutex_unlock (&CDownThread::mlock);
				usleep (100);
				continue;
			}
		}
    pthread_mutex_unlock (&CDownThread::mlock);

    memset(pData,0,BUFLEN);
    if ((lDataLen = CSmsPipe::getSmsPipe ()->RecvMsg (pData, BUFLEN)) <= 0)
		{
			usleep (100);		//0.1s
			continue;
		}

		lDataLen += 4;
    QUEBUF *pBuffer = new QUEBUF;
    pBuffer->bDone = false;
    pBuffer->trytimes = 0;
    pBuffer->lDataLen = lDataLen;
    
		
		cout <<"length " << lDataLen << endl;
		memcpy (&pBuffer->Data[4], pData, lDataLen);
		
		int n_len = htonl(lDataLen);

		memcpy(&pBuffer->Data[0],&n_len,4);
		cout << "下行从VSP接收的数据长度是：" << lDataLen << endl;

//new added!
		bool test = false;

    MessageBody *pMsgBody = new MessageBody;
		CPunPack::UnpackDGram(&pBuffer->Data[12],lDataLen - 12,pMsgBody);
		{
			string msgbox;
			string name;

	
			{//paging no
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


				char t = 0x00;

				if(msgbox.length() >= 1)
					memcpy(&t,msgbox.c_str(),1);

				if(attr->getType() == ATDestTerminalId)
				{
					if(t == '#')
					{
						test = true;
						goto ok;
					}
				}

			}//paging no

			for(int i = 0;i < links ;i++)
			{		
				MapAttr::iterator it;
				for(it = mapAttr[i].begin();it != mapAttr[i].end();it++)
				{
					ATTR attrs = (*it).second;

					name = attrs.name;

					SMGAttribute* attr = SMGAttrDict::getAttrByName(name);

					UInt IVal;
					string SVal;
					char tmp[64];
					char Ocet[2];
					char Ocets[1024];
					cout << name << endl;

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

					cout << msgbox << endl;
					
					switch(attr->getType())
					{
					case ATDestTerminalId:
							msgbox = msgbox.substr(0,3);
							//attrs.value = attrs.value.substr(0,3);
							if(msgbox == attrs.value)
							{
								ThreadId = i;
								cout << "\t\t!!!下行得到管道的信息是!!!: "<< msgbox 
									<< endl;
								goto ok;
							}
							
							if(attrs.value == "*")
							{
								bool bFound = false;
								for(int j = 0;j < links ;j++)
								{
									MapAttr::iterator it1;
									for(it1 = mapAttr[j].begin();
											it1 != mapAttr[j].end();it1++)
									{
										ATTR attrs1 = (*it1).second;
							//			attrs1.value = attrs1.value.substr(0,3);
										if(msgbox == attrs1.value)
										{
											bFound = true;
											break;
										}
									}
								}
								if(!bFound)
								{
									ThreadId = i;
									cout << "\t\t!!!下行得到管道的信息是通用匹配all!!!: "<< msgbox 
									<< endl;
									goto ok;
								}

							}
						break;
					case ATSrcTerminalId:
						{
							string h1,h2;
							long l1,l2;

							//msgbox = msgbox.substr(0,3);
							//h1 = msgbox;
							//l1 = h1.c_str();

							//attrs.value = attrs.value.substr(0,3);
							h2 = attrs.value;
							l2 = h2.length();

							h1 = msgbox.substr(0,l2);

							if(h1 == h2)//msgbox == attrs.value)
							{
								ThreadId = i;
								cout << "\t\t!!!下行得到管道的信息是!!!: "<< msgbox 
									<< endl;
								goto ok;
							}
							
							if(attrs.value == "*")
							{
								bool bFound = false;
								for(int j = 0;j < links ;j++)
								{
									MapAttr::iterator it1;
									for(it1 = mapAttr[j].begin();
											it1 != mapAttr[j].end();it1++)
									{
										ATTR attrs1 = (*it1).second;
										//attrs1.value = attrs1.value.substr(0,3);
										msgbox = attrs1.value.substr(0,attrs1.value.length());
										if(msgbox == attrs1.value)
										{
											bFound = true;
											break;
										}
									}
								}
								if(!bFound)
								{
									ThreadId = i;
									cout << "\t\t!!!下行得到管道的信息是通用匹配all!!!: "<< msgbox 
									<< endl;
									goto ok;
								}

							}
						}
						break;
					default:
							if(msgbox == attrs.value)
							{
								ThreadId = i;
								cout << "\t\t!!!下行得到管道的信息是!!!: "<< msgbox 
									<< endl;
								goto ok;
							}
							if(attrs.value == "*")
							{
								bool bFound = false;
								for(int j = 0;j < links ;j++)
								{
									MapAttr::iterator it1;
									for(it1 = mapAttr[j].begin();
											it1 != mapAttr[j].end();it1++)
									{
										ATTR attrs1 = (*it1).second;
										//attrs1.value = attrs1.value.substr(0,3);
										if(msgbox == attrs1.value)
										{
											bFound = true;
											break;
										}
									}
								}
								if(!bFound)
								{
									ThreadId = i;
									cout << "\t\t!!!下行得到管道的信息是通用匹配all!!!: "<< msgbox 
									<< endl;
									goto ok;
								}
							}
						break;
					}


				}
			}
			delete pMsgBody;
			usleep(1000);
			continue;
		}
ok:	delete pMsgBody;
 
//new added!		
		if(test)
		{
			pthread_mutex_lock (&TestDown::mlock);
			seq++;
			seq %= SEQMAX;
			TestDown::QBuffer.insert (make_pair (seq, pBuffer));
			pthread_mutex_unlock (&TestDown::mlock);
			continue;
		}

		pthread_mutex_lock (&CDownThread::mlock);
    seq++;
    seq %= SEQMAX;
    CDownThread::QBuffer[ThreadId].insert (make_pair (seq, pBuffer));
#define _debug_queue 999
#ifdef _debug_queue
		cout << CTCPClient::current()
			<<"\tCurrent Queue Length(Pipe Insert) = " 
		  << CDownThread::QBuffer[ThreadId].size() 
		  << endl;
#endif

    pthread_mutex_unlock (&CDownThread::mlock);
  }
  delete pData;
}


void *
CDownThread::WriteToSMG (void *parm)
{
  int id = ID;//((param*)parm)->id;
	delete parm;

	char mtname[128];
	sprintf(mtname,"mt-tcp%d",id);

	string host = LINKS[id].hostname;
	string port = LINKS[id].port;


  cout << "==DOWN PATH STARTING..." << endl;
	cout << "ID = " << id << endl;
  
	bool bRunning = true;

  
  QUEBUF *pBuffer = new QUEBUF;
  long rtcode;

  char buffer[BUFLEN];
	char bb[BUFLEN];
//  long buflen;

//  CDownThread::seq = 0;
//#define _KeppAlive
//#ifdef _KeppAlive
	time_t cur = time(0L);
	time_t expire = cur;

	int test_seq = 0;
	long KeepAlive = rTime ;//60s
	long ALIVE = rTime ;//rTime;

//#endif

	long cShm = 0;
 	sShm shm;
 	long MAXSHM = 1 << 16;

 	long _co = co_shm ++;

 	while (bRunning)
 	{
 		shm.SetShm(_co,cShm);
 		cShm %= MAXSHM;
		cShm ++;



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

cout << bb << "id =  " << id<< endl;

pthread_mutex_lock(&g_lock);
sig = "down";
tcpid = id;
pthread_mutex_unlock(&g_lock);

			cout << "下行通道链路测试" ;
			expire = time(0L);
			CDownThread::m_pTCP[id]->Write(bb,len1,len2);

			cout << "(down)write seq is : " << test_seq  << endl;
			if(len2 < 0)
			{
				cout << 
				"(Link test)下行通道与网关断开，需要重连！" << endl;
				CDownThread::m_pTCP[id]->Close();
				if(CDownThread::m_pTCP[id]->Connect(
					(char*)host.c_str(),atol(port.c_str())))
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

						cout << "tm_cur0 - tm_start0下行通道与网关断开，需要重连！" << rtcode << endl;
						CDownThread::m_pTCP[id]->Close();
						cout << "关闭成功!" << endl;

						cout << "Host " << host 
							<< " Port "<<port << endl;
						CDownThread::m_pTCP[id]->Connect(
							(char*)host.c_str(),atol(port.c_str()));
						sleep(1);
						break;
				}
				CDownThread::m_pTCP[id]->Read(bb,len1,len2);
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

		pthread_mutex_lock (&CDownThread::mlock);
    if (QBuffer[id].size () <= 0)
		{			//no data, sleep and resume 0.1s later
			pthread_mutex_unlock (&CDownThread::mlock);
			sleep (1);
			continue;
		}
	  
    QBUFFER::iterator it = CDownThread::QBuffer[id].begin ();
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
			CDownThread::QBuffer[id].erase (pseq);
#ifdef _debug_queue
			cout << CTCPClient::current()
			<<"\tCurrent Queue Length(SMG Time Out Delete) = " 
		  << CDownThread::QBuffer[id].size() 
		  << endl;
#endif
		  pthread_mutex_unlock (&CDownThread::mlock);
			continue;
		}

    pthread_mutex_unlock (&CDownThread::mlock);
//padding package               
    UInt msgtype = htonl (SMSubmit);
    memcpy (&pBuffer->Data[4], &msgtype, sizeof (UInt));
 //   UInt msgseq = htonl (seqID);
 //   memcpy (&pBuffer->Data[8], &msgseq, sizeof (UInt));
#ifndef BILLSYSTEM
    UInt msgseq = htonl (seqID);
    memcpy (&pBuffer->Data[8], &msgseq, sizeof (UInt));
#endif

#ifdef _debug
    cout << CTCPClient::current() <<"数据打包seq:" << seqID << "(Submit)" ;
#endif
	  if (pBuffer->trytimes < MAXTRYTIMES)
		{
	    {
pthread_mutex_lock(&g_lock);
sig = "down";
tcpid = id;
pthread_mutex_unlock(&g_lock);
rtcode = 0;
				if (!CDownThread::m_pTCP[id]->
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
				//"mt-tcp"
				Log::log(mtname,msg1);

				if(rtcode < 0)
				{
					cout << "Write下行通道与网关断开，需要重连！" << rtcode << endl;
						CDownThread::m_pTCP[id]->Close();
						cout << "关闭成功!" << endl;

						cout << "Host " << host 
							<< " Port "<<port << endl;
						if(CDownThread::m_pTCP[id]->Connect(
							(char*)host.c_str(),atol(port.c_str())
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
				pthread_mutex_lock (&CDownThread::mlock);
	      if (QBuffer[id].size () <= 0)
				{
					pthread_mutex_unlock (&CDownThread::mlock);
					usleep (100);
					continue;
				}
	      QBUFFER::iterator it = CDownThread::QBuffer[id].begin ();
	      QUEBUF *localBuffer = (*it).second;
	      localBuffer->trytimes++;	
				QUEBUF *pBuffer1 = new QUEBUF;
				pBuffer1->bDone = false;
				pBuffer1->trytimes = localBuffer->trytimes;
				pBuffer1->lDataLen = localBuffer->lDataLen;
				memcpy (pBuffer1->Data, localBuffer->Data, 
					localBuffer->lDataLen);
				delete (*it).second;
				CDownThread::QBuffer[id].erase((*it).first);
				seq++;
				seq %= SEQMAX;
				CDownThread::QBuffer[id].insert (make_pair (seq, pBuffer1));
#ifdef _debug_queue
				cout << CTCPClient::current()
				<<"\tCurrent Queue Length(SMG new Queue) = " 
		  << CDownThread::QBuffer[id].size() 
		  << endl;
#endif
				pthread_mutex_unlock (&CDownThread::mlock);
	    }
			long tm_start =  time(NULL);
			long tm_cur ;


			while(1)
		  {
				tm_cur = time(NULL);

				if(tm_cur - tm_start > ALIVE)
				{
					//如果超时，可能是系统断开

#define RECONNECT_TO_SMG//
#ifdef RECONNECT_TO_SMG
						cout << "超时下行通道与网关断开，需要重连！" << rtcode << endl;
						CDownThread::m_pTCP[id]->Close();
						cout << "关闭成功!" << endl;

						cout << "Host " << host 
							<< " Port "<<port << endl;
						CDownThread::m_pTCP[id]->Connect(
							(char*)host.c_str(),
							atol(port.c_str()));
#endif
						break;
				}

				memset(buffer,0,BUFLEN);
	      if (!CDownThread::m_pTCP[id]->Read (buffer, BUFLEN, rtcode))
				{
					if(rtcode < 0)
					{
					}
					usleep(100);
					continue;
				}
	      else
				{
				if(rtcode < 0)
				{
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
						cout << "host:" << port << endl;
						MessageBody *pMsgBody = new MessageBody;
						CPunPack::UnpackDGram(&buffer[12],rtcode - 12,pMsgBody);
						{
							string msgbox;
							pMsgBody->getFieldByType(ATReplyMessage)->getValue(msgbox);
#ifdef _debug
							cout << "\t\t下行得到的网关信息是 "<<msgbox ;
							cout << "Sequence:"<< iseq << " Type:" << MsgType << endl;
#endif
						}
						delete pMsgBody;
		  		  if (MsgType == SMSubmitAck)
						{
							pthread_mutex_lock (&CDownThread::mlock);
							if(QBuffer[id].size () <= 0)
							{
								pthread_mutex_unlock (&CDownThread::mlock);
								usleep (100);
								continue;
							}
				      QBUFFER::iterator it;
				      it = CDownThread::QBuffer[id].find (iseq);
						  if(it != QBuffer[id].end ())
							{
							  delete (*it).second;
							  CDownThread::QBuffer[id].erase (iseq);
							}
							pthread_mutex_unlock (&CDownThread::mlock);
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
