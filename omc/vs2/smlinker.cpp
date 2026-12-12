/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// smlinker.cpp : Defines the entry point for the console application.
//

#include <string>
#include<sys/param.h>
#include<sys/types.h>
#include<sys/stat.h>

#include "TCPClient.h"
#include "smspipe.h"

#include "UpThread.h"
#include "DownThread.h"

#include<iostream>
#include<pthread.h>
#include "tinyxml/tinyxml.h"
#include <iostream>
#include <strstream>
#include <stdio.h>

#include "common/SMGAttrDict.h"
#include <signal.h>
#include <string.h>

#include "omclog/omclog.h"
#include "omclog/sShm.h"


using namespace std;

/// for Test Channel
#define TEST_CHANNEL 

#undef SHARE_PIPE

#ifdef TEST_CHANNEL

#include "TestChannel.h"
std::string TestHost;
std::string TestPort;
std::string TestStatus;
CTCPClient *pTestChannel = NULL;
TestChannel *test = NULL;

#include "TestDown.h"
std::string TestDHost;
std::string TestDPort;
std::string TestDStatus;
CTCPClient *pTestDChannel = NULL;
TestDown *testD = NULL;
#endif

/// for Test Channel
CTCPClient *pTcpUp[TMAX*2];
CTCPClient *pTcpDown[TMAX*2];
UpThread *up[TMAX*2];
CDownThread *down[TMAX*2];

string HostUp;
string HostDown;
string PortUp;
string PortDown;
string ToSCP;
string FromSCP;

long tcpid = -9;			
long rTime;

pthread_mutex_t g_lock = PTHREAD_MUTEX_INITIALIZER; 
string sig = "";

MapAttr mapAttr[TMAX*2];
long links = 0;
Parm LINKS[TMAX*2];

long co_shm;

#define TEST

void signal_handle(int signum);
bool loadConf(
	string &HostUp,string &HostDown,
	string &PortUp,string &PortDown,
  string &ToSCP,string &FromSCP
);
void clear();
void init_daemon(void);

void *cc(void*)
{
	cout << "1234567890" << endl;
}

int
main (int argc, char *argv[])
{
	OMCLog::initialize();
 	OMCLog::log(E_INFO,"smlink正在启动!");
	long co = 0;
	co_shm =  0;
	//init_daemon();
	struct sigaction sa;
	memset(&sa,0,sizeof(sa));
  	sa.sa_handler = signal_handle;
  	sa.sa_flags = 0;
  	sigaction(SIGINT, &sa, NULL);

	struct sigaction sa_pipe;
 	memset(&sa_pipe,0,sizeof(sa_pipe));
 	sa_pipe.sa_handler = signal_handle;
  	sa_pipe.sa_flags = 0;
  	sigaction(SIGPIPE, &sa_pipe, NULL);

	if(!SMGAttrDict::readConf("attributes.xml"))
	{
		cout << "属性初始化失败!" << endl;
		return -1;
	}
	else
		cout << "属性初始化成功!" << endl;


	if(!loadConf(HostUp,HostDown,PortUp,PortDown,ToSCP,FromSCP))
	{
		cout << "读取配置文件失败!" << endl;
		return -1;
  	}
	else
    		cout << "读取配置文件成功" << endl;


       	CSmsPipe pipe;
  	pipe.Open();

#ifdef SHARE_PIPE
	cout << "(1)开始启动VSP上行通道(管道)..." ;
  	pthread_create(&UpThread::ptPipe,0,UpThread::WriteToPipe,0);
  	cout <<"启动成功！" << endl;
	co ++;
#else
	cout << "(1)开始启动VSP上行通道被删除..." ;
#endif

  	cout << "(2)开始启动VSP下行通道(管道)..." ;
  	pthread_create (&CDownThread::ptPipe, 0, CDownThread::ReadPipeRun, 0);
  	cout <<"启动成功！" << endl;
	co ++;
	int i = 0;
	pthread_t t;

	for(i = 0;i < links ;i++)
	{
		if(LINKS[i].flag == "up" ||LINKS[i].flag == "UP")
		{
			pTcpUp[i] = new CTCPClient;
			string host = LINKS[i].hostname;
			string port = LINKS[i].port;
			if(pTcpUp[i]->Connect((char*)host.c_str(),atol(port.c_str())))
			{
				cout << "连接上行通道失败!" ;
			}
			else
			{
				cout << "连接上行通道成功!" ;
				printf("地址:%s(%ld)\n",(char*)host.c_str(),atol(port.c_str()));
			}

			up[i] = new UpThread(i);
			up[i]->setTCP (pTcpUp[i],i);
			up[i]->setServer(host,port);
		}


		if(LINKS[i].flag == "down" ||LINKS[i].flag == "DOWN")
		{
			pTcpDown[i] = new CTCPClient;
			string host = LINKS[i].hostname;
			string port = LINKS[i].port;
			if(pTcpDown[i]->Connect(
				(char*)host.c_str(),atol(port.c_str())))
			{
				cout << "连接下行通道失败!" ;
			}
			else
			{
				cout << "连接下行通道失败!" ;
				printf("地址:%s(%ld)\n",(char*)host.c_str(),atol(port.c_str()));
			}

			down[i] = new CDownThread(i);
		  	down[i]->setTCP (pTcpDown[i],i);
			down[i]->setServer(host,port);
		}
	}
 

	for(i = 0;i < links ;i++)
	{
		if(LINKS[i].flag == "up" ||LINKS[i].flag == "UP")
		{
			cout << "-开始启动网关smg上行通道 ..." << endl;
			
			param *p = new param;
			p->id = i;

			UpThread::ID = i;

			pthread_create(&UpThread::ptSMG[i],NULL,
				//up[i]->i
				UpThread::ReadFromSMG,(void*)p);
			cout <<"启动成功！" << endl;
			co ++;
		}


		if(LINKS[i].flag == "down" ||LINKS[i].flag == "DOWN")
		{
		  cout << "+开始启动网关smg下行通道..." << endl;
			param *p = new param;
			p->id = i;

			CDownThread::ID = i;
			pthread_create (
				&CDownThread::ptSMG[i], NULL, 
				//down[i]->
				CDownThread::WriteToSMG,(void*)p);
			
			cout << "User ID " << p->id << endl;
		  	cout <<"启动成功！" << endl;
			co ++;
		}
	}
 

	sShm shm;
	shm.Empty();
	shm.SetMax(co);



  
#ifdef TEST_CHANNEL
	if(TestStatus == "A")
	{
		cout << "!开始启动测试通道MO" << TestHost << ":" <<TestPort <<"...";
		test->m_pTCP = new CTCPClient;
		if(test->m_pTCP->Connect(
			(char*)TestHost.c_str(),
			atol((char*)TestPort.c_str())))
		{
     cout << "连接MO通道失败!" ;//<< endl;
		}
	  else
		{
			cout << "连接MO通道成功!" ;//<< endl;
			printf("地址:%s(%ld)\n",(char*)TestHost.c_str(),atol(TestPort.c_str()));
		}

		TestChannel::m_nHost = TestHost;
		TestChannel::m_nPort = TestPort;

		pthread_create(
			&TestChannel::ptTestChannel, 
			0, 
			TestChannel::ReadFromSMG, 
			0);
		cout <<"启动成功！" << endl;
	}

	
	if(TestDStatus == "A")
	{
		cout << "!开始启动测试通道MT" << TestDHost << ":" <<TestDPort <<"...";
		testD->m_pTCP = new CTCPClient;
		if(testD->m_pTCP->Connect(
			(char*)TestDHost.c_str(),
			atol((char*)TestDPort.c_str())))
		{
     cout << "连接MT通道失败!" ;//<< endl;
		}
	  else
		{
			cout << "连接MT通道成功!" ;//<< endl;
			printf("地址:%s(%ld)\n",
				(char*)TestDHost.c_str(),
				atol(TestDPort.c_str()));
		}

		TestDown::m_nHost = TestDHost;
		TestDown::m_nPort = TestDPort;

		pthread_create(
			&TestDown::ptSMG,
			0, 
			TestDown::WriteToSMG, 
			0);
		cout <<"启动成功！" << endl;
	}

	//wait...
	if(TestStatus == "A")
	{
		pthread_join(TestChannel::ptTestChannel,0);
	}

	if(TestDStatus == "A")
	{
		pthread_join(TestDown::ptSMG,0);
	}

#endif

#ifdef SHARE_PIPE
  pthread_join (UpThread::ptPipe, 0);
#endif
	pthread_join (CDownThread::ptPipe, 0);
  
	for(i = 0;i < links ;i++)
	{
		if(LINKS[i].flag == "up" ||LINKS[i].flag == "UP")
			pthread_join (UpThread::ptSMG[i], 0);
		if(LINKS[i].flag == "DOWN" ||LINKS[i].flag == "DOWN")
			pthread_join (CDownThread::ptSMG[i], 0);
 	}

//end   
	clear();
  
  return 0;
}

void clear()
{
	cout << "Enter Clear Zone!" << endl;
 	pthread_cancel (CDownThread::ptPipe);
 	pthread_cancel (UpThread::ptPipe);

	for(int i = 0;i < links ;i++)
	{
		if(LINKS[i].flag == "up" ||LINKS[i].flag == "UP")
		{
			pthread_cancel (UpThread::ptSMG[i]);
			pTcpUp[i]->Close ();
			sleep(1);
			delete pTcpDown[i];
			delete down[i];
			cout << "上行通道终止 ！ " << endl;
		}

		if(LINKS[i].flag == "DOWN" ||LINKS[i].flag == "DOWN")
		{
			pthread_cancel (CDownThread::ptSMG[i]);
			sleep(1);
			pTcpDown[i]->Close();
			delete pTcpUp[i];
			delete up[i];
			cout << "下行通道终止 ！ " << endl;
		}
	}
}

bool loadConf(
	std::string &HostUp,std::string &HostDown,
	std::string &PortUp,std::string &PortDown,
  std::string &ToSCP,std::string &FromSCP
)
{
	TiXmlDocument doc( "Conf.xml" );
	bool loadOkay = doc.LoadFile();

	if ( !loadOkay )
	{
		printf( "Could not load test file 'Conf.xml'. Error='%s'. Exiting.\n", doc.ErrorDesc().c_str() );
		exit( 1 );
	}

	TiXmlNode* node = 0;
	TiXmlElement* todoElement = 0;
	TiXmlElement* itemElement = 0;


	node = doc.FirstChild( "ServConf" );
	assert( node );
	todoElement = node->ToElement();
	assert( todoElement  );

	node = todoElement->FirstChildElement();
	assert( node );

	itemElement = node->ToElement();
	
	links = 0;

	cout << "Sys Max threads is " << TMAX << endl;

	while(1)
	{
		assert( itemElement  );
		string value = itemElement->Value();

		if(value == "UPath")
		{
			string status = *itemElement->Attribute("Status");
			cout << status << endl;
			if(status == "y" || status == "Y")
			{
				string ff = *itemElement->Attribute("Port");
				LINKS[links].hostname = *itemElement->Attribute("Host");
				LINKS[links].port = *itemElement->Attribute("Port");
				LINKS[links].status = *itemElement->Attribute("Status");
				LINKS[links].flag = "up";
#ifdef TEST
				cout << LINKS[links].hostname << endl;
				cout << LINKS[links].port << endl;
				cout << LINKS[links].status << endl;
				cout << LINKS[links].flag << endl;
				cout << endl;
#endif
				links ++;
			}
		}

		if(value == "DPath")
		{
			string status = *itemElement->Attribute("Status");
			cout << status << endl;
			if(status == "y" || status == "Y")
			{
				LINKS[links].hostname = *itemElement->Attribute("Host");
				LINKS[links].port = *itemElement->Attribute("Port");
				LINKS[links].status = *itemElement->Attribute("Status");
				LINKS[links].flag = "down";
#ifdef TEST
				cout << LINKS[links].hostname << endl;
				cout << LINKS[links].port << endl;
				cout << LINKS[links].status << endl;
				cout << LINKS[links].flag << endl;
				cout << endl;
#endif
				{
					TiXmlNode* node1 = 0;
					node1 = itemElement->FirstChildElement();
					if(node1 == NULL)
					{
						cout << "NULL " << endl;
						goto loop;
					}
					assert( node1 );

					TiXmlElement *itemElement1 = node1->ToElement();
					string value = itemElement1->Value();
			
					string attribute = *itemElement1->Attribute("AttrName");
			
					TiXmlElement *itemElement2 = itemElement1->FirstChildElement();
					
					long ids = 0;
					while(1)
					{
						string value = *itemElement2->Attribute("value");
						string filter = *itemElement2->Attribute("filter");
#ifdef TEST
						cout << "\t\t" << value << " " << filter << endl;
#endif
						ATTR attrs;
						attrs.name = attribute;
						attrs.value = value;
						attrs.filter = filter;

						mapAttr[links].insert(make_pair(ids++,attrs));
						
						itemElement2 = itemElement2->NextSiblingElement();
						if(itemElement2 == 0)
							break;
					}
				}
				links ++;
			}
		}
	
		if(value == "PIPE")
		{
			ToSCP = *itemElement->Attribute("ToSCP");
			FromSCP = *itemElement->Attribute("FromSCP");
		}

		if(value == "ReConnect")
    {
			std::string tmp = *itemElement->Attribute("rTime");
   		rTime = atol((char*)tmp.c_str());
			cout << "重连时间设定值： " << tmp << endl;
			if(rTime < 10) rTime = 10;
			if(rTime > 600) rTime = 600;
			cout << "重连时间实际值： " << rTime << endl;
     }

#ifdef TEST_CHANNEL		
		if(value == "Test")
		{
			TestHost = *itemElement->Attribute("Host");
			TestPort = *itemElement->Attribute("Port");
			TestStatus = *itemElement->Attribute("Status");
		}

		if(value == "Echo")
		{
			TestDHost = *itemElement->Attribute("Host");
			TestDPort = *itemElement->Attribute("Port");
			TestDStatus = *itemElement->Attribute("Status");
		}
#endif
		
loop:		itemElement = itemElement->NextSiblingElement();//itemElement->NextSiblingElement();
		if(itemElement == 0)
			break;
	}
#ifdef TEST
	cout << "parameters " << endl;

	for(int i = 0;i < TMAX * 2;i++)
	{
		MapAttr::iterator it;
		for(it = mapAttr[i].begin();it != mapAttr[i].end();it++)
		{
			ATTR attrs = (*it).second;
			cout << "TTT" << " " << (*it).first << " " <<
				attrs.name << attrs.value << attrs.filter << endl;
		}
	}

#endif
	return true;
}


void signal_handle(int signum)
{
	switch(signum)
	{
	case SIGINT:

#ifdef TEST_CHANNEL
		if(TestStatus == "A")
		{
			pthread_cancel(TestChannel::ptTestChannel);
			if(pTestChannel != NULL)
			{
				pTestChannel->Close();
				delete pTestChannel;
			}
			if(test != NULL)
				delete test;
		}
		
		if(TestDStatus == "A")
		{
			pthread_cancel(TestDown::ptSMG);
			if(pTestDChannel != NULL)
			{
				pTestDChannel->Close();
				delete pTestDChannel;
			}
			if(testD != NULL)
				delete testD;
		}
#endif
		cout << "得到Ctrl + C按键" << endl;
		clear();
		cout << endl;
		cout << "退出系统！ " << endl;
		exit(0);
		break;
	case SIGPIPE:
		cout << "对方关断连接，需要重新连接" << endl;
		pthread_mutex_lock(&g_lock);
		if(sig == "down")
		{
			cout << sig << tcpid << LINKS[tcpid].hostname 
				<< LINKS[tcpid].port << endl;

			CDownThread::m_pTCP[tcpid]->Close();
			CDownThread::m_pTCP[tcpid]->
			Connect((char*)LINKS[tcpid].hostname.c_str(),
							atol(LINKS[tcpid].port.c_str()));
			pthread_mutex_unlock(&g_lock);
			
			return;
		}
		if (sig == "up")
		{
			cout << sig << tcpid << LINKS[tcpid].hostname 
				<< LINKS[tcpid].port << endl;

			UpThread::m_pTCP[tcpid]->Close();
			UpThread::m_pTCP[tcpid]->
			Connect((char*)LINKS[tcpid].hostname.c_str(),
							atol(LINKS[tcpid].port.c_str()));
			pthread_mutex_unlock(&g_lock);
			return;
		}

#ifdef TEST_CHANNEL
		if(sig == "Test" && TestStatus == "A")
		{
			TestChannel::m_pTCP->Close();
			cout << "signal Catched@ " << TestHost << 
			":" << TestPort << endl;
			TestChannel::m_pTCP->
			Connect((char*)TestHost.c_str(),atol(TestPort.c_str()));
			pthread_mutex_unlock(&g_lock);	
		}

		if(sig == "TestD" && TestStatus == "A")
		{
			TestDown::m_pTCP->Close();
			cout << "signal Catched@ D " << TestDHost << 
			":" << TestDPort << endl;
			TestDown::m_pTCP->
			Connect((char*)TestDHost.c_str(),atol(TestDPort.c_str()));
			pthread_mutex_unlock(&g_lock);	
		}
#endif
		pthread_mutex_unlock(&g_lock);
		break;
	}

}


void init_daemon(void)
{
	int pid;
	int i;
	if(pid=fork())
		exit(0);
	else if(pid< 0)
		exit(1);
	setsid();
	if(pid=fork())
		exit(0);
	else if(pid< 0)
		exit(1);

	for(i=0;i< NOFILE;++i)
		close(i);
	umask(0);
  return;
}
