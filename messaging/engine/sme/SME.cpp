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
#include "../include/VarHouse.h"
#include "../include/DbgLog.h"
#include "../include/SME.h"

/**************************************************
   SME基类，所有短信模板元素都继承SME基类
 **************************************************/
//CDbgLog* CSME::m_pLog = new CDbgLog();
 
CSME::CSME() {
    m_nSMETYPE = SME_NULL;
    m_nSMEID = 0;
    m_pLog = 0;
}

CSME::CSME(SMETYPE smetype, SMEID smeid) {
    m_nSMETYPE = smetype;
    m_nSMEID = smeid;
    //m_pLog = new CDbgLog();
}

CSME::~CSME() {
   //LOG("~CSME()");    
   //delete m_pLog;    	
    
}

void CSME::debug() {
    cout << "debug" << endl;
    return;
}

EVENT CSME::toDo() {
    cout << "toDo" << endl;
    return 0;
}


SMETYPE CSME::getType() {
    return m_nSMETYPE;
}

SMEID CSME::getID() {
    return m_nSMEID;
}

void  CSME::setSMELog(CDbgLog *pLog)
{
    m_pLog = pLog;	
}
	
