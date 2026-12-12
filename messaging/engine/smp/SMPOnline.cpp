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

#include "../include/SMPOnline.h"

/**********************************************************  
   记录一个手机用户当前使用Service的情况:   
   Mobile	CService SMPID   RecvTime           SendTime
   13809863519	SVC1	 SMP1	 2002-4-16 12:25:01 2002-4-16

**********************************************************/

CSMPOnline CSMPOnline::m_SMPOnline;

pthread_mutex_t  CSMPOnline::m_mutex = PTHREAD_MUTEX_INITIALIZER;
 
CSMPOnline::CSMPOnline()
{
	
}	
CSMPOnline::~CSMPOnline()
{
   //LOG("~CSMPOnline()");
   SMPOnlineHashtable::iterator pi;
   pi = m_onlineHash.begin();
   while(pi != m_onlineHash.end()){
   	delete (*pi).second;   	
   	pi++;   	
   }
   
   m_onlineHash.clear();

}	

Bool   CSMPOnline::addMobile(String strMobile,CService* pService,SMPID smpid,Date& RecvTime)
{
   SMPOnlineHashtable::iterator pi;
   pthread_mutex_lock(&m_mutex);
   pi = m_onlineHash.find(strMobile);
   if(pi != m_onlineHash.end()){ //found. 该手机号已经online,不能加入.
       pthread_mutex_unlock(&m_mutex);
       return false;
   }		
   	
   PSMPOnline pSMPOnline = new SMPOnline();
   pSMPOnline->mobile = strMobile;
   pSMPOnline->pservice = pService;
   pSMPOnline->cursmpid = smpid;
   pSMPOnline->recvtime = RecvTime;
   pSMPOnline->sendtime = Date(); //空时间.
   
   m_onlineHash.insert(make_pair(strMobile,pSMPOnline));
   pthread_mutex_unlock(&m_mutex);   
   return true;
}
	
Bool   CSMPOnline::delMobile(String strMobile)
{
   SMPOnlineHashtable::iterator pi;
   pthread_mutex_lock(&m_mutex);
   pi = m_onlineHash.find(strMobile);
   if(pi != m_onlineHash.end()){ //found.
       delete (*pi).second;
       m_onlineHash.erase(pi);
       pthread_mutex_unlock(&m_mutex);
       return true;
   }		
   pthread_mutex_unlock(&m_mutex);
   return false;
}	

void   CSMPOnline::delMobile(int nTimeout)
{
   SMPOnlineHashtable::iterator pi;
   pthread_mutex_lock(&m_mutex);
   //Date nowDate = Date(); //bug 2003-04-09
   Date nowDate = CDate::getCurrentTime();
   pi = m_onlineHash.begin();
   while(pi != m_onlineHash.end()){
       PSMPOnline pSMPOnline = (*pi).second;
       Date lastDate = pSMPOnline->recvtime;       
       Date timeTmp = nowDate-nTimeout;
       if(timeTmp > lastDate){ //超时没有交互。
       	   delete (*pi).second;
           m_onlineHash.erase(pi);                      
       }       	
       pi++;   	
   }
   pthread_mutex_unlock(&m_mutex);
   return;
}
   
Bool   CSMPOnline::isOnline(String strMobile)
{
   SMPOnlineHashtable::iterator pi;
   pthread_mutex_lock(&m_mutex);   
   pi = m_onlineHash.find(strMobile);
   if(pi != m_onlineHash.end()){ //found.
       pthread_mutex_unlock(&m_mutex);
       return true;
   }		
   pthread_mutex_unlock(&m_mutex);
   return false;	
}

Bool CSMPOnline::isOnline(String strMobile,int nTimeout)
{
   SMPOnlineHashtable::iterator pi;
   pthread_mutex_lock(&m_mutex);   
   pi = m_onlineHash.find(strMobile);
   if(pi != m_onlineHash.end()){ //found.
       PSMPOnline pSMPOnline = (*pi).second;
       Date lastDate = pSMPOnline->recvtime;
       //Date nowDate = Date(); //bug 2003-04-09
       Date nowDate = CDate::getCurrentTime();
       Date timeTmp = nowDate-nTimeout;
       if(timeTmp > lastDate){ //超时没有交互。
       	   delete (*pi).second;
           m_onlineHash.erase(pi);
           pthread_mutex_unlock(&m_mutex);
           return false;
       }	
       pthread_mutex_unlock(&m_mutex);
       return true;
   }		
   pthread_mutex_unlock(&m_mutex);
   return false;	
}	

	
CService* CSMPOnline::getService(String strMobile)
{
   SMPOnlineHashtable::iterator pi;
   pthread_mutex_lock(&m_mutex);   
   pi = m_onlineHash.find(strMobile);
   if(pi != m_onlineHash.end()){ //found.   
       SMPOnline *p = (*pi).second;      
       pthread_mutex_unlock(&m_mutex);        
       return p->pservice;
   }		
   pthread_mutex_unlock(&m_mutex);
   return 0;	
}	
SMPID  CSMPOnline::getSMPID(String strMobile)
{
   SMPOnlineHashtable::iterator pi;
   pthread_mutex_lock(&m_mutex);   
   pi = m_onlineHash.find(strMobile);
   if(pi != m_onlineHash.end()){ //found.
       SMPOnline *p = (*pi).second;       
       pthread_mutex_unlock(&m_mutex);
       return p->cursmpid;
   }		
   pthread_mutex_unlock(&m_mutex);   
   return 0;		
}	
Date*  CSMPOnline::getRecvTime(String strMobile)
{
   SMPOnlineHashtable::iterator pi;
   pthread_mutex_lock(&m_mutex);
   pi = m_onlineHash.find(strMobile);
   if(pi != m_onlineHash.end()){ //found.
       SMPOnline *p = (*pi).second;       
       pthread_mutex_unlock(&m_mutex);       
       return &(p->recvtime);
   }		
   pthread_mutex_unlock(&m_mutex);
   return 0;	
}	

Date*  CSMPOnline::getSendTime(String strMobile)
{
   SMPOnlineHashtable::iterator pi;
   pthread_mutex_lock(&m_mutex);
   pi = m_onlineHash.find(strMobile);
   if(pi != m_onlineHash.end()){ //found.
       SMPOnline *p = (*pi).second;       
       pthread_mutex_unlock(&m_mutex);       
       return &(p->sendtime);
   }		
   pthread_mutex_unlock(&m_mutex);
   return 0;	
}
   
void   CSMPOnline::setSMPID(String strMobile, SMPID smpid)
{
   SMPOnlineHashtable::iterator pi;
   pthread_mutex_lock(&m_mutex);
   pi = m_onlineHash.find(strMobile);
   if(pi != m_onlineHash.end()){ //found.
       SMPOnline *p = (*pi).second;       
       p->cursmpid = smpid;
   }		   	
   pthread_mutex_unlock(&m_mutex);
}	

void   CSMPOnline::setRecvTime(String strMobile,PDate  pDate)
{
   SMPOnlineHashtable::iterator pi;
   pthread_mutex_lock(&m_mutex);   
   pi = m_onlineHash.find(strMobile);
   if(pi != m_onlineHash.end()){ //found.
       SMPOnline *p = (*pi).second;       
       p->recvtime = *pDate;
   }
   pthread_mutex_unlock(&m_mutex);
      
}	

void   CSMPOnline::setSendTime(String strMobile,PDate  pDate)
{
   SMPOnlineHashtable::iterator pi;
   pthread_mutex_lock(&m_mutex);   
   pi = m_onlineHash.find(strMobile);
   if(pi != m_onlineHash.end()){ //found.
       SMPOnline *p = (*pi).second;       
       p->sendtime = *pDate;
   }
   pthread_mutex_unlock(&m_mutex);
      
}
