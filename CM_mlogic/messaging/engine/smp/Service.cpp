/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*****************************************************************
 *     润迅短信业务中间件 CM Short Message Short Middleware
 *     Code: curber.     Date: 2002-06-27.
 *     Note
 *         Modify: 2002-06-08, 通过CService创立SMP. curber.
 *
 *****************************************************************/
#include "../include/inc.h"
#include "../include/base.h"
#include "../include/Date.h"
#include "../include/utility.h"
#include "../include/VarHouse.h"
#include "../include/SMGPacket.h"
#include "../include/DbgLog.h"
#include "../include/SME.h"

#include "../include/SMEFlow.h"
#include "../include/SMESet.h"
#include "../include/CommBridge.h"
#include "../include/SMP.h"
#include "../include/SMPFlow.h"
#include "../include/SMPSet.h"

#include "../include/ServiceDesc.h"
#include "../include/Service.h"

/***********************************
  Runtime中加载的一个Service
***********************************/

CService::CService(String svcname)
{
   m_pBridge = 0;	
   m_pSMPFlow = new CSMPFlow();       
   m_pSmps = new CSMPSet(); 
   m_svcName = svcname;
   m_pSysVars = new CSysVarHouse();
   m_pServiceDesc = 0; 
   
   m_nRefCounts = 0;
}
	
CService::~CService()
{
   while(m_nRefCounts > 0){
   		WARN("%s is Using...",m_svcName.c_str());
		sleep(1);
   }
   //WARN("~CService():delete m_pSmps");
   delete m_pSmps;	   		
   //WARN("~CService():delete m_pSMPFlow");
   delete m_pSMPFlow;
   //WARN("~CService():delete m_pSysVars");
   delete m_pSysVars;
   //WARN("~CService():delete m_pBridge");
   delete m_pBridge;
  
}	
   
CSMPFlow* CService::getSMPFlow()
{
   return m_pSMPFlow;	
}
	
CSMPSet* CService::getSMPSet()
{
   return m_pSmps;	
}

CSMP* CService::createSMP(SMPID smpid,String smpname)
{
    CSMP* pSMP = new CSMP(smpid,smpname);
    pSMP->setSysVarHouse(m_pSysVars);
       
    String smpLogPath = m_svcName;  //SMP Log： /svcName/smpx/smp1.log
    char tmp[64] = { 0 };
    if(smpname == ""){
       sprintf(tmp,"/smp%d",smpid);
    }else{
       sprintf(tmp,"/%s",smpname.c_str());
    }
    smpLogPath += tmp;    
    
    CDbgLog *m_pSMPLog = new CDbgLog();
    m_pSMPLog->open(smpLogPath, String("smp.log"));    
    pSMP->setSMPLog(m_pSMPLog);
    
    return pSMP;
}
	
void CService::setServiceKey(ServiceKey& key)
{
   //memcpy((void*)&m_svcKey,(void*)&key,sizeof(ServiceKey));
   m_svcKey = key;
   WARN("Service:%s Key:(cmd=%s|pcounts=%d|sepchar=0x%02x)",m_svcName.c_str(),key.command,key.paramcounts,key.seperate);
}
	
ServiceKey& CService::getServiceKey()
{
	
   return m_svcKey;	
}

CServiceDesc* CService::getServiceDesc()
{  
   m_pServiceDesc = new CServiceDesc(m_pSysVars);	
   return m_pServiceDesc;
}	

Bool CService::isMultiLevel()
{//是否是多级交互业务.	
     
  if(m_pSmps->getSMPCounts() == 1){//如果一个Service只有一个SMP。那么这个是单级交互
     return false;
  }
  
  return true;
}

CCommBridge* CService::CreateBridge(int nBridge)
{
  m_pBridge = new CCommBridge(nBridge);
  if(m_pBridge == 0)  //多余,但比较明白.
    return 0;
  
  return m_pBridge;  
}	
	      
Bool CService::passSm(CSMGPacket &pkt, SMPID smpid = ROOTSMPID)
{ //向这个Service中的SMP传递一条短信
  Bool rtn;
  CSMP* pSmp=0;
  //这个服务接收消息的总数:
  if(m_pBridge != 0)
     m_pBridge->increaseHandledMsg();
  rtn = m_pSmps->getSMP(smpid, pSmp);    
  if(rtn == true){
     if(pSmp->putQueue(pkt) == true) //放到相应的SMP去了.     	     
     	return true;

  }
  
  //定位不到smpid,或者目的SMP的Queue满，应该给用户回短信“系统忙". 
  if(m_pBridge != 0)  
     m_pBridge->increaseRejMsg();
  return false;
  
}

Bool CService::startSMPThread()
{ //启动这个服务中的所有SMP线程
   CSMP* pSmp = 0;
   for(int i=0; i<CSMPSet::MAX_COUNTS; i++){
      if(m_pSmps->listSMP(i,pSmp) == true){
      	  SCRFMT("begin No.%d smp",i);
      	  pSmp->ReflectTo(m_pBridge);  //把SMP的运行情况反馈到Bridge.
      	  pSmp->begin();
      }	
   }
   //告知CommZone,服务开始了.
   if(m_pBridge != 0)
      m_pBridge->setServiceStartTime();
   //   	
   return true;
}

Bool CService::stopSMPThread()
{//停止这个服务中的所有SMP线程
   CSMP* pSmp = 0;
   for(int i=0; i<CSMPSet::MAX_COUNTS; i++){
      if(m_pSmps->listSMP(i,pSmp) == true){
      	  pSmp->stop();
      }	
   }
   
   sleep(1);
   WARN("已经停止服务的所有SMP线程");
   if(m_pBridge != 0){
      m_pBridge->setServiceState(S_ERROR); //异常	  	
      //m_pBridge->clearUseFlag();
   }
   WARN("清楚通信区使用标志位");  
   return true;
}

Bool CService::checkSMPStatus()
{
   CSMP* pSmp = 0;
   int idleCounts = 0;
   for(int i=0; i<CSMPSet::MAX_COUNTS; i++){
      if(m_pSmps->listSMP(i,pSmp) == true){
      	  if(CSMP::IDLE == pSmp->getSMPStatus())
      	      idleCounts++;	      	      
      }	
   } 
                  
   if(idleCounts == 0){
   	//告知CommZone,Service没有问题，心跳.
   	if(m_pBridge != 0){
      	    m_pBridge->setHeartBeat();
      	    m_pBridge->setServiceState(S_BUSY); //正在处理
        }
        return true;  
   }
   
   if(m_pBridge != 0){
      m_pBridge->setServiceState(S_ERROR); //异常	  	
   }   
   
   //SCRFMT("Warning: %s 服务有 %d 个SMP线程建已经终止!",m_svcName.c_str(), idleCounts);
   WARN("Warning: %s 服务有 %d 个SMP线程建已经终止！",m_svcName.c_str(), idleCounts);
   CDbgLog::logOMC(2,"Warning: %s 服务有 %d 个SMP线程建已经终止！",m_svcName.c_str(), idleCounts);

   return false; //说明有错误：其中有SMP的线程停了。    
}	

Bool CService::haveThreadID(pthread_t thd)
{
   CSMP* pSmp = 0;   
   for(int i=0; i<CSMPSet::MAX_COUNTS; i++){
      if(m_pSmps->listSMP(i,pSmp) == true){
      	   if(thd == pSmp->getSMPThreadID()){
      	       return true;      	           	       
      	   }      
      }	
   }
   
   return false;	
}	
