/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include<sys/types.h>
#include<sys/ipc.h>
#include<sys/shm.h>
#include<sys/sem.h>
#include<iostream.h>
#include<errno.h>
#include "common/SHMConsole.h"
#include "common/log.h"
#include <stdio.h>
#include <unistd.h>
#include<pthread.h>

#define _debug

bool WriteToFile(FILE* fp,COMZONE comzone);

struct tagState
{	
	int status;
	char* name;
}State[] = 
{
	{
		S_INIT,
		"初始状态"//;//Idle
	},
	{
		S_IDLE,// 
		"空闲"
	},
 	{
		S_BUSY,// /
		"运行中"
	},
	{
		S_ERROR,//
		"异常"
	}
};


void pr(string msg)
{
#ifdef _debug
	cout << msg.c_str() << endl;
#endif
}

void getlines(char * buffer)
{
	int i, ch;

	for( i = 0; (i < 80) &&  ((ch = getchar()) != EOF) 
                        && (ch != '\n'); i++ )
	buffer[i] = (char)ch;

	buffer[i] = '\0';

}

bool GetCmd(string &ff)
{
	int pos = ff.find_first_not_of(" ");
	ff = ff.substr(pos,ff.length() - pos);
	pos = ff.find_last_not_of(" ");
	ff = ff.substr(0,pos + 1);

	if(ff.length() < 4)
		return false;
	if(ff.substr(ff.length() - 4,4) != ".svc")
		return false;
	return true;
}
bool GetCmd1(string &ff)
{
 int pos = ff.find_first_not_of(" ");
 ff = ff.substr(pos,ff.length() - pos);
 pos = ff.find_last_not_of(" ");
 ff = ff.substr(0,pos + 1);

 if(ff.length() < 4)
 return false;
// if(ff.substr(ff.length() - 4,4) != ".svc")
// return false;
 return true;
}

static void usage() {
    string progname = "";

    cout << 
	    "使用方法 \n\n"
	    "\tload [servname]     - 启动一个 svc 服务\n\t\t\t\t 例如:load example.svc\n"
	    "\tunload [servname]   - 卸载一个 svc 服务\n\t\t\t\t 例如:unload example.svc\n"
	    "\tlist/ls/dir         - 显示系统当前运行的全部服务\n"
	    "\tinfo [servname]     - 显示给定服务当前的运行信息"
	    "\n\t\t\t\t例如XML文件名为exm.svc"
	    "\n\t\t\t\t相应的命令为:"
	    "\n\t\t\t\tinfo exm.svc\n"
	    "\tfile [filename]     - 把当前的运行的全部服务信息存入文件中\n"
	    "\tmonitor/mo          - 动态显示系统服务状态\n"
	    "\ts                   - 停止动态显示系统服务状态\n"
	    "\tedel [servname]     - 当smmain进程不存在时,强制清除某个服务\n"
	    "\tbye/exit            - 退出管理终端\n"
	    "\thelp/?              - 帮助\n"
		 << endl;

}

void LoadXML(string ff,CSHMConsole *pConsole);
void UnloadXML(string ff,CSHMConsole *pConsole);
void ListXML(CSHMConsole *pConsole);
void GetInfo(string ff,CSHMConsole *pConsole);
void GetAllInfo(string ff,CSHMConsole *pConsole);
void GetConsoleInfo(CSHMConsole *pConsole);
void EnforceDeleteXML(string ff,CSHMConsole *pConsole);

void* monitor(void *param);

main() 
{
	Log::log("sm","STARTED");
	
	int semid; 
	struct databuf *buf; 
	CSHMConsole *pConsole = new CSHMConsole;
/*	if(!pConsole->GetMem())
	{
		cout << "\tServer Control Wrong\n";
		exit(0);
	}
*/	
	
   char buffer[81];
   char command[] = {"SM Control>"};
  			pthread_t phd; 

	printf( command );
	while(true)
	{
		getlines(buffer);
		if(!strcmp(buffer,"exit") || !strcmp(buffer,"bye"))
		{
			Log::log("sm","EXIT");
			break;
		}
		else if(!strncmp(buffer,"edel ",5))
		{
			string ff("");
			ff.append(&buffer[5]);
			if(GetCmd(ff))
				EnforceDeleteXML(ff,pConsole);
			ff = buffer;
			 Log::log("sm",ff);
		}
		else if(!strncmp(buffer,"load ",5))
		{
			string ff("");
			ff.append(&buffer[5]);
			if(GetCmd(ff))
				LoadXML(ff,pConsole);
			else
				cout << "错误的文件名" <<endl;
			ff = buffer;
			 Log::log("sm",ff);
		}
		else if(!strncmp(buffer,"pnload ",7))
 		{
 			string ff("");
                        ff.append(&buffer[7]);
                        if(GetCmd1(ff))
                                UnloadXML(ff,pConsole);
                        else
                                cout << "错误的文件名" <<endl;
                }

		else if(!strncmp(buffer,"unload ",7))
		{
			string ff("");
			ff.append(&buffer[7]);
			if(GetCmd(ff))
				UnloadXML(ff,pConsole);
			else
				cout << "错误的文件名" <<endl;
			ff = buffer;
			 Log::log("sm",ff);
		}
		else if(!strncmp(buffer,"info ",5))
		{
			string ff("");
			ff.append(&buffer[5]);
			if(GetCmd(ff))
				GetInfo(ff,pConsole);
			else
				cout << "错误的文件名" <<endl;
		}
		else if(!strcmp(buffer,"list"))
		{
			ListXML(pConsole);
		}
		else if(!strcmp(buffer,"dir"))
		{
			ListXML(pConsole);
		}
		else if(!strcmp(buffer,"ls"))
		{
			ListXML(pConsole);
		}
		else if(!strncmp(buffer,"file ",5))
		{
			string ff("");
			ff.append(&buffer[5]);
			GetCmd(ff);
			GetAllInfo(ff,pConsole);

		}
		else if(!strcmp(buffer,"monitor") || !strcmp(buffer,"mo"))
		{
			pthread_create(&phd,NULL,monitor,(void*)pConsole); 
			//GetConsoleInfo(pConsole);
		}
		else if(!strcmp(buffer,"s"))
		{
		//	GetConsoleInfo(pConsole);
			pthread_cancel(phd);
		}
		
		else if(!strncmp(buffer,"?",1))
		{
			usage();
		}

		else if(!strncmp(buffer,"help",4))
		{
			usage();
		}
/*
		else
		{
			usage();
		}
*/		printf( command );
	}

//	pConsole->Remove_s();
	delete pConsole;
	cout << "\t##退出管理器!" <<endl;
} 

void LoadXML(string ff,CSHMConsole *pConsole)
{
	//string serv;
	if(!pConsole->LoadXMLService(ff))
	{
		cout << "系统加载服务失败" <<endl;
		
		return ;
	}

	cout//<< "\t服务名" 
		<< "\tsvr文件名" 
		<<	endl;
	cout<< "\t---------------------"
		<< endl;
	cout
		<< "\t" 
		<< ff
		<< endl;
	//
	bool bLoop = true;
	CmdFlag res;
	
	long times = 0;
	while(bLoop)
	{
		times++;
		pConsole->GetCmdResult(ff,res);
		if(res == C_SUCCESS)
		{
			cout<< "\t##加载新的服务成功!\n";
			return;
		}else if(res == C_FAIL)
		{
			cout<< "\t##加载新的服务失败!\n";
			pConsole->RestoreInfo(ff,false);//new add
			return;
		}
	//	cout << res<< endl ;
		usleep(100); //0.1s

		if(times > 600 ) //0.1 * 100 = 60 s
		{
			cout<< "\t##加载新的服务失败!\n";
			pConsole->RestoreInfo(ff,false);//new add
			return ;
		}
	}

	
}

void UnloadXML(string ff,CSHMConsole *pConsole)
{
	//string serv;
	if(!pConsole->UnloadXMLService(ff))
	{
		cout << "系统无此服务" <<endl;
		return ;
	}

	cout
		<< "\tsvc文件名" 
		<<	endl;
	cout<< "\t--------------"
		<< "-------"
		<< endl;
	cout<< "\t" 
		<< ff
		//<< "\t" 
		//<< serv
		<< endl;

	
	bool bLoop = true;
	CmdFlag res;
	

	long times = 0;
	while(bLoop)
	{
		times ++;
		pConsole->GetCmdResult(ff,res);
		if(res == C_SUCCESS)
		{
			cout<< "\t##卸载成功!\n";

      			if(!pConsole->Remove_s(ff))
      			{
				cout << "删除信号量出错：系统无此服务" <<endl;
				return ;
      			}

			return;
		}else if(res == C_FAIL)
		{
			cout<< "\t##卸载失败!\n";
			pConsole->RestoreInfo(ff,true);//new add
			return;
		}
		
		usleep(100); //0.1s
		if(times > 600 ) //0.1 * 100 = 60 s
		{
			cout<< "\t##卸载服务失败!\n";
			pConsole->RestoreInfo(ff,true);//new add
			pConsole->Empty(ff);
			return ;
		}
	}

}

void ListXML(CSHMConsole *pConsole)
{
	ServiceMap ser;
	if(!pConsole->ListServices(ser))
	{
		cout << "系统无法取得信息" <<endl;
		return ;
	}

	ServiceMap::iterator it;

	cout << "\t##当前所有的服务为:" <<endl;
	cout << "\tsvc文件名" <<endl;
	cout << "\t------------------------" <<endl;

	char name[COM_XMLFNAME_LEN + 1];
	for(it = ser.begin();it != ser.end();it ++)
	{
		memset(name,0,sizeof(name));
		memcpy(name,(*it).second->m_nCOmZone.sXMLFName,COM_XMLFNAME_LEN);
		cout
			<< "\t" << name 
		//	<<(*it).second->m_nCOmZone.sXMLFName 
			<< endl;
	}

	for(it = ser.begin();it != ser.end();it ++)
	{
		delete (*it).second;
	}
	ser.clear();
}
string gettime(long dt)
{
	char mm[30];
	memset(mm,0,sizeof(mm));

	tm *tt = localtime(&dt);
	sprintf(mm,"%04d%02d%02d %02d:%02d:%02d",
		tt->tm_year + 1900 ,tt->tm_mon + 1,tt->tm_mday,
		tt->tm_hour,tt->tm_min,tt->tm_sec);
	
	std::string ff ;
	ff = mm;
	return ff;
}

void GetInfo(string ff,CSHMConsole *pConsole)
{
	COMZONE comzone;

	if(!pConsole->CertainServiceInfo(ff,comzone))
	{
		cout << "系统无此服务" <<endl;
		cout << "正确使用命令方法"<<endl;
		cout << "\tinfo svc文件名"<<endl;
		cout << "\t例如svc文件名为exm.svc"<<endl;
		cout << "\t相应的命令为:"<<endl;
		cout << "\tinfo exm.svc"<<endl;
		return ;
	}

	cout<< "\t\t服务状态详细信息\n" <<endl;

	cout
		<< "\tsvc文件名" 
		<<	endl;
	cout<< "\t--------------"
		<< "--------------"
		<< endl;
	cout<< "\t" 
		<< comzone.sXMLFName
		<< endl;

	//cout << "  Value: " << comzone.state << endl;

	cout
		<<"\t\t服务别名          :"<<comzone.sServiceName<<endl;
	cout 
		<<"\t\t服务状态          :"<<State[comzone.state].name <<endl;
	cout 
		<<"\t\t有效处理请求次数  :"<<comzone.tmsHandled<<endl;
	cout
		<<"\t\t请求超时次数      :"<<comzone.tmsRejTimeover<<endl;
	cout
		<<"\t\t请求拒绝次数      :"<<comzone.tmsRejOther<<endl;
	cout
		<<"\t\t服务开始时间      :"<<
		gettime(comzone.timeServiceStart)<<endl;
	cout
		<<"\t\t心跳次数          :"<<comzone.heartbeat<<endl;

}


void GetAllInfo(string ff,CSHMConsole *pConsole)
{
	FILE *fp = fopen((char*)ff.c_str(),"a+");
	ServiceMap ser;
	if(!pConsole->ListServices(ser))
	{
		cout << "系统无法取得信息" <<endl;
		return ;
	}

	ServiceMap::iterator it;

	string tips;
	tips = "\t##当前所有的服务为:\n";

	cout <<  tips ;//<<endl;
	fwrite(tips.c_str(),sizeof(char),tips.length(),fp);
	
	for(it = ser.begin();it != ser.end();it ++)
	{
		WriteToFile(fp,(*it).second->m_nCOmZone);
	}

	fclose(fp);

	for(it = ser.begin();it != ser.end();it ++)
	{
		delete (*it).second;
	}
	ser.clear();
}

bool WriteToFile(FILE* fp,COMZONE comzone)
{
	char tmp[1024];
	memset(tmp,0,1024);
	sprintf(tmp,"\t\t服务状态详细信息\n"
				"\tsvc文件名\n" 
				"\t--------------"
				"--------------\n"
				"\t%s\n",comzone.sXMLFName);
	cout << tmp;
	fwrite(tmp,1,strlen(tmp),fp);

	
//--1	
	memset(tmp,0,1024);
	sprintf(tmp,"\t\t服务别名          :%s\n",comzone.sServiceName);
	cout <<tmp;
	fwrite(tmp,1,strlen(tmp),fp);

//---2
	memset(tmp,0,1024);
	sprintf(tmp,"\t\t服务状态          :%s\n",State[comzone.state].name);
	cout <<tmp;
	fwrite(tmp,1,strlen(tmp),fp);
	
//--3
	memset(tmp,0,sizeof(tmp));
	sprintf(tmp,"\t\t有效处理请求次数  :%d\n",comzone.tmsHandled);
	cout <<tmp;
	fwrite(tmp,1,strlen(tmp),fp);

//4	
	memset(tmp,0,sizeof(tmp));
	sprintf(tmp,"\t\t请求超时次数      :%d\n",comzone.tmsRejTimeover);
	cout <<tmp;
	fwrite(tmp,1,strlen(tmp),fp);
//5
	memset(tmp,0,sizeof(tmp));
	sprintf(tmp,"\t\t请求拒绝次数      :%d\n",comzone.tmsRejOther);
	cout <<tmp;
	fwrite(tmp,1,strlen(tmp),fp);

//6
	memset(tmp,0,sizeof(tmp));
	string dt = gettime(comzone.timeServiceStart);
	sprintf(tmp,"\t\t服务开始时间      :%s\n",dt.c_str());
		//comzone.timeServiceStart);
//	memcpy(tmp,dt.c_str(),dt.length());
	cout <<tmp;
	fwrite(tmp,1,strlen(tmp),fp);
//7
	memset(tmp,0,sizeof(tmp));
	sprintf(tmp,"\t\t心跳次数          :%d\n",comzone.heartbeat);
	cout <<tmp;
	fwrite(tmp,1,strlen(tmp),fp);
//8
	memset(tmp,0,sizeof(tmp));
//	sprintf(tmp,"\t\t正在执行的SME编号 :%d\n",comzone.smeid);
//	cout <<tmp;
//	fwrite(tmp,1,strlen(tmp),fp);
//9
	memset(tmp,0,sizeof(tmp));
//	sprintf(tmp,"\t\t正在执行的SMP编号 :%d\n",comzone.smpid);
//	cout <<tmp;
//	fwrite(tmp,1,strlen(tmp),fp);
	return true;	
}




bool WriteToScreen(COMZONE comzone)
{
	char tmp[1024];
	memset(tmp,0,1024);

	sprintf(tmp,"--------------------------------------"
				"--------------------------------------\n"
				"svc文件名		  (%s)",comzone.sXMLFName);
	cout << tmp;
//	fwrite(tmp,1,strlen(tmp),fp);

	
//--1	
	memset(tmp,0,1024);
	sprintf(tmp,"\t服务别名          :%s",comzone.sServiceName);
	cout <<tmp;
	cout << endl;
//	fwrite(tmp,1,strlen(tmp),fp);

//---2
	memset(tmp,0,1024);
	sprintf(tmp,"服务状态          :%d",State[comzone.state].name);
	cout <<tmp ;

//	fwrite(tmp,1,strlen(tmp),fp);
	
//--3
	memset(tmp,0,sizeof(tmp));
	sprintf(tmp,"\t有效处理请求次数  :%d",comzone.tmsHandled);
	cout <<tmp;
//	fwrite(tmp,1,strlen(tmp),fp);

//4	
	memset(tmp,0,sizeof(tmp));
	sprintf(tmp,"\t请求超时次数      :%d",comzone.tmsRejTimeover);
	cout <<tmp;
	cout << endl;

//	fwrite(tmp,1,strlen(tmp),fp);
//5
	memset(tmp,0,sizeof(tmp));
	sprintf(tmp,"请求拒绝次数      :%d",comzone.tmsRejOther);
	cout <<tmp;
//	fwrite(tmp,1,strlen(tmp),fp);

//6
	memset(tmp,0,sizeof(tmp));
	string fff = gettime(comzone.timeServiceStart);
	sprintf(tmp,"\t服务开始时间      :%s",fff.c_str());
	cout <<tmp;

//	fwrite(tmp,1,strlen(tmp),fp);
//7
	memset(tmp,0,sizeof(tmp));
	sprintf(tmp,"\t心跳次数          :%d",comzone.heartbeat);
	cout <<tmp;
	cout << endl;
//	fwrite(tmp,1,strlen(tmp),fp);
//8
	memset(tmp,0,sizeof(tmp));
//	sprintf(tmp,"\t\t正在执行的SME编号 :%d\n",comzone.smeid);
//	cout <<tmp;
	
//	fwrite(tmp,1,strlen(tmp),fp);
//9
	memset(tmp,0,sizeof(tmp));
//	sprintf(tmp,"\t\t正在执行的SMP编号 :%d\n",comzone.smpid);
//	cout <<tmp;
//	fwrite(tmp,1,strlen(tmp),fp);

//	cout << endl;
	return true;	
}




void GetConsoleInfo(CSHMConsole *pConsole)
{
	ServiceMap ser;
	if(!pConsole->ListServices(ser))
	{
		cout << "系统无法取得信息" <<endl;
		return ;
	}

	ServiceMap::iterator it;

	string tips;
	tips = "\t##当前所有的服务为:\n";

	cout <<  tips ;//<<endl;
//	fwrite(tips.c_str(),sizeof(char),tips.length(),fp);
	
	for(it = ser.begin();it != ser.end();it ++)
	{
		WriteToScreen((*it).second->m_nCOmZone);
	}

//	fclose(fp);

	for(it = ser.begin();it != ser.end();it ++)
	{
		delete (*it).second;
	}
	ser.clear();
  
//	char command[] = {"SM Control>"};
//	cout << "\n" << command ;//<< endl;
	cout << "----->按s并且回车可以终止动态显示系统服务状态" <<endl;
}

void* monitor(void *param)
{
	CSHMConsole *pConsole = (CSHMConsole *)param;
   char command[] = {"SM Control>"};

    while(1)
	{
		GetConsoleInfo(pConsole);
	//	cout << "\n" << command << endl;

		for(int i = 0 ;i < 100;i++)
 	      usleep(1000); 
    }
}
////


void EnforceDeleteXML(string ff,CSHMConsole *pConsole)
{
	//string serv;
	if(!pConsole->enforceClear(ff))
	{
		cout << "\t##系统强制删除服务[" << ff<< "]失败" <<endl;
		return ;
	}

	cout << "\t##系统强制删除服务[" << ff<< "]成功" <<endl;
}

