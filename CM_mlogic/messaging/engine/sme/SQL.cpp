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
 *         Modify: 将程序中SQLT_CHR改成SQLT_STR. 2002-07-16 curber.
 *         Modify: 修改增加indp                  2002-09-24 curber.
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
#include "../include/SQL.h" 
/*************************************************
  SQL元素
**************************************************/

CSQL::CSQL() {
    //m_lastStatus = 0;
    m_strSQL = "";
    m_pVars = 0;
    //////////////////
    inIntArray = 0;
    inFloatArray = 0;
    inStringArray = 0;
    inDateArray = 0;
    inBoolArray = 0;
    
    outIntArray = 0;
    outFloatArray = 0;
    outStringArray = 0;
    outDateArray = 0;
    outBoolArray = 0;
    
    m_bLoop = false;
    pOCIStmt = 0;

}

CSQL::CSQL(SMEID smeid, CVarHouse* pVars) : CSME(SME_SQL, smeid) {
    //m_lastStatus = 0;
    m_strSQL = "";
    m_pVars = pVars;
    //////////////
    inIntArray = new Int[PARAM_COUNTS];
    inFloatArray = new Float[PARAM_COUNTS];
    inStringArray = new String[PARAM_COUNTS];
    inDateArray = new Date[PARAM_COUNTS];
    inBoolArray = new Bool[PARAM_COUNTS];
    
    outIntArray = new Int[PARAM_COUNTS];
    outFloatArray = new Float[PARAM_COUNTS];
typedef char* BUFFER;
    outStringArray = new BUFFER[PARAM_COUNTS]; 
    for(int i=0; i<PARAM_COUNTS; i++)
       outStringArray[i] = 0;   
       
    outDateArray = new BUFFER[PARAM_COUNTS];
    for(int i=0; i<PARAM_COUNTS; i++)
       outDateArray[i] = 0; 
       
    outBoolArray = new Bool[PARAM_COUNTS];
    
    m_bLoop = false;   
    pOCIStmt = 0; 

}

CSQL::~CSQL() {
    //SMELOG("~CSQL()");
    if(pOCIStmt != 0) OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT);
    delete [] inIntArray;
    delete [] inFloatArray;
    delete [] inStringArray;
    delete [] inDateArray;
    delete [] inBoolArray;

    delete [] outIntArray;
    delete [] outFloatArray;
    if(outStringArray != 0)
     for(int i=0; i<PARAM_COUNTS; i++)
       if(outStringArray[i] != 0)
            delete [] outStringArray[i];            
    delete [] outStringArray;
    
    if(outDateArray != 0)    
     for(int i=0; i<PARAM_COUNTS; i++)
       if(outDateArray[i] != 0)
            delete [] outDateArray[i];            
    delete [] outDateArray;
    
    delete [] outBoolArray;    
        
}

//XPL使用方法

int CSQL::getEvtList(SMEEVT_ITEM evtlist[]) {
    SMEEVT_ITEM  EvtList[4];
    REGEVT(0, "onOK", 0);
    REGEVT(1, "onError", 1);
    REGEVT(2, "onDBError", 2);
    REGEVT(3, "onNOData", 3);
    memcpy(evtlist, EvtList, sizeof(EvtList));
    return sizeof(EvtList) / sizeof(SMEEVT_ITEM);
}
void CSQL::BindDS(CDS *pDS){
    m_pDS = pDS;
    pDS->addRelatedObj(this);
}
void CSQL::setSQL(String &strSQL,Bool bCache) {
    m_strSQL = strSQL;
    m_bCache = bCache;
}
void CSQL::debug()
{
    cout <<"SQL数据SME：CSQL(ID:" << getID() << ")" << endl;
    cout <<"\t--SQL表达式:" << m_strSQL << endl;
    cout <<"----------" << endl;

}

EVENT  CSQL::preSQL()
{
    //取出所有变量名。
    char temp[64];

    VARTYPE type;
    int i;

    
    incounts = UTIL::getInputVarList(m_strSQL, invararray);
    //for (i = 0; i < incounts; i++)
    //    cout << "invararray[" << i << "]:" << invararray[i] << endl;

    
    outcounts = UTIL::getOutputVarList(m_strSQL, outvararray);    
    //for (i = 0; i < outcounts; i++)
    //    cout << "outvararray[" << i << "]:" << outvararray[i] << endl;
    
    String exptmp = "";
    String strExp = m_strSQL;
    if (outcounts > 0) {
        UTIL::removeSelectVar(strExp, outvararray, outcounts);
        //变量是否存在，不存在返回onERROR
        for (i = 0; i < outcounts; i++) {
            if (false == UTIL::convertNormal(m_pVars, outvararray[i], exptmp)){
            	SMELOG("变量:%s不存在",outvararray[i].c_str());
                return onERROR;         //变量没有定义
            }

            outvararray[i] = exptmp; //保留去掉@的变量名.
            
        } //end for.
    }

    if (incounts > 0) {
        int pos = -1;
        for (i = 0; i < incounts; i++) {
            sprintf(temp, ":in%d", i);
            pos = strExp.find(invararray[i], pos + 1);
            if (pos == -1) //应该不可能发生.
                return onERROR;

            strExp.replace(pos, invararray[i].length(), String(temp)); //把@aa 替换成 :in
        }
        
        //变量是否存在，不存在返回onERROR
        for (i = 0; i < incounts; i++) {
            if (false == UTIL::convertNormal(m_pVars, invararray[i], exptmp)){
            	SMELOG("变量:%s不存在",invararray[i].c_str());	            		            	
                return onERROR;         //变量没有定义
            }

            invararray[i] = exptmp; //保留去掉@的变量名.
            
        } //end for.

    }

    SMELOG("SQL表达式:%s",strExp.c_str());	
       
    sword status;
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

    if (incounts > 0) {
        for (i = 0; i < incounts; i++) {
            sprintf(temp, ":in%d", i);
            m_pVars->isExist(invararray[i], type);

            switch (type) {
                case XMLINT:
                    m_pVars->getVar(invararray[i], inIntArray[i]);
                    //cout << ":in" << i << "=" << inIntArray[i] << endl;
                    status = OCIBindByName(pOCIStmt, &OCIBindArray[i], m_pDS->pOCIError,
                                           (text*)temp, strlen(temp), &inIntArray[i], sizeof(Int), SQLT_INT, (dvoid *) 0,
                                           (ub2 *) 0, (ub2) 0, (ub4) 0, (ub4 *) 0, OCI_DEFAULT);
                    break;
                case XMLFLOAT:
                    m_pVars->getVar(invararray[i], inFloatArray[i]);
                    //cout << ":in" << i << "=" << inFloatArray[i] << endl;
                    status = OCIBindByName(pOCIStmt, &OCIBindArray[i], m_pDS->pOCIError,
                                           (text*)temp, strlen(temp), &inFloatArray[i], sizeof(Float), SQLT_FLT, (dvoid *) 0,
                                           (ub2 *) 0, (ub2) 0, (ub4) 0, (ub4 *) 0, OCI_DEFAULT);
                    break;
                case XMLSTRING:
                    //cout << "invararray[" << i << "]:" << invararray[i] << endl;
                    m_pVars->getVar(invararray[i], inStringArray[i]);
                    //cout << ":in" << i << "=" << inStringArray[i] << endl;
                    status = OCIBindByName(pOCIStmt, &OCIBindArray[i], m_pDS->pOCIError,
                                           (text*)temp, strlen(temp), (text *)inStringArray[i].c_str(), inStringArray[i].length(), SQLT_CHR, (dvoid *) 0,
                                           (ub2 *) 0, (ub2) 0, (ub4) 0, (ub4 *) 0, OCI_DEFAULT);
                    break;
                case XMLBOOL:  //Bool型在表定义里面要定义成Int.
                    m_pVars->getVar(invararray[i], inBoolArray[i]);
                    //cout << ":in" << i << "=" << inBoolArray[i] << endl;
                    status = OCIBindByName(pOCIStmt, &OCIBindArray[i], m_pDS->pOCIError,
                                           (text*)temp, strlen(temp), &inBoolArray[i], sizeof(Int), SQLT_INT, (dvoid *) 0,
                                           (ub2 *) 0, (ub2) 0, (ub4) 0, (ub4 *) 0, OCI_DEFAULT);
                    break;
                case XMLDATE:  //Date型在表里面要定义成String
                    m_pVars->getVar(invararray[i], inDateArray[i]);
                    status = OCIBindByName(pOCIStmt, &OCIBindArray[i], m_pDS->pOCIError,
                                           (text*)temp, strlen(temp), inDateArray[i].GetDateChar(), strlen(DATETEMP), SQLT_CHR, (dvoid *) 0,
                                           (ub2 *) 0, (ub2) 0, (ub4) 0, (ub4 *) 0, OCI_DEFAULT);
                    break;
                default:
                    SMELOG("SME_SQL元素中变量名:%s,不能识别的变量类型:%d", invararray[i].c_str(),type); 
                    return onERROR;          
            } //end switch.
            m_pDS->checkerr(m_pDS->pOCIError, status);
            if(status != OCI_SUCCESS){
        	OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT);
        	pOCIStmt = 0;
        	return onDBERROR;
    	    }
        } //end for

    } //end if(incounts > 0)

    //分配输出参数变量空间,防止内存泄漏.
    for(int i=0; i<PARAM_COUNTS; i++)
       if(outStringArray[i] != 0){
            delete [] outStringArray[i];
            outStringArray[i] = 0;
       }
    for(int i=0; i<PARAM_COUNTS; i++)
       if(outDateArray[i] != 0){
            delete [] outDateArray[i];
            outDateArray[i] = 0;
       }     
     
    m_ind  = -1;
    
    if (outcounts > 0) { //一定是select 语句.
        for (i = 0; i < outcounts; i++) {
            char* tmp = 0;
            m_pVars->isExist(outvararray[i], type);        
            switch (type) {
                case XMLINT:
                    status = OCIDefineByPos(pOCIStmt, &OCIDefineArray[i], m_pDS->pOCIError,
                                            (ub4)i + 1, &outIntArray[i], sizeof(Int), SQLT_INT, (dvoid *) &m_ind,
                                            (ub2*) 0, (ub2*) 0, OCI_DEFAULT);
                    m_pDS->checkerr(m_pDS->pOCIError, status);
    		    if(status != OCI_SUCCESS){
        		 OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT);
        		 pOCIStmt = 0;
        		 return onDBERROR;
    		    }                                            
                    break;
                case XMLFLOAT:
                    status = OCIDefineByPos(pOCIStmt, &OCIDefineArray[i], m_pDS->pOCIError,
                                            (ub4)i + 1, &outFloatArray[i], sizeof(Float), SQLT_FLT, (dvoid *) &m_ind,
                                            (ub2*) 0, (ub2*) 0, OCI_DEFAULT);
                    m_pDS->checkerr(m_pDS->pOCIError, status);
    		    if(status != OCI_SUCCESS){
        		 OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT);
        		 pOCIStmt = 0;
        		 return onDBERROR;
    		    }                                            
                    break;
                case XMLSTRING:
                    tmp = new char[OUT_LEN];
                    memset(tmp, 0x00, OUT_LEN);
                    outStringArray[i] = tmp;
                    status = OCIDefineByPos(pOCIStmt, &OCIDefineArray[i], m_pDS->pOCIError,
                                            (ub4)i + 1, (text *)outStringArray[i], OUT_LEN-1, SQLT_STR, (dvoid *) &m_ind,
                                            (ub2*) 0, (ub2*) 0, OCI_DEFAULT);
                    m_pDS->checkerr(m_pDS->pOCIError, status);
    		    if(status != OCI_SUCCESS){
        		 OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT);
        		 pOCIStmt = 0;
        		 delete [] outStringArray[i];
        		 outStringArray[i] = 0;
        		 return onDBERROR;
    		    }                                            
                    break;
                case XMLBOOL:  //Bool型在表定义里面要定义成Int.
                    status = OCIDefineByPos(pOCIStmt, &OCIDefineArray[i], m_pDS->pOCIError,
                                            (ub4)i + 1, &outBoolArray[i], sizeof(Int), SQLT_INT, (dvoid *) &m_ind,
                                            (ub2*) 0, (ub2*) 0, OCI_DEFAULT);
                    m_pDS->checkerr(m_pDS->pOCIError, status);
    		    if(status != OCI_SUCCESS){
        		 OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT);
        		 pOCIStmt = 0;
        		 return onDBERROR;
    		    }                                            
                    break;
                case XMLDATE:  //Date型在表里面要定义成String
                    tmp = new char[strlen(DATETEMP)+1];
                    memset(tmp, 0x00, strlen(DATETEMP)+1);
                    outDateArray[i] = tmp;
                    status = OCIDefineByPos(pOCIStmt, &OCIDefineArray[i], m_pDS->pOCIError,
                                            (ub4)i + 1, outDateArray[i], strlen(DATETEMP), SQLT_STR, (dvoid *) &m_ind,
                                            (ub2*) 0, (ub2*) 0, OCI_DEFAULT);
                    m_pDS->checkerr(m_pDS->pOCIError, status);
    		    if(status != OCI_SUCCESS){
        		 OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT);
        		 pOCIStmt = 0;
        		 delete [] outDateArray[i];
        		 outDateArray[i] = 0;
        		 return onDBERROR;
    		    }                                             
                    break;
                default:
                    SMELOG("SME_SQL元素中变量名:%s,不能识别的变量类型:%d", outvararray[i].c_str(),type); 
                    return onERROR;      
            } //end switch.

        } //end for
    } 
    
    return onOK;   
}

EVENT  CSQL::saveResult()
{  
    int i = 0;  
    VARTYPE type; 	    
        
    //执行OCI没有任何问题就保存到变量
    if (outcounts > 0 ) { //取输出参数值.并保存到变量中
        /////////////////////////
        Int iVal;
        Float fVal;
        String sVal;
        Bool bVal;
        Date dVal;
        ////////////////////////
        for (i = 0; i < outcounts; i++) {
            m_pVars->isExist(outvararray[i], type);
            switch (type) {
                case XMLINT:
                    iVal = outIntArray[i];
                    //cout << "save to @" << outvararray[i] << " value:" << iVal << endl;
                    //if (m_lastStatus == 0)
                        m_pVars->setVar(outvararray[i], (PInt)&iVal);
                    break;
                case XMLFLOAT:
                    fVal = outFloatArray[i];
                    //cout << "save to @" << outvararray[i] << " value:" << fVal << endl;
                    //if (m_lastStatus == 0)
                        m_pVars->setVar(outvararray[i], (PFloat)&fVal);
                    break;
                case XMLSTRING:
                    sVal = outStringArray[i];
                    //cout << "save to @" << outvararray[i] << " value:" << sVal << endl;
                    //if (m_lastStatus == 0)
                        m_pVars->setVar(outvararray[i], (PString)&sVal);
                    break;
                case XMLBOOL:
                    bVal = outBoolArray[i];
                    //cout << "save to @" << outvararray[i] << " value:" << bVal << endl;
                    //if (m_lastStatus == 0)
                        m_pVars->setVar(outvararray[i], (PBool)&bVal);
                    break;
                case XMLDATE:
                    dVal = outDateArray[i];
                    //if (m_lastStatus == 0)
                        m_pVars->setVar(outvararray[i], (PDate)&dVal);
                    break;
                default:
                    SMELOG("SME_SQL元素中变量名:%s,不能识别的变量类型:%d", outvararray[i].c_str(),type);  
                    return onERROR;         
            };
        } //end for.
    } //endif.

    return onOK;	
}	
   
EVENT CSQL::toDo() 
{
    SMELOG("-->SQL数据SME");	
    sword status;
    EVENT evt = 0;
    if(m_bLoop == false){
    	SMELOG("执行新的SQL操作");
    	evt = preSQL();
    	if(evt != onOK) 
            return evt;
        
        SCR("begin OCIStmtExecute");
        if(outcounts == 0 ){  //不是select .....            
    	   status = OCIStmtExecute(m_pDS->pOCISvcCtx, pOCIStmt, m_pDS->pOCIError, (ub4) 1, (ub4) 0,
                             (OCISnapshot *) NULL, (OCISnapshot *) NULL, OCI_COMMIT_ON_SUCCESS);   
           m_pDS->checkerr(m_pDS->pOCIError, status);
           OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT);
           pOCIStmt = 0;
    	   if(status == OCI_SUCCESS)
    	        return onOK; 
    	   else {    	        
    	        return onDBERROR;
    	   }   
    	        
        }else { //select ....
           status = OCIStmtExecute(m_pDS->pOCISvcCtx, pOCIStmt, m_pDS->pOCIError, (ub4) 0, (ub4) 0,
                             (OCISnapshot *) NULL, (OCISnapshot *) NULL, OCI_DEFAULT);
           m_pDS->checkerr(m_pDS->pOCIError, status);
    	   if(status != OCI_SUCCESS){
    		OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT);
    		pOCIStmt = 0;
    		m_bLoop = false;
    		return onDBERROR;
    	   }
    	   m_bLoop = true;    	                               
    	   
        }
                                                    	        	
    }
    //下面是select的逻辑
   
    SCR("begin OCIStmtFetch");
    SMELOG("Fetch SQL执行结果");
    status = OCIStmtFetch(pOCIStmt, m_pDS->pOCIError, (ub4) 1, (ub4) OCI_FETCH_NEXT, (ub4) OCI_DEFAULT);
    m_pDS->checkerr(m_pDS->pOCIError, status);    
    if(status == OCI_NO_DATA ){
    	OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT);
    	pOCIStmt = 0;
    	m_bLoop = false;
    	return onNODATA;
    }else if(status != OCI_SUCCESS && status != OCI_SUCCESS_WITH_INFO){   
    	OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT);
    	pOCIStmt = 0;
    	m_bLoop = false;
    	return onDBERROR;
    }	
    	
    SCR("begin saveResult");
    SMELOG("保存SQL执行结果");
    evt = saveResult();
    if(evt != onOK){
       OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT);     
       pOCIStmt = 0;
       m_bLoop = false;
    }
    //对于确定知道只会取到一条select结果集就释放，2002-12-23日修改。
    //如：SELECT seq_msgid.nextval @msgid FROM dual "    
	if(m_strSQL.find(" dual")!=-1 || m_strSQL.find(" DUAL")!=-1 ){
       OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT);     
       pOCIStmt = 0;
       m_bLoop = false;		
    //结束
	}else if(m_bCache == false) {
	 //对于不要求保留下一条结果集时，也要释放结果集，2003-06-11日修改。
       OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT);     
       pOCIStmt = 0;
       m_bLoop = false;
	}//结束
    return evt;        
}

void CSQL::reBuildSQL()
{//保证下一次toDo()调用时构造的是一个新的全新执行的SQL。  
    if(m_bLoop == true){	
     	OCIHandleFree((dvoid *)pOCIStmt, OCI_HTYPE_STMT);
     	pOCIStmt = 0;
    	m_bLoop = false;
    }	   
}	
