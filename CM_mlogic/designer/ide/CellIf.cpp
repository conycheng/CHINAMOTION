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
#include "CellIf.h"
#include "DlgIf.h"


IMPLEMENT_SERIAL(CCellIf, CCellObject, 1)
CCellIf::CCellIf()
{
	//Dialog
	m_strCondition = "";

}
	
CCellIf::CCellIf(CString strCellName,UINT nCellID) : CCellObject(SME_IF,strCellName,nCellID)
{
	REG_TAG(0,"if");
	REG_TAG(1,"onTrue");
	REG_TAG(2,"onFalse");	
	
	//Dialog
	m_strCondition = "";
	
}	

CCellIf::~CCellIf()
{

}	
	
BOOL  CCellIf::createNode(CPoint loc)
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

void CCellIf::doDlg()
{
	 CDlgIf dlg;
	 dlg.m_strCondition = m_strCondition;	 

	 if(dlg.DoModal() == IDOK)
	 {
	 		m_strCondition = dlg.m_strCondition;
	 }
}   

void  CCellIf::mkKVP()
{
	KV_CLEAR();						
	KV_BEGIN("if")
		ADD_KVP("condition", m_strCondition);			
	KV_END()	
	
}	


void CCellIf::Serialize(CArchive& ar)
{
	int i=0;
	CCellObject::Serialize(ar);
    if (ar.IsStoring())
    {
	    ar << m_strCondition;
    }
    else
    {
	    ar >> m_strCondition;
    }

}
	