/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _SMP_H
#define _SMP_H

extern "C"{
#include <unistd.h>	
#include <pthread.h>
}

/***********************************************
    CSMP类，一个CSMP拥有
       一个CSMEManager，
       一个CSMPVarHouse，
       和一个CSMEFlow.
***********************************************/
class CSMP
{
public:	
   static const int QUEUE_SIZE = SMP_QUEUE_SIZE;	
   
   enum SMPSTATUS{
        IDLE,
        WAITING,
        RUNNING,
   };  
   
public:
   CSMP();
   CSMP(SMPID smpid,String smpname="");
   virtual ~CSMP();
      
public: //XPL
   CSMESet*      getSMESet();
//   CSMPVarHouse* getSMPVarHouse();
   CSMEFlow*     getSMEFlow();
   
   CSME*         createSME(SMETYPE smetype,SMEID smeid);
   
   void          setLoop(Bool bloop);   

public: //FDL使用的方法. 
   void          setSysVarHouse(CSysVarHouse* pSysVars);
   void          setSMPLog(CDbgLog *pLog);
   void          openLog(String path,String file);
   SMEID         getSMPID() {  return m_smpid;   }
   Bool          putQueue(CSMGPacket pkt);  //向一个SMP传输一条短消息.
   Bool          getQueue(CSMGPacket &pkt);
   Bool          begin();//开始一个SMP的逻辑处理.创立Process线程处理
   Bool          stop(); //停止一个SMP的逻辑处理.
   SMPSTATUS     getSMPStatus(){ return m_status; }
   pthread_t     getSMPThreadID(){ return m_thd; }

public:
   void          ReflectTo(CCommBridge* pBridge);
   
protected:   
   static void*  ThreadFunc(void* param); 
   void          Run(); //线程体
   Bool          TransferMsg(CSMGPacket &pkt); //向RecvMsg元素传递一条信息   
   void          Process();                    //处理一个用户的会话。
   Bool          PreHandle(SMETYPE smetype);   //预先处理一些需要'保持'的元素:DS,DLLLIB
      
private:

   CSMESet      *m_pSmes;   
   CSMEFlow     *m_pFlow;
   CSMPVarHouse *m_pVars;
   //CSysVarHouse *m_pSysVars;
   
   SMEID         m_smpid;
   String        m_smpname;
   Bool          m_bSMTrigger;              //是否是短信触发的SMP。
   queue<CSMGPacket> m_msgQueue;   
   SMPSTATUS     m_status;
   Bool          m_bForceStop;
   pthread_t     m_thd;
   pthread_attr_t m_thattr;
   
   static pthread_mutex_t  m_mutex;	
   	
   CCommBridge*  m_pBridge;
   
   CDbgLog*      m_pLog;
   CDbgLog*      m_pSMELog;
   //String        m_logPath;
   
   Bool          m_bLoop;
};
	
#endif
