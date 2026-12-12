/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*****************************************************************
 *     润迅短信业务中间件 CM Short Message Service Middleware
 *     Code: curber.     Date: 2002-07-23.
 *     Note
 *         Modify:增加DLL_RETRY出口，对应Dll函数返回retry。curber.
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
#include "../include/DllCall.h" 

extern "C" {
#include    <dlfcn.h>	
}	
/*************************************************
  存储过程元素
**************************************************/

CDllCall::CDllCall() {
    m_nParamCounts = 0;

}

CDllCall::CDllCall(SMEID smeid, CVarHouse* pVars) : CSME(SME_DLLCALL, smeid) {
    m_nParamCounts = 0;
    m_pVars = pVars;

}

CDllCall::~CDllCall() {
    //LOG("~CDllCall");

}

//XPL使用方法
int CDllCall::getEvtList(SMEEVT_ITEM evtlist[]) {
    SMEEVT_ITEM  EvtList[2];
    REGEVT(0, "onOK", 0);
    REGEVT(1, "onError", 1);
//    REGEVT(2, "onRetry", 2);
    memcpy(evtlist, EvtList, sizeof(EvtList));
    return sizeof(EvtList) / sizeof(SMEEVT_ITEM);
}

void CDllCall::setFuncName(String strFuncName) //step 2
{
    m_strFuncName = strFuncName;
}

void CDllCall::setParamCounts(int nParamCounts)
{
    m_nParamCounts = nParamCounts;
}

void CDllCall::setParam(int index, int inORout,String paramtype, String paramvalue) //step 3...n
{
    if (index >= PARAM_COUNTS)
        return ;

    m_nIndicatorArray[index] = inORout;
    m_strParamTypeArray[index] = paramtype;
    m_strParamVarArray[index] = paramvalue;

}

void CDllCall::debug()
{
    cout <<"调用外部函数SME:CDllCall(ID:" << getID() << ")" << endl;
    cout <<"\t--函数名称:" << m_strFuncName << endl;
    for(int i=0; i<m_nParamCounts; i++){
    cout <<"\t--第" << i <<"个参数的方向:" << ((m_nIndicatorArray[i]==1)?"输入":"输出") << endl;
    cout <<"\t--第" << i <<"个参数的类型:" << m_strParamTypeArray[i] << endl;
    cout <<"\t--第" << i <<"个参数表达式:" << m_strParamVarArray[i] << endl;
    }
    cout <<"----------" << endl;

}

//FDL使用方法
EVENT CDllCall::toDo() 
{
    SMELOG("-->调用外部函数SME");	
    int i = 0;	
    int bRtn = DLL_ERROR;

    if (m_nParamCounts > PARAM_COUNTS){
    	SMELOG("参数个数太多");
        return onERROR;
    }    

    Bool  (*pfun)(... );     //指向要执行的函数
    
    pfun = dlsym(m_pDllLib->m_pLibHandle, m_strFuncName.c_str());
    const char* pr = dlerror();
    SMELOG("定位函数: %s", ((pr==0)?"OK":pr));
    if(pfun == 0) {
       return onERROR;
    }
       
    //下面开始分配变量空间。分配失败就放回错误.
    Bool  newOK = true;
    void* pv[PARAM_COUNTS] = { 0 };
    for (i = 0; i < m_nParamCounts; i++) {
        if (m_nIndicatorArray[i] == 1) { //输入参数:传递给Func。            
            void *pValue = getValueAddr(m_strParamVarArray[i], m_strParamTypeArray[i]);
            if(pValue == 0){
               SMELOG("不能取到变量/数据地址:%s",m_strParamVarArray[i].c_str());
               newOK = false;
               break;
            }   
            pv[i] = pValue;

        } else { //输出参数:从Func取值.           
            void *pSpace = newValueSpace(m_strParamVarArray[i]);
            if(pSpace == 0){
                SMELOG("不能分配变量空间:%s",m_strParamVarArray[i].c_str());
                newOK = false;
                break;
            }    
            pv[i] = pSpace;                       
        }

    } //end for.
    
    //判断是否所有的输入输出变量空间分配是否ok.
    if(newOK == false){
         for(i=0; i<m_nParamCounts; i++)
              delete [] pv[i];                
         return onERROR;   
    }             
    
    SMELOG("调用函数...");
    if(m_nParamCounts == 0){
    	bRtn = (*pfun)();
    }else if(m_nParamCounts == 1){
    	bRtn = (*pfun)(pv[0]);
    }else if(m_nParamCounts == 2){    	
    	bRtn = (*pfun)(pv[0],pv[1]);
    }else if(m_nParamCounts == 3){
    	bRtn = (*pfun)(pv[0],pv[1],pv[2]);
    }else if(m_nParamCounts == 4){
    	bRtn = (*pfun)(pv[0],pv[1],pv[2],pv[3]);
    }else if(m_nParamCounts == 5){
    	bRtn = (*pfun)(pv[0],pv[1],pv[2],pv[3],pv[4]);
    }else if(m_nParamCounts == 6){
    	bRtn = (*pfun)(pv[0],pv[1],pv[2],pv[3],pv[4],pv[5]);
    }else if(m_nParamCounts == 7){
    	bRtn = (*pfun)(pv[0],pv[1],pv[2],pv[3],pv[4],pv[5],pv[6]);
    }else if(m_nParamCounts == 8){
    	bRtn = (*pfun)(pv[0],pv[1],pv[2],pv[3],pv[4],pv[5],pv[6],pv[7]);
    }else if(m_nParamCounts == 9){
    	bRtn = (*pfun)(pv[0],pv[1],pv[2],pv[3],pv[4],pv[5],pv[6],pv[7],pv[8]);
    }else if(m_nParamCounts == 10){
    	bRtn = (*pfun)(pv[0],pv[1],pv[2],pv[3],pv[4],pv[5],pv[6],pv[7],pv[8],pv[9]);
    }
    
    if(bRtn == DLL_OK)    SMELOG("调用函数: 成功");
    if(bRtn == DLL_ERROR) SMELOG("调用函数: 失败");
    if(bRtn == DLL_RETRY) SMELOG("调用函数: 重试");
      
    //清除输入参数分配的空间。
    for (i = 0; i < m_nParamCounts; i++) {
           if (m_nIndicatorArray[i] == 1)
               delete [] pv[i];
    } 

        
    if(bRtn == DLL_ERROR){ //调用不成功。返回错误。
    	for (i = 0; i < m_nParamCounts; i++) {
           if (m_nIndicatorArray[i] == 0)
               delete [] pv[i];
        }   
        return onERROR;               	
    }
  
    if(bRtn == DLL_RETRY){ //调用不成功。重试
    	for (i = 0; i < m_nParamCounts; i++) {
           if (m_nIndicatorArray[i] == 0)
               delete [] pv[i];
        }   
        return onERROR;   //应该返回onRETRY            	
    }
        
    for (i = 0; i < m_nParamCounts; i++) {
        if (m_nIndicatorArray[i] == 0) {  //输出：从Func返回。
            //把输出存到变量中。
            saveValueToVar(m_strParamVarArray[i],pv[i]);
            delete [] pv[i];
        }
    } //end for
         
    return onOK;
}

void *CDllCall::getValueAddr(String strVarNameOrValue,String strVarType)
{
    void *pv = 0;		
    String exp_var = "";       
    if(false == UTIL::convertNormal(m_pVars, strVarNameOrValue, exp_var)){
    	//输入参数不是变量。
         if(strVarType=="STRING" || strVarType =="string"){
             char *ps = new char[strVarNameOrValue.length()+1];
             memset(ps,0x00,strVarNameOrValue.length()+1);
             strcpy(ps,strVarNameOrValue.c_str());
             pv = ps;
         }else if(strVarType=="INT" || strVarType =="int"){
              Int *pi = new Int[1];
              pi[0] = atoi(strVarNameOrValue.c_str());	
              pv = pi;
         }else if(strVarType=="FLOAT" || strVarType =="float"){
              Float *pf = new Float[1];
              pf[0] = atof(strVarNameOrValue.c_str());	
              pv = pf;
         }else if(strVarType=="DATE" || strVarType =="date"){
              char *pd = new char[strlen(DATETEMP)+1];
              memset(pd,0x00,strlen(DATETEMP)+1);
              strcpy(pd,strVarNameOrValue.c_str());	
              pv = pd;
         }else if(strVarType=="BOOL" || strVarType =="bool"){
              Bool *pb =new Bool[1];
              pb[0] = (strVarNameOrValue == BOOLTRUE) ? true : false;
              pv = pb;
         }	
        		         		
         return pv;
    }     
         
    //现在exp_var ="a[5]", "a"三种形式.
    VARTYPE type;
    if (false == m_pVars->isExist(exp_var, type)) {
    	SMELOG("变量没有定义:%s", exp_var.c_str());
        return 0; //变量没有定义，不能赋值.
    }
    ///////////////////
    String stmp,dtmp;
    char *pString,*pDate;
    Int itmp;
    Int *pInt;
    Float ftmp;
    Float *pFloat;
    //Date dtmp;
    //Date *pDate;
    Bool btmp;
    Bool *pBool;
    /////////////////
    switch(type){
    	case XMLSTRING:
    	     //String stmp;   	     
    	     pString = new char[OUT_LEN+1];
    	     memset(pString,0x00,OUT_LEN+1);
    	     m_pVars->getVar(exp_var,stmp);
    	     strcpy(pString,stmp.c_str());
             pv = pString;       	
    	     break;
    	case XMLINT:
    	     //Int itmp;
    	     pInt = new Int[1];
    	     m_pVars->getVar(exp_var,itmp);
    	     pInt[0] = itmp;
             pv = pInt;
    	     break;
    	case XMLFLOAT:
    	     //Float ftmp;
    	     pFloat = new Float[1];
    	     m_pVars->getVar(exp_var,ftmp);
    	     pFloat[0] = ftmp;
             pv = pFloat;    	
    	     break;
    	case XMLDATE: 
    	     //String dtmp;   	     
    	     pDate = new char[strlen(DATETEMP)+1];
    	     memset(pDate,0x00,strlen(DATETEMP)+1);
    	     m_pVars->getVar(exp_var,dtmp);
    	     strcpy(pDate,dtmp.c_str());
             pv = pDate;     	
    	     break;
    	case XMLBOOL:
    	     //Bool btmp;
    	     pBool = new Bool[1];
    	     m_pVars->getVar(exp_var,btmp);
    	     pBool[0] = btmp;
             pv = pBool;    	
    	     break;    	
    	default:
    	     cout << "CDllCall.cpp Error!" << endl;
    	                         
    }
    
    return pv;		
}	

void *CDllCall::newValueSpace(String strVarName)
{
    String exp_var = "";       
    if(false == UTIL::convertNormal(m_pVars, strVarName, exp_var)){
    	 SMELOG("不是变量表达式:%s",strVarName.c_str());
         return 0;
    }     
         
    //现在exp_var ="a[5]", "a"三种形式.

    VARTYPE type;
    if (false == m_pVars->isExist(exp_var, type)) {
    	SMELOG("变量没有定义:%s", exp_var.c_str());
        return 0; //变量没有定义，不能赋值.
    }
    void *pv = 0;
    /////////////
    Int *pInt;
    Float *pFloat;
    Bool *pBool;
    char *pDate;
    char *pString;
    /////////////	
    switch(type){
        case XMLINT:	
           pInt = new Int[1];
           pv = pInt;
           break;
        case XMLFLOAT:
           pFloat = new Float[1];
           pv = pFloat;
           break;
        case XMLBOOL:
           pBool = new Bool[1];
           pv = pBool;
           break;
        case XMLDATE:
           pDate = new char[strlen(DATETEMP)+1];
           memset(pDate,0x00,strlen(DATETEMP)+1);
           pv = pDate;
           break;
        case XMLSTRING:
           pString = new char[OUT_LEN+1];
           memset(pString,0x00,OUT_LEN+1);
           pv = pString;
           break;
        default:
           SMELOG("CDllCall.cpp Error!");
    }
    
    return pv;
}            
            
            
Bool CDllCall::saveValueToVar(String strVarName,void *value){
    
    String exp_var = "";       
    if(false == UTIL::convertNormal(m_pVars, strVarName, exp_var)){
         return false;
    }     
         
    //现在exp_var ="a[5]", "a"三种形式.

    VARTYPE type;
    if (false == m_pVars->isExist(exp_var, type)) {
        return false; //变量没有定义，不能赋值.
    }
    //////////////////
    Date   dtmp;
    String stmp = "";
    //////////////////
    switch (type) {
        case XMLINT:
            m_pVars->setVar(exp_var, (PInt)value);
            break;
        case XMLFLOAT:
            m_pVars->setVar(exp_var, (PFloat)value);
            break;
        case XMLSTRING:
            stmp = (char*)value;
            m_pVars->setVar(exp_var, (PString)&stmp);
            break;
        case XMLBOOL:
            m_pVars->setVar(exp_var, (PBool)value);
            break;
        case XMLDATE:
            dtmp = (char*)value;
            m_pVars->setVar(exp_var, (PDate)&dtmp);
            break;
        default:
            return false;
    };

    return true;

}

