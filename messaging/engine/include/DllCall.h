/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _DLLCALL_H
#define _DLLCALL_H

/*************************************************
  调用动态库函数元素
**************************************************/
#define DLL_RETRY   2
#define DLL_OK      1
#define DLL_ERROR   0

class CDllCall : public CSME
{
public:
   static const int  OUT_LEN = MAX_SPOUT_LEN;
   static const int  PARAM_COUNTS = 10;
   
   static const EVENT onOK = 0;
   static const EVENT onERROR = 1;
//   static const EVENT onRETRY = 2;
      	
public:  //构造对象
   CDllCall();
   CDllCall(SMEID smeid,CVarHouse* pVars);
   virtual ~CDllCall();
   
public:  //XPL使用方法
   static int  getEvtList(SMEEVT_ITEM evtlist[]);
   void setDllLib(CDllLib* pDllLib){ m_pDllLib = pDllLib; } //step 1
   void setParamCounts(int nParamCounts);    //step 2
   void setFuncName(String strFuncName);     //step 3
   void setParam(int index,int inORout,String paramtype,String paramvalue); //step 4...n
   void debug();
   
public:  //FDL使用方法
   EVENT toDo();
      
private: //SSD数据
   CDllLib* m_pDllLib;
   void * getValueAddr(String strVarNameOrValue,String strVarType);
   void * newValueSpace(String strVarName);
   Bool   saveValueToVar(String strVarName,void *value);
   
   String m_strFuncName;
   UINT   m_nParamCounts;  
   String m_strParamTypeArray[PARAM_COUNTS];
   int    m_nIndicatorArray[PARAM_COUNTS];  
   String m_strParamVarArray[PARAM_COUNTS];
   
   CVarHouse* m_pVars;
   
};

#endif
