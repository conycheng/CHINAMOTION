/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// SCEView.h : interface of the CSCEView class
//
/////////////////////////////////////////////////////////////////////////////

#if !defined(AFX_SCEVIEW_H__7585C75C_0E4A_4B4A_A981_C96378829C71__INCLUDED_)
#define AFX_SCEVIEW_H__7585C75C_0E4A_4B4A_A981_C96378829C71__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "gogridvw.h"

//默认位置
const int iOriginCx = 100;      
const int iOriginCy = -100;
const int iOriginOffsetX = 10;
const int iOriginOffsetY = -10;

class CSCEView : public CGoGridView
{
	DECLARE_DYNCREATE(CSCEView)
protected: // create from serialization only
	CSCEView();

// Operations
public:
	//图形编辑支持方法
    virtual CGoLink* NewLink(CGoPort* pFrom, CGoPort* pTo); // overrides link creation
	virtual void DoMouseMove(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC);
    virtual BOOL DoLButtonDblClk(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC);
	virtual void SetEditControl(CGoTextEdit* pEdit);
	virtual void OnActivateView(BOOL bActivate, CView* pActivateView, CView* pDeactiveView);
    virtual void DoRButtonDown(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC); //+ curber add.
//	virtual void OnInitialUpdate( );
	//窗口消息
	// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSCEView)
	public:
	//不能重载：virtual void OnDraw(CDC* pDC);  // overridden to draw this view
	//不能重载：virtual BOOL PreCreateWindow(CREATESTRUCT& cs);
	protected:
	//不能重载：virtual BOOL OnPreparePrinting(CPrintInfo* pInfo);
	//不能重载：virtual void OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo);
	//不能重载：virtual void OnEndPrinting(CDC* pDC, CPrintInfo* pInfo);
	//}}AFX_VIRTUAL


// Implementation
public:
	void OnCellAlgoLoc(CPoint loc);
	virtual ~CSCEView();
	#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
	#endif

// Generated message map functions
protected:
	//{{AFX_MSG(CSCEView)
	afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);
	afx_msg void OnProperty();
    afx_msg void OnEditCut();
    afx_msg void OnUpdateEditCut(CCmdUI* pCmdUI);
	afx_msg void OnLButtonUp(UINT nFlags, CPoint point);
	afx_msg void OnKeyDown(UINT nChar, UINT nRepCnt, UINT nFlags);

	afx_msg void OnCellStart();
	afx_msg void OnCellRecvmsg();
	afx_msg void OnCellSendmsg();
	afx_msg void OnCellEnd();
	afx_msg void OnGrid();
	afx_msg void OnBuildCompile();

	afx_msg void OnButtonSleep();
	afx_msg void OnUpdateButtonSleep(CCmdUI* pCmdUI);

		afx_msg void OnButtonAlgo();
	afx_msg void OnButtonAssign();
	afx_msg void OnButtonDs();
	afx_msg void OnButtonExit();
	afx_msg void OnButtonFile();
	afx_msg void OnButtonIf();
	afx_msg void OnButtonProc();
	afx_msg void OnButtonSql();
	afx_msg void OnButtonStart();
	afx_msg void OnButtonVar();
	afx_msg void OnButtonNull();
	afx_msg void OnButtonSendmsg();
	afx_msg void OnButtonRecvmsg();
	afx_msg void OnButtonDllLib();
	afx_msg void OnButtonDllCall();
	afx_msg void OnButtonLog();
	afx_msg void OnUpdateButtonDllLib(CCmdUI* pCmdUI);
	afx_msg void OnUpdateButtonDllCall(CCmdUI* pCmdUI);
	afx_msg void OnUpdateButtonLog(CCmdUI* pCmdUI);
	afx_msg void OnUpdateButtonAlgo(CCmdUI* pCmdUI);
	afx_msg void OnUpdateButtonNull(CCmdUI* pCmdUI);
	afx_msg void OnUpdateButtonAssign(CCmdUI* pCmdUI);
	afx_msg void OnUpdateButtonDs(CCmdUI* pCmdUI);
	afx_msg void OnUpdateButtonExit(CCmdUI* pCmdUI);
	afx_msg void OnUpdateButtonFile(CCmdUI* pCmdUI);
	afx_msg void OnUpdateButtonIf(CCmdUI* pCmdUI);
	afx_msg void OnUpdateButtonProc(CCmdUI* pCmdUI);
	afx_msg void OnUpdateButtonSql(CCmdUI* pCmdUI);
	afx_msg void OnUpdateButtonStart(CCmdUI* pCmdUI);
	afx_msg void OnUpdateButtonVar(CCmdUI* pCmdUI);
	afx_msg void OnUpdateButtonSendmsg(CCmdUI* pCmdUI);
	afx_msg void OnUpdateButtonRecvmsg(CCmdUI* pCmdUI);

	afx_msg void OnViewScalesub10();
	afx_msg void OnViewScaleadd10();
	afx_msg void OnViewSuperzoom();
	afx_msg void OnViewScaletofit();
   afx_msg void OnViewScale100();
 // afx_msg void OnUpdateViewScale100();


	
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	void OnCellStartLoc(CPoint pt);
	void OnCellRecvmsgLoc(CPoint pt);
	void OnCellSendmsgLoc(CPoint pt);
	void OnCellEndLoc(CPoint pt);
	void OnCellVarLoc(CPoint pt);
	void OnCellAssignLoc(CPoint pt);
	void OnCellIfLoc(CPoint pt);
	void OnCellAlgorithmLoc(CPoint pt);
	void OnCellDSLoc(CPoint pt);
	void OnCellProcLoc(CPoint pt);
	void OnCellSQLLoc(CPoint pt);
	void OnCellDllLibLoc(CPoint pt);
	void OnCellDllCallLoc(CPoint pt);
	void OnCellLogLoc(CPoint pt);
	void OnCellFileLoc(CPoint pt);
	void OnCellSleepLoc(CPoint loc);
private:
	CString m_nMsg;
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.


#endif // !defined(AFX_SCEVIEW_H__7585C75C_0E4A_4B4A_A981_C96378829C71__INCLUDED_)
