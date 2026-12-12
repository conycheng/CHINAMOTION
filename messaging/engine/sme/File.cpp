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
#include "../include/Date.h"
#include "../include/utility.h"
#include "../include/VarHouse.h"
#include "../include/DbgLog.h"
#include "../include/SME.h"

#include "../include/File.h" 
/***********************************
     File元素对象
 ***********************************/

CFile::CFile() {
    m_fileName = "";
    m_varName = "";
    m_pVars = 0;
   
}

CFile::CFile(SMEID smeid, CVarHouse* pVars) : CSME(SME_FILE, smeid) {
    m_fileName = "";
    m_varName = "";
    m_pVars = pVars;
}

CFile::~CFile() {
   //LOG("~CFile()"); 
}
//XPL方法
int CFile::getEvtList(SMEEVT_ITEM evtlist[]) {
    SMEEVT_ITEM  EvtList[2];
    REGEVT(0, "onOK", 0);
    REGEVT(1, "onError", 1);
    memcpy(evtlist, EvtList, sizeof(EvtList));
    return sizeof(EvtList) / sizeof(SMEEVT_ITEM);
}

void CFile::setFileName(String& filename) {
    m_fileName = filename;
}

void CFile::setToVarName(String& varname) {
    m_varName = varname;
}

void CFile::setEncode(String& code) {
    m_preCode = code;
}
void CFile::debug()
{
    cout <<"文件数据源：CFile(ID:" << getID() << ")" << endl;
    cout <<"\t--文件名:" << m_fileName << endl;
    cout <<"\t--变量名:" << m_varName << endl;
    cout <<"\t--内容编码:" << m_preCode << endl;
    cout <<"----------" << endl;

}

//FDL方法
EVENT CFile::toDo() {
    SMELOG("-->文件数据源SME");	
    //文件名是否是变量形式
    String filename_var = "";
    String filename = "";
    
    if(true == UTIL::convertNormal(m_pVars, m_fileName, filename_var)){
       if(false == m_pVars->getVar(filename_var, filename)){
       	   SMELOG("错误：文件名不存在");
           return onERROR;
       }    
    }else
       filename = m_fileName;   
                       	
    String save_var = "";  
    if(true == UTIL::convertNormal(m_pVars,m_varName, save_var)){
       VARTYPE type;
       m_pVars->isExist(save_var,type);
       if (type != XMLSTRING){
       	   SMELOG("错误：变量不是STRING数据类型");
           return onERROR;    
       }           
    }else{
       SMELOG("错误：变量不存在");
       return onERROR;
    }   

    String msg = "";
#define BUFSIZE    256
    char data[BUFSIZE];
    char encode_data[BUFSIZE*2 + 1];

    ifstream inFile(filename.c_str(), ios::in);
    if (!inFile) {        
        SMELOG("错误：不能打开文件");
        return onERROR;
    }

    int counts = 0;
    do {
        memset(data, 0x00, sizeof(data));
        inFile.read(data, BUFSIZE);
        counts = inFile.gcount();
        if (m_preCode == "TRUE" || m_preCode == "true") {
            memset(encode_data, 0x00, sizeof(encode_data));
            UTIL::encode(encode_data, data, counts);
            msg += encode_data;
        } else {
            msg += data;
        }

    } while (counts == BUFSIZE);

    //存入到变量中去.

    m_pVars->setVar(save_var, (PString)&msg);

    return onOK;

}

