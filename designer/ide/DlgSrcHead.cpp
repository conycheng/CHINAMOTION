/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// DlgSrcHead.cpp : implementation file
//

#include "stdafx.h"
#include "resource.h"
#include "DlgSrcHead.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CDialogSrcHead dialog

std::string CDialogSrcHead::FeeUserType[4] = 
{
	"0：对目的终端MSISDN计费",
	"1：对源终端MSISDN计费",
	"2：对SP计费",
	"3：由\"计费用户号\"码决定对谁计费"
};

std::string CDialogSrcHead::FeeType[5] = 
{
	"01:对\"计费用户号码\"免费",
	"02:对\"计费用户号码\"按条计信息费",
	"03:对\"计费用户号码\"按包月收取信息费",
	"04:对\"计费用户号码\"的信息费封顶",
	"05:对\"计费用户号码\"的收费是由SP实现"
};


CDialogSrcHead::CDialogSrcHead(CWnd* pParent /*=NULL*/)
	: CDialog(CDialogSrcHead::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDialogSrcHead)
	m_VSPID = _T("");
	m_ServiceID = _T("");
	m_FeeCode = _T("");
	m_Introduction = _T("");
//	m_iFeeUserType = -1;
//	m_iFeeType = -1;
	//}}AFX_DATA_INIT
}


void CDialogSrcHead::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDialogSrcHead)
	DDX_CBString(pDX, IDC_COMBO3, m_FeeType);
	DDX_CBString(pDX, IDC_COMBO1, m_FeeUserType);
	DDX_Text(pDX, IDC_EDIT1, m_VSPID);
	DDX_Text(pDX, IDC_EDIT2, m_ServiceID);
	DDX_Text(pDX, IDC_EDIT6, m_FeeCode);
	DDV_MaxChars(pDX, m_FeeCode, 6);
	DDX_Text(pDX, IDC_EDIT7, m_Introduction);
	DDV_MaxChars(pDX, m_Introduction, 40);
	DDX_CBIndex(pDX, IDC_COMBO1, m_iFeeUserType);
	DDX_CBIndex(pDX, IDC_COMBO3, m_iFeeType);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDialogSrcHead, CDialog)
	//{{AFX_MSG_MAP(CDialogSrcHead)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDialogSrcHead message handlers

BOOL CDialogSrcHead::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	CComboBox* pCombo1 = (CComboBox*)GetDlgItem(IDC_COMBO1);
	for(int i = 0 ;i< 4;i++)
		pCombo1->InsertString(i,FeeUserType[i].c_str());
	pCombo1->SelectString(0,m_FeeUserType);

	CComboBox* pCombo3 = (CComboBox*)GetDlgItem(IDC_COMBO3);
	for(i = 0 ;i< 5;i++)
		pCombo3->InsertString(i,FeeType[i].c_str());
	pCombo3->SelectString(0,m_FeeType);
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CDialogSrcHead::OnOK() 
{
	// TODO: Add extra validation here
	UpdateData(TRUE);
	long length = m_FeeCode.GetLength();
		for(int i = 0;i < length;i++)
		{
			if(m_FeeCode.GetAt(i) < '0' || m_FeeCode.GetAt(i) > '9')
			{
				AfxMessageBox("信息费用应该是0~9的数字");
				return;
			}
		}

	CDialog::OnOK();
}
