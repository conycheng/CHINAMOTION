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

#include "../include/Var.h"

extern "C" {
#include <values.h>	
}	
/********************************************
  变量声明元素
********************************************/

CVar::CVar() {
    m_strName = "";
    m_strType = "";
    m_strValue = "";

}
CVar::CVar(SMEID smeid, CVarHouse *pVars) : CSME(SME_VAR, smeid) {
    m_strName = "";
    m_strType = "";
    m_strValue = "";
    m_pVars = pVars;

}
CVar::~CVar() {
    //LOG("~CVar()");
}

//XPL使用方法

int CVar::getEvtList(SMEEVT_ITEM evtlist[]) {
    SMEEVT_ITEM  EvtList[2];
    REGEVT(0, "onOK", 0);
    REGEVT(1, "onError", 1);
    memcpy(evtlist, EvtList, sizeof(EvtList));
    return sizeof(EvtList) / sizeof(SMEEVT_ITEM);
}

void CVar::setExpress(String name, String strType, String strValue) {
    m_strName = name;
    m_strType = strType;
    m_strValue = strValue;
}
void CVar::debug()
{
    cout <<"变量声明SME：CVar(ID:" << getID() << ")" << endl;
    cout <<"\t--变量名:" << m_strName << endl;
    cout <<"\t--变量类型:" << m_strType << endl;
    cout <<"\t--变量值:" << m_strValue << endl;
    cout <<"----------" << endl;

}

//FDL使用方法
EVENT CVar::toDo() { //"  a[size]"
    //eg a[] = {1,2,3,4,5,6}" ,以逗号为分隔符.
    //   a[6] ={1,2,3,4,5,6}"
    //   @b =  100.
    SMELOG("-->变量声明SME");
    String valueArray[MAX_VALUE_COUNTS];
    int varsize = UTIL::getArraySize(m_strName);
    if (varsize > MAX_VALUE_COUNTS){
    	SMELOG("错误：数组太大");
        return onERROR;
    }    
    
    SMELOG("声明变量的单位个数:%d", varsize);
    int valuesize = 0;
               
    if (varsize == -1 ) { // "a[]的形式.根据值确定数组大小.
	    if(m_strValue != "")    
    		valuesize = UTIL::parseMsg(m_strValue, ',', valueArray);
    		
        varsize = valuesize;
    }
	
    if (varsize > 1 ) { // "a[3]的形式.根据数组大小.
	    if(m_strValue != "")    
    		valuesize = UTIL::parseMsg(m_strValue, ',', valueArray);    		
    }	
	
	if (varsize == 1) { //不是数组
		 valueArray[0] = m_strValue;	
		 valuesize = 1;	
	}
	
    SMELOG("声明变量初值的单位个数:%d", valuesize);
    
    //cout << "varsize:" << varsize << endl;
    //for (int k = 0; k < varsize; k++)
        //cout << " -----[" << k << "]:" << valueArray[k].c_str() << endl;

    //if (m_strName.find_first_of('@') != String::npos) //去掉'@'
    if(m_strName[0] == '@') //去掉'@' 2003.06.05
        m_strName = m_strName.substr(1);

    int i = 0;
    if (m_strType == "INT") {
           Int *pIntValue = new Int[varsize];
           for (i = 0; i < varsize; i++)   
               pIntValue[i] = 0; //MININT;  //赋初值
               
           for (i = 0; i < valuesize; i++) {
               //cout << "value:" << valueArray[i] << endl;
               pIntValue[i] = atoi(valueArray[i].c_str());
        
           }
           m_pVars->addVar(m_strName, (PInt)pIntValue, varsize);
           delete [] pIntValue;
    } else  if (m_strType == "FLOAT") {
           Float *pFloatValue = new Float[varsize];
           for (i = 0; i < varsize; i++)        
               pFloatValue[i] = 0; //MINFLOAT;  //赋初值

           for (i = 0; i < valuesize; i++) {
               pFloatValue[i] = atof(valueArray[i].c_str());

           }
           m_pVars->addVar(m_strName, (PFloat)pFloatValue, varsize);
           delete [] pFloatValue;
    } else  if (m_strType == "STRING") {
           String *pStringValue = new String[varsize];
           for (i = 0; i < varsize; i++)        
               pStringValue[i] = "";  //赋初值
                          
           for(i=0; i<valuesize; i++){
           	pStringValue[i] = valueArray[i];
           }
           m_pVars->addVar(m_strName, (PString)pStringValue, varsize);
           delete [] pStringValue; 
     } else  if (m_strType == "BOOL") {
           Bool *pBoolValue = new Bool[varsize];
           for (i = 0; i < varsize; i++)        
               pBoolValue[i] = false;  //赋初值           
               
           for (i = 0; i < valuesize; i++) {
               pBoolValue[i] = (valueArray[i] == "TRUE") ? true : false;

           }
           m_pVars->addVar(m_strName, (PBool)pBoolValue, varsize);
           delete [] pBoolValue;
     } else if (m_strType == "DATE") {
           Date *pDateValue = new Date[varsize];
           for (i = 0; i < varsize; i++)        
               pDateValue[i] = "000000000000";  //赋初值 "YYYYMMDDHHMMSS"
                          
           for (i = 0; i < valuesize; i++) {
               pDateValue[i] = Date(valueArray[i].c_str());
           }
           m_pVars->addVar(m_strName, (PDate)pDateValue, varsize);
           delete [] pDateValue;
     } else{
           SMELOG("错误：不可识别的数据类型");
           return onERROR;	 //不可识别的数据类型.
     }      


    return onOK;

}


