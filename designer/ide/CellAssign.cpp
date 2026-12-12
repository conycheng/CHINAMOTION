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
#include "CellAssign.h"
#include "DlgAssign.h"


IMPLEMENT_SERIAL(CCellAssign, CCellObject, 1)
CCellAssign::CCellAssign()
{
	//Dialog
	m_strVarName = "";
	m_strVarValue = "";
}
	
CCellAssign::CCellAssign(CString strCellName,UINT nCellID) : CCellObject(SME_ASSIGN,strCellName,nCellID)
{
	REG_TAG(0,"assign");
	REG_TAG(1,"onError");
	REG_TAG(2,"onOK");	
	
	//Dialog
	m_strVarName = "";
	m_strVarValue = "";
	
}	

CCellAssign::~CCellAssign()
{

}	
	
BOOL  CCellAssign::createNode(CPoint loc)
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

void CCellAssign::doDlg()
{
	 CDlgAssign dlg;
	 dlg.m_strVarName = m_strVarName;	 
	 dlg.m_strVarValue = m_strVarValue;

	 if(dlg.DoModal() == IDOK)
	 {
	 		m_strVarName = dlg.m_strVarName;
	 		m_strVarValue = dlg.m_strVarValue ;
	 }
}   

void  CCellAssign::mkKVP()
{
	KV_CLEAR();		
	KV_BEGIN("assign")
		ADD_KVP("name", m_strVarName);			
		ADD_KVP("value", m_strVarValue);
	KV_END()	
	
}	


void CCellAssign::Serialize(CArchive& ar)
{
	int i=0;
	CCellObject::Serialize(ar);
    if (ar.IsStoring())
    {
	    ar << m_strVarName;
		ar << m_strVarValue;
    }
    else
    {
	    ar >> m_strVarName;
		ar >> m_strVarValue;
    }

}
	