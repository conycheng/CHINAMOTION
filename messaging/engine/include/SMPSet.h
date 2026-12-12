/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _SMPSET_H
#define _SMPSET_H

/*********************************************
    一个SMP内所有的SMP对象管理类。
**********************************************/

class CSMPSet
{
public:
   static const int MAX_COUNTS = MAX_SMP_COUNTS;
   
public:
   CSMPSet();
   virtual ~CSMPSet();

public: //XPL使用的方法
   Bool addSMP(SMPID smpid,PCSMP  pSmp);
   Bool delSMP(SMPID smpid);
        
public: //FDL使用的方法
   Bool getSMP(SMPID smpid,PCSMP &pSmp);
   Bool getSMP(PCSMP &pSmp); //如果一个Service中只有一个SMP，则无需定位，直接放回。
   int  getSMPCounts() { return m_nCounts; }
   Bool listSMP(int index,PCSMP &pSmp);
        
private:
  SMPHashtable m_SmpHash;
  
  int          m_nCounts;
  SMPID*       m_smpidList;
  
};

#endif
