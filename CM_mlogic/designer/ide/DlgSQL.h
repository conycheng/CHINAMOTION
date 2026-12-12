/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#if !defined(AFX_DLGSQL_H__3FF9B1F4_4829_4644_886A_D04FE5D77AEF__INCLUDED_)
#define AFX_DLGSQL_H__3FF9B1F4_4829_4644_886A_D04FE5D77AEF__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DlgSQL.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CDlgSQL dialog

class CDlgSQL : public CDialog
{
// Construction
public:
	CDlgSQL(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CDlgSQL)
	enum { IDD = IDD_DIALOG_SQL };
	CComboBox	m_cboDS;
	CListBox	m_lstVarList;
	CButton	m_btnVarListOut;
	CString	m_strDS;
	CString	m_strSQL;
	CString m_strDS1;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDlgSQL)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDlgSQL)
	afx_msg void OnButtonVarlist();
	afx_msg void OnDblclkListVars();
	afx_msg void OnKillfocusListVars();
	afx_msg void OnShowWindow(BOOL bShow, UINT nStatus);
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DLGSQL_H__3FF9B1F4_4829_4644_886A_D04FE5D77AEF__INCLUDED_)
