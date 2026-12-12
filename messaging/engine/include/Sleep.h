/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _SLEEP_H
#define _SLEEP_H

/*************************************************
  Sleep元素 <sleep period="1000000" />
**************************************************/

class CSleep : public CSME
{
public:   
   static const EVENT onOK = 0;
   	
public:  //构造对象0
   CSleep();
   CSleep(SMEID smeid,CVarHouse* pVars);
   virtual ~CSleep();
   
public:  //XPL使用方法
   static int  getEvtList(SMEEVT_ITEM evtlist[]);
   void setSleepTime(ULONG time); 
   void debug();
  
public:  //FDL使用方法   
   EVENT  toDo();
         
private: //SSD数据
   CVarHouse* m_pVars;
   ULONG      m_lTime;                    
};

#endif
