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
#include "CellFile.h"
#include "DlgFile.h"


IMPLEMENT_SERIAL(CCellFile, CCellObject, 1)
CCellFile::CCellFile()
{
	//Dialog
	m_bEncode = FALSE;
	m_strFileName = "";
	m_strSaveVar = "";
}
	
CCellFile::CCellFile(CString strCellName,UINT nCellID) : CCellObject(SME_FILE,strCellName,nCellID)
{
	REG_TAG(0,"file");
	REG_TAG(1,"onError");
	REG_TAG(2,"onOK");	
	
	//Dialog
	m_bEncode = FALSE;
	m_strFileName = "";
	m_strSaveVar = "";
	
}	

CCellFile::~CCellFile()
{

}	
	
BOOL  CCellFile::createNode(CPoint loc)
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

void CCellFile::doDlg()
{
	 CDlgFile dlg;
	 dlg.m_bEncode = m_bEncode;	 
	 dlg.m_strFileName = m_strFileName;
	 dlg.m_strSaveVar = m_strSaveVar;
	 if(dlg.DoModal() == IDOK)
	 {
	 		m_bEncode = dlg.m_bEncode;
	 		m_strFileName = dlg.m_strFileName ;
	 		m_strSaveVar = dlg.m_strSaveVar ;
	 }
}   

void  CCellFile::mkKVP()
{
	KV_CLEAR();						
	KV_BEGIN("file")
		ADD_KVP("filename", m_strFileName);			
		ADD_KVP("to", m_strSaveVar);
		ADD_KVP("encode",(m_bEncode)?"TRUE":"FALSE");
	KV_END()	
	
}	


void CCellFile::Serialize(CArchive& ar)
{
	int i=0;
	CCellObject::Serialize(ar);
    if (ar.IsStoring())
    {
	    ar << m_bEncode;
		ar << m_strFileName;
		ar << m_strSaveVar;
    }
    else
    {
	    ar >> m_bEncode;
		ar >> m_strFileName;
		ar >> m_strSaveVar;
    }

}
	