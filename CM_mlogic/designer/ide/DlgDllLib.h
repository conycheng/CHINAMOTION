/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#if !defined(AFX_DLGDLLLIB_H__2BFCF0D7_D87C_4196_AD72_2FDF4D667780__INCLUDED_)
#define AFX_DLGDLLLIB_H__2BFCF0D7_D87C_4196_AD72_2FDF4D667780__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DlgDllLib.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CDlgDllLib dialog

class CDlgDllLib : public CDialog
{
// Construction
public:
	CDlgDllLib(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CDlgDllLib)
	enum { IDD = IDD_DIALOG_DLLLIB };
	CString	m_strFileName;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDlgDllLib)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDlgDllLib)
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DLGDLLLIB_H__2BFCF0D7_D87C_4196_AD72_2FDF4D667780__INCLUDED_)
