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

#include "../include/DS.h"
#include "../include/Proc.h"
#include "../include/SQL.h"

/*************************************************
  数据源元素
**************************************************/

CDS::CDS() {
    m_strUser = "";
    m_strPass = "";
    m_strDB = "";
    m_strHost = "";
    m_nPort = 1521;
    m_strConn = "";
    m_dbOK = false;
    m_pVars = 0;

    pOCISession = 0;
    pOCIServer = 0;
    pOCISvcCtx = 0;
    pOCIEnv = 0;
    pOCIError = 0;
}
CDS::CDS(SMEID smeid, CVarHouse* pVars) : CSME(SME_DS, smeid) {
    m_strUser = "";
    m_strPass = "";
    m_strDB = "";
    m_strHost = "";
    m_nPort = 1521;
    m_strConn = "";
    m_dbOK = false;
    m_pVars = pVars;

    pOCISession = 0;
    pOCIServer = 0;
    pOCISvcCtx = 0;
    pOCIEnv = 0;
    pOCIError = 0;
}
CDS::~CDS() {
    //LOG("~CDS()");

    //删除所有与CDS为基础的对象. 
    /*       
    list<PCSME>::iterator i;
    for(i = m_RelatedObjs.begin (); i!=m_RelatedObjs.end (); i++){
        PCSME pSME = *i; 
        SMETYPE type = pSME->getType();
		if(type == SME_PROC){
		    CProc *pProc = dynamic_cast<CProc*>(pSME);
	        delete pProc;	 
	    }
		if(type == SME_SQL){
		    CSQL *pSQL = dynamic_cast<CSQL*>(pSME);
	        delete pSQL;	 
	    }
	 }
	 */	
    //删除自身
    if(m_dbOK == true)
        Logoff();
}

int CDS::getEvtList(SMEEVT_ITEM evtlist[]) {
    SMEEVT_ITEM  EvtList[3];
    REGEVT(0, "onOK", 0);
    REGEVT(1, "onError", 1);
    REGEVT(2, "onDBError", 2);
    memcpy(evtlist, EvtList, sizeof(EvtList));
    return sizeof(EvtList) / sizeof(SMEEVT_ITEM);
}

void CDS::setUser(String strUser) {
    m_strUser = strUser;
}
void CDS::setPass(String strPass) {
    m_strPass = strPass;
}
void CDS::setDB(String strDB) {
    m_strDB = strDB;
}
void CDS::setHost(String strHost) {
    m_strHost = strHost;
}
void CDS::setPort(UINT nPort) {
    m_nPort = nPort;
}
void CDS::addRelatedObj(CSME* pRelatedObj)
{
   m_RelatedObjs.push_back(pRelatedObj); 
}
void CDS::debug()
{
    cout <<"数据库源SME: CDS(ID:" << getID() << ")" << endl;
    cout <<"\t--用户名:" << m_strUser << endl;
    cout <<"\t--密码:" << m_strPass << endl;
    cout <<"\t--数据库SID:" << m_strDB << endl;
    cout <<"----------" << endl;

}
EVENT CDS::toDo() {
    SMELOG("-->数据库源SME");
    if (m_dbOK == true){
    	SMELOG("数据库连接之前已经建立");
        return onOK;
    }    

    Logon();  
    SMELOG("数据库连接：%s",((m_dbOK==true)?"OK":"FAIL"));    
    
    if (m_dbOK)
        return onOK;
    else
        return onDBError;
}

/**************************
 *   连接数据库
 **************************/
void CDS::Logon() {
    SMELOG("数据库连接...");	
    sword status;
    /* Initialize OCI User Session Handle */
    pOCISession = (OCISession *) NULL;

    /* Initialize shared OCI handles */
    status = OCIInitialize((ub4)/*OCI_DEFAULT*/ OCI_THREADED, (dvoid *)0,
                  (dvoid * (*)(dvoid *, size_t)) 0,
                  (dvoid * (*)(dvoid *, dvoid *, size_t))0,
                  (void (*)(dvoid *, dvoid *)) 0 );

    /* Initialize Environment Handle */
    status = OCIEnvInit( (OCIEnv **) &pOCIEnv, OCI_DEFAULT, (size_t) 0, (dvoid **) 0 );

    /* Allocate Error Handle */
    status = OCIHandleAlloc( (dvoid *) pOCIEnv, (dvoid **) &pOCIError, OCI_HTYPE_ERROR,
                    (size_t) 0, (dvoid **) 0);

    /* Allocate Server Handle */
    status = OCIHandleAlloc( (dvoid *) pOCIEnv, (dvoid **) &pOCIServer, OCI_HTYPE_SERVER,
                    (size_t) 0, (dvoid **) 0);
    //checkerr(pOCIError, status);                    

    /* Allocate Service Context Handle */
    status = OCIHandleAlloc( (dvoid *) pOCIEnv, (dvoid **) &pOCISvcCtx, OCI_HTYPE_SVCCTX,
                    (size_t) 0, (dvoid **) 0);
    //checkerr(pOCIError, status);


    /* Connect to your Database Server */
    /* Note that : OCIServerAttach() creates an access path to the data server */
    /*             for OCI operations. */
    status = OCIServerAttach(pOCIServer, pOCIError, (text *) m_strDB.c_str(), m_strDB.length(), 0);
    //checkerr(pOCIError, status);
    
    /* Set attribute server context in the service context */
    status =  OCIAttrSet((dvoid *) pOCISvcCtx, OCI_HTYPE_SVCCTX, pOCIServer, (ub4) 0,
                      OCI_ATTR_SERVER, (OCIError *) pOCIError);
    //checkerr(pOCIError, status);

    /* Allocate Session Handle */
    status = OCIHandleAlloc((dvoid *) pOCIEnv, (dvoid **) &pOCISession,
                   (ub4) OCI_HTYPE_SESSION, (size_t) 0, (dvoid **) 0);
    //checkerr(pOCIError, status);
    
    OCIAttrSet((dvoid *) pOCISession, (ub4) OCI_HTYPE_SESSION,
               (dvoid *)m_strUser.c_str(), (ub4)m_strUser.length(),
               (ub4)OCI_ATTR_USERNAME, pOCIError);
    //checkerr(pOCIError, status);

    OCIAttrSet((dvoid *) pOCISession, (ub4) OCI_HTYPE_SESSION,
               (dvoid *)m_strPass.c_str(), (ub4)m_strPass.length(),
               (ub4)OCI_ATTR_PASSWORD, pOCIError);
    //checkerr(pOCIError, status);
    
    status = OCISessionBegin(pOCISvcCtx, pOCIError, pOCISession, OCI_CRED_RDBMS,
                                   (ub4) OCI_DEFAULT);
    checkerr(pOCIError, status);
    
    if (status != OCI_SUCCESS ) {        
        Logoff();
        return ;
    } else { //成功。
        OCIAttrSet((dvoid *) pOCISvcCtx, (ub4) OCI_HTYPE_SVCCTX,
                   (dvoid *) pOCISession, (ub4) 0,
                   (ub4) OCI_ATTR_SESSION, pOCIError);
    }

    m_dbOK = true;
    SMELOG("数据库连接已建立");

}

/********************
 *   断开连接
 *******************/
void CDS::Logoff() 
{
    SMELOG("结束数据库会话...");
    
    OCISessionEnd(pOCISvcCtx,pOCIError,pOCISession,OCI_DEFAULT);
    
    SMELOG("断开数据库连接...");
    if (pOCIEnv != 0)
        OCIServerDetach(pOCIServer, pOCIError, OCI_DEFAULT);
        
	SMELOG("释放数据库资源...");
    if (pOCIServer != 0)
        OCIHandleFree((dvoid *)pOCIServer, OCI_HTYPE_SERVER);

    if (pOCISvcCtx != 0)
        OCIHandleFree((dvoid *)pOCISvcCtx, OCI_HTYPE_SVCCTX);

    if (pOCIError != 0)
        OCIHandleFree((dvoid *)pOCIError, OCI_HTYPE_ERROR);

    m_dbOK = false;
    
    SMELOG("释放数据库连接完成");	
    
}

void CDS::checkerr(OCIError *errhp, sword status) {
    text errbuf[512];
    sb4 errcode;

    switch (status) {
        case OCI_SUCCESS:
            //SMELOG("      - OCI_SUCCESS");
            break;
        case OCI_SUCCESS_WITH_INFO:
            SMELOG("Warn - OCI_SUCCESS_WITH_INFO");
            break;
        case OCI_NEED_DATA:
            SMELOG("Error - OCI_NEED_DATA");
            break;
        case OCI_NO_DATA:
            SMELOG("Error - OCI_NO_DATA");
            break;
        case OCI_ERROR:
            OCIErrorGet(errhp, (ub4) 1, (text *) NULL, &errcode,
                        errbuf, (ub4) sizeof(errbuf), OCI_HTYPE_ERROR);
            SMELOG("Error - %s", errbuf);
            break;
        case OCI_INVALID_HANDLE:
            SMELOG("Error - OCI_INVALID_HANDLE");
            break;
        case OCI_STILL_EXECUTING:
            SMELOG("Error - OCI_STILL_EXECUTE");
            break;
        case OCI_CONTINUE:
            SMELOG("Error - OCI_CONTINUE");
            break;
        default:
            SMELOG("Error - Unknown Error Code");
            break;
    }
}
