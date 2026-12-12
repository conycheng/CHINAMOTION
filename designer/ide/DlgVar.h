/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#if !defined(AFX_DLGVAR_H__FBA2CCDC_436B_44A6_A7C8_56247178A5F5__INCLUDED_)
#define AFX_DLGVAR_H__FBA2CCDC_436B_44A6_A7C8_56247178A5F5__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DlgVar.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CDlgVar dialog

class CDlgVar : public CDialog
{
// Construction
public:
	CDlgVar(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CDlgVar)
	enum { IDD = IDD_DIALOG_VAR };
	CComboBox	m_cboType;
	CButton	m_btnTypeListOut;
	CListBox	m_lstVarList;
	CString	m_strVarName;
	CString	m_strVarType;
	CString	m_strVarValue;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDlgVar)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDlgVar)
	afx_msg void OnButtonTypelistout();
	afx_msg void OnDblclkListTypes();
	afx_msg void OnKillfocusListTypes();
	afx_msg void OnShowWindow(BOOL bShow, UINT nStatus);
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DLGVAR_H__FBA2CCDC_436B_44A6_A7C8_56247178A5F5__INCLUDED_)
