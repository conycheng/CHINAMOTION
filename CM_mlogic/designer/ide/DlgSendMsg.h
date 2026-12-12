/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#if !defined(AFX_DLGSENDMSG_H__861A6EE3_F8D5_4F00_BC50_17AEE33CAC0F__INCLUDED_)
#define AFX_DLGSENDMSG_H__861A6EE3_F8D5_4F00_BC50_17AEE33CAC0F__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DlgSendMsg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CDlgSendMsg dialog

class CDlgSendMsg : public CDialog
{
// Construction
public:
	CDlgSendMsg(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CDlgSendMsg)
	enum { IDD = IDD_DIALOG_SENDMSG };
	CListBox	m_lstVarList;
	CButton	m_btnVarListOut;
	CButton	m_btnRecvListOut;
	CListBox	m_lstRecvList;
	BOOL	m_bDecode;
	CString	m_strContent;
	CString	m_strSendTo;
//	BOOL    m_bDisplay;
	//}}AFX_DATA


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
	afx_msg void OnButtonRecvlistout();
	afx_msg void OnButtonVarlistout();
	afx_msg void OnDblclkListRecv();
	afx_msg void OnKillfocusListRecv();
	afx_msg void OnDblclkListVars();
	afx_msg void OnKillfocusListVars();
	afx_msg void OnShowWindow(BOOL bShow, UINT nStatus);
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DLGSENDMSG_H__861A6EE3_F8D5_4F00_BC50_17AEE33CAC0F__INCLUDED_)
