/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// DlgFile.cpp : implementation file
//

#include "stdafx.h"
#include "resource.h"
#include "SCEDoc.h"
#include "GInfo.h"
#include "DlgFileMMSSend.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CDlgFileMMSSend dialog


CDlgFileMMSSend::CDlgFileMMSSend(CWnd* pParent /*=NULL*/)
	: CDialog(CDlgFileMMSSend::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDlgFileMMSSend)
	m_bEncode = FALSE;
	m_strFileName = _T("");
	m_strSaveVar = _T("");
	//}}AFX_DATA_INIT
}


void CDlgFileMMSSend::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDlgFileMMSSend)
	DDX_Control(pDX, IDC_COMBO_VAR, m_cboVar);
	DDX_Control(pDX, IDC_BUTTON_FILELISTOUT, m_btnFileListOut);
	DDX_Control(pDX, IDC_LIST_FILES, m_lstFileList);
	DDX_Check(pDX, IDC_CHECK_FILE_ENCODE, m_bEncode);
	DDX_Text(pDX, IDC_EDIT_FILE_FILENAME, m_strFileName);
	DDX_Text(pDX, IDC_COMBO_VAR, m_strSaveVar);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDlgFileMMSSend, CDialog)
	//{{AFX_MSG_MAP(CDlgFileMMSSend)
	ON_BN_CLICKED(IDC_BUTTON_FILELISTOUT, OnButtonFilelistout)
	ON_LBN_DBLCLK(IDC_LIST_FILES, OnDblclkListFiles)
	ON_LBN_KILLFOCUS(IDC_LIST_FILES, OnKillfocusListFiles)
	ON_WM_SHOWWINDOW()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDlgFileMMSSend message handlers

void CDlgFileMMSSend::OnButtonFilelistout() 
{
	// TODO: Add your control notification handler code here
	//向list加入数据，
	m_lstFileList.ResetContent();
	CGInfo *gInfo = CSCEDoc::getGInfo();
	
	CStringList *pList = &(gInfo->getVarName(XMLSTRING)); //&(gInfo->m_VarNameList);
	int nCounts = pList->GetCount();
	for(int i=0; i<nCounts; i++){
		POSITION pos = pList->FindIndex(i);
		m_lstFileList.AddString(pList->GetAt(pos));
	}
	
	//然后把List显示出来
	m_lstFileList.ShowWindow(SW_SHOW); //显示List。	

	//焦点转移到List上去。		
	m_lstFileList.SetFocus();

}

void CDlgFileMMSSend::OnDblclkListFiles() 
{
	// TODO: Add your control notification handler code here
	CString strSelect;
	m_lstFileList.GetText(m_lstFileList.GetCurSel(),strSelect);
	UpdateData(TRUE);
	m_strFileName = strSelect;
	UpdateData(FALSE);
	m_lstFileList.ShowWindow(SW_HIDE); //Hide List。	
	
}

void CDlgFileMMSSend::OnKillfocusListFiles() 
{
	// TODO: Add your control notification handler code here
	m_lstFileList.ShowWindow(SW_HIDE); //Hide List。	
	
}

void CDlgFileMMSSend::OnShowWindow(BOOL bShow, UINT nStatus) 
{
	CDialog::OnShowWindow(bShow, nStatus);
	
	// TODO: Add your message handler code here
	m_lstFileList.ShowWindow(SW_HIDE); //Hide List。	

	//向Combox加入数据，
	m_cboVar.ResetContent();
	CGInfo *gInfo = CSCEDoc::getGInfo();
	
	CStringList *pList = &(gInfo->getVarName(XMLSTRING)); //&(gInfo->m_VarNameList);
	int nCounts = pList->GetCount();
	for(int i=0; i<nCounts; i++){
		POSITION pos = pList->FindIndex(i);
		m_cboVar.AddString(pList->GetAt(pos));
	}
	m_cboVar.SetCurSel(m_cboVar.FindString(0,m_strSaveVar));	
}

void CDlgFileMMSSend::OnOK() 
{
	//在这里做合法性数据检查
	//eg 
	//if(FALSE){
	//	AfxMessageBox("输入错误!");
	//  return;
	//}
	

	// TODO: Add extra validation here
	UpdateData(TRUE);
	if(m_strFileName == "" || m_strSaveVar ==""){
		CUtils::ErrorMsg("数据不正确");
		return;
	}

	CDialog::OnOK();
}
