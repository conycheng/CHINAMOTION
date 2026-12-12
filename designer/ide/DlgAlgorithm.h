/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#if !defined(AFX_DLGALGORITHM_H__9F6040F7_547E_45BD_83DD_73F644724618__INCLUDED_)
#define AFX_DLGALGORITHM_H__9F6040F7_547E_45BD_83DD_73F644724618__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DlgAlgorithm.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CDlgAlgorithm dialog

class CDlgAlgorithm : public CDialog
{
// Construction
public:
	CDlgAlgorithm(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CDlgAlgorithm)
	enum { IDD = IDD_DIALOG_ALGORITHM };
	CButton	m_btnListOut;
	CListBox	m_lstVarList;
	CString	m_strExpress;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDlgAlgorithm)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDlgAlgorithm)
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

#endif // !defined(AFX_DLGALGORITHM_H__9F6040F7_547E_45BD_83DD_73F644724618__INCLUDED_)
