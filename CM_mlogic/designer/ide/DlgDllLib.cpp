/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// DlgDllLib.cpp : implementation file
//

#include "stdafx.h"
#include "resource.h"
#include "SCEDoc.h"
#include "GInfo.h"
#include "DlgDllLib.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CDlgDllLib dialog


CDlgDllLib::CDlgDllLib(CWnd* pParent /*=NULL*/)
	: CDialog(CDlgDllLib::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDlgDllLib)
	m_strFileName = _T("");
	//}}AFX_DATA_INIT
}


void CDlgDllLib::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDlgDllLib)
	DDX_Text(pDX, IDC_EDIT_DLLLIB_FILENAME, m_strFileName);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDlgDllLib, CDialog)
	//{{AFX_MSG_MAP(CDlgDllLib)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDlgDllLib message handlers

void CDlgDllLib::OnOK() 
{
	// TODO: Add extra validation here
	//在这里做合法性数据检查
	//eg 
	//if(FALSE){
	//	AfxMessageBox("输入错误!");
	//  return;
	//}
	
	
	CDialog::OnOK();
}
