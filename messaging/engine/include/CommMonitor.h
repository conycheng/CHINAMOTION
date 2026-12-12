/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _COMMMONITOR_H
#define _COMMMONITOR_H

extern "C" {
#include <pthread.h>
}
/******************************************
    Runtime监控CommZone,接收并处理
    Manager的命令消息.
 *****************************************/
class CCommMonitor
{
public:
   enum MONSTATUS{
        IDLE = 0,
        RUNNING,
   };  	
   
public:
   CCommMonitor();
   CCommMonitor(CServiceManager *pSvcManager);
   virtual ~CCommMonitor();
   
public:
   Bool   begin();
   Bool   stop(); 
   
protected:   
   static void*  ThreadFunc(void* pv);    
   void   Run(); ////线程体

private:
   CServiceManager* m_pSvcManager;   
   pthread_t        m_thd;  
   MONSTATUS        m_status;  	
   Bool             m_bForceStop;
   
};	

#endif
