/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*****************************************************************
 *     润迅短信业务中间件 CM Short Message Short Middleware
 *     Code: curber.     Date: 2002-07-17.
 *     Note
 *         Modify: 
 *
 *****************************************************************/
#include "../include/inc.h"
#include "../include/base.h"
#include "../include/MacroFun.h"
#include "../include/Date.h"
#include "../include/utility.h"
#include "../include/VarHouse.h"
#include "../include/DbgLog.h"
#include "../include/SME.h"

#include "../include/Sleep.h" 

extern "C" {
#include <unistd.h>	
}
	
/*************************************************
  Sleep元素
**************************************************/
CSleep::CSleep()
{
    m_lTime = 100;	
}	
CSleep::CSleep(SMEID smeid,CVarHouse* pVars) : CSME(SME_SLEEP, smeid)
{
    m_lTime = 100;    	
    m_pVars = pVars;    	
}	
CSleep::~CSleep()
{
    //LOG("~CSleep()");	
}	
   
//XPL使用方法
int  CSleep::getEvtList(SMEEVT_ITEM evtlist[])
{
    SMEEVT_ITEM  EvtList[1];
    REGEVT(0, "onOK", 0);
    memcpy(evtlist, EvtList, sizeof(EvtList));
    return sizeof(EvtList) / sizeof(SMEEVT_ITEM);	
}

void CSleep::setSleepTime(ULONG ltime)
{
    m_lTime = ltime;	
}
	
void CSleep::debug()
{
    cout <<"休眠SME：CSleep(ID:" << getID() << ")" << endl;
    cout <<"\t--休眠时间(微秒):" << m_lTime << endl;
    cout <<"----------" << endl;	
}	
  
//FDL使用方法   
EVENT  CSleep::toDo()
{
	pthread_setcancelstate(PTHREAD_CANCEL_ENABLE,0);
	
    SMELOG("-->休眠SME");	
    /*
    UINT times = m_lTime/100;
    UINT left = m_lTime%100;
    for(int i=0; i<times; i++){
    	SMELOG("usleep(100) %d times", i);
    	pthread_testcancel();
    	usleep(100);
    	pthread_testcancel();
    }
    usleep(left);
    */
    pthread_testcancel();
    usleep(m_lTime);
    pthread_testcancel();
	pthread_setcancelstate(PTHREAD_CANCEL_DISABLE,0);
        
    return onOK;
}	
