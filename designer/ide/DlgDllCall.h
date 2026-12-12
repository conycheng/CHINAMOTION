/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#if !defined(AFX_DLGDLLCALL_H__332F0FF1_BA55_42E1_BF55_C54950CCCCA5__INCLUDED_)
#define AFX_DLGDLLCALL_H__332F0FF1_BA55_42E1_BF55_C54950CCCCA5__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// DlgDllCall.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CDlgDllCall dialog

class CDlgDllCall : public CDialog
{
// Construction
public:
	CDlgDllCall(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CDlgDllCall)
	enum { IDD = IDD_DIALOG_DLLCALL };
	CComboBox	m_cboLib;
	CComboBox	m_cboType;
	CComboBox	m_cboVar;
	CComboBox	m_cboDirect;
	CListCtrl	m_lstParamList;
	CString	m_strParamType;
	CString	m_strParamValue;
	CString	m_strParamDirect;
	CString	m_strFunction;		 //Dlg<->CellObj
	CString	m_strLib;			 //Dlg<->CellObj
	//}}AFX_DATA
	CString m_strParams[10][3];  //Dlg<->CellObj


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDlgDllCall)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDlgDllCall)
	afx_msg void OnParamAdd();
	afx_msg void OnParamDel();
	afx_msg void OnShowWindow(BOOL bShow, UINT nStatus);
	virtual void OnOK();
	afx_msg void OnSelchangeComboType();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	int   m_nParamCounts; //参数行数
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_DLGDLLCALL_H__332F0FF1_BA55_42E1_BF55_C54950CCCCA5__INCLUDED_)
