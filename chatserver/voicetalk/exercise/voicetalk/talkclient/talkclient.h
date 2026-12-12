// talkclient.h : main header file for the TALKCLIENT application
//

#if !defined(AFX_TALKCLIENT_H__8068D456_3CAB_11D4_8ECB_00805FBDCBE4__INCLUDED_)
#define AFX_TALKCLIENT_H__8068D456_3CAB_11D4_8ECB_00805FBDCBE4__INCLUDED_

#if _MSC_VER >= 1000
#pragma once
#endif // _MSC_VER >= 1000

#ifndef __AFXWIN_H__
	#error include 'stdafx.h' before including this file for PCH
#endif

#include "resource.h"		// main symbols

/////////////////////////////////////////////////////////////////////////////
// CTalkclientApp:
// See talkclient.cpp for the implementation of this class
//

class CTalkclientApp : public CWinApp
{
public:
	CTalkclientApp();

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTalkclientApp)
	public:
	virtual BOOL InitInstance();
	//}}AFX_VIRTUAL

// Implementation

	//{{AFX_MSG(CTalkclientApp)
		// NOTE - the ClassWizard will add and remove member functions here.
		//    DO NOT EDIT what you see in these blocks of generated code !
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};


/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Developer Studio will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TALKCLIENT_H__8068D456_3CAB_11D4_8ECB_00805FBDCBE4__INCLUDED_)
