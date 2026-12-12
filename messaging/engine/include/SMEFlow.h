/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _SMEFLOW_H
#define _SMEFLOW_H

/************************************
  SME流程描述数据结构类。
  cursmpid   evt   nextsmpid
  --------------------------
  0          0    sme_a      <-----BEGIN.
  sme_a      x    sme_b
  sme_b      x    sme_c
  sme_c      0    0          <-----END.
  --------------------------  
*************************************/
class CSMEFlow
{
public:
   static const int MAX_ITEM =MAX_SMEFLOW_ITEM;
   
public:
   CSMEFlow();
   virtual ~CSMEFlow();

public: //XPL使用方法
   void addItem(int index,SMEFLOW_ITEM* pItem);
   void delItem(int index);
      
public: //FDL使用方法
   SMEID getFirstSMEID();
   SMEID getNextSMEID(SMEID cursmeid, EVENT evt);
   SMEID getEndSMEID();
   
public: //Debug使用方法
   void PrintFlow();   
   
private:
   SMEFLOW_ITEM  m_flowData[MAX_SMEFLOW_ITEM];   

};
	
#endif
