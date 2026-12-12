/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*****************************************************************
 *     润迅短信业务中间件 CM Short Message Short Middleware
 *     Code: curber.     Date: 2002-06-27.
 *     Note
 *         Modify:
 *
 *****************************************************************/
 #include "../include/inc.h"
#include "../include/base.h"
#include "../include/Date.h"
#include "../include/utility.h"
#include "../include/VarHouse.h"
#include "../include/DbgLog.h"
#include "../include/SME.h"

#include "../include/SMEFlow.h"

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

CSMEFlow::CSMEFlow() {
}
CSMEFlow::~CSMEFlow() {
   //LOG("~CSMEFlow()");
}

//XPL使用方法

void CSMEFlow::addItem(int index, SMEFLOW_ITEM* pItem) {
    memcpy(&m_flowData[index], pItem, sizeof(SMEFLOW_ITEM));
}
void CSMEFlow::delItem(int index) {
    memset(&m_flowData[index], 0x00, sizeof(SMEFLOW_ITEM));
}

//FDL使用方法
SMEID CSMEFlow::getFirstSMEID() {
    //cursmeid event nextsmeid
    //0        0     xx
    //表示是入口。
    Bool found = false;
    int i = 0;
    for (i = 0; i < MAX_ITEM; i++) {
        if (m_flowData[i].cursmeid == 0
                && m_flowData[i].event == 0
                && m_flowData[i].nextsmeid != 0) {
            found = true;
            break;
        }
    }

    if (!found)
        return 0; //没有入口.

    return m_flowData[i].nextsmeid;
}

SMEID CSMEFlow::getNextSMEID(SMEID cursmeid, EVENT evt) {
    Bool found = false;
    int i = 0;
    for (i = 0; i < MAX_ITEM; i++) {
        if (m_flowData[i].cursmeid == cursmeid && m_flowData[i].event == evt) {
            found = true;
            break;
        }
    }
    if (!found)
        return 0; //没有下一个SME.

    return m_flowData[i].nextsmeid;
    
}

SMEID CSMEFlow::getEndSMEID() {
    //cursmeid event nextsmeid
    //xx        0    0
    //表示是入口。
    Bool found = false;
    int i = 0;
    for (i = 0; i < MAX_ITEM; i++) {
        if (m_flowData[i].cursmeid != 0
                && m_flowData[i].event == 0
                && m_flowData[i].nextsmeid == 0) {
            found = true;
            break;
        }
    }

    if (!found)
        return 0; //没有入口.

    return m_flowData[i].cursmeid;
}

void CSMEFlow::PrintFlow() {
    int i = 0;
    for (i = 0; i < MAX_ITEM; i++) {
        printf("SMEFLOW[%05d]:cursmeid:%d,event:%d,nextsmeid:%d\n",
               i, m_flowData[i].cursmeid, m_flowData[i].event, m_flowData[i].nextsmeid);
    }

}


