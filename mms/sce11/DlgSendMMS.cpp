/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// DlgSendMMS.cpp : implementation file
//

#include "stdafx.h"
#include "DlgSendMMS.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

#include "resource.h"
#include "SCEDoc.h"
#include "GInfo.h"

/////////////////////////////////////////////////////////////////////////////
// CDlgSendMsg dialog


CDlgSendMMS::CDlgSendMMS(CWnd* pParent /*=NULL*/)
	: CDialog(CDlgSendMMS::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDlgSendMsg)
	m_bDecode = FALSE;
	m_strContent = _T("");
	m_strSendTo = _T("");
	//}}AFX_DATA_INIT
	m_strMMSContent = _T("");

	m_bCheck = FALSE;
}


void CDlgSendMMS::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDlgSendMsg)
	DDX_Control(pDX, IDC_COMBO2, m_wndMMSeqVar);
	DDX_Control(pDX, IDC_COMBO_MMS_CONTENT,m_wndMMSContent);
	DDX_Control(pDX, IDC_LIST_VARS, m_lstVarList);
	DDX_Control(pDX, IDC_BUTTON_VARLISTOUT, m_btnVarListOut);
	DDX_Control(pDX, IDC_BUTTON_RECVLISTOUT, m_btnRecvListOut);
	DDX_Control(pDX, IDC_LIST_RECV, m_lstRecvList);
	DDX_Check(pDX, IDC_CHECK_DECODE, m_bDecode);
	DDX_Text(pDX, IDC_EDIT_SENDMSG_CONTENT, m_strContent);
	DDX_Text(pDX, IDC_EDIT_SENDMSG_SENDTO, m_strSendTo);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDlgSendMMS, CDialog)
	//{{AFX_MSG_MAP(CDlgSendMsg)
	ON_BN_CLICKED(IDC_CHECK2, OnCheck1)
	ON_BN_CLICKED(IDC_BUTTON_RECVLISTOUT, OnButtonRecvlistout)
	ON_BN_CLICKED(IDC_BUTTON_VARLISTOUT, OnButtonVarlistout)
	ON_LBN_DBLCLK(IDC_LIST_RECV, OnDblclkListRecv)
	ON_LBN_KILLFOCUS(IDC_LIST_RECV, OnKillfocusListRecv)
	ON_LBN_DBLCLK(IDC_LIST_VARS, OnDblclkListVars)
	ON_LBN_KILLFOCUS(IDC_LIST_VARS, OnKillfocusListVars)
	ON_WM_SHOWWINDOW()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDlgSendMsg message handlers

void CDlgSendMMS::OnButtonRecvlistout() 
{
	// TODO: Add your control notification handler code here
	//向list加入数据，
	m_lstRecvList.ResetContent();
	CGInfo *gInfo = CSCEDoc::getGInfo();
	
	CStringList *pList = &(gInfo->getVarName(XMLSTRING));
	int nCounts = pList->GetCount();
	for(int i=0; i<nCounts; i++){
		POSITION pos = pList->FindIndex(i);
		m_lstRecvList.AddString(pList->GetAt(pos));
	}
	
	//然后把List显示出来
	m_lstRecvList.ShowWindow(SW_SHOW); //显示List。	

	//焦点转移到List上去。		
	m_lstRecvList.SetFocus();	
}

void CDlgSendMMS::OnButtonVarlistout() 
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

void CDlgSendMMS::OnDblclkListRecv() 
{
	// TODO: Add your control notification handler code here
	CString strSelect;
	m_lstRecvList.GetText(m_lstRecvList.GetCurSel(),strSelect);
	UpdateData(TRUE);
	m_strSendTo = strSelect;
	UpdateData(FALSE);
	m_lstRecvList.ShowWindow(SW_HIDE); //Hide List。	
}

void CDlgSendMMS::OnKillfocusListRecv() 
{
	// TODO: Add your control notification handler code here
	m_lstRecvList.ShowWindow(SW_HIDE); //Hide List。	
	
}

void CDlgSendMMS::OnDblclkListVars() 
{
	// TODO: Add your control notification handler code here
	CString strSelect;
	m_lstVarList.GetText(m_lstVarList.GetCurSel(),strSelect);
	UpdateData(TRUE);
	m_strContent += strSelect;
	UpdateData(FALSE);
	m_lstVarList.ShowWindow(SW_HIDE); //Hide List。		
}

void CDlgSendMMS::OnKillfocusListVars() 
{
	// TODO: Add your control notification handler code here
	m_lstVarList.ShowWindow(SW_HIDE); //Hide List。	
	
}

void CDlgSendMMS::OnShowWindow(BOOL bShow, UINT nStatus) 
{
	CDialog::OnShowWindow(bShow, nStatus);
	
	// TODO: Add your message handler code here
	m_lstVarList.ShowWindow(SW_HIDE); //Hide List。	
	m_lstRecvList.ShowWindow(SW_HIDE); //Hide List。	
	
}

void CDlgSendMMS::OnOK() 
{
	// TODO: Add extra validation here
	//在这里做合法性数据检查
	//eg 
	//if(FALSE){
	//	AfxMessageBox("输入错误!");
	//  return;
	//}

	m_wndMMSeqVar.GetWindowText(m_strMMS_ID);
	if(m_strMMS_ID == "")
	{
//		AfxMessageBox("请输入在MMS_ID中输入信息!");
//		m_wndMMSeqVar.SetFocus();

//		return;
	}

	m_wndMMSContent.GetWindowText(m_strMMSContent);
	
	CDialog::OnOK();
}

void CDlgSendMMS::OnCheck1() 
{
	m_bCheck = !m_bCheck;
	m_wndMMSContent.EnableWindow(m_bCheck);

	if(!m_bCheck)
	{
		m_wndMMSContent.SetWindowText("");
		m_strMMSContent = "";
	}
}

BOOL CDlgSendMMS::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	m_wndMMSeqVar.SetWindowText(m_strMMS_ID);
	if(m_strMMSContent != "")
	{
		m_bCheck = TRUE;
		m_wndMMSContent.SetWindowText(m_strMMSContent);
	}
	else
		m_bCheck = FALSE;

	CButton* p = (CButton*)GetDlgItem(IDC_CHECK2);
	p->SetCheck(m_bCheck);
	
	m_wndMMSContent.EnableWindow(m_bCheck);

	
	CGInfo *gInfo = CSCEDoc::getGInfo();
	
	CStringList *pList = &(gInfo->getVarName(XMLSTRING));
	int nCounts = pList->GetCount();
	for(int i=0; i<nCounts; i++){
		POSITION pos = pList->FindIndex(i);
		m_wndMMSeqVar.AddString(pList->GetAt(pos));
		m_wndMMSContent.AddString(pList->GetAt(pos));
	}
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}
