/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// MainFrm.h : interface of the CMainFrame class
//
/////////////////////////////////////////////////////////////////////////////

#if !defined(AFX_MAINFRM_H__BCF61706_347D_4015_9850_D6132576F2E9__INCLUDED_)
#define AFX_MAINFRM_H__BCF61706_347D_4015_9850_D6132576F2E9__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "gomframe.h"   // CGoMDIFrameWnd class
class CD1PalFrame;
#include <afxcmn.h>
#include "gogridvw.h"

class CSCEApp;

// GoPaletteView.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CGoPaletteView view

class CGoPaletteView : public CGoGridView
{
protected:
public:
	CGoPaletteView();           // protected constructor used by dynamic creation
	DECLARE_DYNCREATE(CGoPaletteView)
protected:
 //   virtual void OnDraw(CDC* pDC);
	virtual void DoMouseMove(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC);
	   virtual BOOL DoLButtonDblClk(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC);
virtual void SetEditControl(CGoTextEdit* pEdit);

//    virtual BOOL DropObjectAllowed(CGoView* pSourceView, CGoObject* pSourceObject, CPoint pPoint);
// Attributes
public:

// Operations
public:
	CSCEApp* Demo1GetApp(){return (CSCEApp*)AfxGetApp();}
// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CGoPaletteView)
	public:
//	virtual BOOL Create(LPCTSTR lpszClassName, LPCTSTR lpszWindowName, DWORD dwStyle, const RECT& rect, CWnd* pParentWnd, UINT nID, CCreateContext* pContext = NULL);
	protected:
	virtual void OnInitialUpdate();     // first time after construct
	virtual void OnActivateView(BOOL bActivate, CView* pActivateView, CView* pDeactiveView);
	//}}AFX_VIRTUAL

// Implementation
protected:
    int     m_nTab;

	virtual ~CGoPaletteView();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

	// Generated message map functions
	//{{AFX_MSG(CGoPaletteView)
	afx_msg void OnSize(UINT nType, int cx, int cy);
	afx_msg void OnLButtonUp(UINT nFlags, CPoint point);
	afx_msg void OnLButtonDown(UINT nFlags, CPoint point);
	afx_msg void OnRButtonUp(UINT nFlags, CPoint point);
	//afx_msg void OnEditCut();
	//afx_msg void OnUpdateEditCut(CCmdUI* pCmdUI);
	afx_msg void OnKeyDown(UINT nChar, UINT nRepCnt, UINT nFlags);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
		CStatic m_nStatic;
public:
	void OnActivate(long ObjID);
public:
	void Msg(CString msg);
	void DeleteSMP() ;

};


class CGoPaletteBar : public CDialogBar
{
// Construction
public:
	CGoPaletteBar(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//  {{AFX_DATA(CGoPaletteBar)
	enum { IDD = IDD_PALETTE_BAR };
	//  }}AFX_DATA

    void InitPaletteBar();
    CTabCtrl*   GetTabCtrl();
    int CreateTab(CString sName, CWnd* pWnd);
    void SetActiveTab(int nTab);
    void SetTabLabel(int nTab, CString t);

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CGoPaletteBar)
	protected:
	//}}AFX_VIRTUAL

// Implementation
protected:
//	afx_msg void OnContextMenu(CWnd*, CPoint point);
    CTabCtrl	m_xTabCtrl;
    int     m_nTabs;
    int     m_nActiveTab;
    CObArray        m_wndTabControls;
    CFont           m_font;
    
    //CD1PalFrame* m_pPalFrame;

	// Generated message map functions
	//{{AFX_MSG(CGoPaletteBar)
	afx_msg void OnSize(UINT nType, int cx, int cy);
    afx_msg void OnTabSelchange(NMHDR* pNMHDR, LRESULT* pResult); 
	afx_msg void OnLButtonUp(UINT nFlags, CPoint point);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

class CUIToolBar:public CToolBar
{
public:
	CUIToolBar();
	void SetColumns(UINT nColumns);
	BOOL SetHorizontal();
	BOOL SetVertical();
	BOOL m_bVertical;
// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CUIToolBar)
	virtual CSize CalcFixedLayout( BOOL bStretch, BOOL bHorz );

//}}AFX_VIRTUAL

// Implementation
public:
	 ~CUIToolBar();

	// Generated message map functions
protected:
	//{{AFX_MSG(CUIToolBar)
		// NOTE - the ClassWizard will add and remove member functions here.
	//}}AFX_MSG

	DECLARE_MESSAGE_MAP()
		protected:
	UINT m_nColumns;

};

#include "sizecbar.h" 
#include "scbarg.h" 

class CMainFrame : public CGoMDIFrameWnd
{
	DECLARE_DYNAMIC(CMainFrame)
public:
	CMainFrame();

// Attributes
public:

// Operations
public:

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CMainFrame)
	public:
	virtual BOOL PreCreateWindow(CREATESTRUCT& cs);
	protected:
	virtual LRESULT DefWindowProc(UINT message, WPARAM wParam, LPARAM lParam);
	//}}AFX_VIRTUAL

// Implementation
public:
	virtual ~CMainFrame();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

protected:  // control bar embedded members
	CStatusBar  m_wndStatusBar;
public:
	CToolBar    m_wndToolBar;

// Generated message map functions
protected:
	//{{AFX_MSG(CMainFrame)
	afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
	afx_msg void OnSize(UINT nType, int cx, int cy);
	afx_msg void OnLButtonUp(UINT nFlags, CPoint point);
	afx_msg void OnUpdateCellStart(CCmdUI* pCmdUI);
	afx_msg void OnElement();
	afx_msg void OnUpdateElement(CCmdUI* pCmdUI);
	afx_msg void OnSMPTool();
	afx_msg void OnUpdateSMPTool(CCmdUI* pCmdUI);
	afx_msg void OnButtonSmpDraw();
	afx_msg void OnUpdateButtonSmpDraw(CCmdUI* pCmdUI);
	afx_msg void OnFileNew();
	afx_msg void OnEditCut();
	afx_msg void OnUpdateEditCut(CCmdUI* pCmdUI);
	afx_msg void OnBuildCompile();
	afx_msg void OnButtonSmpDrawDel();
	afx_msg void OnUpdateButtonSmpDrawDel(CCmdUI* pCmdUI);
	afx_msg void OnCompileResult();
	afx_msg void OnUpdateCompileResult(CCmdUI* pCmdUI);
	afx_msg void OnExport();
	afx_msg void OnUpdateExport(CCmdUI* pCmdUI);
	
afx_msg void OnUpdateButtonSettings(CCmdUI* pCmdUI) ;
afx_msg void OnUpdateButtonBuild(CCmdUI* pCmdUI) ;
afx_msg void OnUpdateButtonLink(CCmdUI* pCmdUI) ;
	afx_msg void OnCompileOut();
	afx_msg void OnUpdateCompileOut(CCmdUI* pCmdUI);
	
	void OnLinkXml();
	afx_msg void OnSettings();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
protected:
	//CToolBar 
public:
	CGoPaletteBar  m_wndPaletteBar;
	BOOL CreatePaletteBar();
public:
	void CurrentService(CString Name,CString msg);
		CUIToolBar m_wndNodes;
  CGoPaletteBar*		GetPaletteBar() {return &m_wndPaletteBar;}

	CCoolBar m_wndMyBar2;
	CEdit	  m_wndEdit;
};



#include "afxpriv.h"
#include "CellObject.h"

class CD1PalFrame : public CFrameWnd
{
    DECLARE_DYNCREATE(CD1PalFrame)
protected:
    CD1PalFrame();         // protected constructor used by dynamic creation

// Attributes
public:

// Operations

public:

// Implementation

protected:
    virtual ~CD1PalFrame();

    // Override parent class to ...
    
public:

public:
    virtual BOOL OnCreateClient(LPCREATESTRUCT lpcs, CCreateContext* pContext);    // Helper functions
    CWnd* CreateView(CRuntimeClass* pNewViewClass, const CString& pLabel, BOOL tabOnly = FALSE);

    // dynamic creation - load frame and associated resources
    virtual BOOL LoadFrame(UINT nIDResource,
                DWORD dwDefaultStyle = WS_OVERLAPPEDWINDOW | FWS_ADDTOTITLE,
                CWnd* pParentWnd = NULL,
                CCreateContext* pContext = NULL);


// Implementation
protected:
	 CSCEApp* Demo1GetApp(){
		 return (CSCEApp*)AfxGetApp();
		}

private:

// Message map functions

    // Programmed functions

protected:

    // Generated functions
    //{{AFX_MSG(CD1PalFrame)
    afx_msg void OnDestroy();
    afx_msg void OnSize(UINT nType, int cx, int cy);
    //}}AFX_MSG
    DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////


//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_MAINFRM_H__BCF61706_347D_4015_9850_D6132576F2E9__INCLUDED_)
