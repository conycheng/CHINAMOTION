// Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
//
// WndPos.h : main header file for the WNDPOS application
//

#if !defined(AFX_WNDPOS_H__75EF359B_6D1B_4E95_BE63_AE63D40AED31__INCLUDED_)
#define AFX_WNDPOS_H__75EF359B_6D1B_4E95_BE63_AE63D40AED31__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#ifndef __AFXWIN_H__
	#error include 'stdafx.h' before including this file for PCH
#endif

#include "resource.h"		// main symbols

/////////////////////////////////////////////////////////////////////////////
// CWndPosApp:
// See WndPos.cpp for the implementation of this class
//

class CWndPosApp : public CWinApp
{
public:
	CWndPosApp();

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CWndPosApp)
	public:
	virtual BOOL InitInstance();
	//}}AFX_VIRTUAL

// Implementation

	//{{AFX_MSG(CWndPosApp)
		// NOTE - the ClassWizard will add and remove member functions here.
		//    DO NOT EDIT what you see in these blocks of generated code !
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};


/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_WNDPOS_H__75EF359B_6D1B_4E95_BE63_AE63D40AED31__INCLUDED_)
