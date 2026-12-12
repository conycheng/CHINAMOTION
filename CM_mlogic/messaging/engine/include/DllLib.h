/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef  _DLLLIB_H
#define  _DLLLIB_H

/*************************************************
  数据源元素
**************************************************/

class CDllLib : public CSME
{
public:	   
   friend class CDllCall;
     	
public:
   static const int onOK = 0;
   static const int onERROR = 1;
   	
public:  //构造对象
   CDllLib();
   CDllLib(SMEID smeid,CVarHouse* pVars);
   virtual ~CDllLib();
   
public:  //XPL使用方法
   static int  getEvtList(SMEEVT_ITEM evtlist[]);
   void setLibrary(String strLibrary);
   void debug();
   
public:  //FDL使用方法
   EVENT toDo();
   
private: //SSD数据   
   void  callInitFun();
   void  callClrFun();   //调用lib的最后释放的方法。
   
   String     m_strLibrary;
   CVarHouse* m_pVars;    
   Bool       m_libOK;     
   
   //LIB HANDLE
   void*      m_pLibHandle;
};

#endif;
