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
#include "CellSendMMS.h"
#include "DlgSendMMS.h"

#include "GInfo.h"

IMPLEMENT_SERIAL(CCellSendMMS, CCellObject, 1)
CCellSendMMS::CCellSendMMS()
{
	//Dialog
	m_bDecode = FALSE;
	m_strContent = "";
	m_strSendTo = "";
	m_strMMS_ID = "";
	m_strMMSContent = "";
}
	
CCellSendMMS::CCellSendMMS(CString strCellName,UINT nCellID) : CCellObject(SME_SENDMMS,strCellName,nCellID)
{
	REG_TAG(0,"sendmms");
	REG_TAG(1,"onError");
	REG_TAG(2,"onOK");	
	
	//Dialog
	m_bDecode = FALSE;
	m_strContent = "";
	m_strSendTo = "";	
	m_strMMSContent = "";
}	

CCellSendMMS::~CCellSendMMS()
{

}	
	
BOOL  CCellSendMMS::createNode(CPoint loc)
{
//创建图形对象
	UINT nRecordWith = 250;

    m_pNode = new CRecordNode();
    m_pNode->bindCellObj(this);
    
    m_pNode->Initialize(loc, nRecordWith, m_nFromPorts+m_nToPorts, m_strCellName,CELL_MID);
    
	for(int i=0; i<(m_nFromPorts+m_nToPorts); i++)		    
    	m_pNode->AddField(m_tagItem[i].tag, i);   
    	
	return TRUE;	
}	 

void CCellSendMMS::doDlg()
{
	 CDlgSendMMS dlg;
	 dlg.m_bDecode = m_bDecode;	 
	 dlg.m_strContent = m_strContent;
	 dlg.m_strSendTo = m_strSendTo;
	 
	 //2003-11-13
	 dlg.m_strMMS_ID = m_strMMS_ID;
	dlg.m_strMMSContent = m_strMMSContent;
	 

	 if(dlg.DoModal() == IDOK)
	 {
	 		m_bDecode = dlg.m_bDecode;
	 		m_strContent = dlg.m_strContent ;
	 		m_strSendTo = dlg.m_strSendTo ;

			//2003-11-13
			m_strMMS_ID = dlg.m_strMMS_ID;
			m_strMMSContent = dlg.m_strMMSContent;	 
	}
}   

void  CCellSendMMS::mkKVP()
{
	KV_CLEAR();						
	KV_BEGIN("sendmms")
		ADD_KVP("sendto", m_strSendTo);			
		ADD_KVP("content", m_strContent);
		ADD_KVP("decode",(m_bDecode)?"TRUE":"FALSE");
		ADD_KVP("mms_id",m_strMMS_ID);
//		ADD_KVP("mms_content",m_strMMSContent);
	KV_END()	
	
}	


void CCellSendMMS::Serialize(CArchive& ar)
{
	int i=0;
	CCellObject::Serialize(ar);
    if (ar.IsStoring())
    {
	    ar << m_bDecode;
		ar << m_strContent;
		ar << m_strSendTo;
		ar << m_strMMS_ID;
		ar << m_strMMSContent;
    }
    else
    {
	    ar >> m_bDecode;
		ar >> m_strContent;
		ar >> m_strSendTo;
		ar >> m_strMMS_ID;
		ar >> m_strMMSContent;
    }

}
	
CCellSendMMS* CCellSendMMS::CloneAttrs(CCellSendMMS* old)
{
	m_bDecode = old->m_bDecode;
	m_strContent = old->m_strContent;
	m_strSendTo = old->m_strSendTo;
	m_strMMS_ID = old->m_strMMS_ID;
	m_strMMSContent = old->m_strMMSContent;

	return NULL;
}
	