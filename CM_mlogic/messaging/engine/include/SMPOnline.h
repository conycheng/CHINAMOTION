/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _SMPONLINE_H
#define _SMPONLINE_H

extern "C" {
#include <pthread.h>	
}

/************************************************************
   记录一个手机用户当前使用Service的情况:   
   Mobile	    CService SMPID   RecvTime           SendTime
   13809863519	SVC1	 SMP1	 2002-4-16 12:25:01 2002-4-16

*************************************************************/

struct SMPOnline{
   String     mobile;
   CService*  pservice;
   SMPID      cursmpid;
   Date       recvtime;
   Date       sendtime;
};

typedef SMPOnline* PSMPOnline;
typedef map<String,PSMPOnline> SMPOnlineHashtable;

class CSMPOnline
{
public:
   CSMPOnline();
   virtual ~CSMPOnline();

public: 
   static CSMPOnline * getSMPOnline(){ return &m_SMPOnline; }
   
   static CSMPOnline m_SMPOnline;
   
public:
   Bool   addMobile(String strMobile,CService* pService,SMPID smpid,Date& RecvTime);
   Bool   delMobile(String strMobile);
   void   delMobile(int nTimeout); //删除超时的所有手机号码.
   
   Bool   isOnline(String strMobile);
   Bool   isOnline(String strMobile,int nTimeout); //在线时间在timeout内的。如果超时就del，返回false。
   CService* getService(String strMobile);
   
   SMPID  getSMPID(String strMobile);
   Date*  getRecvTime(String strMobile);
   Date*  getSendTime(String strMobile);
   
   void   setSMPID(String strMobile, SMPID smpid);
   void   setRecvTime(String strMobile,PDate  pDate);
   void   setSendTime(String strMobile,PDate  pDate);
   
private:
   SMPOnlineHashtable      m_onlineHash;   	
   static pthread_mutex_t  m_mutex;	
};

#endif	
