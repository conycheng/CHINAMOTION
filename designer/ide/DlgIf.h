/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#if !defined(AFX_DLGIF_H__6DA74425_2625_41B4_825B_D41D15562815__INCLUDED_)
#define AFX_DLGIF_H__6DA74425_2625_41B4_825B_D41D15562815__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DlgIf.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CDlgIf dialog

class CDlgIf : public CDialog
{
// Construction
public:
	CDlgIf(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CDlgIf)
	enum { IDD = IDD_DIALOG_IF };
	CListBox	m_lstVarList;
	CButton	m_btnVarListOut;
	CString	m_strCondition;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDlgIf)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDlgIf)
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

#endif // !defined(AFX_DLGIF_H__6DA74425_2625_41B4_825B_D41D15562815__INCLUDED_)
