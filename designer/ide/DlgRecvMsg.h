/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#if !defined(AFX_DLGRECVMSG_H__7C0DB843_C487_4481_B50B_18063B4C40AF__INCLUDED_)
#define AFX_DLGRECVMSG_H__7C0DB843_C487_4481_B50B_18063B4C40AF__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DlgRecvMsg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CDlgRecvMsg dialog

class CDlgRecvMsg : public CDialog
{
// Construction
public:
	CDlgRecvMsg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CDlgRecvMsg)
	enum { IDD = IDD_DIALOG_RECVMSG };
	CString	m_strCmd;
	CString	m_strSeperate;
	CComboBox	m_cboType;
	CComboBox	m_cboVar;
	CListCtrl	m_lstParamList;
	CString	m_strParamType;
	CString	m_strParamValue;
	BOOL m_bSensitivity;
	//}}AFX_DATA
	UINT	m_nParamCounts;
	CString m_strParams[10][2];  //Dlg<->CellObj
	BOOL    m_bNewVar[10]; //是否是RecvMsg中新增加的变量


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDlgRecvMsg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDlgRecvMsg)
	afx_msg void OnParamAdd();
	afx_msg void OnParamDel();
	virtual void OnOK();
	afx_msg void OnShowWindow(BOOL bShow, UINT nStatus);
	afx_msg void OnSelchangeComboType();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DLGRECVMSG_H__7C0DB843_C487_4481_B50B_18063B4C40AF__INCLUDED_)
