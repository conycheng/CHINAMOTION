/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/******************************************************************
 *     润迅短信业务中间件SCE CM Short Message Short Middleware SCE
 *     Code: curber.     Date: 2002-11-08.
 *     Note
 *         Modify: 
 *
 *****************************************************************/
#include "stdafx.h"
//#include "resource.h"

//#include "SCE.h"
//#include "SCEDoc.h"
//#include "SCEView.h"
//#include "MainFrm.h"

#include "GoRecNod.h"

#include "Base.h"
#include "CellObject.h"
#include "CellEnd.h"

IMPLEMENT_SERIAL(CCellEnd, CCellObject, 1)
CCellEnd::CCellEnd()
{
}
	
CCellEnd::CCellEnd(CString strCellName,UINT nCellID) : CCellObject(SME_EXIT,strCellName,nCellID)
{
	REG_TAG(0,"exit");
//	REG_TAG(1,"|||");	
	
}	

CCellEnd::~CCellEnd()
{

}	
	
BOOL  CCellEnd::createNode(CPoint loc)
{
//创建图形对象
	UINT nRecordWith = 200;

    m_pNode = new CRecordNode();
    m_pNode->bindCellObj(this);
    
    m_pNode->Initialize(loc, nRecordWith, m_nFromPorts+m_nToPorts, m_strCellName,CELL_END);
    
	for(int i=0; i<(m_nFromPorts+m_nToPorts); i++)		    
    	m_pNode->AddField(m_tagItem[i].tag, i);   
    	
	return TRUE;	
}	 

void CCellEnd::doDlg()
{

} 	

void  CCellEnd::mkKVP()
{
	
}  

void CCellEnd::Serialize(CArchive& ar)
{

	CCellObject::Serialize(ar);

}	
 	