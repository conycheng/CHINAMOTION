/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _PROC_H
#define _PROC_H

/*************************************************
  存储过程元素
**************************************************/

class CProc : public CSME
{
public:
   static const int  OUT_LEN = MAX_SPOUT_LEN;
   static const int  PARAM_COUNTS = MAX_SPPARAM_COUNTS;
   
   static const EVENT onOK = 0;
   static const EVENT onERROR = 1;
   static const EVENT onDBERROR = 2;
      	
public:  //构造对象
   CProc();
   CProc(SMEID smeid,CVarHouse* pVars);
   virtual ~CProc();
   
public:  //XPL使用方法
   static int  getEvtList(SMEEVT_ITEM evtlist[]);
   void BindDS(CDS *pDS);                    //step 1
   void setParamCounts(int nParamCounts);    //step 2
   void setProcName(String strProcName);     //step 3
   void setParam(int index,int inORout,String paramvalue); //step 4...n
   void debug();
   
public:  //FDL使用方法
   EVENT toDo();
      
private: //SSD数据
   Bool getVarToString(String &exp,String &value);
   Bool saveStringToVar(char *value ,String &exp);
   
   String m_strProcName;
   UINT   m_nParamCounts;  
   //String m_strParamTypeArray[PARAM_COUNTS];   
   int    m_nIndicatorArray[PARAM_COUNTS];  
   String m_strParamVarArray[PARAM_COUNTS];
   
   OCIStmt  * pOCIStmt;
   CDS*   m_pDS;
   CVarHouse* m_pVars;
   
   //分配变量空间
   String* InValueArray; 
   typedef char* BUFFER;
   BUFFER* OutValueArray; 

   int        m_ind;  //OCI 的指示变量   
  // int     m_lastStatus;
};


#endif
