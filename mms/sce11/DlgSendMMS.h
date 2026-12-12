/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#if !defined(AFX_DLGSENDMMS_H__75B7B4F1_6E26_4147_ACB6_81CA566F0D93__INCLUDED_)
#define AFX_DLGSENDMMS_H__75B7B4F1_6E26_4147_ACB6_81CA566F0D93__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DlgSendMMS.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CDlgSendMMS dialog

class CDlgSendMMS : public CDialog
{
// Construction
public:
	CDlgSendMMS(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CDlgSendMMS)
	enum { IDD = IDD_DIALOG_SENDMMS };
	CComboBox	m_wndMMSeqVar;
	CComboBox	m_wndMMSContent;
	CListBox	m_lstVarList;
	CButton	m_btnVarListOut;
	CButton	m_btnRecvListOut;
	CListBox	m_lstRecvList;
	BOOL	m_bDecode;
	CString	m_strContent;
	CString	m_strSendTo;
	//}}AFX_DATA
	CString m_strMMS_ID;
	CString m_strMMSContent;

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDlgSendMsg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDlgSendMsg)
	afx_msg void OnCheck1();
	afx_msg void OnButtonRecvlistout();
	afx_msg void OnButtonVarlistout();
	afx_msg void OnDblclkListRecv();
	afx_msg void OnKillfocusListRecv();
	afx_msg void OnDblclkListVars();
	afx_msg void OnKillfocusListVars();
	afx_msg void OnShowWindow(BOOL bShow, UINT nStatus);
	virtual void OnOK();
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

		BOOL m_bCheck;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DLGSENDMMS_H__75B7B4F1_6E26_4147_ACB6_81CA566F0D93__INCLUDED_)
