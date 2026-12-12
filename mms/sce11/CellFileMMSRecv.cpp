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
#include "CellFileMMSRecv.h"
#include "DlgFileMMSRecv.h"



IMPLEMENT_SERIAL(CCellFileMMSRecv, CCellObject, 1)
CCellFileMMSRecv::CCellFileMMSRecv()
{
	//Dialog
//	m_bEncode = FALSE;
	m_strFileName = "";
	m_strSaveVar = "";
}
	
CCellFileMMSRecv::CCellFileMMSRecv(CString strCellName,UINT nCellID) : CCellObject(SME_FILEMMSRECV,strCellName,nCellID)
{
	REG_TAG(0,"filemmsrecv");
	REG_TAG(1,"onError");
	REG_TAG(2,"onOK");	
	
	//Dialog
//	m_bEncode = FALSE;
	m_strFileName = "";
	m_strSaveVar = "";
	
}	

CCellFileMMSRecv::~CCellFileMMSRecv()
{

}	
	
BOOL  CCellFileMMSRecv::createNode(CPoint loc)
{
//创建图形对象
	UINT nRecordWith = 300;

    m_pNode = new CRecordNode();
    m_pNode->bindCellObj(this);
    
    m_pNode->Initialize(loc, nRecordWith, m_nFromPorts+m_nToPorts, m_strCellName,CELL_MID);
    
	for(int i=0; i<(m_nFromPorts+m_nToPorts); i++)		    
    	m_pNode->AddField(m_tagItem[i].tag, i);   
    	
	return TRUE;	
}	 

void CCellFileMMSRecv::doDlg()
{
	 CDlgFileMMSRecv dlg;
//	 dlg.m_bEncode = m_bEncode;	 
	 dlg.m_strFileName = m_strFileName;
	 dlg.m_strSaveVar = m_strSaveVar;
	 if(dlg.DoModal() == IDOK)
	 {
//	 		m_bEncode = dlg.m_bEncode;
	 		m_strFileName = dlg.m_strFileName ;
	 		m_strSaveVar = dlg.m_strSaveVar ;
	 }
}   

void  CCellFileMMSRecv::mkKVP()
{
	KV_CLEAR();						
	KV_BEGIN("filemmssend")
		ADD_KVP("filename", m_strFileName);			
		ADD_KVP("to", m_strSaveVar);
//		ADD_KVP("encode",(m_bEncode)?"TRUE":"FALSE");
	KV_END()	
	
}	


void CCellFileMMSRecv::Serialize(CArchive& ar)
{
	int i=0;
	CCellObject::Serialize(ar);
    if (ar.IsStoring())
    {
//	    ar << m_bEncode;
		ar << m_strFileName;
		ar << m_strSaveVar;
    }
    else
    {
//	    ar >> m_bEncode;
		ar >> m_strFileName;
		ar >> m_strSaveVar;
    }

}

CCellFileMMSRecv* CCellFileMMSRecv::CloneAttrs(CCellFileMMSRecv* old)
{
//	 		m_bEncode = old->m_bEncode;
	 		m_strFileName = old->m_strFileName ;
	 		m_strSaveVar = old->m_strSaveVar ;

	return NULL;
}
		