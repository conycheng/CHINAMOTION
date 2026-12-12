/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// PrjCreate.cpp : implementation file
//

#include "stdafx.h"

#include "golib.h"  //GO++ header
#include "goapp.h"  //GO++ header

#include "PrjCreate.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CPrjCreate dialog


CPrjCreate::CPrjCreate(CWnd* pParent /*=NULL*/)
	: CDialog(CPrjCreate::IDD, pParent)
{
	//{{AFX_DATA_INIT(CPrjCreate)
	m_FileName = _T("");
	m_Dir = _T("");
	//}}AFX_DATA_INIT
}


void CPrjCreate::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CPrjCreate)
	DDX_Text(pDX, IDC_EDIT1, m_FileName);
	DDX_Text(pDX, IDC_EDIT2, m_Dir);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CPrjCreate, CDialog)
	//{{AFX_MSG_MAP(CPrjCreate)
	ON_BN_CLICKED(IDC_BUTTON1, OnButton1)
	ON_WM_KEYUP()
	ON_EN_CHANGE(IDC_EDIT1, OnChangeEdit1)
	ON_EN_SETFOCUS(IDC_EDIT1, OnSetfocusEdit1)
	ON_EN_KILLFOCUS(IDC_EDIT1, OnKillfocusEdit1)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CPrjCreate message handlers

BOOL CPrjCreate::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	CEdit* p = (CEdit*)GetDlgItem(IDC_EDIT2);
	char buffer[8096];
	GetCurrentDirectory(
  sizeof(buffer),buffer);
	p->ReplaceSel(buffer);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CPrjCreate::OnButton1() 
{
	CBrowseDirDialog dlg;
	if(dlg.DoBrowse() == IDOK)
		{
			CEdit* p2 = (CEdit*)GetDlgItem(IDC_EDIT2);
			CEdit* p1 = (CEdit*)GetDlgItem(IDC_EDIT1);

			CString buf;
			UpdateData(TRUE);
			p1->GetWindowText(buf);
			p2->SetWindowText("");

			CString t;
			t = dlg.m_Path ;
			if(t.Right(1) != "\\")
				t = t + "\\";
			t = t + buf;
			p2->ReplaceSel(t);
		}
	
}

void CPrjCreate::OnKeyUp(UINT nChar, UINT nRepCnt, UINT nFlags) 
{
	CDialog::OnKeyUp(nChar, nRepCnt, nFlags);
}


void CPrjCreate::OnOK() 
{
	UpdateData(TRUE);
	if(m_FileName == "")
		{
			AfxMessageBox("请输入文件名");
			return;
		}

	if(m_Dir == "")
		{
			AfxMessageBox("请输入路径");
			return;
		}
	
	CDialog::OnOK();
}

CString p0;

void CPrjCreate::OnChangeEdit1() 
{
	// TODO: If this is a RICHEDIT control, the control will not
	// send this notification unless you override the CDialog::OnInitDialog()
	// function and call CRichEditCtrl().SetEventMask()
	// with the ENM_CHANGE flag ORed into the mask.
	
	// TODO: Add your control notification handler code here
	CEdit* p1 = (CEdit*)GetDlgItem(IDC_EDIT1);
	CEdit* p2 = (CEdit*)GetDlgItem(IDC_EDIT2);

	CString lp;
	p1->GetWindowText(lp);
	p2->SetWindowText(p0 + lp);
	
}

void CPrjCreate::OnSetfocusEdit1() 
{
	CEdit* p2 = (CEdit*)GetDlgItem(IDC_EDIT2);

	p2->GetWindowText(p0);
	if(p0.Right(1) != "\\")
		p0 = p0 + "\\";

}
#include <string>
void CPrjCreate::OnKillfocusEdit1() 
{
/*	UpdateData(TRUE);
	std::string	fName;
	fName = m_FileName.GetBuffer(m_FileName.GetLength());
	for(int i = 0; i < fName.length();i++)
	{
		if(fName.at(i) >= 'A' && fName.at(i) <= 'Z')
			fName.at(i) = fName.at(i) - 'A' + 'a';
	}
	int pos = fName.find_last_of(".scf");
	if(pos < 0)
		m_FileName = m_FileName + ".scf";
	UpdateData(FALSE);
	*/
}
