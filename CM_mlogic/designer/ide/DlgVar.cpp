/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// DlgVar.cpp : implementation file
//

#include "stdafx.h"
#include "resource.h"
#include "SCEDoc.h"
#include "GInfo.h"
#include "DlgVar.h"


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CDlgVar dialog


CDlgVar::CDlgVar(CWnd* pParent /*=NULL*/)
	: CDialog(CDlgVar::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDlgVar)
	m_strVarName = _T("");
	m_strVarType = _T("");
	m_strVarValue = _T("");
	//}}AFX_DATA_INIT
}


void CDlgVar::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDlgVar)
	DDX_Control(pDX, IDC_COMBO_TYPE, m_cboType);
	DDX_Control(pDX, IDC_BUTTON_TYPELISTOUT, m_btnTypeListOut);
	DDX_Control(pDX, IDC_LIST_TYPES, m_lstVarList);
	DDX_Text(pDX, IDC_EDIT_VARNAME, m_strVarName);
	DDX_Text(pDX, IDC_COMBO_TYPE, m_strVarType);
	DDX_Text(pDX, IDC_EDIT_VARVALUE, m_strVarValue);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDlgVar, CDialog)
	//{{AFX_MSG_MAP(CDlgVar)
	ON_BN_CLICKED(IDC_BUTTON_TYPELISTOUT, OnButtonTypelistout)
	ON_LBN_DBLCLK(IDC_LIST_TYPES, OnDblclkListTypes)
	ON_LBN_KILLFOCUS(IDC_LIST_TYPES, OnKillfocusListTypes)
	ON_WM_SHOWWINDOW()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDlgVar message handlers

void CDlgVar::OnButtonTypelistout() 
{
	// TODO: Add your control notification handler code here
	//向list加入数据，
	UpdateData(TRUE);

	//向Combox加入数据，
	m_lstVarList.ResetContent();
	CGInfo *gInfo = CSCEDoc::getGInfo();

	CStringList *pList = 0; 

	if(m_strVarType == "INT")
		pList = &(gInfo->getVarName(XMLINT));
	else if(m_strVarType == "FLOAT")
		pList = &(gInfo->getVarName(XMLFLOAT));
	else if(m_strVarType == "DATE")
		pList = &(gInfo->getVarName(XMLDATE));
	else if(m_strVarType == "BOOL")
		pList = &(gInfo->getVarName(XMLBOOL));
	else 
		pList = &(gInfo->getVarName(XMLSTRING));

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

void CDlgVar::OnDblclkListTypes() 
{
	// TODO: Add your control notification handler code here
	CString strSelect;
	m_lstVarList.GetText(m_lstVarList.GetCurSel(),strSelect);
	UpdateData(TRUE);
	m_strVarValue = strSelect;
	UpdateData(FALSE);
	m_lstVarList.ShowWindow(SW_HIDE); //Hide List。	
}

void CDlgVar::OnKillfocusListTypes() 
{
	// TODO: Add your control notification handler code here
	m_lstVarList.ShowWindow(SW_HIDE); //Hide List。	
	
}

void CDlgVar::OnShowWindow(BOOL bShow, UINT nStatus) 
{
	CDialog::OnShowWindow(bShow, nStatus);
	
	// TODO: Add your message handler code here
	m_lstVarList.ShowWindow(SW_HIDE); //Hide List。	
	//向Combox加入数据，
	m_cboType.ResetContent();
	CGInfo *gInfo = CSCEDoc::getGInfo();

	CStringList *pList = &(gInfo->m_DataTypeList);
	int nCounts = pList->GetCount();
	for(int i=0; i<nCounts; i++){
		POSITION pos = pList->FindIndex(i);
		m_cboType.AddString(pList->GetAt(pos));		
	}

	int a = m_cboType.FindString(0,m_strVarType);
	m_cboType.SetCurSel(a);		
	
}

void CDlgVar::OnOK() 
{
	// TODO: Add extra validation here
	//在这里做合法性数据检查
	//eg 
	//if(FALSE){
	//	AfxMessageBox("输入错误!");
	//  return;
	//}
	
	//先把变量删除
	CGInfo *pGInfo = CSCEDoc::getGInfo();
	pGInfo->delVarName(m_strVarName);

	UpdateData(TRUE);
//  增加变量
	m_strVarName.TrimLeft();
	m_strVarName.TrimRight();
	m_strVarType.TrimLeft();
	m_strVarType.TrimRight();

	if(m_strVarName == "" || m_strVarType == ""){
		AfxMessageBox("输入错误!");
		UpdateData(FALSE);
		return;
	}

	if(m_strVarName[0] != '@')
		m_strVarName = "@" + m_strVarName;

	VAR_TYPE type;
	if(pGInfo->haveVarName(m_strVarName,type)){
		AfxMessageBox("变量名已经存在!");
		UpdateData(FALSE);
		return;
	}
	
	UpdateData(FALSE);

//	CGInfo *gInfo = CSCEDoc::getGInfo();

	VAR_TYPE vartype = XMLNULL;
	if(m_strVarType == "INT")
		vartype = XMLINT;
	else if(m_strVarType == "FLOAT")
		vartype = XMLFLOAT;
	else if(m_strVarType == "DATE")
		vartype = XMLDATE;
	else if(m_strVarType == "BOOL")
		vartype = XMLBOOL;
	else
		vartype = XMLSTRING;
	pGInfo->addVarName(m_strVarName,vartype);
	CDialog::OnOK();
}
