/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#if !defined(AFX_DLGLOG_H__4A9D0C47_A6AD_47E2_8642_B78C32E4ADD3__INCLUDED_)
#define AFX_DLGLOG_H__4A9D0C47_A6AD_47E2_8642_B78C32E4ADD3__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DlgLog.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CDlgLog dialog

class CDlgLog : public CDialog
{
// Construction
public:
	CDlgLog(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CDlgLog)
	enum { IDD = IDD_DIALOG_LOG };
	CListBox	m_lstVarList;
	CButton	m_btnVarListOut;
	CString	m_strMsg;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDlgLog)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDlgLog)
	afx_msg void OnButtonVarlistout();
	afx_msg void OnDblclkListVars();
	afx_msg void OnKillfocusListVars();
	afx_msg void OnShowWindow(BOOL bShow, UINT nStatus);
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DLGLOG_H__4A9D0C47_A6AD_47E2_8642_B78C32E4ADD3__INCLUDED_)
