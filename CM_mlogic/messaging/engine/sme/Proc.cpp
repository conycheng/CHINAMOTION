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
 *         Modify: 存储过程名可以是变量 2003-10-10, curber.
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
/*************************************************
  存储过程元素
**************************************************/

CProc::CProc() {
    m_nParamCounts = 0;
    InValueArray = 0;
    OutValueArray = 0;
    pOCIStmt = 0;
}

CProc::CProc(SMEID smeid, CVarHouse* pVars) : CSME(SME_PROC, smeid) {
    m_nParamCounts = 0;
    m_pVars = pVars;
    //分配变量空间
    InValueArray = new String[PARAM_COUNTS];
    typedef char* BUFFER;
    OutValueArray = new BUFFER[PARAM_COUNTS];
    pOCIStmt = 0;
}

CProc::~CProc() {
    //SMELOG("~CProc");
    if(pOCIStmt != 0) OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT);
    delete [] InValueArray;
    delete [] OutValueArray; 
}

//XPL使用方法


int CProc::getEvtList(SMEEVT_ITEM evtlist[]) {
    SMEEVT_ITEM  EvtList[3];
    REGEVT(0, "onOK", 0);
    REGEVT(1, "onError", 1);
    REGEVT(2, "onDBError", 2);
    memcpy(evtlist, EvtList, sizeof(EvtList));
    return sizeof(EvtList) / sizeof(SMEEVT_ITEM);
}

void CProc::BindDS(CDS *pDS) //step 1
{
    m_pDS = pDS;
}

void CProc::setProcName(String strProcName) //step 2
{
    m_strProcName = strProcName;
}

void CProc::setParamCounts(int nParamCounts)
{
    m_nParamCounts = nParamCounts;
}

void CProc::setParam(int index, int inORout,/*String paramtype,*/String paramvalue) //step 3...n
{
    if (index >= PARAM_COUNTS)
        return ;

    m_nIndicatorArray[index] = inORout;
   // m_strParamTypeArrayindex] = paramtype; 
    m_strParamVarArray[index] = paramvalue;

}

void CProc::debug()
{
    cout <<"数据库存储过程SME：CProc(ID:" << getID() << ")" << endl;
    cout <<"\t--存储过程名称:" << m_strProcName << endl;
    for(int i=0; i<m_nParamCounts; i++){
    cout <<"\t--第" << i <<"个参数的方向:" << ((m_nIndicatorArray[i]==1)?"输入":"输出") << endl;
    cout <<"\t--第" << i <<"个参数表达式:" << m_strParamVarArray[i] << endl;
    }
    cout <<"----------" << endl;

}

//FDL使用方法
EVENT CProc::toDo() {
    SMELOG("-->存储过程SME");	
    Bool bRtn;

    if (m_nParamCounts > PARAM_COUNTS){
    	SMELOG("参数个数太多");
        return onERROR;
    }

 //Modify: 存储过程名可以是变量 2003-10-10, curber.        
 
 	String tmpProcName = m_strProcName;
 	bRtn = getVarToString(tmpProcName, m_strProcName);
 	if(bRtn == false)
 		return onERROR;
 		
 //end

    //构造proc调用表达式.
    String strExp;
    strExp = "BEGIN ";
    strExp += m_strProcName;
    strExp += "(";

    int i = 0;
    for (i = 0; i < m_nParamCounts; i++) {
        char temp[10];
        strExp += ":v";
        sprintf(temp, "%d", i);
        strExp += temp;
        if (i != m_nParamCounts - 1)
            strExp += ",";
    }
    strExp += "); END; ";
    SMELOG("存储过程表达式:%s", strExp.c_str());

    //m_lastStatus = 0;

    sword status;
//    OCIStmt *pOCIStmt = NULL;
    status = OCIHandleAlloc((dvoid *) m_pDS->pOCIEnv, (dvoid **) & pOCIStmt,
                            OCI_HTYPE_STMT, 0, (dvoid **) 0);
    m_pDS->checkerr(m_pDS->pOCIError, status);
    CHK_OCI_RETURN();

    status = OCIStmtPrepare(pOCIStmt, m_pDS->pOCIError, (text *) strExp.c_str(),
                            (ub4)strExp.length(), OCI_NTV_SYNTAX, OCI_DEFAULT);
    m_pDS->checkerr(m_pDS->pOCIError, status);
    if(status != OCI_SUCCESS){
        OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT);
        pOCIStmt = 0;
        return onDBERROR;
    } 

	m_ind = -1;
	
    //Bind输入输出变量.
    OCIBind * OCIBindArray[PARAM_COUNTS]; // = new OCIBind[m_nParamCounts];

    for (int i = 0; i < m_nParamCounts; i++) {
        if (m_nIndicatorArray[i] == 1) { //输入参数:传递给SP。
            bRtn = getVarToString(m_strParamVarArray[i], InValueArray[i]);
            if (bRtn == false) {
                OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT); //+ add
                pOCIStmt = 0;
                return onERROR;
            }
            //InValueArray[i] = "1";
            status = OCIBindByPos(pOCIStmt, &OCIBindArray[i], m_pDS->pOCIError,
                                  (ub4) i + 1, (text *) InValueArray[i].c_str(), InValueArray[i].length(), SQLT_CHR, (dvoid *) 0,
                                  (ub2 *) 0, (ub2) 0, (ub4) 0, (ub4 *) 0, OCI_DEFAULT);
            m_pDS->checkerr(m_pDS->pOCIError, status);
            if(status != OCI_SUCCESS){
    	        OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT);
    	        pOCIStmt = 0;
    	        return onDBERROR;
            } 
        } else { //输出参数:从SP取值.
            char* tmp = new char[OUT_LEN];
            memset(tmp, 0x00, sizeof(tmp));
            OutValueArray[i] = tmp;
            status = OCIBindByPos(pOCIStmt, &OCIBindArray[i], m_pDS->pOCIError,
                                  (ub4) i + 1, (text *)tmp, (sword)OUT_LEN, SQLT_STR, (dvoid *)&m_ind,
                                  (ub2 *) 0, (ub2) 0, (ub4) 0, (ub4 *) 0, OCI_DEFAULT);
            m_pDS->checkerr(m_pDS->pOCIError, status);
            if(status != OCI_SUCCESS){
            	delete [] tmp;
            	OutValueArray[i] = 0;
    	        OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT);
    	        pOCIStmt = 0;
    	        return onDBERROR;
            }                                  
        }
        
    } //end for.
    
    SMELOG("执行存储过程");
    /* Execute the Statement */
    status = OCIStmtExecute(m_pDS->pOCISvcCtx, pOCIStmt, m_pDS->pOCIError, (ub4) 1, (ub4) 0,
                            (OCISnapshot *) NULL, (OCISnapshot *) NULL, OCI_DEFAULT);
    m_pDS->checkerr(m_pDS->pOCIError, status);
    if(status != OCI_SUCCESS){
    	 for (i = 0; i < m_nParamCounts; i++) { //防止内存泄漏
             if (m_nIndicatorArray[i] == 0)
                  delete [] OutValueArray[i];             
         } //end for
         OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT); //+ add 
         pOCIStmt = 0;
    	 return onDBERROR;
    }
    
    for (i = 0; i < m_nParamCounts; i++) {
        if (m_nIndicatorArray[i] == 0) {  //输出：从SP返回。
            //cout << "Param the " << i << "Th:" << OutValueArray[i] << endl;
            bRtn = saveStringToVar(OutValueArray[i] , m_strParamVarArray[i]);
            delete [] OutValueArray[i];
            if (bRtn == false) {
            	OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT); //+ add
         		pOCIStmt = 0;
                return onERROR;
            }
        }
    } //end for
    
    OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT);
    pOCIStmt = 0;
    return onOK;
}

Bool CProc::getVarToString(String &exp, String &value) {
	
    String exp_var = "";       
    if(false == UTIL::convertNormal(m_pVars, exp, exp_var)){
         value = exp;
         return true;
    }     
         
    //现在exp_varp ="a[5]", "a"三种形式.

    VARTYPE type;
    if (false == m_pVars->isExist(exp_var, type)) {
        SMELOG("错误：变量没有定义");
        return false; //变量没有定义，不能赋值.
    }

    char tmp[256];
    /////////////////////////
    Int iVal;
    Float fVal;
    String sVal;
    Bool bVal;
    Date dVal;
    ////////////////////////
    switch (type) {
        case XMLINT:
            m_pVars->getVar(exp_var, iVal);
            sprintf(tmp, "%d", iVal);
            value = String(tmp);
            break;
        case XMLFLOAT:
            m_pVars->getVar(exp_var, fVal);
            sprintf(tmp, "%f", fVal);
            value = String(tmp);
            break;
        case XMLSTRING:
            m_pVars->getVar(exp_var, sVal);
            value = sVal;
            break;
        case XMLBOOL:
            m_pVars->getVar(exp_var, bVal);
            if (bVal == true)
                value = BOOLTRUE;
            else
                value = BOOLFALSE;
            break;
        case XMLDATE:
            m_pVars->getVar(exp_var, dVal);
            dVal.GetFormatString(value);
            break;
        default:
            return false;
    };

    return true;

}

Bool CProc::saveStringToVar(char *value , String &exp) {
    
    String exp_var = "";       
    if(false == UTIL::convertNormal(m_pVars, exp, exp_var)){
    	 SMELOG("错误：没有变量表示");
         return false;
    }     
         
    //现在exp_varp ="a[5]", "a"三种形式.

    VARTYPE type;
    if (false == m_pVars->isExist(exp_var, type)) {
        SMELOG("错误：变量不存在");
        return false; //变量没有定义，不能赋值.
    }

    ///////////////////////
    Int    iVal;
    Float  fVal;
    String sVal;
    Bool   bVal;
    Date   dVal;
    ////////////////////////
    switch (type) {
        case XMLINT:
            iVal = atoi(value);
            //if (m_lastStatus == 0)
                m_pVars->setVar(exp_var, (PInt)&iVal);
            break;
        case XMLFLOAT:
            fVal = atof(value);
            //if (m_lastStatus == 0)
                m_pVars->setVar(exp_var, (PFloat)&fVal);
            break;
        case XMLSTRING:
            sVal = value;            
            //if (m_lastStatus == 0)
                m_pVars->setVar(exp_var, (PString)&sVal);
            break;
        case XMLBOOL:
            if (strcmp(value, BOOLTRUE) == 0)
                bVal = true;
            else
                bVal = false;
            m_pVars->setVar(exp_var, (PBool)&bVal);
            break;
        case XMLDATE:
            dVal = value;
            //if (m_lastStatus == 0)
                m_pVars->setVar(exp_var, (PDate)&dVal);
            break;
        default:
            return false;
    };

    return true;

}

