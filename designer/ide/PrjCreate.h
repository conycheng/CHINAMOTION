/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#if !defined(AFX_PRJCREATE_H__4272333B_DF2E_445F_A815_32B247892EFE__INCLUDED_)
#define AFX_PRJCREATE_H__4272333B_DF2E_445F_A815_32B247892EFE__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// PrjCreate.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CPrjCreate dialog

class CPrjCreate : public CDialog
{
// Construction
public:
	CPrjCreate(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CPrjCreate)
	enum { IDD = IDD_DIALOG_NEWPRJ };
	CString	m_FileName;
	CString	m_Dir;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CPrjCreate)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CPrjCreate)
	virtual BOOL OnInitDialog();
	afx_msg void OnButton1();
	afx_msg void OnKeyUp(UINT nChar, UINT nRepCnt, UINT nFlags);
	virtual void OnOK();
	afx_msg void OnChangeEdit1();
	afx_msg void OnSetfocusEdit1();
	afx_msg void OnKillfocusEdit1();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_PRJCREATE_H__4272333B_DF2E_445F_A815_32B247892EFE__INCLUDED_)
