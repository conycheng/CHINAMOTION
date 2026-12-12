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
#include "CellAlgorithm.h"
#include "DlgAlgorithm.h"


IMPLEMENT_SERIAL(CCellAlgorithm, CCellObject, 1)
CCellAlgorithm::CCellAlgorithm()
{
	//Dialog
	m_strExpress = "";
}
	
CCellAlgorithm::CCellAlgorithm(CString strCellName,UINT nCellID) : CCellObject(SME_ALGORITHM,strCellName,nCellID)
{
	REG_TAG(0,"algorithm");
	REG_TAG(1,"onError");
	REG_TAG(2,"onOK");	
	
	//Dialog
	m_strExpress = "";
	
}	

CCellAlgorithm::~CCellAlgorithm()
{

}	
	
BOOL  CCellAlgorithm::createNode(CPoint loc)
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

void CCellAlgorithm::doDlg()
{
	 CDlgAlgorithm dlg;
	 dlg.m_strExpress = m_strExpress;	 

	 if(dlg.DoModal() == IDOK)
	 {
	 		m_strExpress = dlg.m_strExpress;

	 }
}   

void  CCellAlgorithm::mkKVP()
{
	KV_CLEAR();	
	KV_BEGIN("algorithm")
		ADD_KVP("express", m_strExpress);			
	KV_END()	
	
}	


void CCellAlgorithm::Serialize(CArchive& ar)
{
	int i=0;
	CCellObject::Serialize(ar);
    if (ar.IsStoring())
    {
	    ar << m_strExpress;
    }
    else
    {
	    ar >> m_strExpress;
    }

}
	