/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _SMPFLOW_H
#define _SMPFLOW_H

/************************************
  SMP流程描述数据结构类。
  cursmpid   msg   nextsmpid
  --------------------------
  0          ""    smp_a      <-----BEGIN.
  smp_a     "xx"   smp_b
  smp_b     "xx"   smp_c
  smp_c      ""    0          <-----END.
  --------------------------  
*************************************/
class CSMPFlow
{
public:
   static const int MAX_ITEM =MAX_SMPFLOW_ITEM;
   
public:
   CSMPFlow();
   virtual ~CSMPFlow();

public: //XPL使用方法
   void addItem(int index,SMPFLOW_ITEM* pItem);
   void delItem(int index);
      
public: //FDL使用方法
   SMPID getFirstSMPID();
   SMPID getNextSMPID(SMPID cursmpid,String &msg);
   SMPID getEndSMPID();

   
public: //Debug使用方法
   void PrintFlow();
   
private:
   SMPFLOW_ITEM  m_flowData[MAX_SMPFLOW_ITEM];

};	

#endif
