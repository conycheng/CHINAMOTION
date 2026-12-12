/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// CompileDlg.cpp : implementation file
//

#include "stdafx.h"
#include "resource.h"
#include "CompileDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CCompileDlg dialog


CCompileDlg::CCompileDlg(CWnd* pParent /*=NULL*/)
	: CDialog(CCompileDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CCompileDlg)
	//}}AFX_DATA_INIT
}


void CCompileDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CCompileDlg)
	DDX_Control(pDX, IDC_EDIT_COMPILE, m_MsgCtrl);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CCompileDlg, CDialog)
	//{{AFX_MSG_MAP(CCompileDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CCompileDlg message handlers

void CCompileDlg::logShow(char *fmt, ...) 
{    
   char buf[4*1024] = { 0 };
   	
   va_list argptr; 
   int cnt; 

   va_start(argptr, fmt); 
   cnt = _vsnprintf(buf, sizeof(buf)-1, fmt, argptr); 
   va_end(argptr); 
   
   CString msg = CString(buf);
   /////////
   	CTime tm = CTime::GetCurrentTime();
	CString strTm = tm.Format("%Y-%m-%d %H:%M:%S "); //月,日,小时0-23，分，秒.;

   	CString strTmp = strTm + msg;

	strTmp += _T("\r\n");
	int nLen = strTmp.GetLength();
	//m_MsgCtrl = (CEdit*)GetDlgItem(IDC_EDIT_MSG);
	int len = m_MsgCtrl.GetWindowTextLength();
	if(len<29000)
	{
		m_MsgCtrl.SetSel(len,len);		
		m_MsgCtrl.ReplaceSel(strTmp);
	}else{
		m_MsgCtrl.SetSel(0,nLen);
		m_MsgCtrl.Clear();
		m_MsgCtrl.SetSel(len-nLen,len-nLen);		
		m_MsgCtrl.ReplaceSel(strTmp);
	}
   /////////
   return; 
}

void CCompileDlg::LogMsg(CString msg)
{
	CTime tm = CTime::GetCurrentTime();
	CString strTm = tm.Format("%Y-%m-%d %H:%M:%S "); //月,日,小时0-23，分，秒.;

   	CString strTmp = strTm + msg;

	strTmp += _T("\r\n");
	int nLen = strTmp.GetLength();
	//m_MsgCtrl = (CEdit*)GetDlgItem(IDC_EDIT_MSG);
	int len = m_MsgCtrl.GetWindowTextLength();
	if(len<29000)
	{
		m_MsgCtrl.SetSel(len,len);		
		m_MsgCtrl.ReplaceSel(strTmp);
	}else{
		m_MsgCtrl.SetSel(0,nLen);
		m_MsgCtrl.Clear();
		m_MsgCtrl.SetSel(len-nLen,len-nLen);		
		m_MsgCtrl.ReplaceSel(strTmp);
	}
}

void CCompileDlg::LogXML(UINT nTabs,CString msg)
{
	CTime tm = CTime::GetCurrentTime();
	CString strTm = tm.Format("%Y-%m-%d %H:%M:%S "); //月,日,小时0-23，分，秒.;

   	CString strTmp = CString(' ',nTabs) + CString(' ',nTabs) + CString(' ',nTabs) + CString(' ',nTabs);
	strTmp += msg;

	strTmp += _T("\r\n");
	int nLen = strTmp.GetLength();
	//m_MsgCtrl = (CEdit*)GetDlgItem(IDC_EDIT_MSG);
	int len = m_MsgCtrl.GetWindowTextLength();
	if(len<29000)
	{
		m_MsgCtrl.SetSel(len,len);		
		m_MsgCtrl.ReplaceSel(strTmp);
	}else{
		m_MsgCtrl.SetSel(0,nLen);
		m_MsgCtrl.Clear();
		m_MsgCtrl.SetSel(len-nLen,len-nLen);		
		m_MsgCtrl.ReplaceSel(strTmp);
	}
}

void CCompileDlg::OnOK() 
{
	// TODO: Add extra validation here	
	CDialog::OnOK();
	delete this;
}
