/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#if !defined(AFX_DLGSRCHEAD_H__F99CB4F9_75A2_4F7F_81D6_46948CF696A3__INCLUDED_)
#define AFX_DLGSRCHEAD_H__F99CB4F9_75A2_4F7F_81D6_46948CF696A3__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DlgSrcHead.h : header file
//
#include <string>

/////////////////////////////////////////////////////////////////////////////
// CDialogSrcHead dialog

class CDialogSrcHead : public CDialog
{
// Construction
public:
	CDialogSrcHead(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CDialogSrcHead)
	enum { IDD = IDD_DIALOG_HEAD };
	CString	m_FeeType;
	CString	m_FeeUserType;
	CString	m_VSPID;
	CString	m_ServiceID;
	CString	m_FeeCode;
	CString	m_Introduction;
	int		m_iFeeUserType;
	int		m_iFeeType;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDialogSrcHead)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDialogSrcHead)
	virtual BOOL OnInitDialog();
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
public:
	static std::string FeeUserType[4];
	static std::string FeeType[5];
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DLGSRCHEAD_H__F99CB4F9_75A2_4F7F_81D6_46948CF696A3__INCLUDED_)
