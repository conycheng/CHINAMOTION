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
#include "CellDllLib.h"
#include "DlgDllLib.h"


IMPLEMENT_SERIAL(CCellDllLib, CCellObject, 1)
CCellDllLib::CCellDllLib()
{
	//Dialog
	m_strFileName = "";

}
	
CCellDllLib::CCellDllLib(CString strCellName,UINT nCellID) : CCellObject(SME_DLLLIB,strCellName,nCellID)
{
	REG_TAG(0,"dlllib");
	REG_TAG(1,"onError");
	REG_TAG(2,"onOK");	
	
	//Dialog
	m_strFileName = "";	
	
}	

CCellDllLib::~CCellDllLib()
{

}	
	
BOOL  CCellDllLib::createNode(CPoint loc)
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

void CCellDllLib::doDlg()
{
	 CDlgDllLib dlg;
	 dlg.m_strFileName = m_strFileName;

	 if(dlg.DoModal() == IDOK)
	 {
	 		m_strFileName = dlg.m_strFileName;

	 }
}   

void  CCellDllLib::mkKVP()
{
	KV_CLEAR();						
	KV_BEGIN("dlllib")
		ADD_KVP("library", m_strFileName);			
	KV_END()	
	
}	


void CCellDllLib::Serialize(CArchive& ar)
{
	int i=0;
	CCellObject::Serialize(ar);
    if (ar.IsStoring())
    {
	    ar << m_strFileName;
    }
    else
    {
	    ar >> m_strFileName;
    }

}
	