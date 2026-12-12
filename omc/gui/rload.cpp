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
#include "../console/common/SHMConsole.h"
#include <stdio.h>
#include <unistd.h>
#include<pthread.h>
#include<string>
#include <dirent.h>

#define __debug_time__

#define M_STATUS 0x01
#define M_USER_ADD 0x02
#define M_USER_DEL 0x03
#define M_USER_MOD 0x04
#define M_USER_LIST 0x05
#define M_FILE_DOWN 0x06
#define M_FILE_UP 0x07
#define M_LOAD_SERV 0x08
#define M_UNLOAD_SERV 0x09

#include "server.h"
#include "um.h"


//#define  SERVICE_PATH1 "/home/devp/smmid/svc"
extern string SERVICE_PATH1;//("/home/devp/smmid/svc");
//char SERVICE_PATH1[1024] = {"/home/devp/smmid/svc"};

extern bool loadUsers(string &userlist);
extern bool add(string name,string passwd);
extern bool upd(string name,string passwd);
extern bool del(string name);
//extern bool getfiles(string dirname,string &fList);

extern bool WriteACK(int sd,char err,char type,char* msg,long length);

//extern bool WriteWrong(int sd,char* msg);

bool System(int sd,char* buffer)
{
	string ff = "";
	ff.append(&buffer[1]);
	
 	string inp = ff,res;
 	long ii = 0;
 	string name,pass;
        //inp = inp.substr(6,inp.length() - 6);
 while(1)
 {
        int pos = inp.find("*/|");
        if(pos < 0)
                break;
        res = inp.substr(0,pos);

        if( ii == 0) name = res;
        if( ii >= 1) 
	{
		pass = res;
        	break;
	}
	ii ++;
        inp = inp.substr(pos + 3,inp.length() - pos - 3);
 }
	//cout << name << " " << pass << endl;

	char *origin = get_current_dir_name();
	chdir(name.c_str());
	system("pwd");
	//system(pass.c_str());
	execve(pass.c_str(),0,0);
	chdir(origin);
	free(origin);

 	WriteACK(sd,'C',M_USER_MOD,ff.c_str(),ff.length() + 1);
	return true;
}
bool ModUser(int sd,string buf)
{
 string inp = buf,res;
 long ii = 0;
 string name,pass;
	inp = inp.substr(6,inp.length() - 6);
 while(1)
 {
 	int pos = inp.find_first_of("*/|");
 	if(pos < 0)
 		break;
 	res = inp.substr(0,pos);

 	if( ii == 0) name = res;
 	if( ii == 1) pass = res;
 	if( ii >= 2) break;ii ++;
	inp = inp.substr(pos + 3,inp.length() - pos - 3);
 }
       char gg[20];
        memset(gg,0,sizeof(gg));
	string nil("");
        if(name == nil)goto ll;
        if(pass == nil)goto ll;
        if(upd(name,pass))
        {
                memcpy(gg,"正确修改该用户！",strlen("正确增加新用户!"));
                WriteACK(sd,'C',M_USER_MOD,gg,strlen(gg) + 1);
                return true;
        }

ll:     memcpy(gg,"修改该用户失败！",strlen("正确增加新用户!"));;
        WriteACK(sd,'C',M_USER_MOD,gg,strlen(gg) + 1);

        return false;
}

bool DelUser(int sd,string buf)
{
 string inp = buf;
 string name,passwd;
 inp = inp.substr(6,inp.length() -6);
 
name = inp;
 char gg[20];
 memset(gg,0,sizeof(gg));
 if(name == "")goto ll;
 cout << "!Get Delete User Name is :" << name << endl;
 if(del(name))
 {
	 memcpy(gg,"删除该用户成功！",strlen("正确增加新用户!"));
 	WriteACK(sd,'C',M_USER_DEL,gg,strlen(gg) + 1);
 	return true;
 }

ll:     memcpy(gg,"删除该用户失败！",strlen("正确增加新用户!"));;
        WriteACK(sd,'C',M_USER_DEL,gg,strlen(gg) + 1);

        return false;

}



bool AddUser(int sd,string buf)
{
	string inp = buf;
	string res;
	long ii = 0;
	string name,pass;

	inp = inp.substr(6,inp.length() - 6);
	while(1)
	{
    		int pos = inp.find_first_of("*/|");
    		if(pos < 0)	break;
    		res = inp.substr(0,pos);
		if( ii == 0)name = res;
		if( ii == 1)pass = res;
		if( ii >= 2)break;ii ++;
    		inp = inp.substr(pos + 3,inp.length() - pos - 3);
  	}


	char gg[20];
	memset(gg,0,sizeof(gg));
	string nil("");
	if(name == nil)
		goto ll;
	if(pass == nil)
		 goto ll;

	cout << "WRITE" << name << "     " << pass << endl;
	if(add(name,pass))
	{
		memcpy(gg,"正确增加新用户！",strlen("正确增加新用户!"));
        	WriteACK(sd,'C',M_USER_ADD,gg,strlen(gg) + 1);
		return true;
	}
	
ll:	memcpy(gg,"增加新用户失败！",strlen("正确增加新用户!"));;
        WriteACK(sd,'C',M_USER_ADD,gg,strlen(gg) + 1);
	
	return false;
	
}

bool GetUsers(int sd)
{
	string userlist;
	loadUsers(userlist);

	long len = userlist.length();

	char* users = new char[len + 1];
	memset(users,0,len + 1);
	users[len]= 'C';
	memcpy(users,(char*)userlist.c_str(),userlist.length());
        WriteACK(sd,'C',M_USER_LIST,users,len + 1);
	delete []users;

	return true;
}
bool GetFile(int sd,char* buffer,long buflen)
{
//	cout << "--------------Get Files------------" << endl;
//	cout << buffer << " " << buflen << endl;
	char fName[256];
	memset(fName,0,sizeof(fName));
	memcpy(fName,&buffer[6],buflen - 6);
//	cout << fName << endl;
	string fullFName(fName);//(SERVICE_PATH1);
	//fullFName = fullFName + "/";
	//fullFName = fullFName + fName;
//	cout << fullFName << endl;

	FILE *fp = fopen(fullFName.c_str(),"r");
 //       cout << "Open file Name is : " << fullFName << endl;
	long nlen;
	fseek( fp, 0, SEEK_END );
	long length = ftell( fp );
	fseek( fp, 0, SEEK_SET );
	fclose(fp);

	fp = fopen(fullFName.c_str(),"r");	
	long max_len = length + 4;
//	cout << "Read File Length = " << max_len << endl;
	char* buf = new char[max_len];
	memset(buf,0,max_len);
        int m,r;
	m = length / 1024;
	r = length % 1024;
	for(int jj = 0;jj < m ;jj ++)
		fread(&buf[4 + jj * 1024],1,1024,fp);
	if( r!= 0)
		fread(&buf[4 + m * 1024],1,r,fp);
        fclose(fp);

	nlen = htonl(length);
	memcpy(&buf[0],&nlen,4);
        WriteACK(sd,'C',M_FILE_DOWN,buf,max_len);

        delete []buf;
        return true;
}

bool AddFile(int sd,char* buffer,long buflen)
{
	cout << "Enter AddFile" << endl;
	long lfNameLen;
	memcpy(&lfNameLen,&buffer[6],sizeof(long));
	lfNameLen = ntohl(lfNameLen);
	
	char* fName = new char[lfNameLen + 1];
	memset(fName,0,lfNameLen+1);
	memcpy(fName,&buffer[10],lfNameLen);
	long lGetLen;
	memcpy(&lGetLen,&buffer[10 + lfNameLen],4);
	lGetLen = ntohl(lGetLen);

//	cout << "GET FILE LENGTH=" << lGetLen << endl;

	long lFileLen = buflen -10 - lfNameLen - 4;	

	string fullFName(fName);//SERVICE_PATH1);
//	cout << "FName = " << fName << endl;

//	fullFName = fullFName + "/";
//	fullFName = fullFName + fName;

//	fullFName = fName;

//	cout << "==============================" << endl;
//        for(int i=0;i<buflen;i++)
//		cout << buffer[i];
//	cout << endl;	

	FILE* fp = fopen(fullFName.c_str(),"wb");


//	cout << "--->Get File Data Len is " << lFileLen << endl;
	fwrite(&buffer[10 + lfNameLen + 4],1,lFileLen,fp);
	fclose(fp);
	char gg[20] = {"接收文件正确！"};
   	WriteACK(sd,'C',M_FILE_UP,gg,strlen(gg) + 1);
//	cout << gg << endl;
	delete []fName;
	return true;
}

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

bool LoadXML(int sd,string ff,CSHMConsole *pConsole);
bool UnloadXML(int sd,string ff,CSHMConsole *pConsole);
bool GetInfo(int sd,string ff,CSHMConsole *pConsole);
bool GetConsoleInfo(int sd,CSHMConsole *pConsole);
bool EnforceDeleteXML(int sd,string ff,CSHMConsole *pConsole);
bool GetStatus(int sd,string ff,CSHMConsole *pConsole);

bool GetLOGIN(int sd,char* buffer,string& path,string &dir1,string &dir2)
{
	string inp = buffer;
 	string res;
 	long ii = 0;
 	string name,pass;

 	//inp = inp.substr(6,inp.length() - 6);

	//cout <<"Get Input String is : " <<  inp << endl;

 	while(1)
 	{
 		int pos =inp.find("*/|"); //inp.find_first_of("*/|");
 		if(pos < 0)     break;
 		res = inp.substr(0,pos);
		//cout << "pos = " << pos << " inp " << inp << endl;
//		cout << "times : " << ii << " data: " << res << endl;
 		if( ii == 0)path = res;
 		if( ii == 1)dir1 = res;
 		if( ii >= 2)
		{
			dir2 = res;
			break;
		}
		ii ++;
 		inp = inp.substr(pos + 3,inp.length() - pos - 3);
 	}


	return true;
}

bool GetXMLINI(int sd,string ff,CSHMConsole *pConsole);

#undef _TUI
#ifdef _TUI
void* monitor(void *param);
bool ListXML(CSHMConsole *pConsole);
bool GetAllInfo(string ff,CSHMConsole *pConsole);
#endif
#ifdef _TUI
main() 
#else
bool getResponse(int sd,char * buffer,long buflen)
#endif
{ 
//	cout << "==== buflen ==== " << buflen << endl;
//	LoadXML(SERVICE_PATH1);
	int semid; 
	struct databuf *buf; 
	CSHMConsole *pConsole = new CSHMConsole;
 // char buffer[81];
	bool bFlag = false;

#ifdef _TUI
  char command[] = {"SM Control>"};
	pthread_t phd; 
	printf( command );
	while(true)
#endif
	{
	//	getlines(buffer);
#ifdef _TUI
		if(!strcmp(buffer,"exit") || !strcmp(buffer,"bye"))
		{
			break;
		}
		else 
#endif 
		if(!strncmp(buffer,"FILES",5))
		{
			string ff("");
			ff.append(&buffer[5]);
			GetXMLINI(sd,ff,pConsole);
			delete pConsole;
			return true;
		}

		if(!strncmp(buffer,"P",1))
		{
			System(sd,buffer);
			delete pConsole;
			return true;
		}		
		if(!strncmp(buffer,"edel ",5))
		{
			string ff("");
			ff.append(&buffer[5]);
			if(GetCmd(ff))
			{
				bFlag = EnforceDeleteXML(sd,ff,pConsole);
				delete pConsole;
				return bFlag;
			}

		}
		else if(!strncmp(buffer,"load ",5))
		{
			string ff("");
			ff.append(&buffer[5]);
			if(GetCmd(ff))
			{
				bFlag = LoadXML(sd,ff,pConsole);
				delete pConsole;
				return bFlag;

			}
			//else
			//	cout << "错误的文件名" <<endl;
		}
		else if(!strncmp(buffer,"unload ",7))
		{
			string ff("");
			ff.append(&buffer[7]);
			if(GetCmd(ff)){
				 UnloadXML(sd,ff,pConsole);
				bFlag = EnforceDeleteXML(sd,ff,pConsole);
				delete pConsole;
				return bFlag;

				}
		}
		else if(!strncmp(buffer,"stat",4))
		{
			string ff("");
			ff.append(&buffer[5]);

			bFlag = GetStatus(sd,ff,pConsole);
			delete pConsole;
			return bFlag;

		}
		else if(!strncmp(buffer,"users",5))
                {
                      //  string ff("");
                      //  ff.append(&buffer[5]);
                        bFlag = GetUsers(sd);
			delete pConsole;
			return bFlag;

                }
		else if(!strncmp(buffer,"auser ",6))
		{
			string ff("");
			ff.append(buffer);
			cout << "得到的信息是:" << ff << endl;
			bFlag = AddUser(sd,ff);
			delete pConsole;
			return bFlag;

		}
		else if(!strncmp(buffer,"duser ",6))
		{
			string ff("");
			ff.append(buffer);
			bFlag = DelUser(sd,ff);
			delete pConsole;
			return bFlag;

		}
		else if(!strncmp(buffer,"muser ",6))
		{
			string ff("");
			ff.append(buffer);
			bFlag = ModUser(sd,ff);
			delete pConsole;
			return bFlag;

		}
		else if(!strncmp(buffer,"x",1))
		{
//			cout << "--get Data Len is " << buflen << endl;

			bFlag = AddFile(sd,buffer,buflen);
			delete pConsole;
			return bFlag;

		}
	        else if(!strncmp(buffer,"wload ",6))
		{
			bFlag = GetFile(sd,buffer,buflen);
			delete pConsole;
			return bFlag;

		}	
/*		else if(!strncmp(buffer,"info ",5))
		{
			string ff("");
			ff.append(&buffer[5]);
			if(GetCmd(ff))
				return GetInfo(sd,ff,pConsole);
			//else
			//	cout << "错误的文件名" <<endl;
		}
		*/
#ifdef _TUI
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


		else
		{
			usage();
		}
		printf( command );
#endif
	}

	delete pConsole;
} 
bool LoadXML(int sd,string ff,CSHMConsole *pConsole)
{
	if(!pConsole->LoadXMLService(ff))
	{
		cout << "系统加载服务失败" <<endl;
	//	WriteWrong(sd,"系统加载服务失败");
	 WriteACK(sd,'E',M_LOAD_SERV,"##加载新的服务失败!",
                                strlen("##加载新的服务成功!"));
	return false;
	}

	cout<< "\tsvr文件名"<<	endl;
	cout<< "\t---------------------"<< endl;
	cout<< "\t" << ff<< endl;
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
			WriteACK(sd,'C',M_LOAD_SERV,"##加载新的服务成功!",
				strlen("##加载新的服务成功!"));
			return true;
		}else if(res == C_FAIL)
		{
			cout<< "\t##加载新的服务失败!\n";
			pConsole->RestoreInfo(ff,false);//new add
			//WriteWrong(sd,"##加载新的服务失败!");
			WriteACK(sd,'E',M_LOAD_SERV,"##加载新的服务失败!",
				strlen("##加载新的服务成功!"));
			
			return false;
		}
	//	cout << res<< endl ;
		usleep(100); //0.1s

		if(times > 600 ) //0.1 * 100 = 60 s
		{
			cout<< "\t##加载新的服务失败!\n";
			pConsole->RestoreInfo(ff,false);//new add
		//	WriteWrong(sd,"##加载新的服务失败!");
 WriteACK(sd,'E',M_LOAD_SERV,"##加载新的服务失败!",
                                strlen("##加载新的服务成功!"));

			return false;
		}
	}

	
}

bool UnloadXML(int sd,string ff,CSHMConsole *pConsole)
{
	if(!pConsole->UnloadXMLService(ff))
	{
		cout << "系统无此服务" <<endl;
//			WriteWrong(sd,"##系统无此服务!");
 WriteACK(sd,'E',M_LOAD_SERV,"##系统无此服务!",
                                strlen("##系统无此服务!"));

			return false;
	}

	cout	<< "\tsvc文件名" <<	endl;
	cout<< "\t---------------------"	<< endl;
	cout<< "\t" << ff	<< endl;

	bool bLoop = true;
	CmdFlag res;
	
	long times = 0;
	while(bLoop)
	{
		pConsole->GetCmdResult(ff,res);
		if(res == C_SUCCESS)
		{
			cout<< "\t##卸载成功!\n";




  		if(!pConsole->Remove_s(ff))
  		{
				cout << "删除信号量出错：系统无此服务" <<endl;
				//WriteWrong(sd,"##删除信号量出错：系统无此服务");
				WriteACK(sd,'E',M_UNLOAD_SERV,"##删除信号量出错：系统无此服务!",strlen("##删除信号量出错：系统无此服务"));

				return false;
  		}
			WriteACK(sd,'C',M_UNLOAD_SERV,"##卸载成功!",strlen("##卸载成功!"));

			return true;
		}else if(res == C_FAIL)
		{
			cout<< "\t##卸载失败!\n";
//			WriteWrong(sd,"\t##卸载失败!\n");
			WriteACK(sd,'E',M_UNLOAD_SERV,"##卸载失败!",strlen("##卸载成功!"));
			pConsole->RestoreInfo(ff,true);//new add
			return false;
		}
		
		usleep(100); //0.1s
		if(times > 600 ) //0.1 * 100 = 60 s
		{
			cout<< "\t##卸载服务失败!\n";
			pConsole->RestoreInfo(ff,true);//new add
			pConsole->Empty(ff);
			//WriteWrong(sd,"\t##卸载失败!\n");
			WriteACK(sd,'E',M_UNLOAD_SERV,"##卸载失败!",strlen("##卸载成功!"));
			return false;
		}
	}

}

bool ListXML(int sd,CSHMConsole *pConsole)
{
	ServiceMap ser;
	if(!pConsole->ListServices(ser))
	{
		cout << "系统无法取得信息" <<endl;
		return false;
	}

	ServiceMap::iterator it;

	cout << "\t##当前所有的服务为:" <<endl;
	cout << "\tsvc文件名" <<endl;
	cout << "\t------------------------" <<endl;

	for(it = ser.begin();it != ser.end();it ++)
	{
		cout<< "\t"<<(*it).second->m_nCOmZone.sXMLFName << endl;
	}

	for(it = ser.begin();it != ser.end();it ++)
	{
		delete (*it).second;
	}
	ser.clear();

	return true;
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

bool GetInfo(int sd,string ff,CSHMConsole *pConsole)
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
		return false;
	}

	cout<< "\t\t服务状态详细信息\n" <<endl;

	cout<< "\tsvc文件名" <<	endl;
	cout<< "\t----------------------------"<< endl;
	cout<< "\t"<< comzone.sXMLFName	<< endl;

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
	return true;
}


bool GetAllInfo(string ff,CSHMConsole *pConsole)
{
	FILE *fp = fopen((char*)ff.c_str(),"a+");
	ServiceMap ser;
	if(!pConsole->ListServices(ser))
	{
		cout << "系统无法取得信息" <<endl;
		return false;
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
	return true;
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




bool GetConsoleInfo(int sd,CSHMConsole *pConsole)
{
	ServiceMap ser;
	if(!pConsole->ListServices(ser))
	{
		cout << "系统无法取得信息" <<endl;
		return false;
	}

	ServiceMap::iterator it;

	string tips;
	tips = "\t##当前所有的服务为:\n";

	cout <<  tips ;
	
	for(it = ser.begin();it != ser.end();it ++)
	{
		WriteToScreen((*it).second->m_nCOmZone);
	}

	for(it = ser.begin();it != ser.end();it ++)
	{
		delete (*it).second;
	}
	ser.clear();
  
	cout << "----->按s并且回车可以终止动态显示系统服务状态" <<endl;
	return true;
}

#ifdef _TUI
void* monitor(void *param)
{
	CSHMConsole *pConsole = (CSHMConsole *)param;
   char command[] = {"SM Control>"};

  while(1)
	{
		GetConsoleInfo(pConsole);
		for(int i = 0 ;i < 100;i++)
 	      usleep(1000); 
    }
}
#endif

bool EnforceDeleteXML(int sd,string ff,CSHMConsole *pConsole)
{
	
	if(!pConsole->enforceClear(ff))
	{
		cout << "\t##系统强制删除服务[" << ff<< "]失败" <<endl;
		return false;
	}

	cout << "\t##系统强制删除服务[" << ff<< "]成功" <<endl;
	return true;
}
#define __NET_TRANS__

typedef struct tagINFO
{
	char sServiceName[COM_SERVNAME_LEN];  //服务名
	char sXMLFName[COM_XMLFNAME_LEN];     //启动该项服务对应XML文件名
  ServiceState state;
	long         tmsHandled;        //处理请求服务的总次数
  long         tmsRejTimeover;    //服务超时放弃处理的总次数
  long         tmsRejOther;       //其他原因放弃处理的总次数

#ifndef __NET_TRANS__
  long         timeServiceStart;  //服务开始时间
#else
  char		timeServiceStart[20];
#endif

  long         heartbeat  ;        //心跳. 不定时变动.
}XINFO;


	
bool WritePeer(int sd,COMZONE comzone,XINFO& xinfo)
{
	memcpy(&xinfo.sServiceName,&comzone.sServiceName,sizeof(xinfo.sServiceName));
	memcpy(&xinfo.sXMLFName,&comzone.sXMLFName,sizeof(xinfo.sXMLFName));
	memcpy(&xinfo.state,&comzone.state,sizeof(xinfo.state));
	xinfo.state = (ServiceState)htonl((long)xinfo.state);
	
	memcpy(&xinfo.tmsHandled,&comzone.tmsHandled,sizeof(xinfo.tmsHandled));
	xinfo.tmsHandled = htonl(xinfo.tmsHandled);

	memcpy(&xinfo.tmsRejTimeover,&comzone.tmsRejTimeover,sizeof(xinfo.tmsRejTimeover));

	xinfo.tmsRejTimeover = htonl(xinfo.tmsRejTimeover);

	memcpy(&xinfo.tmsRejOther,&comzone.tmsRejOther,sizeof(xinfo.tmsRejOther));
	xinfo.tmsRejOther = htonl(xinfo.tmsRejOther);
#ifndef __NET_TRANS__
	memcpy(&xinfo.timeServiceStart,&comzone.timeServiceStart,
		sizeof(xinfo.timeServiceStart));

#ifdef __debug_time__
	cout << "Service Start time:" << xinfo.timeServiceStart << endl;
	cout <<	gettime(xinfo.timeServiceStart) << endl;

#endif

	xinfo.timeServiceStart = htonl(xinfo.timeServiceStart);
#else
	long pp = comzone.timeServiceStart;
	tm * tt = localtime(&pp);
	memset(xinfo.timeServiceStart,0,sizeof(xinfo.timeServiceStart));
	sprintf(xinfo.timeServiceStart,
	"%04d-%02d-%02d %02d:%02d:%02d",
	tt->tm_year + 1900 ,tt->tm_mon + 1,tt->tm_mday,
		tt->tm_hour,tt->tm_min,tt->tm_sec);

#endif
	memcpy(&xinfo.heartbeat,&comzone.heartbeat,sizeof(xinfo.heartbeat));
	xinfo.heartbeat = htonl(xinfo.heartbeat);

	return true;	
}



bool getfiles(string dirname,string &fList)
{
	fList = "";
#undef __ORIGIN_FILE__
#ifdef __ORIGIN_FILE__	
	int num_entries, i;
	struct dirent **namelist, **list;
	if ((num_entries = 
		scandir(dirname.c_str(), &namelist, NULL, alphasort)) < 0) 
	{
		perror("scandir");
	}
	else
	{
		for (i=0, list=namelist; i<num_entries; i++) 
		{
			int len = strlen((*list)->d_name);
			if(!strncmp(&(*list)->d_name[len-4],".svc",4))
 			{
 				fList = fList + (*list)->d_name;
 				fList = fList + "*/|";
				
 			}
                	free(*list);
                	*list++;
        	}
		free(namelist);
		//cout << fList << endl;
	}
#else
        DIR* dirp;
        struct dirent* direntp;
        dirp = opendir( dirname.c_str() );
        if( dirp != NULL )
        {
                for(;;)
                {
                        direntp = readdir( dirp );
                        if( direntp == NULL ) break;
                        int len = strlen(direntp->d_name);
                        if(!strncmp(&direntp->d_name[len-4],".svc",4))
                        {
                                fList = fList + direntp->d_name;
                                fList = fList + "*/|";
                        }
                }
                closedir( dirp );
                free(direntp);
        }
	else
	{
		perror("opendir");
	}
#endif
}
 

bool GetStatus(int sd,string ff,CSHMConsole *pConsole)
{
	cout << "Enter Status " << endl;

	ServiceMap ser;
	if(!pConsole->ListServices(ser))
	{
		cout << "系统无法取得信息" <<endl;
//		WriteWrong(sd,"系统无法取得信息");
	        WriteACK(sd,'E',M_STATUS,"无法取得信息",12);


		return false;
	}

	ServiceMap::iterator it;

	string tips;
	tips = "\t##当前所有的服务为:\n";

	cout <<  tips ;//<<endl;
	
	string dir_name(SERVICE_PATH1);  
	string fList;     
	getfiles(dir_name,fList);

	
	int max = ser.size();
	int size = sizeof(XINFO) * max;
	long tot_size = size + 1 + fList.length() + sizeof(long) * 2;
	cout << "tot(" << tot_size 
		<< ") size(" << size 
		<< ")files(" << fList.length() << endl;

	char *buffer = new char[tot_size];
	memset(buffer,0,tot_size);

	long len1 = htonl(max);

#define LONGLEN sizeof(long)

	memcpy(buffer,&len1,LONGLEN);
	
	buffer[tot_size - 1] = 'C';

	int i = 0;
	for(it = ser.begin();it != ser.end();it ++,i++)
	{
		XINFO xinfo;
		WritePeer(sd,(*it).second->m_nCOmZone,xinfo);
		memcpy(&buffer[i*sizeof(XINFO) + LONGLEN],&xinfo,sizeof(xinfo));
	}

	for(it = ser.begin();it != ser.end();it ++)
	{
		delete (*it).second;
	}
	ser.clear();

	long len2 = fList.length();
	len2 = htonl(len2);

	memcpy(&buffer[size + LONGLEN],&len2,LONGLEN);
	memcpy(&buffer[size + LONGLEN *2],fList.c_str(),fList.length());

//	WriteACK(sd,'C',buffer,tot_size);
	WriteACK(sd,'C',M_STATUS,buffer,tot_size);

	delete []buffer;

	return true;
}


bool Mgetfiles(string path,string dirname,string dirname2,string &fList)
{
	fList = "";
  	DIR* dirp;
  	struct dirent* direntp;
//----------------- 1 --------------------------	
	if(dirname != "")
	{

		dirp = opendir( path.c_str() );
		if( dirp != NULL )
		{
			for(;;)
			{
       			direntp = readdir( dirp );
       			if( direntp == NULL ) break;
       			int len = strlen(direntp->d_name);
       			if(!strncmp(&direntp->d_name[len-4],dirname.c_str(),4))
       			{
          			fList = fList + direntp->d_name;
          			fList = fList + "*/|";
			//	cout << "fList" <<fList <<
			//	" filter "<< dirname <<endl;
       			}
			}
			closedir( dirp );
			free(direntp);
		}
		else
		{
			perror("opendir");
		}
	}
//	cout << "------------------ End of Dir 1 -----------------" << endl;
//---------------- 2-----------------------------
	if(dirname2 != "")
	{
		dirp = opendir( path.c_str() );

		if( dirp != NULL )
		{
			for(;;)
			{
       direntp = readdir( dirp );
       if( direntp == NULL ) break;
       int len = strlen(direntp->d_name);
       if(!strncmp(&direntp->d_name[len-4],dirname2.c_str(),4))
       {
          fList = fList + direntp->d_name;
          fList = fList + "*/|";
		//cout <<"fList:" << fList  
		//	<< " FILTER " << dirname2 << endl;
       }
			}
			closedir( dirp );
			free(direntp);
		}
		else
		{
			perror("opendir");
		}
	}
//	cout << "----------------- End of Part 2 ------------" << endl;
}
 

bool GetXMLINI(int sd,string ff,CSHMConsole *pConsole)
{
//	cout << "Enter Status " << endl;



	string tips;
//	tips = "\t##当前文件为:";
	string path,dir1,dir2;
	GetLOGIN(sd,(char*)ff.c_str(),path,dir1,dir2);

	string fList;    

	dir1 = "." + dir1;
	dir2 = "." + dir2;

	Mgetfiles(path,dir1,dir2,fList);

	
	long tot_size =  1 + fList.length() + sizeof(long);

//	cout << "File String:" << fList << endl;

	char *buffer = new char[tot_size];
	memset(buffer,0,tot_size);
	buffer[tot_size -1]= 'C';


	long len2 = fList.length();
	len2 = htonl(len2);

	memcpy(&buffer[0],&len2,LONGLEN);
	memcpy(&buffer[4],fList.c_str(),fList.length());

	WriteACK(sd,'C',M_STATUS,buffer,tot_size);

	delete []buffer;

	return true;
}

