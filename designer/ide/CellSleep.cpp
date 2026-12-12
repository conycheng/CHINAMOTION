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
#include "CellSleep.h"
#include "DlgSleep.h"


IMPLEMENT_SERIAL(CCellSleep, CCellObject, 1)
CCellSleep::CCellSleep()
{
	//Dialog
	m_nPeriod = 100;

}
	
CCellSleep::CCellSleep(CString strCellName,UINT nCellID) : CCellObject(SME_IF,strCellName,nCellID)
{
	REG_TAG(0,"sleep");
//	REG_TAG(1,"onError");
	REG_TAG(1,"onOK");	
	
	//Dialog
	m_nPeriod = 0;//100;//<Modifed by zhst 2002-12-30>
	
}	

CCellSleep::~CCellSleep()
{

}	
	
BOOL  CCellSleep::createNode(CPoint loc)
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

void CCellSleep::doDlg()
{
	 CDlgSleep dlg;
	 dlg.m_nPeriod = m_nPeriod;	 

	 if(dlg.DoModal() == IDOK)
	 {
	 		m_nPeriod = dlg.m_nPeriod;
	 }
}   

void  CCellSleep::mkKVP()
{
	CString tmp;
	tmp.Format("%d",m_nPeriod);

	KV_CLEAR();				
	KV_BEGIN("sleep")
		ADD_KVP("period", tmp);			
	KV_END()	
	
}	


void CCellSleep::Serialize(CArchive& ar)
{
	int i=0;
	CCellObject::Serialize(ar);
    if (ar.IsStoring())
    {
	    ar << m_nPeriod;
    }
    else
    {
	    ar >> m_nPeriod;
    }

}
	