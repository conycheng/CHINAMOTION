/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// DlgDS.cpp : implementation file
//

#include "stdafx.h"
#include "resource.h"
#include "SCEDoc.h"
#include "GInfo.h"
#include "DlgDS.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CDlgDS dialog


CDlgDS::CDlgDS(CWnd* pParent /*=NULL*/)
	: CDialog(CDlgDS::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDlgDS)
	m_strDBName = _T("");
	m_strPasswd = _T("");
	m_strUser = _T("");
	//}}AFX_DATA_INIT
}


void CDlgDS::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDlgDS)
	DDX_Text(pDX, IDC_EDIT_DS_DBNAME, m_strDBName);
	DDX_Text(pDX, IDC_EDIT_DS_PASSWD, m_strPasswd);
	DDX_Text(pDX, IDC_EDIT_DS_USER, m_strUser);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDlgDS, CDialog)
	//{{AFX_MSG_MAP(CDlgDS)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDlgDS message handlers

void CDlgDS::OnOK() 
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
