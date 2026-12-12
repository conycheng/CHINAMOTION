/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// ComZone.h: interface for the CComZone class.
//
//////////////////////////////////////////////////////////////////////
#include<sys/types.h>
#include<sys/ipc.h>
#include<sys/shm.h>
#include<sys/sem.h>
#include<stdio.h>
#include<errno.h>
#include<iostream.h>
#include <string>
#include <map>
#include <utility>
#include "../../include/base.h"
//#define SERVICE_MAX 10//zhst
#define MAX_SMP_COUNTS 30
//typedef int SMEID ;
//


#define SHMKEY (key_t) 0x100 
#define SEMKEY (key_t) 0x200 

#define IFLAGS (IPC_CREAT|IPC_EXCL) 



//服务空闲状态
enum ServiceState
{
	S_INIT = 0,//正在处理Idle
	S_IDLE,// 空闲
	S_BUSY,// /暂停
	S_ERROR//异常
};

enum CmdFlag
{
	C_INIT = 0,// 初始为0;此时可以接收控制命令
	C_COMMAND,// 如果执行过为1,此时可以接收控制命令
	C_RUNNING,//如果正在执行为２，此时不能接受控制命令，除非强制执行
	C_SUCCESS,//
	C_FAIL
};

#define COM_SERVNAME_LEN 20
#define COM_XMLFNAME_LEN 20
#define COM_CMD_LEN		10
#define COM_PARA_LEN	COM_XMLFNAME_LEN
#define COM_OPTION_LEN	2

typedef struct tagComZone{
//静态数据区
	char sServiceName[COM_SERVNAME_LEN];  //服务名
	char sXMLFName[COM_XMLFNAME_LEN];     //启动该项服务对应XML文件名
 
 //动态数据反馈区
   long         heartbeat  ;        //心跳. 不定时变动.
   bool         useflag;           //服务在,该标准为true
   ServiceState state;
   
   SMEID        smpid[MAX_SMP_COUNTS + 1]; //base.h
   long         smpqueue[MAX_SMP_COUNTS +1];

   long         timeServiceStart;  //服务开始时间
 
   long         tmsHandled;        //处理请求服务的总次数
   long         tmsRejTimeover;    //服务超时放弃处理的总次数
   long         tmsRejOther;       //其他原因放弃处理的总次数
 
 //控制命令区 //start aaa.xml
   char         sCmd[COM_CMD_LEN];          //Service控制命令符
   char         sParams[COM_PARA_LEN];       //命令参数
   char         sOption[COM_OPTION_LEN];        //选项（强制／正常）
   CmdFlag      iFlag;             //是否已经执行的标志
 
}COMZONE,*PCOMZONE,*LPCOMZONE;

#define MEM_SIZE (MAX_SERVICE_COUNTS * sizeof(COMZONE))

class CComZoneBase  
{
protected:
	CComZoneBase();
public:
	virtual ~CComZoneBase();
protected:
	static struct sembuf p,v;
};
