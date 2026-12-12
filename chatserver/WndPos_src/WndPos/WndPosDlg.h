// Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
//
// WndPosDlg.h : header file
//

#if !defined(AFX_WNDPOSDLG_H__54DA2B94_AE6E_4DC7_A7B3_B5E2F5E3C299__INCLUDED_)
#define AFX_WNDPOSDLG_H__54DA2B94_AE6E_4DC7_A7B3_B5E2F5E3C299__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

/////////////////////////////////////////////////////////////////////////////
// CWndPosDlg dialog
#include "WindowPosition.h"

class CWndPosDlg : public CDialog
{
// Construction
public:
	CWndPosDlg(CWnd* pParent = NULL);	// standard constructor

// Dialog Data
	//{{AFX_DATA(CWndPosDlg)
	enum { IDD = IDD_WNDPOS_DIALOG };
		// NOTE: the ClassWizard will add data members here
	//}}AFX_DATA

	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CWndPosDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);	// DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	HICON m_hIcon;
  WindowPosition  m_wndPos;
	// Generated message map functions
	//{{AFX_MSG(CWndPosDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnPaint();
	afx_msg HCURSOR OnQueryDragIcon();
  afx_msg void OnWindowPosChanged( WINDOWPOS* lpwndpos );
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_WNDPOSDLG_H__54DA2B94_AE6E_4DC7_A7B3_B5E2F5E3C299__INCLUDED_)
