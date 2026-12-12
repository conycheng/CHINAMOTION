/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _COMMZONE_H
#define _COMMZONE_H

/*****************************************
  中间件与外部沟通的"桥"
  这里定义桥能传递的东西
  一个Service只有一个Bridge.
******************************************/
#define COMM_SERVNAME_LEN 20
#define COMM_XMLFNAME_LEN 20
#define COMM_CMD_LEN      10
#define COMM_PARA_LEN     20
#define COMM_OPTION_LEN   2
 
//服务空闲状态
enum ServiceState
{
   S_INIT = 0,       //初始化为空
   S_IDLE,           //空闲
   S_BUSY,           //正在处理
   S_ERROR           //异常
};
 
enum CmdFlag
{
   C_INIT = 0,     //初始化为空    
   C_COMMAND,       //有一条新命令
   C_RUNNING,       //如果正在执行，此时不能接受控制命令，除非强制执行
   C_SUCCESS,       //执行成功完成
   C_ERROR          //执行错误
};

//ComZone数据结构. 
typedef struct tagCommZone{
 //静态数据区
   char         sServiceName[COMM_SERVNAME_LEN];  //服务名,由Runtime操作.     
   char         sXMLFName[COMM_XMLFNAME_LEN];     //启动该项服务对应XML文件名

 //动态数据反馈区
   long         heartbeat;         //心跳,由Runtime操作,防止Servie崩溃而Console无法知道.
   bool         useflag;           //Bridge使用标志,由Console操作改变,如被使用为true,否则false.
   ServiceState state;             //服务状态,由Runtime操作                   CService
   
   SMEID        smpid[MAX_SMP_COUNTS+1]; //当前smeid,由Runtime操作            CSMP
   long         smpqueue[MAX_SMP_COUNTS+1]; //SMP中未处理的消息数             CSMP
 
   long         timeServiceStart;  //服务开始时间,由Runtime操作               CService 
   long         tmsHandled;        //处理请求服务的总次数,由Runtime操作       CService
   long         tmsRejTimeover;    //服务超时放弃处理的总次数,由Runtime操作   CService
   long         tmsRejOther;       //其他原因放弃处理的总次数,由Runtime操作   CService
 
 //控制命令区 
   char         sCmd[COMM_CMD_LEN];         //Service控制命令符,由Console操作 CCommMonitor
   char         sParams[COMM_PARA_LEN];     //命令参数,由Console操作          CCommMonitor
   char         sOption[COMM_OPTION_LEN];   //选项（强制／正常),由Console操作 CCommMonitor
   
   CmdFlag      cmdFlag;                    //是否执行状态标志,由Runtime操作  CCommMonitor

}COMMZONE,*PCOMMZONE,*LPCOMMZONE;

#define SHMKEY       ((key_t)0x100)         //共享内存的base Key.
#define SEMKEY       ((key_t)0x200)         //信号量的base Key,实现进程间同步.

//eg: mem_key: 0x100   0x101  0x102  0x103
//       mem : [   ]   [   ]  [   ]  [   ]
//    sem_key: 0x200   0x201  0x202  0x203 

#endif
