/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#if !defined(AFX_COMPILEDLG_H__8CDE32E6_0C32_4C49_B861_FCB615F31296__INCLUDED_)
#define AFX_COMPILEDLG_H__8CDE32E6_0C32_4C49_B861_FCB615F31296__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// CompileDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CCompileDlg dialog

class CCompileDlg : public CDialog
{
// Construction
public:
	CCompileDlg(CWnd* pParent = NULL);   // standard constructor
	void logShow(char *fmt, ...); 
	void LogMsg(CString msg);
	void LogXML(UINT nTabs,CString msg);
// Dialog Data
	//{{AFX_DATA(CCompileDlg)
	enum { IDD = IDD_DIALOG_COMPILE };
	CEdit	m_MsgCtrl;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CCompileDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CCompileDlg)
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_COMPILEDLG_H__8CDE32E6_0C32_4C49_B861_FCB615F31296__INCLUDED_)
