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
#include "CellProc.h"
#include "DlgProc.h"


IMPLEMENT_SERIAL(CCellProc, CCellObject, 1)
CCellProc::CCellProc()
{
	//Dialog
	m_strDS = "";
	m_strName = "";
	for(int i=0; i<MAX_PARAM_COUNTS; i++)
		for(int j=0; j<3; j++)
			m_strParams[i][j] = "";
}
	
CCellProc::CCellProc(CString strCellName,UINT nCellID) : CCellObject(SME_RECVMSG,strCellName,nCellID)
{
	REG_TAG(0,"procedure");
	REG_TAG(1,"onError");
	REG_TAG(2,"onDBError");
	REG_TAG(3,"onOK");	
	
	//Dialog
	m_strDS = "";
	m_strName = "";
	for(int i=0; i<MAX_PARAM_COUNTS; i++)
		for(int j=0; j<3; j++)
			m_strParams[i][j] = "";	
			
}	

CCellProc::~CCellProc()
{

}	
	
BOOL  CCellProc::createNode(CPoint loc)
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

void CCellProc::doDlg()
{
	 CDlgProc dlg;
	 dlg.m_strDS = m_strDS;	 
	 dlg.m_strName = m_strName;
	 for(int i=0; i<MAX_PARAM_COUNTS; i++)
		 for(int j=0; j<3; j++)
			dlg.m_strParams[i][j] = m_strParams[i][j];

	 if(dlg.DoModal() == IDOK)
	 {
	 		m_strDS = dlg.m_strDS;
	 		m_strName = dlg.m_strName ;
	 	    for(int i=0; i<MAX_PARAM_COUNTS; i++)
				for(int j=0; j<3; j++)
					m_strParams[i][j] = dlg.m_strParams[i][j];	 
	 }
}   

void  CCellProc::mkKVP()
{
	KV_CLEAR();						
	KV_BEGIN("procedure")
		ADD_KVP("use", m_strDS);			
		ADD_KVP("name", m_strName);	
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


void CCellProc::Serialize(CArchive& ar)
{
	int i=0, j=0;
	CCellObject::Serialize(ar);
    if (ar.IsStoring())
    {
	    ar << m_strDS;
		ar << m_strName;
		for(i=0; i<MAX_PARAM_COUNTS; i++)
			for(j=0; j<3; j++)
				ar << m_strParams[i][j];    
	}
    else  {
	    ar >> m_strDS;
		ar >> m_strName;
		for(i=0; i<MAX_PARAM_COUNTS; i++)
			for(j=0; j<3; j++)
				ar >> m_strParams[i][j];
    }

}
	