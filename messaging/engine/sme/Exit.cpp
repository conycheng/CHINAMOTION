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
#include "../include/MacroFun.h"
#include "../include/utility.h"
#include "../include/VarHouse.h"
#include "../include/DbgLog.h"
#include "../include/SME.h"

#include "../include/Exit.h"

extern "C" {
#include <values.h>	
}	
/********************************************
  Exit元素
********************************************/

CExit::CExit() {

}

CExit::CExit(SMEID smeid, CVarHouse *pVars) : CSME(SME_EXIT, smeid) {
    m_pVars = pVars;
}

CExit::~CExit() {
    //LOG("~CExit()");
}

//XPL使用方法

int CExit::getEvtList(SMEEVT_ITEM evtlist[]) {
    SMEEVT_ITEM  EvtList[1];
    REGEVT(0, "onOK", 0);
    memcpy(evtlist, EvtList, sizeof(EvtList));
    return sizeof(EvtList) / sizeof(SMEEVT_ITEM);
}

void CExit::debug()
{
    cout <<"退出SME：CExit(ID:" << getID() << ")" << endl;
    cout <<"----------" << endl;

}

//FDL使用方法
EVENT CExit::toDo() {
    SMELOG("-->退出SME");	
    return onOK;
}

