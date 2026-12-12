/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// DlgSQL.cpp : implementation file
//

#include "stdafx.h"
#include "resource.h"
#include "SCEDoc.h"
#include "GInfo.h"
#include "DlgSQL.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CDlgSQL dialog


CDlgSQL::CDlgSQL(CWnd* pParent /*=NULL*/)
	: CDialog(CDlgSQL::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDlgSQL)
	m_strDS = _T("");
	m_strSQL = _T("");
	//}}AFX_DATA_INIT
}


void CDlgSQL::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDlgSQL)
	DDX_Control(pDX, IDC_COMBO_DSS, m_cboDS);
	DDX_Control(pDX, IDC_LIST_VARS, m_lstVarList);
	DDX_Control(pDX, IDC_BUTTON_VARLIST, m_btnVarListOut);
	DDX_Text(pDX, IDC_EDIT_SQL_EXECSQL, m_strSQL);
	DDX_Text(pDX, IDC_COMBO_DSS, m_strDS);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDlgSQL, CDialog)
	//{{AFX_MSG_MAP(CDlgSQL)
	ON_BN_CLICKED(IDC_BUTTON_VARLIST, OnButtonVarlist)
	ON_LBN_DBLCLK(IDC_LIST_VARS, OnDblclkListVars)
	ON_LBN_KILLFOCUS(IDC_LIST_VARS, OnKillfocusListVars)
	ON_WM_SHOWWINDOW()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDlgSQL message handlers

void CDlgSQL::OnButtonVarlist() 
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

void CDlgSQL::OnDblclkListVars() 
{
	// TODO: Add your control notification handler code here
	CString strSelect;
	m_lstVarList.GetText(m_lstVarList.GetCurSel(),strSelect);
	UpdateData(TRUE);
	m_strSQL += strSelect;
	UpdateData(FALSE);
	m_lstVarList.ShowWindow(SW_HIDE); //Hide List。		
}

void CDlgSQL::OnKillfocusListVars() 
{
	// TODO: Add your control notification handler code here
	m_lstVarList.ShowWindow(SW_HIDE); //Hide List。	
	
}

void CDlgSQL::OnShowWindow(BOOL bShow, UINT nStatus) 
{
	CDialog::OnShowWindow(bShow, nStatus);

	//查找数据源DS的Cell
	m_cboDS.ResetContent();
	CGInfo *gInfo = CSCEDoc::getGInfo();
	
	CStringList* pList = &(gInfo->getCellName(SME_DS));
	int nCounts = pList->GetCount();
	for(int i=0; i<nCounts; i++){
		POSITION pos = pList->FindIndex(i);
		m_cboDS.AddString(pList->GetAt(pos));
	}
	m_cboDS.SetCurSel(m_cboDS.FindString(0,m_strDS));
	
	// TODO: Add your message handler code here
	m_lstVarList.ShowWindow(SW_HIDE); //Hide List。	

}

void CDlgSQL::OnOK() 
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
