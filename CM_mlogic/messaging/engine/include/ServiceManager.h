/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _SERVICEMANAGER_H
#define _SERVICEMANAGER_H

extern "C" {
#include <pthread.h>
}	
/*******************************************
   描述一个Runtime内的所有服务的RootSMPCmd。
   实现RootCMD与Service对象对应。
   当增加新业务的时候，就增加一个对象Hash元素。
********************************************/

class CServiceManager
{
public:
   static const int MAX_COUNTS = MAX_SERVICE_COUNTS;
   	
public:
   CServiceManager();
   virtual ~CServiceManager();
   
public:
   Bool isKeyExist(ServiceKey &key);
   Bool isSvcNameExist(String &svcname);
   
   Bool addService(String &svcname, PCService pservice);
   CService* getService(String &svcname);
      
   CService* getServiceByKey(ServiceKey &key);
   CService* getServiceByMsg(String &msg); //根据短信内容匹配Service根SMP。
   
   Bool delService(String &svcname);
   void checkService();
   void stopService(pthread_t thd);
   
   int  getServiceCounts(){ return m_nCounts; }
   
private:
   ServiceHashtable  m_svcHash; //name->Service.
   UINT              m_nCounts;
   
   static pthread_mutex_t  m_mutex; //access m_svcHash by order
};

#endif
