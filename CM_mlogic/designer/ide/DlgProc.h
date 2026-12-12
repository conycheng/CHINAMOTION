/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#if !defined(AFX_DLGPROC_H__D14976AF_7853_4A2D_9E58_7F2AC838EC00__INCLUDED_)
#define AFX_DLGPROC_H__D14976AF_7853_4A2D_9E58_7F2AC838EC00__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DlgProc.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CDlgProc dialog

class CDlgProc : public CDialog
{
// Construction
public:
	CDlgProc(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CDlgProc)
	enum { IDD = IDD_DIALOG_PROC };
	CComboBox	m_cboDS;
	CComboBox	m_cboType;
	CComboBox	m_cboVar;
	CComboBox	m_cboDirect;
	CListCtrl	m_lstParamList;
	CString	m_strParamType;
	CString	m_strParamValue;
	CString	m_strParamDirect;
	CString	m_strDS;             //Dlg<->CellObj
	CString	m_strName;           //Dlg<->CellObj
	//}}AFX_DATA
	CString m_strParams[10][3];  //Dlg<->CellObj

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDlgProc)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDlgProc)
	afx_msg void OnParamAdd();
	afx_msg void OnParamDel();
	virtual void OnOK();
	afx_msg void OnShowWindow(BOOL bShow, UINT nStatus);
	afx_msg void OnSelchangeComboType();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	UINT    m_nParamCounts; //参数行数

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DLGPROC_H__D14976AF_7853_4A2D_9E58_7F2AC838EC00__INCLUDED_)
