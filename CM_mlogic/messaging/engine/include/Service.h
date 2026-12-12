/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _SERVICE_H
#define _SERVICE_H

extern "C"{
#include <pthread.h>
}

/***********************************
  Runtime中加载的一个Service
***********************************/

class CService
{ 
public:
   //CService();
   CService(String svcname);
   virtual ~CService();
   	
public:
   CSMPFlow*   getSMPFlow();
   CSMPSet*    getSMPSet();
   
   CSMP*       createSMP(SMPID smpid,String smpname="");
   void        setServiceKey(ServiceKey& key);
   ServiceKey& getServiceKey();
   CServiceDesc* getServiceDesc();
   
   String&     getServiceName() { return m_svcName; }
   
   Bool        passSm(CSMGPacket &pkt, SMPID smpid = ROOTSMPID); //向这个Service中的SMP传递一条短信. 1为根SMP
   Bool        isMultiLevel();   //是否是多级交互业务.  
    
   CCommBridge* CreateBridge(int nBridge);
   
   Bool        startSMPThread(); //启动这个服务中的所有SMP线程
   Bool        stopSMPThread();  //停止这个服务中的所有SMP线程
   
   Bool        checkSMPStatus(); //心跳。
   Bool        haveThreadID(pthread_t thd); //是否拥有thd的线程模板

public: //一个Service的开放属性

   UINT           m_timeout;       //多级交互的超时
    
private:
   ServiceKey     m_svcKey;        //这个Service的Key
   
   CSMPFlow*      m_pSMPFlow;      //这个业务的SMPFlow。对于多级交互业务才具有.	   
   CSMPSet*       m_pSmps;         //这个业务中的所有SMP。
   CCommBridge*   m_pBridge;
   
   String         m_svcName;       //这个服务的服务名.  
   
   CSysVarHouse*  m_pSysVars; 
   CServiceDesc*  m_pServiceDesc;
 
public: 
   int            m_nRefCounts;       
   void           UseService() { m_nRefCounts++; }
   void           FreeService() { m_nRefCounts--; }
};


#endif
