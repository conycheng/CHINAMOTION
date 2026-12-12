/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _VAR_H
#define _VAR_H

/********************************************
  变量声明元素
********************************************/

#define MAX_VALUE_COUNTS  1024

class CVar : public CSME
{
public:
   static const EVENT onOK = 0;
   static const EVENT onERROR = 1;
   	
public:
   CVar();
   CVar(SMEID smeid, CVarHouse *pVars);
   virtual ~CVar();
   
public:  //XPL使用方法
   static int  getEvtList(SMEEVT_ITEM evtlist[]);
   void setExpress(String name,String strType,String strValue);
   void debug();
   
public:  //FDL使用方法
   EVENT toDo();
   
private:
   String m_strName;
   String m_strType;
   String m_strValue;
  	
   CVarHouse *m_pVars; 
};

#endif	
