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
#include "CellSQL.h"
#include "DlgSQL.h"


IMPLEMENT_SERIAL(CCellSQL, CCellObject, 1)
CCellSQL::CCellSQL()
{
	//Dialog
	m_strDS = "";
	m_strSQL = "";
}
	
CCellSQL::CCellSQL(CString strCellName,UINT nCellID) : CCellObject(SME_SQL,strCellName,nCellID)
{
	REG_TAG(0,"sql");
	REG_TAG(1,"onError");
	REG_TAG(2,"onDBError");
	REG_TAG(3,"onNOData");
	REG_TAG(4,"onOK");	
	
	//Dialog
	m_strDS = "";
	m_strSQL = "";
	
}	

CCellSQL::~CCellSQL()
{

}	
	
BOOL  CCellSQL::createNode(CPoint loc)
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

void CCellSQL::doDlg()
{
	 CDlgSQL dlg;
	 dlg.m_strDS = m_strDS;
	 dlg.m_strSQL= m_strSQL;

	 if(dlg.DoModal() == IDOK)
	 {
	 		m_strDS = dlg.m_strDS;
	 		m_strSQL = dlg.m_strSQL;
	 }
}   

void  CCellSQL::mkKVP()
{
	KV_CLEAR();						
	KV_BEGIN("sql")
		ADD_KVP("use", m_strDS);			
		ADD_KVP("execsql", m_strSQL);
	KV_END()	
	
}	


void CCellSQL::Serialize(CArchive& ar)
{
	int i=0;
	CCellObject::Serialize(ar);
    if (ar.IsStoring())
    {
	    ar << m_strDS;
		ar << m_strSQL;
    }
    else
    {
	    ar >> m_strDS;
		ar >> m_strSQL;
    }

}
	