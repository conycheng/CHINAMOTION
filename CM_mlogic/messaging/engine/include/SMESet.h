/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _SMESET_H
#define _SMESET_H
  
/*********************************************
    一个SMP内所有的SME对象管理类。
**********************************************/

class CSMESet {
public:
    static const int MAX_COUNTS	= MAX_SME_COUNTS;

public:
    CSMESet();
    virtual ~CSMESet();

public:  //XPL使用的方法
    Bool addSME(SMEID smeid, PCSME pSme);
    Bool delSME(SMEID smeid);

public:  //FDL使用的方法
    Bool getSME(SMEID smeid, PCSME &pSme);

    //因为一个SMESet只可能有一个SME_SENDMSG和SME_RECVMSG.
    //所以对于只有唯一一个SME的元素支持通过SMETYPE定位SME。
    SMEID getSMEID(SMETYPE smetype);
    
    //取集合中同一类型元素的ID列表.
    int getSMEListID(SMETYPE smetype,SMEID smeid[]);

private:
    SMEHashtable m_SmeHash;
    int m_nCounts;

};

#endif
