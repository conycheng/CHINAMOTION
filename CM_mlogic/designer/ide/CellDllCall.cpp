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
#include "CellDllCall.h"
#include "DlgDllCall.h"


IMPLEMENT_SERIAL(CCellDllCall, CCellObject, 1)
CCellDllCall::CCellDllCall()
{
	//Dialog
	m_strLib = "";
	m_strFunction = "";
	for(int i=0; i<MAX_PARAM_COUNTS; i++)
		for(int j=0; j<3; j++)
			m_strParams[i][j] = "";
	
}
	
CCellDllCall::CCellDllCall(CString strCellName,UINT nCellID) : CCellObject(SME_DLLCALL,strCellName,nCellID)
{
	REG_TAG(0,"dllcall");
	REG_TAG(1,"onRetry");
	REG_TAG(2,"onError");
	REG_TAG(3,"onOK");	
	
	//Dialog
	m_strLib = "";
	m_strFunction = "";
	for(int i=0; i<MAX_PARAM_COUNTS; i++)
		for(int j=0; j<3; j++)
			m_strParams[i][j] = "";	
}	

CCellDllCall::~CCellDllCall()
{

}	
	
BOOL  CCellDllCall::createNode(CPoint loc)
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

void CCellDllCall::doDlg()
{
	 CDlgDllCall dlg;
	 dlg.m_strLib = m_strLib;	 
	 dlg.m_strFunction = m_strFunction;
	 for(int i=0; i<MAX_PARAM_COUNTS; i++)
		 for(int j=0; j<3; j++)
			dlg.m_strParams[i][j] = m_strParams[i][j];

	 if(dlg.DoModal() == IDOK)
	 {
	 		m_strLib = dlg.m_strLib;
	 		m_strFunction = dlg.m_strFunction ;
	 	    for(int i=0; i<MAX_PARAM_COUNTS; i++)
				for(int j=0; j<3; j++)
					m_strParams[i][j] = dlg.m_strParams[i][j];
	 }
}   

void  CCellDllCall::mkKVP()
{
	KV_CLEAR();				
	KV_BEGIN("dllcall")
		ADD_KVP("use", m_strLib);			
		ADD_KVP("function", m_strFunction);	
	KV_END()	
	
	for(int i=0; i<MAX_PARAM_COUNTS; i++){
		if(m_strParams[i][0] == "")
			break;
		KV_BEGIN("parameter")
			ADD_KVP("type", m_strParams[i][0]);
			ADD_KVP("direct", m_strParams[i][1]);
			ADD_KVP("value", m_strParams[i][2]);
		KV_END()	
	}
}	


void CCellDllCall::Serialize(CArchive& ar)
{
	int i=0, j=0;
	CCellObject::Serialize(ar);
    if (ar.IsStoring())
    {
	    ar << m_strLib;
		ar << m_strFunction;
		for(i=0; i<MAX_PARAM_COUNTS; i++)
			for(j=0; j<3; j++)
				ar << m_strParams[i][j];
    }
    else
    {
	    ar >> m_strLib;
		ar >> m_strFunction;
		for(i=0; i<MAX_PARAM_COUNTS; i++)
			for(j=0; j<3; j++)
				ar >> m_strParams[i][j];
    }

}
	