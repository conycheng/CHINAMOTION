/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// DlgIf.cpp : implementation file
//

#include "stdafx.h"
#include "resource.h"
#include "SCEDoc.h"
#include "GInfo.h"
#include "DlgIf.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CDlgIf dialog


CDlgIf::CDlgIf(CWnd* pParent /*=NULL*/)
	: CDialog(CDlgIf::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDlgIf)
	m_strCondition = _T("");
	//}}AFX_DATA_INIT
}


void CDlgIf::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDlgIf)
	DDX_Control(pDX, IDC_LIST_VARS, m_lstVarList);
	DDX_Control(pDX, IDC_BUTTON_VARLISTOUT, m_btnVarListOut);
	DDX_Text(pDX, IDC_EDIT_IF_CONDITION, m_strCondition);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDlgIf, CDialog)
	//{{AFX_MSG_MAP(CDlgIf)
	ON_BN_CLICKED(IDC_BUTTON_VARLISTOUT, OnButtonVarlistout)
	ON_LBN_DBLCLK(IDC_LIST_VARS, OnDblclkListVars)
	ON_LBN_KILLFOCUS(IDC_LIST_VARS, OnKillfocusListVars)
	ON_WM_SHOWWINDOW()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDlgIf message handlers

void CDlgIf::OnButtonVarlistout() 
{
	// TODO: Add your control notification handler code here
	//向list加入数据，
	m_lstVarList.ResetContent();
	CGInfo *gInfo = CSCEDoc::getGInfo();
	
	CStringList *pList = &(gInfo->getVarName());
	int nCounts = pList->GetCount();
	for(int i=0; i<nCounts; i++){
		POSITION pos = pList->FindIndex(i);
		m_lstVarList.AddString(pList->GetAt(pos));
	}
	
	//然后把List显示出来
	m_lstVarList.ShowWindow(SW_SHOW); //显示List。	

	//焦点转移到List上去。
	m_lstVarList.SetFocus();	
}

void CDlgIf::OnDblclkListVars() 
{
	// TODO: Add your control notification handler code here
	CString strSelect;
	m_lstVarList.GetText(m_lstVarList.GetCurSel(),strSelect);
	UpdateData(TRUE);
	m_strCondition += strSelect;
	UpdateData(FALSE);
	m_lstVarList.ShowWindow(SW_HIDE); //Hide List。	
	
}

void CDlgIf::OnKillfocusListVars() 
{
	// TODO: Add your control notification handler code here
	m_lstVarList.ShowWindow(SW_HIDE); //Hide List。	
	
}

void CDlgIf::OnShowWindow(BOOL bShow, UINT nStatus) 
{
	CDialog::OnShowWindow(bShow, nStatus);
	
	// TODO: Add your message handler code here
	m_lstVarList.ShowWindow(SW_HIDE); //Hide List。	
	
}

void CDlgIf::OnOK() 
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
