/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*****************************************************************
 *     润迅短信业务中间件 CM Short Message Service Middleware
 *     Code: curber.     Date: 2002-08-10.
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

#include "../include/DllLib.h" 

extern "C" {
#include    <dlfcn.h>	
}
   	
//构造对象
CDllLib::CDllLib()
{
    m_strLibrary = "";
    m_libOK = false;
}	

CDllLib::CDllLib(SMEID smeid,CVarHouse* pVars): CSME(SME_DLLLIB, smeid) {
    m_pVars = pVars;
    m_libOK = false;	
}

CDllLib::~CDllLib()
{
   if(m_libOK == true){
       SMELOG("开始关闭库: %s ...", m_strLibrary.c_str());
       callClrFun();     //清除函数。 
       //close library.
       dlclose(m_pLibHandle);
       const char* pr = dlerror();
       SMELOG("关闭库: %s",((pr==0)?"OK":pr));
   }		
}	
   
//XPL使用方法
int  CDllLib::getEvtList(SMEEVT_ITEM evtlist[])
{
    SMEEVT_ITEM  EvtList[2];
    REGEVT(0, "onOK", 0);
    REGEVT(1, "onError", 1);
    memcpy(evtlist, EvtList, sizeof(EvtList));
    return sizeof(EvtList) / sizeof(SMEEVT_ITEM);	
}	
void CDllLib::setLibrary(String strLibrary)
{
    m_strLibrary = strLibrary;	
}	
void CDllLib::debug()
{
    cout <<"打开动态库SME:CDllLib(ID:" << getID() << ")" << endl;
    cout <<"\t--函数库:" << m_strLibrary << endl;   
    cout <<"----------" << endl;	
}	
   
//FDL使用方法
EVENT CDllLib::toDo()
{
    SMELOG("-->打开外部库SME");	

    if (m_strLibrary == ""){
    	SMELOG("无效库名");
        return onERROR;
    }    

    ///打开Dll
    if(m_libOK == true)
        return onOK;
    
    m_pLibHandle = dlopen(m_strLibrary.c_str(), RTLD_NOW);
    const char* pr = dlerror();
    SMELOG("打开DLL库: %s", ((pr==0)?"OK":pr));
    if(m_pLibHandle == 0){ 
       m_libOK = false;   	
       return onERROR;	
    }   
    
    m_libOK = true;   
    callInitFun();  //init函数.
    return onOK;   
}	
   
void CDllLib::callClrFun() 
{
    if(m_libOK == false)
        return;
        
    void  (*pfun)();     //指向要执行的函数
    
    pfun = dlsym(m_pLibHandle, "func_break");
    const char* pr = dlerror();
    //SMELOG("定位fun_break()函数: %s", ((pr==0)?"OK":pr));
    if(pfun == 0) {
       return;
    } 
    
    (*pfun)();
   
    pr = dlerror();
    //SMELOG("调用fun_break()函数: %s",((bRtn==true)?"OK":"FAIL"));    
    
    return;
}	

void CDllLib::callInitFun() 
{
    if(m_libOK == false)
        return;
         
    void  (*pfun)();     //指向要执行的函数
    
    pfun = dlsym(m_pLibHandle, "func_init");
    const char* pr = dlerror();
    //SMELOG("定位fun_break()函数: %s", ((pr==0)?"OK":pr));
    if(pfun == 0) {
       return;
    } 
    
    (*pfun)();
   
    pr = dlerror();
    //SMELOG("调用fun_break()函数: %s",((bRtn==true)?"OK":"FAIL"));    
    
    return;
}
