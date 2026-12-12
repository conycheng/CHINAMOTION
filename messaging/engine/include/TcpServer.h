/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef  _TCPSERVER_H
#define  _TCPSERVER_H

extern "C"{
#include <unistd.h>	
#include <pthread.h>
}

/*************************************************
  Tcp连接元素
**************************************************/
#define MAX_CLIENTS  32

class CTcpServer : public CSME
{
public:	   
    	
public:
   static const EVENT onOK = 0;
   static const EVENT onERROR = 1;
   static const EVENT onRETRY = 2;   	
   
public:  //构造对象
   CTcpServer();
   CTcpServer(SMEID smeid,CVarHouse* pVars);
   virtual ~CTcpServer();
   
public:  //XPL使用方法
   static int  getEvtList(SMEEVT_ITEM evtlist[]);
   void setInfo(String strUser, String strPasswd, int nPort, int nMaxClient = 1);
   void debug();
   
public:  //FDL使用方法
   EVENT toDo();
   Bool  RecvPkt(int &slot, char *recvbuf, int len);
   Bool  SendPkt(int slot, char *sendbuf, int len);
   void  Close(int slot);
   void  CloseAll(int slot);
   
private: //SSD数据   
   static void*  AcceptFunc(void* param);   
   void       Accept(); 
   void       Shutdown();

   
        
   String     m_strUser;
   String     m_strPasswd;
   int        m_nPort;
   int        m_nMaxClient;
   CVarHouse* m_pVars;    
   
   //Socket HANDLE
   int      m_hSvcSock;
   int      m_hSocket[MAX_CLIENTS];  //最多32个Client同时连接
   
   pthread_t     m_thd;
   pthread_attr_t m_thattr;
   
   static pthread_mutex_t  m_mutex;	
};

#endif;
                   