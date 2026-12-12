/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#if !defined(AFX_DLGFILE_H__B4E1F848_2CD9_4C87_B1B9_789D307AF1F0__INCLUDED_)
#define AFX_DLGFILE_H__B4E1F848_2CD9_4C87_B1B9_789D307AF1F0__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DlgFile.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CDlgFile dialog

class CDlgFile : public CDialog
{
// Construction
public:
	CDlgFile(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CDlgFile)
	enum { IDD = IDD_DIALOG_FILE };
	CComboBox	m_cboVar;
	CButton	m_btnFileListOut;
	CListBox	m_lstFileList;
	BOOL	m_bEncode;
	CString	m_strFileName;
	CString	m_strSaveVar;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDlgFile)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDlgFile)
	afx_msg void OnButtonFilelistout();
	afx_msg void OnButtonVarlistout();
	afx_msg void OnDblclkListFiles();
	afx_msg void OnKillfocusListFiles();
	afx_msg void OnDblclkListVars();
	afx_msg void OnKillfocusListVars();
	afx_msg void OnShowWindow(BOOL bShow, UINT nStatus);
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DLGFILE_H__B4E1F848_2CD9_4C87_B1B9_789D307AF1F0__INCLUDED_)
