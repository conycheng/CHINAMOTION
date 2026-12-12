/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _CSQL_H
#define _CSQL_H

/*************************************************
  SQL元素
**************************************************/

class CSQL : public CSME
{
public:
   static const int  OUT_LEN = MAX_SPOUT_LEN;
   static const int  PARAM_COUNTS = MAX_SPPARAM_COUNTS;
   
   static const EVENT onOK = 0;
   static const EVENT onERROR = 1;
   static const EVENT onDBERROR = 2;
   static const EVENT onNODATA = 3;
   	
public:  //构造对象0
   CSQL();
   CSQL(SMEID smeid,CVarHouse* pVars);
   virtual ~CSQL();
   
public:  //XPL使用方法
   static int  getEvtList(SMEEVT_ITEM evtlist[]);
   void setSQL(String &strSQL,Bool bCache=true);   
   void BindDS(CDS *pDS);
   void reBuildSQL();
   void debug();
  
public:  //FDL使用方法   
   EVENT  toDo();
   
protected:
   EVENT  preSQL();
   EVENT  saveResult();
      
private: //SSD数据
   String     m_strSQL;
   CDS*       m_pDS;
   Bool       m_bCache;
   
   CVarHouse* m_pVars;
   
   OCIBind  * OCIBindArray[PARAM_COUNTS];
   OCIDefine* OCIDefineArray[PARAM_COUNTS];
   
   OCIStmt  * pOCIStmt;
   
   Int*       inIntArray;
   Float*     inFloatArray;
   String*    inStringArray;
   Date*      inDateArray;
   Bool*      inBoolArray;
   
   Int*       outIntArray;
   Float*     outFloatArray;
   typedef char* BUFFER;
   BUFFER*    outStringArray;
   BUFFER*    outDateArray;
   Bool*      outBoolArray;
   
   int        outcounts;
   int        incounts;
   
   String     invararray[PARAM_COUNTS];
   String     outvararray[PARAM_COUNTS]; //select-list 变量.
   
   Bool       m_bLoop;   
   
   int        m_ind;  //OCI 的指示变量
 
//   int        m_lastStatus;                    
};

#endif
