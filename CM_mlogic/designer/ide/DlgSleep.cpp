/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// DlgSleep.cpp : implementation file
//

#include "stdafx.h"
#include "resource.h"
#include "SCEDoc.h"
#include "GInfo.h"
#include "DlgSleep.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CDlgSleep dialog


CDlgSleep::CDlgSleep(CWnd* pParent /*=NULL*/)
	: CDialog(CDlgSleep::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDlgSleep)
	m_nPeriod = 0;
	//}}AFX_DATA_INIT
}


void CDlgSleep::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDlgSleep)
	DDX_Text(pDX, IDC_EDIT_SLEEP_PERIOD, m_nPeriod);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDlgSleep, CDialog)
	//{{AFX_MSG_MAP(CDlgSleep)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDlgSleep message handlers

void CDlgSleep::OnOK() 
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
