/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _EXIT_H
#define _EXIT_H

/********************************************
  Exit元素
********************************************/


class CExit : public CSME
{
public:
   static const EVENT onOK = 0;
   	
public:
   CExit();
   CExit(SMEID smeid, CVarHouse *pVars);
   virtual ~CExit();
   
public:  //XPL使用方法
   static int  getEvtList(SMEEVT_ITEM evtlist[]);
   void debug();
   
public:  //FDL使用方法
   EVENT toDo();
   
private:
   CVarHouse *m_pVars; 
};

#endif	
