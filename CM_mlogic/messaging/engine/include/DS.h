/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef  _DS_H
#define  _DS_H

extern "C" {
#include <oratypes.h>
#include <oci.h>
#include <ocidfn.h>
}

/*************************************************
  数据源元素
**************************************************/

class CDS : public CSME
{
public:	
   friend class CProc;
   friend class CSQL;
     	
public:
   static const int onOK = 0;
   static const int onERROR = 1;
   static const int onDBError = 2;
   	
public:  //构造对象
   CDS();
   CDS(SMEID smeid,CVarHouse* pVars);
   virtual ~CDS();
   
public:  //XPL使用方法
   static int  getEvtList(SMEEVT_ITEM evtlist[]);
   void setUser(String strUser);
   void setPass(String strPass);
   void setDB(String strDB);
   void setHost(String strHost);
   void setPort(UINT   nPort);
   void debug();
   void addRelatedObj(CSME* pRelatedObj);
   
public:  //FDL使用方法
   EVENT toDo();
   void  Logon();       //连接数据库
   void  Logoff();      //断开连接

   
private: //SSD数据
   void checkerr(OCIError *errhp, sword status);
   
   String m_strUser;
   String m_strPass;
   String m_strDB;
   String m_strHost;
   UINT   m_nPort;
   
   String m_strConn; //构成的连接串.   
   CVarHouse* m_pVars;  
   Bool   m_dbOK;
   
   //OCI数据结构。
   OCISession* pOCISession;
   OCIServer*  pOCIServer;
   OCISvcCtx*  pOCISvcCtx;
   OCIEnv*     pOCIEnv;
   OCIError*   pOCIError;
     
   //与DS关联的对象
   list<PCSME> m_RelatedObjs;
};

#endif;
