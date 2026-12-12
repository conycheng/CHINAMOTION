/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// SCE.h : main header file for the SCE application
//

#if !defined(AFX_SCE_H__858984A9_DF4D_4017_93C6_F3F65F75D8CA__INCLUDED_)
#define AFX_SCE_H__858984A9_DF4D_4017_93C6_F3F65F75D8CA__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#ifndef __AFXWIN_H__
	#error include 'stdafx.h' before including this file for PCH
#endif

#include "resource.h"       // main symbols

/////////////////////////////////////////////////////////////////////////////
// CSCEApp:
// See SCE.cpp for the implementation of this class
//

class CMainFrame; 
class CChildFrame;
class CSCEView;
class CGoPaletteView;
class CPaletteDoc;
class CD1PalFrame;

typedef std::map<long,CChildFrame*>mapTemplate;
class CSCEDoc;

typedef struct{
	UINT smpid;
	CString Name;
}Active;

typedef std::map<long,CSCEDoc*>mapDoc;
typedef std::map<long,Active>mapDocs;
typedef	std::map<long,CString> mapSMPNames;

#include <string>

class CSCEApp : public CWinApp, public CGoAppMixIn
{
public:
	CSCEApp();
    CMainFrame* MainFrame() { return (CMainFrame*) m_pMainWnd; }
	~CSCEApp();
// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSCEApp)
	public:
	virtual BOOL InitInstance();
	virtual int ExitInstance();
	virtual void AddToRecentFileList( LPCTSTR lpszPathName );


	//}}AFX_VIRTUAL

// Implementation
	//{{AFX_MSG(CSCEApp)
	afx_msg void OnAppAbout();
	afx_msg void OnProjectCreate();
	afx_msg void OnProjectOpen();
	afx_msg void OnProjectSave();
	afx_msg void OnAppExit();
	afx_msg BOOL OnOpenRecentMyFile(UINT nID);
	afx_msg BOOL OnUpdateUIs(CCmdUI* pCmdUI);
	afx_msg void OnFileMruFile1();
	afx_msg void OnUpdateFileMruFile1(CCmdUI* pCmdUI);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
		public:
			void GetFileNew();
			void Reini();
			UINT m_nSelection;
	long viewid;
		long actSMP;
		CChildFrame *pFrame;
	CGoPaletteView* m_pPal;
	CPaletteDoc *m_nPalDoc;
	mapDoc m_nDoc;
	public:
		CString m_nPathName;
		CString m_nPrjName;

		long m_nCount;
		mapDocs m_nDocs;
		mapDocs m_nDocsTemp;
		BOOL m_bNew;
		mapSMPNames m_nSMPNames;
		BOOL m_bSave;
		CD1PalFrame* m_pLeftFrame;
private:
	CMultiDocTemplate* palette_template;
	CMultiDocTemplate* pDocTemplate;
public:
	BOOL m_bActive;
public:
	void SetSCEDocTitle(CString oldTitle,CString newTitle,long ids);
	void ClearDoc(int smpid);
	BOOL 	m_bClose;
	void SetStop(BOOL bStop);

public:
	virtual BOOL PreTranslateMessage(MSG* pMsg);
	int OnExitButton();
	BOOL Compile();
	void CreateXML();
private:
	CRecentFileList* m_pRecentListMyFiles; 
//dengjian added begin 
private:
	void WriteXMLHead(CFile& f);
	void WriteXMLEnd(CFile& f);
	void WriteServiceInfo(CFile& f);
public:
	std::string ccfname;
//dengjian added end
public:
	void Clear();
	void Error();
	BOOL bError;
};
extern mapTemplate m_nViewsList;


inline CSCEApp* GetApp() { return (CSCEApp*)AfxGetApp(); }  // THE only app instance
#define viewid (((CSCEApp*)AfxGetApp())->viewid)
#define m_nSelection (((CSCEApp*)AfxGetApp())->m_nSelection)
#define actSMP (((CSCEApp*)AfxGetApp())->actSMP)
#define m_nAct (((CSCEApp*)AfxGetApp())->m_nAct)
#define m_nDoc (((CSCEApp*)AfxGetApp())->m_nDoc)
#define m_pPal (((CSCEApp*)AfxGetApp())->m_pPal)
#define m_nPalDoc (((CSCEApp*)AfxGetApp())->m_nPalDoc)
#define m_nDocs (((CSCEApp*)AfxGetApp())->m_nDocs)
#define m_bNew (((CSCEApp*)AfxGetApp())->m_bNew)
#define m_nSMPNames (GetApp()->m_nSMPNames)
#define m_bSave (GetApp()->m_bSave)
#define m_pLeftFrame (GetApp()->m_pLeftFrame)
/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SCE_H__858984A9_DF4D_4017_93C6_F3F65F75D8CA__INCLUDED_)
