/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/******************************************************************
 *     润迅短信业务中间件SCE CM Short Message Short Middleware SCE
 *     Code: curber.     Date: 2002-11-08.
 *     Note
 *         Modify: 
 *
 *****************************************************************/
#include "stdafx.h"

//#include "SCE.h"
//#include "SCEDoc.h"
//#include "SCEView.h"
//#include "MainFrm.h"

#include "GoRecNod.h"

#include "Base.h"
#include "CellObject.h"
#include "CellRecvMsg.h"
#include "DlgRecvMsg.h"


IMPLEMENT_SERIAL(CCellRecvMsg, CCellObject, 1)
CCellRecvMsg::CCellRecvMsg()
{
	//Dialog
	m_strCmd = "TEST";
	m_bSensitivity = TRUE;
	m_nParamCounts = 0;
	m_strSeperate = "*";
	for(int i=0; i<MAX_PARAM_COUNTS; i++){
		m_bNewVar[i] = FALSE;
		for(int j=0; j<2; j++)
			m_strParams[i][j] = "";
	}
}
	
CCellRecvMsg::CCellRecvMsg(CString strCellName,UINT nCellID) : CCellObject(SME_RECVMSG,strCellName,nCellID)
{
	REG_TAG(0,"recvmsg");
	REG_TAG(1,"onError");
	REG_TAG(2,"onOK");	
	
	//Dialog
	m_strCmd = "TEST";
	m_bSensitivity = TRUE;
	m_nParamCounts = 0;
	m_strSeperate = "*";
	for(int i=0; i<MAX_PARAM_COUNTS; i++){
		m_bNewVar[i] = FALSE;
		for(int j=0; j<2; j++)
			m_strParams[i][j] = "";	
	}
}	

CCellRecvMsg::~CCellRecvMsg()
{

}	
	
BOOL  CCellRecvMsg::createNode(CPoint loc)
{
//创建图形对象
	UINT nRecordWith = 200;

    m_pNode = new CRecordNode();
    m_pNode->bindCellObj(this);
    
    m_pNode->Initialize(loc, nRecordWith, m_nFromPorts+m_nToPorts, m_strCellName,CELL_MID);
    
	for(int i=0; i<(m_nFromPorts+m_nToPorts); i++)		    
    	m_pNode->AddField(m_tagItem[i].tag, i);   
    	
	return TRUE;	
}	 

void CCellRecvMsg::doDlg()
{
	 CDlgRecvMsg dlg;
	 dlg.m_strCmd = m_strCmd;	 
	 dlg.m_nParamCounts = m_nParamCounts;
	 dlg.m_strSeperate = m_strSeperate;
	 dlg.m_bSensitivity = m_bSensitivity;
	 for(int i=0; i<MAX_PARAM_COUNTS; i++){
		 dlg.m_bNewVar[i] = m_bNewVar[i];
		 for(int j=0; j<2; j++)
			dlg.m_strParams[i][j] = m_strParams[i][j];
	 }
	if(dlg.DoModal() == IDOK)
	 {
	 		m_strCmd = dlg.m_strCmd;
	 		m_nParamCounts = dlg.m_nParamCounts ;
	 	    m_strSeperate = dlg.m_strSeperate;
			m_bSensitivity = dlg.m_bSensitivity;
			for(int i=0; i<MAX_PARAM_COUNTS; i++){
				m_bNewVar[i] = dlg.m_bNewVar[i];
				for(int j=0; j<2; j++)
					m_strParams[i][j] = dlg.m_strParams[i][j];
			}
	 }
}   

void  CCellRecvMsg::mkKVP()
{
	CString tmp;
	tmp.Format("%d",m_nParamCounts);

	KV_CLEAR();						
	KV_BEGIN("recvmsg")
		ADD_KVP("command", m_strCmd);			
		ADD_KVP("sensitivity", (m_bSensitivity==TRUE)?"TRUE":"FALSE");	
		ADD_KVP("seperate", m_strSeperate);
	KV_END()	

	for(int i=0; i<m_nParamCounts; i++){
		if(m_strParams[i][0] == "")
			break;
		KV_BEGIN("field")
			ADD_KVP("type", m_strParams[i][0]);
			ADD_KVP("name", m_strParams[i][1]);			
		KV_END()	
	}
		
}	

#define NO_CASE_SUPPORT

void CCellRecvMsg::Serialize(CArchive& ar)
{
	int i=0,j=0;
	CCellObject::Serialize(ar);
    if (ar.IsStoring())
    {
	    ar << m_nParamCounts;
		ar << m_strCmd;
		ar << m_strSeperate;

#ifdef NO_CASE_SUPPORT
		ar << m_bSensitivity;
#endif

		for(i=0; i<MAX_PARAM_COUNTS; i++){
			ar << m_bNewVar[i];
			for(j=0; j<2; j++)
				ar << m_strParams[i][j];  
		}
    }
    else
    {
	    ar >> m_nParamCounts;
		ar >> m_strCmd;
		ar >> m_strSeperate;

#ifdef NO_CASE_SUPPORT
		ar >> m_bSensitivity;
#endif
		for(i=0; i<MAX_PARAM_COUNTS; i++){
			ar >> m_bNewVar[i];
			for(j=0; j<2; j++)
				ar >> m_strParams[i][j];  
		}
	}

}
