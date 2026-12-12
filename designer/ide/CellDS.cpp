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
#include "CellDS.h"
#include "DlgDS.h"


IMPLEMENT_SERIAL(CCellDS, CCellObject, 1)
CCellDS::CCellDS()
{
	//Dialog
	m_strDBName = "";
	m_strPasswd = "scott";
	m_strUser = "tiger";
}
	
CCellDS::CCellDS(CString strCellName,UINT nCellID) : CCellObject(SME_DS,strCellName,nCellID)
{
	REG_TAG(0,"ds");
	REG_TAG(1,"onError");
	REG_TAG(2,"onDBError");
	REG_TAG(3,"onOK");	
	
	//Dialog
	m_strDBName = "";
	m_strPasswd = "";
	m_strUser = "";
	
}	

CCellDS::~CCellDS()
{

}	
	
BOOL  CCellDS::createNode(CPoint loc)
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

void CCellDS::doDlg()
{
	 CDlgDS dlg;
	 dlg.m_strDBName = m_strDBName;
	 dlg.m_strUser= m_strUser;
	 dlg.m_strPasswd= m_strPasswd;

	 if(dlg.DoModal() == IDOK)
	 {
	 		m_strDBName = dlg.m_strDBName;
	 		m_strUser = dlg.m_strUser;
	 		m_strPasswd = dlg.m_strPasswd;
	 }
}   

void  CCellDS::mkKVP()
{
	KV_CLEAR();						
	KV_BEGIN("ds")
		ADD_KVP("dbname", m_strDBName);			
		ADD_KVP("usr", m_strUser);
		ADD_KVP("passwd", m_strPasswd);
	KV_END()	
	
}	


void CCellDS::Serialize(CArchive& ar)
{
	int i=0;
	CCellObject::Serialize(ar);
    if (ar.IsStoring())
    {
	    ar << m_strDBName;
		ar << m_strUser;
		ar << m_strPasswd;
    }
    else
    {
	    ar >> m_strDBName;
		ar >> m_strUser;
		ar >> m_strPasswd;
    }

}
	