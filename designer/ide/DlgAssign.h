/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#if !defined(AFX_DLGASSIGN_H__6BE3FE02_0D0C_4908_9720_6006A724745F__INCLUDED_)
#define AFX_DLGASSIGN_H__6BE3FE02_0D0C_4908_9720_6006A724745F__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DlgAssign.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CDlgAssign dialog

class CDlgAssign : public CDialog
{
// Construction
public:
	CDlgAssign(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CDlgAssign)
	enum { IDD = IDD_DIALOG_ASSIGN };
	CComboBox	m_cboVar;
	CButton	m_btnVarListOut;
	CListBox	m_lstVarList;
	CString	m_strVarName;
	CString	m_strVarValue;
	//}}AFX_DATA
	CString m_strVarValueBak;
	CString m_strVarNameBak;

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDlgAssign)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDlgAssign)
	afx_msg void OnButtonAssignlistout();
	afx_msg void OnKillfocusListAssignvars();
	afx_msg void OnDblclkListAssignvars();
	afx_msg void OnShowWindow(BOOL bShow, UINT nStatus);
	afx_msg void OnSelchangeComboVar();
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DLGASSIGN_H__6BE3FE02_0D0C_4908_9720_6006A724745F__INCLUDED_)
