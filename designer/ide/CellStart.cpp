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
#include "CellStart.h"

IMPLEMENT_SERIAL(CCellStart, CCellObject, 1)
CCellStart::CCellStart()
{
}
	
CCellStart::CCellStart(CString strCellName,UINT nCellID) : CCellObject(SME_START,strCellName,nCellID)
{
	REG_TAG(0,"start");
	REG_TAG(1,"        --->");	
	
}	

CCellStart::~CCellStart()
{

}	
	
BOOL  CCellStart::createNode(CPoint loc)
{
//创建图形对象
	UINT nRecordWith = 200;

    m_pNode = new CRecordNode();
    m_pNode->bindCellObj(this);
    
    m_pNode->Initialize(loc, nRecordWith, 1+m_nToPorts, m_strCellName,CELL_START);
    
	for(int i=0; i<(1+m_nToPorts); i++)		    
    	m_pNode->AddField(m_tagItem[i].tag, i);   
    	
	return TRUE;	
}	

void CCellStart::doDlg()
{

} 	

void  CCellStart::mkKVP()
{
	
}    

void CCellStart::Serialize(CArchive& ar)
{

	CCellObject::Serialize(ar);

}	