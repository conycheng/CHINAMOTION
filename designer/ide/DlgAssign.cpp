/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// DlgAssign.cpp : implementation file
//

#include "stdafx.h"
#include "resource.h"
#include "SCEDoc.h"
#include "GInfo.h"
#include "DlgAssign.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CDlgAssign dialog


CDlgAssign::CDlgAssign(CWnd* pParent /*=NULL*/)
	: CDialog(CDlgAssign::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDlgAssign)
	m_strVarName = _T("");
	m_strVarValue = _T("");
	//}}AFX_DATA_INIT
}


void CDlgAssign::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDlgAssign)
	DDX_Control(pDX, IDC_COMBO_VAR, m_cboVar);
	DDX_Control(pDX, IDC_BUTTON_ASSIGNLISTOUT, m_btnVarListOut);
	DDX_Control(pDX, IDC_LIST_ASSIGNVARS, m_lstVarList);
	DDX_Text(pDX, IDC_EDIT_ASSIGN_VARVALUE, m_strVarValue);
	DDX_Text(pDX, IDC_COMBO_VAR, m_strVarName);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDlgAssign, CDialog)
	//{{AFX_MSG_MAP(CDlgAssign)
	ON_BN_CLICKED(IDC_BUTTON_ASSIGNLISTOUT, OnButtonAssignlistout)
	ON_LBN_KILLFOCUS(IDC_LIST_ASSIGNVARS, OnKillfocusListAssignvars)
	ON_LBN_DBLCLK(IDC_LIST_ASSIGNVARS, OnDblclkListAssignvars)
	ON_WM_SHOWWINDOW()
	ON_CBN_SELCHANGE(IDC_COMBO_VAR, OnSelchangeComboVar)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDlgAssign message handlers

void CDlgAssign::OnButtonAssignlistout() 
{
	// TODO: Add your control notification handler code here
/*
	//向list加入数据，
	m_lstVarList.ResetContent();
	CGInfo *gInfo = CSCEDoc::getGInfo();
	
	CStringList *pList = &(gInfo->m_VarNameList);
	int nCounts = pList->GetCount();
	for(int i=0; i<nCounts; i++){
		POSITION pos = pList->FindIndex(i);
		m_lstVarList.AddString(pList->GetAt(pos));
	}
*/
	//向list加入数据，
	UpdateData(TRUE);

	//向Combox加入数据，
	m_lstVarList.ResetContent();
	CGInfo *gInfo = CSCEDoc::getGInfo();

	VAR_TYPE type;
	gInfo->haveVarName(m_strVarName,type);

	CStringList *pList = &(gInfo->getVarName());
	pList = &(gInfo->getVarName(type));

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

void CDlgAssign::OnKillfocusListAssignvars() 
{
	// TODO: Add your control notification handler code here
	m_lstVarList.ShowWindow(SW_HIDE); //Hide List。	
	
}

void CDlgAssign::OnDblclkListAssignvars() 
{
	// TODO: Add your control notification handler code here
	CString strSelect;
	m_lstVarList.GetText(m_lstVarList.GetCurSel(),strSelect);
	UpdateData(TRUE);
	m_strVarValue = strSelect;
	UpdateData(FALSE);
	m_lstVarList.ShowWindow(SW_HIDE); //Hide List。	
	
}

void CDlgAssign::OnShowWindow(BOOL bShow, UINT nStatus) 
{
	CDialog::OnShowWindow(bShow, nStatus);
	
	// TODO: Add your message handler code here
	m_lstVarList.ShowWindow(SW_HIDE); //Hide List。	

		//向Combox加入数据，
	m_cboVar.ResetContent();
	CGInfo *gInfo = CSCEDoc::getGInfo();
	
	CStringList *pList = &(gInfo->getVarName());
	int nCounts = pList->GetCount();
	for(int i=0; i<nCounts; i++){
		POSITION pos = pList->FindIndex(i);
		m_cboVar.AddString(pList->GetAt(pos));
	}
	m_cboVar.SetCurSel(m_cboVar.FindString(0,m_strVarName));
	
	m_strVarValueBak = m_strVarValue;
	m_strVarNameBak = m_strVarName;
}

void CDlgAssign::OnSelchangeComboVar() 
{
	// TODO: Add your control notification handler code here	
	
	UpdateData(TRUE);
	if(m_strVarName == m_strVarNameBak)
		m_strVarValue = m_strVarValueBak;
	else
		m_strVarValue = "";
	UpdateData(FALSE);
	
}


void CDlgAssign::OnOK() 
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
