/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#if !defined(AFX_DLGDS_H__8A27425D_9E63_4450_B91C_4C421E4BC75D__INCLUDED_)
#define AFX_DLGDS_H__8A27425D_9E63_4450_B91C_4C421E4BC75D__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DlgDS.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CDlgDS dialog

class CDlgDS : public CDialog
{
// Construction
public:
	CDlgDS(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CDlgDS)
	enum { IDD = IDD_DIALOG_DS };
	CString	m_strDBName;
	CString	m_strPasswd;
	CString	m_strUser;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDlgDS)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDlgDS)
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DLGDS_H__8A27425D_9E63_4450_B91C_4C421E4BC75D__INCLUDED_)
