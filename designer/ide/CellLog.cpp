/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/******************************************************************
 *     润迅短信业务中间件SCE CM Short Message Short Middleware SCE
 *     Code: curber.     Date: 2002-11-25.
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
#include "CellLog.h"
#include "DlgLog.h"


IMPLEMENT_SERIAL(CCellLog, CCellObject, 1)
CCellLog::CCellLog()
{
	//Dialog
	m_strMsg = "";

}
	
CCellLog::CCellLog(CString strCellName,UINT nCellID) : CCellObject(SME_LOG,strCellName,nCellID)
{
	REG_TAG(0,"log");
	REG_TAG(1,"onOK");
//	REG_TAG(2,"onError");	
	
	//Dialog
	m_strMsg = "";
	
}	

CCellLog::~CCellLog()
{

}	
	
BOOL  CCellLog::createNode(CPoint loc)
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

void CCellLog::doDlg()
{
	 CDlgLog dlg;
	 dlg.m_strMsg = m_strMsg;	 

	 if(dlg.DoModal() == IDOK)
	 {
	 		m_strMsg = dlg.m_strMsg;
	 }
}   

void  CCellLog::mkKVP()
{
	KV_CLEAR();						
	KV_BEGIN("log")
		ADD_KVP("msg", m_strMsg);			
	KV_END()	
	
}	


void CCellLog::Serialize(CArchive& ar)
{
	int i=0;
	CCellObject::Serialize(ar);
    if (ar.IsStoring())
    {
	    ar << m_strMsg;
    }
    else
    {
	    ar >> m_strMsg;
    }

}
	