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
#include "../include/Assign.h"

/**************************************************
   Assign元素类。
 **************************************************/

CAssign::CAssign() {
    m_strName = "";
    m_strValue = "";
}

CAssign::CAssign(SMEID smeid, CVarHouse *pVars) : CSME(SME_ASSIGN, smeid) {
    m_strName = "";
    m_strValue = "";
    m_pVars = pVars;
}

CAssign::~CAssign() {
    //LOG("~CAssign()");
}

int CAssign::getEvtList(SMEEVT_ITEM evtlist[]) {
    SMEEVT_ITEM  EvtList[2];
    REGEVT(0, "onOK", 0);
    REGEVT(1, "onError", 1);
    memcpy(evtlist, EvtList, sizeof(EvtList));
    return sizeof(EvtList) / sizeof(SMEEVT_ITEM);
}

void CAssign::setExpress(String name, String strValue) {
    m_strName = name;
    m_strValue = strValue;
}

void CAssign::debug()
{
    cout <<"赋值SME：CAssign(ID:" << getID() << ")" << endl;
    cout <<"\t--变量名:" << m_strName << endl;
    cout <<"\t--变量值表达式:" << m_strValue << endl;
    cout <<"----------" << endl;
}

EVENT CAssign::toDo() 
{
    SMELOG("-->赋值SME");	    	
    String left_var = "";        
    if(false == UTIL::convertNormal(m_pVars, m_strName, left_var))
         left_var = m_strName;
     
    VARTYPE lefttype;
    if(false == m_pVars->isExist(left_var,lefttype)){              
    	 SMELOG("变量名不存在");
         return onERROR;
    }     
         
    //现在left_var ="a[5]","a[]", "a"三种形式.
    
    //////////////////////////////////////////
    Int    iVal;
    Float  fVal;
    String sVal;
    Bool   bVal;
    Date   dVal;
    //////////////////////////////////////////
    String right_var = "";
    String rigth = "";
    if(true == UTIL::convertNormal(m_pVars, m_strValue, right_var)){
        //右边是变量        
        VARTYPE righttype;
        if (false == m_pVars->isExist(right_var, righttype)) {
            SMELOG("变量表达式中的变量不存在");        	
            return onERROR;         //右边的变量没有定义
        }
        else {
            if (lefttype != righttype) {  //左右两边的数据类型不匹配。
                SMELOG("变量类型不匹配");
                return onERROR;
            }
        }

        switch (righttype) {
            case XMLINT:
                m_pVars->getVar(right_var, iVal);                
                m_pVars->setVar(left_var, (PInt)&iVal);
                break;
            case XMLFLOAT:
                m_pVars->getVar(right_var, fVal);
                m_pVars->setVar(left_var, (PFloat)&fVal);
                break;
            case XMLSTRING:
                m_pVars->getVar(right_var, sVal);
                m_pVars->setVar(left_var, (PString)&sVal);
                break;
            case XMLBOOL:
                m_pVars->getVar(right_var, bVal);
                m_pVars->setVar(left_var, (PBool)&bVal);
                break;
            case XMLDATE:
                m_pVars->getVar(right_var, dVal);
                m_pVars->setVar(left_var, (PDate)&dVal);
                break;
            default:
                return onERROR;    
        }

    } else { //右边是具体的值: <assign a[1] ="1">或者<assign a[] = "1,2,3,4,5">
        
        String basename = "";
        char tmp[32] = { 0 };
        int i = 0;

        String valueArray[MAX_VALUE_COUNTS];
        int varsize = 0;
        int valuesize = 0;
        varsize = UTIL::getArraySize(left_var);        

        switch (lefttype) {
            case XMLINT:
                if (varsize == 1) {
                    iVal = atoi(m_strValue.c_str());
                    m_pVars->setVar(left_var, (PInt)&iVal);
                    break;
                }
                if (varsize != 1){ // -1 或者 > 1
	                //left是"a[ ]"的形式.
	                valuesize = UTIL::parseMsg(m_strValue, ',', valueArray);
	                for (i = 0; i < valuesize; i++) {
	                    //凑成"a[2]"的形式.
	                    basename = UTIL::getArrayBaseName(left_var);
	                    sprintf(tmp, "%s[%d]", basename.c_str(), i);
	                    iVal = atoi(valueArray[i].c_str());
	                    m_pVars->setVar(tmp, (PInt)&iVal);
	                }
                }
                break;
            case XMLFLOAT:
                if (varsize == 1) {
                    fVal = atol(m_strValue.c_str());
                    m_pVars->setVar(left_var, (PFloat)&fVal);
                    break;
                }
                if (varsize != 1){ // -1 或者 > 1
	                //left是"a[ ]"的形式.
	                valuesize = UTIL::parseMsg(m_strValue, ',', valueArray);
	                //left是"a[ ]"的形式.
	                for (i = 0; i < valuesize; i++) {
	                    //凑成"a[2]"的形式.
	                    basename = UTIL::getArrayBaseName(left_var);
	                    sprintf(tmp, "%s[%d]", basename.c_str(), i);
	                    fVal = atol(valueArray[i].c_str());
	                    m_pVars->setVar(tmp, (PFloat)&fVal);
	                }
                }
                break;
            case XMLSTRING:
                if (varsize == 1) {
                    sVal = m_strValue;
                    m_pVars->setVar(left_var, (PString)&sVal);
                    break;
                }
                if (varsize != 1){ // -1 或者 > 1
	                //left是"a[ ]"的形式.
	                valuesize = UTIL::parseMsg(m_strValue, ',', valueArray);
	                //left是"a[ ]"的形式.
	                for (i = 0; i < valuesize; i++) {
	                    //凑成"a[2]"的形式.
	                    basename = UTIL::getArrayBaseName(left_var);
	                    sprintf(tmp, "%s[%d]", basename.c_str(), i);
	                    sVal = valueArray[i];
	                    m_pVars->setVar(tmp, (PString)&fVal);
	                }
                }
                break;
            case XMLBOOL:
                if (varsize == 1) {
                    bVal = (m_strValue == "TRUE") ? true : false;
                    m_pVars->setVar(left_var, (PBool)&bVal);
                    break;
                }

                if (varsize != 1){ // -1 或者 > 1
	                //left是"a[ ]"的形式.
	                valuesize = UTIL::parseMsg(m_strValue, ',', valueArray);
	                //left是"a[ ]"的形式.
	                for (i = 0; i < valuesize; i++) {
	                    //凑成"a[2]"的形式.
	                    basename = UTIL::getArrayBaseName(left_var);
	                    sprintf(tmp, "%s[%d]", basename.c_str(), i);
	                    bVal = (valueArray[i] == "TRUE") ? true : false;
	                    m_pVars->setVar(tmp, (PBool)&bVal);
	                }
                }
                break;
            case XMLDATE:
                if (varsize == 1) {
                    dVal = Date(m_strValue.c_str());
                    m_pVars->setVar(left_var, (PDate)&dVal);
                    break;
                }
                if (varsize != 1){ // -1 或者 > 1
	                //left是"a[ ]"的形式.
	                valuesize = UTIL::parseMsg(m_strValue, ',', valueArray);                
	                //left是"a[ ]"的形式.
	                for (i = 0; i < valuesize; i++) {
	                    //凑成"a[2]"的形式.
	                    basename = UTIL::getArrayBaseName(left_var);
	                    sprintf(tmp, "%s[%d]", basename.c_str(), i);
	                    dVal = Date(valueArray[i].c_str());
	                    m_pVars->setVar(tmp, (PDate)&dVal);
	                }
                }
                break;
            default:
                return onERROR;    
        }

    }

    return onOK;
}
