/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*****************************************************************
 *     润迅短信业务中间件 CM Short Message Service Middleware
 *     Code: curber.     Date: 2002-06-27.
 *     Note
 *         Modify:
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
#include "../include/ServiceManager.h"

/*******************************************
   描述一个Runtime内的所有服务的RootSMPCmd。
   实现RootCMD与Service对象对应。
   当增加新业务的时候，就增加一个对象Hash元素。
********************************************/

pthread_mutex_t  CServiceManager::m_mutex = PTHREAD_MUTEX_INITIALIZER;

CServiceManager::CServiceManager()
{
   m_nCounts = 0;
}
	
CServiceManager::~CServiceManager()
{
   //LOG("~CServiceManager()");
   ServiceHashtable::iterator pi;
   pthread_mutex_lock(&m_mutex);
   pi = m_svcHash.begin();
   while (pi != m_svcHash.end()){ 
      delete (*pi).second;
      pi++;     
   }
   m_svcHash.clear();
   m_nCounts = 0;
   pthread_mutex_unlock(&m_mutex);	
}	

Bool CServiceManager::isKeyExist(ServiceKey &key)   
{
   if(m_nCounts >= MAX_COUNTS)
      return false;	
   if( 0 != pthread_mutex_trylock(&m_mutex)){
       WARN("系统忙，不能判断Key是否存在!");
       return false;
   }
   ServiceHashtable::iterator pi;
   CService* psvc;
   for(pi = m_svcHash.begin(); pi != m_svcHash.end(); pi++) {
       psvc = (*pi).second;
       if(key == psvc->getServiceKey()){
       	  pthread_mutex_unlock(&m_mutex);
          return true;
       }   
   }
   pthread_mutex_unlock(&m_mutex);
   return false; 
}

Bool CServiceManager::addService(String &svcname,PCService pservice)
{
   if(m_nCounts >= MAX_COUNTS){
      WARN("不能加载新业务，达到系统最大服务量");   	
      return false;	
   }
   ServiceHashtable::iterator pi;
   if( 0 != pthread_mutex_trylock(&m_mutex)){
       WARN("系统忙，不能增加服务!");
       return false;
   } 
   pi = m_svcHash.find(svcname);
   if(pi != m_svcHash.end()){ //found.
      pthread_mutex_unlock(&m_mutex);
      WARN("服务已经存在，不能俩次增加同一服务:%s",svcname.c_str());
      return false;
   }
        
   m_svcHash.insert(make_pair(svcname,pservice));	
   m_nCounts++;  
   pthread_mutex_unlock(&m_mutex);
   
   return true;
}
	 
CService* CServiceManager::getService(String &svcname)
{
   ServiceHashtable::iterator pi;
   if( 0 != pthread_mutex_trylock(&m_mutex)){
       WARN("系统忙，不能取得服务!");
       return 0;
   }
   pi = m_svcHash.find(svcname);
   if(pi != m_svcHash.end()){ //found
      CService* psvc = (*pi).second; 
      pthread_mutex_unlock(&m_mutex);
      psvc->UseService();
      return psvc;
   }
   pthread_mutex_unlock(&m_mutex);
   return 0;   
}
 	      
CService* CServiceManager::getServiceByKey(ServiceKey &key)
{
   ServiceHashtable::iterator pi;
   if( 0 != pthread_mutex_trylock(&m_mutex)){
       WARN("系统忙，不能通过Key取得服务!");
       return 0;
   }   
   CService* psvc;
   for(pi = m_svcHash.begin(); pi != m_svcHash.end(); pi++){
      psvc = (*pi).second;
      if(key == psvc->getServiceKey()){
      		psvc->UseService();
      	    pthread_mutex_unlock(&m_mutex);
      	    return psvc;
      }	      
   }
   pthread_mutex_unlock(&m_mutex);
   return 0;
}

CService* CServiceManager::getServiceByMsg(String &msg)
{//根据短信内容匹配Service根SMP。
   ServiceHashtable::iterator pi;
   if( 0 != pthread_mutex_trylock(&m_mutex)){
       WARN("系统忙，不能通过Msg取得服务!");
       return 0;
   }   
   CService* psvc;
   ServiceKey key;
   for(pi = m_svcHash.begin(); pi != m_svcHash.end(); pi++){ 
      psvc = (*pi).second;
      key = psvc->getServiceKey();      
      if(UTIL::isMatchKey(msg,key) == true){
      	  SCRFMT("key=[%s %c %d]",key.command, key.seperate, key.paramcounts);
      	  psvc->UseService();
      	  pthread_mutex_unlock(&m_mutex);
          return psvc;
      }
   } 
   pthread_mutex_unlock(&m_mutex);
   return 0;   
}

Bool CServiceManager::delService(String &svcname)
{
   ServiceHashtable::iterator pi;
   if( 0 != pthread_mutex_trylock(&m_mutex)){
       WARN("系统忙，不能卸载服务:%s !",svcname.c_str());
       return false;
   }
   
   pi = m_svcHash.find(svcname);
   if(pi != m_svcHash.end()){ //found
      CService *ps = (*pi).second;
      m_nCounts--; 
      m_svcHash.erase(pi);
      pthread_mutex_unlock(&m_mutex);  
      
//防止Lock，其他不能得到出来.
      WARN("开始停止服务线程: %s",svcname.c_str());
      ps->stopSMPThread(); //删除服务前先停止所有SMP线程。
      WARN("开始删除服务：%s",svcname.c_str());
      delete ps;      
      WARN("删除服务完成：%s",svcname.c_str());
      
      return true;
   }
   pthread_mutex_unlock(&m_mutex);
   WARN("不能删除服务，服务不存在: %s",svcname.c_str());
   
   return false;
}	

void CServiceManager::checkService()
{
   ServiceHashtable::iterator pi;
   if( 0 != pthread_mutex_trylock(&m_mutex)){
       WARN("系统忙，不能检测服务");
       return ;
   }   
   CService* psvc;
   for(pi = m_svcHash.begin(); pi != m_svcHash.end(); pi++){
      psvc = (*pi).second;
      psvc->checkSMPStatus();
   }
   pthread_mutex_unlock(&m_mutex);  
   return;	
}

void CServiceManager::stopService(pthread_t thd)
{

   ServiceHashtable::iterator pi;

   Bool bfound = false;
   CService* psvc = 0;
   String    svcname = "";
   if( 0 != pthread_mutex_trylock(&m_mutex)){
       WARN("系统忙，不能找到异常服务");
       return ;
   }    
   for(pi = m_svcHash.begin(); pi != m_svcHash.end(); pi++){
      psvc = (*pi).second;
      svcname = (*pi).first;
      if(true == psvc->haveThreadID(thd)){
      	  bfound = true;
      	  ///////////////////////////////////////
      	  for(int i=0; i<MAX_SERVICE_COUNTS; i++){
   	  		 if(g_ServiceCommID[i] == psvc){
   	  	 		g_ServiceError[i] = true;      //告知发生错误.由CommMonitor统一卸载服务
   	  		 }
   		  }
   		  ///////////////////////////////////////
      }
   }
 
   pthread_mutex_unlock(&m_mutex); 

/*
   if(bfound){      	  
   	  if(true == delService(svcname))
   	      WARN("SMP处理线程(ID:%d)异常,终止服务:%s 成功",(int)thd,svcname.c_str());
   	  else
   	      WARN("SMP处理线程(ID:%d)异常,终止服务:%s 失败",(int)thd,svcname.c_str());   
   } 
*/ 
   if(!bfound){
   	   WARN("异常发生,其线程(ID:%d)不是服务线程",(int)thd);     	      
   	   CDbgLog::logOMC(1,"异常发生,其线程(ID:%d)不是服务线程",(int)thd);
   	}
   
   return;	
}		
