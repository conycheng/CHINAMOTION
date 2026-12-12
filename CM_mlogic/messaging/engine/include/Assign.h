/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _ASSIGN_H
#define _ASSIGN_H

/**************************************************
   Assign元素类。
 **************************************************/

#define MAX_VALUE_COUNTS  1024

class CAssign : public CSME
{
public:   
   static const  EVENT  onOK = 0;
   static const  EVENT  onERROR = 1;	
                                            
public:
   CAssign();
   CAssign(SMEID smeid,CVarHouse* pVars);
   virtual ~CAssign();
   
public:  //XPL使用的方法  
   void setExpress(String name,String strValue);
   static int  getEvtList(SMEEVT_ITEM evtlist[]);
   void debug();
   
public:  //FDL使用的方法
   virtual EVENT  toDo();
        
private: //SME业务支撑数据
   String  m_strName;   //eg "@b, a[], a[2],a[@b]" 等形式.
   String  m_strValue;  //eg "@d, c[2],c[@d],"1,2,3,4,5" 等形式.
      
   CVarHouse* m_pVars;
};

#endif
