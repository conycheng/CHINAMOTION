/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// MainFrm.cpp : implementation of the CMainFrame class
//

#include "stdafx.h"
#include "golib.h"  //GO++ header
#include "goapp.h"  //GO++ header
#include "SCE.h"

#include "MainFrm.h"


#include "SCEDoc.h"
#include "GoRecNod.h"
#include "Base.h"
#include "CellObject.h"
#include "CellStart.h"

#include "ChildFrm.h"

#include "cellsmp.h"

#include "BuildMsg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif


#define SME_SMP_DELETE 1000

#define SME_SMP_NIL SME_SMP + 1
int ccc = 0;
int c10 = 12;

/////////////////////////////////////////////////////////////////////////////
// CMainFrame
#include "SCEVIew.h"
#include "resource.h"
#include "Splash.h"

IMPLEMENT_DYNAMIC(CMainFrame, CMDIFrameWnd)

BEGIN_MESSAGE_MAP(CMainFrame, CGoMDIFrameWnd)
	//{{AFX_MSG_MAP(CMainFrame)
	ON_WM_CREATE()
	ON_WM_SIZE()
	ON_WM_LBUTTONUP()
	ON_UPDATE_COMMAND_UI(ID_CELL_START, OnUpdateCellStart)
	ON_COMMAND(IDM_ELEMENT, OnElement)
	ON_UPDATE_COMMAND_UI(IDM_ELEMENT, OnUpdateElement)

	ON_COMMAND(IDM_COMPILE_RESULT, OnCompileResult)
	ON_UPDATE_COMMAND_UI(IDM_COMPILE_RESULT, OnUpdateCompileResult)
	ON_COMMAND(IDM_EXPORT, OnExport)
	ON_UPDATE_COMMAND_UI(IDM_EXPORT, OnUpdateExport)
	
	ON_COMMAND(IDM_COMPILE_OUT, OnCompileOut)
	ON_UPDATE_COMMAND_UI(IDM_COMPILE_OUT, OnUpdateCompileOut)
	ON_COMMAND(IDM_SMP, OnSMPTool)
	ON_UPDATE_COMMAND_UI(IDM_SMP, OnUpdateSMPTool)

	ON_COMMAND(ID_BUTTON_SMP_DRAW, OnButtonSmpDraw)
	ON_UPDATE_COMMAND_UI(ID_BUTTON_SMP_DRAW, OnUpdateButtonSmpDraw)
	
	ON_COMMAND(ID_BUTTON_SMP_DRAW_DEL, OnButtonSmpDrawDel)
	ON_UPDATE_COMMAND_UI(ID_BUTTON_SMP_DRAW_DEL, OnUpdateButtonSmpDrawDel)
	
	ON_COMMAND(ID_FILE_NEW,OnFileNew)
 // ON_COMMAND(ID_EDIT_CUT, OnEditCut)
//	ON_UPDATE_COMMAND_UI(ID_EDIT_CUT,OnUpdateEditCut)
	ON_WM_KEYDOWN()

	ON_COMMAND(IDM_SMP_SETTINGS,OnSettings)
	ON_UPDATE_COMMAND_UI(IDM_SMP_SETTINGS,OnUpdateButtonSettings)
	ON_UPDATE_COMMAND_UI(ID_BUILD_COMPILE,OnUpdateButtonBuild)
	ON_UPDATE_COMMAND_UI(ID_BUILD_LINK,OnUpdateButtonLink)
	ON_COMMAND(ID_BUILD_COMPILE,OnBuildCompile)
	ON_COMMAND(ID_BUILD_LINK,OnLinkXml)

	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

static UINT indicators[] =
{
	ID_SEPARATOR,           // status line indicator
	IDS_CURRENT_SERVICE
};

/////////////////////////////////////////////////////////////////////////////
// CMainFrame construction/destruction
CFont font;
CMainFrame::CMainFrame()
{
	// TODO: add member initialization code here
	
}

CMainFrame::~CMainFrame()
{
}

int CMainFrame::OnCreate(LPCREATESTRUCT lpCreateStruct)
{
	if (CMDIFrameWnd::OnCreate(lpCreateStruct) == -1)
		return -1;

	if (!m_wndToolBar.CreateEx(this, TBSTYLE_FLAT, WS_CHILD | WS_VISIBLE | CBRS_TOP
		| CBRS_GRIPPER | CBRS_TOOLTIPS | CBRS_FLYBY |CBRS_ALIGN_TOP| CBRS_SIZE_DYNAMIC) ||
		!m_wndToolBar.LoadToolBar(IDR_MAINFRAME))
	{
		TRACE0("Failed to create toolbar\n");
		return -1;      // fail to create
	}

/*	if (!m_wndNodes.CreateEx(this, TBSTYLE_TOOLTIPS, 
		WS_CHILD | WS_VISIBLE | CBRS_TOP
		| CBRS_GRIPPER | CBRS_TOOLTIPS | CBRS_FLYBY 
		|CBRS_ALIGN_TOP| CBRS_SIZE_DYNAMIC) ||
		!m_wndNodes.LoadToolBar(IDR_SELECTION))
	{
		TRACE0("Failed to create pallette\n");
		return -1;      // fail to create
	}
*/
#ifdef _PPP
		if (!m_wndNodes.Create(this, 
			WS_CHILD | WS_VISIBLE | CBRS_SIZE_FIXED |
		CBRS_RIGHT | CBRS_TOOLTIPS, IDR_SELECTION) ||
		!m_wndNodes.LoadToolBar(IDR_SELECTION))
	{
		TRACE0("Failed to create toolbar\n");
		return FALSE;       // fail to create
	}
#endif
/*
	m_wndPaletteBar.SetWindowText(_T("Palette"));
	m_wndPaletteBar.EnableDocking(0);

	// Create the Palette.  We are using hardcoded numbers for ease here
	// normally the location would be read in from an ini file.
	CPoint pt(GetSystemMetrics(SM_CXSCREEN) - 100,
		GetSystemMetrics(SM_CYSCREEN) / 3);

	m_wndPaletteBar.SetColumns(3);
	FloatControlBar(&m_wndPaletteBar, pt);
*/
#define _PAL 6
#ifdef _PAL
	if (!m_wndPaletteBar.Create(this, IDD_PALETTE_BAR,
		CBRS_LEFT | CBRS_TOOLTIPS | CBRS_SIZE_DYNAMIC | CBRS_FLYBY | CBRS_HIDE_INPLACE,
		ID_VIEW_PALETTE_BAR))
	{
		TRACE0("Failed to create dialog bar m_wndPaletteBar\n");
		return -1;		// fail to create
	}
#endif


	if (!m_wndStatusBar.Create(this) ||
		!m_wndStatusBar.SetIndicators(indicators,
		  sizeof(indicators)/sizeof(UINT)))
	{
		TRACE0("Failed to create status bar\n");
		return -1;      // fail to create
	}


	if (!m_wndMyBar2.Create(_T("编译输出栏"), this,CSize(200,100),TRUE,124))
	{
		TRACE0("Failed to create mybar\n");
			return -1;
	}
m_wndMyBar2.SetBarStyle(m_wndMyBar2.GetBarStyle() | CBRS_TOOLTIPS |
CBRS_FLYBY | CBRS_SIZE_DYNAMIC);


#ifdef _PAL
   m_wndPaletteBar.SetBarStyle(m_wndPaletteBar.GetBarStyle() |
        CBRS_SIZE_DYNAMIC);
#endif
	// TODO: Delete these three lines if you don't want the toolbar to
	//  be dockable
	m_wndToolBar.SetBarStyle(m_wndToolBar.GetBarStyle() |
		CBRS_TOOLTIPS | CBRS_FLYBY | CBRS_SIZE_DYNAMIC);
#ifdef _PAL
   m_wndPaletteBar.SetBarStyle(m_wndPaletteBar.GetBarStyle() |
        CBRS_TOOLTIPS | CBRS_FLYBY|CBRS_SIZE_DYNAMIC);
#endif

#ifdef _PPP
	m_wndNodes.EnableDocking(CBRS_ALIGN_RIGHT);//CBRS_ALIGN_ANY);//CBRS_ALIGN_TOP|CBRS_ALIGN_BOTTOM);
#endif
	m_wndToolBar.EnableDocking(CBRS_ALIGN_ANY);
#ifdef _PAL
	m_wndPaletteBar.EnableDocking(CBRS_ALIGN_LEFT);// | CBRS_ALIGN_RIGHT);
#endif
	EnableDocking(CBRS_ALIGN_ANY);

	m_wndMyBar2.EnableDocking(CBRS_ALIGN_ANY);
	ShowControlBar(&m_wndMyBar2,FALSE,FALSE);

	DockControlBar(&m_wndMyBar2, AFX_IDW_DOCKBAR_BOTTOM);///停靠在右边
m_wndEdit.Create(WS_VSCROLL|WS_CHILD|WS_VISIBLE|ES_AUTOVSCROLL|
ES_MULTILINE|ES_WANTRETURN,CRect(0,0,0,0),&m_wndMyBar2,101);
m_wndEdit.ModifyStyleEx(0,WS_EX_CLIENTEDGE);
font.CreatePointFont(90,"宋体");
m_wndEdit.SetFont(&font);


	CBuildMsg::GetInstance(&m_wndEdit);
	CBuildMsg::Clear();


	DockControlBar(&m_wndToolBar);
	
//	DockControlBar(&m_wndNodes);
#ifdef _PAL
	DockControlBar(&m_wndPaletteBar);
 
	m_wndPaletteBar.InitPaletteBar();
 	m_wndPaletteBar.SetWindowText (_T("模板工具栏"));
#endif
#ifdef _PPP
	m_wndNodes.SetWindowText (_T("元素工具栏"));

	CPoint pt(GetSystemMetrics(SM_CXSCREEN) - 80,
	GetSystemMetrics(SM_CYSCREEN) / 4);

	m_wndNodes.SetColumns(2);
	FloatControlBar(&m_wndNodes, pt);
#endif
	CreatePaletteBar();

	// CG: The following line was added by the Splash Screen component.
	CSplashWnd::ShowSplashScreen(this);
	return 0;
}

BOOL CMainFrame::PreCreateWindow(CREATESTRUCT& cs)
{
	if( !CMDIFrameWnd::PreCreateWindow(cs) )
		return FALSE;
	// TODO: Modify the Window class or styles here by modifying
	//  the CREATESTRUCT cs

	return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
// CMainFrame diagnostics

#ifdef _DEBUG
void CMainFrame::AssertValid() const
{
	CMDIFrameWnd::AssertValid();
}

void CMainFrame::Dump(CDumpContext& dc) const
{
	CMDIFrameWnd::Dump(dc);
}

#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CMainFrame message handlers


void CMainFrame::OnSize(UINT nType, int cx, int cy) 
{
	CGoMDIFrameWnd::OnSize(nType, cx, cy);
	
}

void CMainFrame::OnLButtonUp(UINT nFlags, CPoint point) 
{
	// TODO: Add your message handler code here and/or call default
	
	CGoMDIFrameWnd::OnLButtonUp(nFlags, point);
}

void CMainFrame::OnUpdateCellStart(CCmdUI* pCmdUI) 
{
	// TODO: Add your command update UI handler code here
	
}


void CMainFrame::OnElement() 
{
	// TODO: Add your command handler code here
	BOOL bVisible=((m_wndNodes.GetStyle()&WS_VISIBLE)!=0);

	ShowControlBar(&m_wndNodes,!bVisible,FALSE);
	
	RecalcLayout();
}

void CMainFrame::OnUpdateElement(CCmdUI* pCmdUI) 
{
	// TODO: Add your command update UI handler code here
	BOOL bVisible=((m_wndNodes.GetStyle()&
		WS_VISIBLE)!=0);

	if(bVisible)
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);
}
void CMainFrame::OnSMPTool() 
{
	// TODO: Add your command handler code here
#ifdef _PAL
	BOOL bVisible=((m_wndPaletteBar.GetStyle()&WS_VISIBLE)!=0);
	ShowControlBar(&m_wndPaletteBar,!bVisible,FALSE);
	RecalcLayout();
#endif
}

void CMainFrame::OnUpdateSMPTool(CCmdUI* pCmdUI) 
{
	// TODO: Add your command update UI handler code here
#ifdef _PAL
	BOOL bVisible=((m_wndPaletteBar.GetStyle()&WS_VISIBLE)!=0);
	if(bVisible)
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);
#endif
}
void CMainFrame::OnCompileResult()
{
	if(GetApp()->ccfname == "")
		{
		AfxMessageBox("还没有进行编译");
		return;
		}
	CString cc;
	cc = "write " ;
	cc += "\"" ;
	cc+= GetApp()->ccfname.c_str();
	cc+= "\"";
	WinExec(cc,SW_SHOW);
}

void CMainFrame::OnExport()
{
	if(GetApp()->ccfname == "")
		{
		AfxMessageBox("还没有进行编译");
		return;
		}

	BOOL bOpenFileDialog = FALSE;
	m_bNew  = TRUE;
	LPCTSTR lpszDefExt = "svc";
	LPCTSTR lpszFileName = "default";
	DWORD dwFlags = OFN_HIDEREADONLY | OFN_OVERWRITEPROMPT;
	LPCTSTR lpszFilter = "Service Scripts(*.svc)|*.svc||";
	
	
	CFileDialog *dlg = new CFileDialog(bOpenFileDialog,
		lpszDefExt, 
		lpszFileName,
		dwFlags,
		lpszFilter);

	CString m_nPathName1;
	CString m_nPrjName1;

	if(dlg->DoModal() == IDOK)
	{
		m_nPathName1 = dlg->GetPathName();
		m_nPrjName1 = dlg->GetFileName();

		BOOL b = CopyFile(
		GetApp()->ccfname.c_str(),
  m_nPathName1,
  TRUE);

	}
	delete dlg;
}
void CMainFrame::OnUpdateExport(CCmdUI* pCmdUI)
{
	if(!GetApp()->m_bActive)
	
	
		pCmdUI->Enable(FALSE);//!m_pSelection->IsEmpty());   
	
	if(GetApp()->ccfname != "")
		pCmdUI->Enable(TRUE);
	else
		pCmdUI->Enable(FALSE);

	/*
	if(GetApp()->m_bActive && ccc < c10)
		{
		pCmdUI->Enable(TRUE);
		ccc++;
	}
	*/
}
	
void CMainFrame::OnUpdateCompileResult(CCmdUI* pCmdUI)
{
	if(!GetApp()->m_bActive)
	
	
		pCmdUI->Enable(FALSE);//!m_pSelection->IsEmpty());   
		if(GetApp()->ccfname != "")
		pCmdUI->Enable(TRUE);
	else
		pCmdUI->Enable(FALSE);
/*
	if(GetApp()->m_bActive && ccc < c10 )
		{
		pCmdUI->Enable(TRUE);
		ccc++;
	}
*/
}
	
void CMainFrame::OnCompileOut()
{
	BOOL bVisible=((m_wndMyBar2.GetStyle()&WS_VISIBLE)!=0);
	ShowControlBar(&m_wndMyBar2,!bVisible,FALSE);
	RecalcLayout();
}

void CMainFrame::OnUpdateCompileOut(CCmdUI* pCmdUI)
{
	BOOL bVisible=((m_wndMyBar2.GetStyle()&WS_VISIBLE)!=0);
	if(bVisible)
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);
}
	
void CMainFrame::OnFileNew()
{
}

#define ID_PAL_TAB_CTRL 999
/////////////////////////////////////////////////////////////////////////////
// CGoPaletteBar dialog

//////////////////
// See Comments in CGoPaletteView about the reuse of this code.
//////////////////

CGoPaletteBar::CGoPaletteBar(CWnd* pParent /*=NULL*/)
{
	m_nTabs = 0;				// number of tabs
	m_nActiveTab = -1;			// no tab active yet
}
void CGoPaletteBar::OnLButtonUp(UINT nFlags, CPoint point)
{
//	AfxMessageBox("LBUTOOM");
}

BEGIN_MESSAGE_MAP(CGoPaletteBar, CDialogBar)
	ON_WM_CONTEXTMENU()
	//{{AFX_MSG_MAP(CGoPaletteBar)
	ON_WM_SIZE()
	ON_WM_KEYDOWN()
	ON_WM_LBUTTONUP()
//	ON_NOTIFY(TCN_SELCHANGE, ID_PAL_TAB_CTRL, OnTabSelchange)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

void CGoPaletteBar::InitPaletteBar()
{
	m_nTabs = 0;				// number of tabs
	m_nActiveTab = -1;			// no tab active yet
    GetTabCtrl();

}

CTabCtrl* CGoPaletteBar::GetTabCtrl() 
{
    // Create the tab the first time through?
    if (!m_xTabCtrl.GetSafeHwnd()) 
    {
	    CRect rect(0,0,0,0);
	    // Create the Tab control and add the tabs
	    DWORD style = TCS_FOCUSNEVER | TCS_FORCEICONLEFT | TCS_RAGGEDRIGHT; 
	    VERIFY(m_xTabCtrl.Create(WS_VISIBLE | WS_CHILD | style, 
			    rect, this, ID_PAL_TAB_CTRL));

        // make the font small and non-bold

        int nPoints = 90;
        VERIFY(m_font.CreatePointFont(nPoints, _T("Arial")));
        m_xTabCtrl.SetFont(&m_font);
    }
    return &m_xTabCtrl;
}
//////////////////////////////////////////////////////////////////////
/*
void CGoPaletteBar::SetTabLabels(BOOL bDoLabels)
{
	/*
	typedef struct _TC_ITEM {
    UINT mask;         
    UINT lpReserved1;  // reserved; do not use
    UINT lpReserved2;  // reserved; do not use
    LPSTR pszText;     
    int cchTextMax;    
    int iImage;        
    LPARAM lParam;     
} TC_ITEM;
	
* /
	TC_ITEM item;
	memset(&item, 0, sizeof(item));
	item.mask = TCIF_TEXT;

	// Loop through, setting all the labels

	for (int i = 0; i < m_nTabs; i++) {
		if (bDoLabels) item.pszText = m_sTabLabels[i].GetBuffer(0);
		m_xTabCtrl.SetItem(i, &item );
	}

	//** These attempts to set size have not worked very well...
	if (!bDoLabels) {
		CSize size = m_xTabCtrl.SetItemSize( CSize(16,0) );
		//m_xTabCtrl.SetPadding( CSize (0,0) );
	}
	else 
	{
		CSize size = m_xTabCtrl.SetItemSize( CSize(96,0) );
		//m_xTabCtrl.SetPadding( CSize (5,0) );
	}
}
*/

/////////////////////////////////////////////////////////////////////////////
int CGoPaletteBar::CreateTab(CString sName, CWnd* pWnd)
{
	int nIndex = m_nTabs;
	m_nTabs++;

	TC_ITEM item;
	memset(&item, 0, sizeof(item));
	//item.mask = TCIF_IMAGE;
	//item.iImage = nIndex;					// set the icon image
	int index = GetTabCtrl()->InsertItem(nIndex, &item );	// insert the tab
    ASSERT(index == nIndex);

    if (index > -1) {
		int tmp = m_wndTabControls.Add(pWnd);
        ASSERT(tmp == nIndex);
	}			
    
    return nIndex;
}

//////////////////////////////////////////////////////////////////////
void CGoPaletteBar::SetTabLabel(int nTab, CString t)
{
	TC_ITEM item;
	memset(&item, 0, sizeof(item));
	item.mask = TCIF_TEXT;

	item.pszText = t.GetBuffer(0);
	m_xTabCtrl.SetItem(nTab, &item );
}


//////////////////////////////////////////////////////////////////////
void CGoPaletteBar::SetActiveTab(int nTab)
{
    // ignore if this sets the already active tab
	if (m_nActiveTab == nTab) return;

	if (m_nActiveTab >= 0) { // old tab to hide?
		CView* pWnd = (CView*)m_wndTabControls.GetAt(m_nActiveTab);
        if (pWnd) {
            CFrameWnd* pParent = pWnd->GetParentFrame();
            pParent->ShowWindow(SW_HIDE);
        }
	}

    // switch the tab
	m_nActiveTab = nTab;
    m_xTabCtrl.SetCurSel(m_nActiveTab);

	// show the new one
	CView* pWnd = (CView*)m_wndTabControls.GetAt(m_nActiveTab);
	if (pWnd) {

        CFrameWnd* pParent = pWnd->GetParentFrame();
        if (pParent) {
            pParent->ShowWindow(SW_SHOW);
        }
	}
}
/////////////////////////////////////////////////////////////////////////////
// CGoPaletteBar message handlers


void CGoPaletteBar::OnSize(UINT nType, int cx, int cy) 
{
	if (nType != SIZE_MINIMIZED && cx > 0 && cy > 0) {
        CWnd* pParent = GetParent();

        if (pParent) {
            //GetClientRect(rect);
            CRect rectMain;
            pParent->GetClientRect(rectMain);
            //cx = rect.right - rect.left;
            //cy = rectMain.bottom - rectMain.top - 20 - 20;
            if (cy > 0) {
                CRect rect(0,0,cx,cy);        //CRect( int l, int t, int r, int b );
	            MoveWindow(rect);
            }
        }

        // TODO: Add your message handler code here
	    //** m_pFrame
        // Now, size the Tab Control

        if (!m_xTabCtrl.GetSafeHwnd()) return;

	    CRect rect(5,5,cx-10,cy-10);        //CRect( int l, int t, int r, int b );
        GetTabCtrl()->MoveWindow(rect);

	    // size the control within the tab page.  Note only the active one
	    // gets sized here.
    
        LONG lParam;
        lParam = (cy << 16) + cx;
        SendMessageToDescendants(WM_SIZE, SIZE_RESTORED, lParam, FALSE, FALSE);
    }
    CDialogBar::OnSize(nType, cx, cy);
}

//////////////////////////////////////////////////////////////////////
void CGoPaletteBar::OnTabSelchange(NMHDR* pNMHDR, LRESULT* pResult) 
{
	int nTab = GetTabCtrl()->GetCurSel();
	SetActiveTab(nTab);
			
	*pResult = 0;
}

/////////////////////////////////////////////////////////////////////////////
// CGoPaletteView

// Provided as a SAMPLE of how to build a palette using GO++.  We do not believe this code
// is ready-to-drop-in to a production application.

// It does provide a sample of how you might use a GO++ View to be the basis for a palette.
// It does show how drag/drop and automatic copy on drop works in GO++.
//
// Things you might need to do to make this a part of your application:
//
//  - prevent objects in view from being resizable.
//  - use something other than ::Serialize to fill in the parts
//  - handle the "drop" in the target views so that you actually can take the 
//      appropriate "Create" action for your application (i.e. the default GO++
//      automatic copy probably won't be what you need.)
//
//  - allow palettes to be closed.
//  - prevent drop inside a palette.
//  - handle resize of the palette bar
//

// Note on creating your own palette to impress your boss:
//  The .GOP files are just renamed .GOD files.  Use Demo1 to create any sort of
//  nodes you might want, then save it as FOO.GOD and rename it to FOO.GOP.      


IMPLEMENT_DYNCREATE(CGoPaletteView, CGoGridView)

CGoPaletteView::CGoPaletteView()
{
    m_nTab = -1;
		m_nViewsList.clear();

}

CGoPaletteView::~CGoPaletteView()
{
		m_nViewsList.clear();
}


BEGIN_MESSAGE_MAP(CGoPaletteView, CGoGridView)
	//{{AFX_MSG_MAP(CGoPaletteView)
	ON_WM_SIZE()
 	ON_WM_LBUTTONUP()
	ON_WM_LBUTTONDOWN()
	ON_WM_RBUTTONUP()

//	ON_COMMAND(IDM_DELETE_SMP,OnEditCut)
//	ON_COMMAND(IDM_DELETE_SMP,OnUpdateEditCut)
	ON_WM_KEYDOWN()

	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CGoPaletteView drawing

void CGoPaletteView::OnInitialUpdate()
{
	CGoGridView::OnInitialUpdate();

	((CMainFrame*)AfxGetMainWnd())->ShowControlBar(&((CMainFrame*)AfxGetMainWnd())->m_wndNodes,TRUE,FALSE);
	((CMainFrame*)AfxGetMainWnd())->RecalcLayout();

// Since this is a palette, scale it so everything fits.
    
    CGoDocument* pDoc = GetDocument();
    pDoc->SetMinSize(CSize(300,300));
		pDoc->SetDocumentSize( pDoc->GetMinLayoutSize());
		SetScaleToFit();


// Now we can set the title for the tab, doc not available at create time

    CString t = pDoc->GetTitle();
    t = t.Left(t.Find(_T('.')));
#ifdef _PAL
    CGoPaletteBar* pBar = Demo1GetApp()->MainFrame()->GetPaletteBar();
    pBar->SetTabLabel(m_nTab, t);
#endif
			m_pPal = this; 

		if(m_bNew)
		{
			viewid = 0;
			CClientDC dc(this);
			OnPrepareDC(&dc); 
			CPoint pointLP(20,20);
			dc.DPtoLP(&pointLP);

	    UINT nCellID = viewid ;//CPaletteDoc::mkCellID();
			actSMP = nCellID;
			CString strCellName;
			strCellName.Format("SmpName%d",nCellID);

			CCellSMP *pSMP = new CCellSMP(strCellName,nCellID);
			pSMP->SetName(strCellName);
			m_nSMPNames.insert(std::make_pair((long)nCellID,pSMP->GetName()));
		  pSMP->createNode(pointLP);
	
			CRecordNode *pNode = pSMP->getNode();
			GetDocument()->AddObjectToDocument((CGoObject*)pNode);  	
		}
		else
		{
		}
}

void CGoPaletteView::DoMouseMove(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC)
{
	CGoView::DoMouseMove(nFlags, pointDP, pointLP, pDC);
}
/////////////////////////////////////////////////////////////////////////////
// CGoPaletteView diagnostics

#ifdef _DEBUG 
void CGoPaletteView::AssertValid() const
{
	CGoGridView::AssertValid();
}

void CGoPaletteView::Dump(CDumpContext& dc) const
{
	CGoGridView::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CGoPaletteView message handlers

void CGoPaletteView::OnSize(UINT nType, int cx, int cy) 
{
	CGoGridView::OnSize(nType, cx, cy);
	if(m_nStatic.m_hWnd != 0)
		{
		CRect rc;
		GetClientRect(&rc);
		rc.bottom = rc.top + 15;
		m_nStatic.MoveWindow(&rc);
		m_nStatic.SetWindowText("模板元素");
		}
	// TODO: Add your message handler code here
	
}


void CGoPaletteView::OnActivateView(BOOL bActivate, CView* pActivateView, CView* pDeactiveView) 
{
	// TODO: Add your specialized code here and/or call the base class
  if(!GetApp()->bError)
	SetScale(100);	
	CGoGridView::OnActivateView(bActivate, pActivateView, pDeactiveView);
}

void CGoPaletteView::OnLButtonDown(UINT nFlags, CPoint point) 
{	
/*	CSCEApp* pApp = (CSCEApp*)AfxGetApp();

	CClientDC dc(this);
	OnPrepareDC(&dc); 
	CPoint pointLP = point;
	dc.DPtoLP(&pointLP);
			
	

	{
		CString tmp;
	CGoObject* pObj = GetDocument()->PickInDocument(&dc, pointLP, FALSE);
	if(pObj == 0)
		goto end;

	CGoObject* pParent = pObj->GetParent();
    if (pParent && pParent->IsKindOf(RUNTIME_CLASS(CRecordNode))) 
	{
    CRecordNode* pRecNode = (CRecordNode*)pParent;
		CCellObject* pCellObj = pRecNode->getCellObj();
		tmp.Format("pCellObj Name:%s",pCellObj->getCellName());
		if(pCellObj == 0){
			goto end;
		}
		SMETYPE type = SME_NULL;
		type = pCellObj->getSMEType();
		
		switch(type)
		{
			case SME_SMP:
				{
						CCellSMP *pSMP = (CCellSMP*)pCellObj;					
						long id = pSMP->GetCellID();

						CString SMPName = pSMP->GetName();
						actSMP = id;
						{
							CChildFrame *pFrame = (CChildFrame*)m_nViewsList[id];
							pFrame->ActivateFrame();//<1000>
	
							CSCEView* pView = (CSCEView*)pFrame->GetActiveView();
							CD1PalFrame *pff = m_pLeftFrame;
							pff->ActivateFrame();
							pff->SetActiveView(pff->GetActiveView());
						OnActivate(actSMP);
						}
						
				}
				break;
		}
		
		
	}
		}
		m_nSelection = SME_NULL;
	*/					
end:CGoGridView::OnLButtonDown(nFlags, point);
}

void CGoPaletteView::OnRButtonUp(UINT nFlags, CPoint point) 
{
	/*CClientDC dc(this);
	OnPrepareDC(&dc); 
	CMenu menu;
	VERIFY(menu.LoadMenu(CG_IDR_POPUP_GO_PALETTE_BAR));

	CMenu* pPopup = menu.GetSubMenu(0);
	ASSERT(pPopup != NULL);
	CWnd* pWndPopupOwner = this;

	while (pWndPopupOwner->GetStyle() & WS_CHILD)
		pWndPopupOwner = pWndPopupOwner->GetParent();

	pPopup->TrackPopupMenu(TPM_LEFTALIGN | TPM_RIGHTBUTTON, point.x, point.y,
	pWndPopupOwner);
//	}
*/
}

void CGoPaletteView::OnLButtonUp(UINT nFlags, CPoint point) 
{
	CSCEApp* pApp = (CSCEApp*)AfxGetApp();

	CClientDC dc(this);
	OnPrepareDC(&dc); 
	CPoint pointLP = point;
	dc.DPtoLP(&pointLP);
			
	CString str;
	str.Format("%d %d",point.x,point.y);
	switch(m_nSelection)
	{
		case SME_SMP:
		{
	    UINT nCellID = viewid;
			actSMP = nCellID;

			CString strCellName;
			strCellName.Format("SmpName%d",nCellID);

			CCellSMP *pSMP = new CCellSMP(strCellName,nCellID);
		  pSMP->createNode(pointLP);
			
			pSMP->SetName(strCellName);
			m_nSMPNames.insert(std::make_pair((long)nCellID,pSMP->GetName()));
		  	 
			CRecordNode *pNode = pSMP->getNode();
			GetDocument()->AddObjectToDocument((CGoObject*)pNode); 
			
			((CSCEApp*)AfxGetApp())->GetFileNew();
		}
		break;

		//
		case SME_SMP_NIL:
			{
	//			CGoSelection * pSelection = GetSelection();
	//			CGoObject *pObj = pSelection->PrimarySelection();
			CGoObject* pObj = GetDocument()->PickInDocument(&dc, pointLP, FALSE);
			if(pObj == 0)
						goto end;

				
				CGoObject* pParent = pObj->GetParent();
				if (pParent && pParent->IsKindOf(RUNTIME_CLASS(CRecordNode))) 
				{
					CRecordNode* pRecNode = (CRecordNode*)pParent;
					CCellObject* pCellObj = pRecNode->getCellObj();
					if(pCellObj == 0)		return;
					SMETYPE type = SME_NULL;
					type = pCellObj->getSMEType();
					CCellSMP* pSmp1 = (CCellSMP*)pCellObj;
					switch(type)
					{
					case SME_SMP:
						{
							CCellSMP *pSMP = (CCellSMP*)pCellObj;					
							long id = pSMP->GetCellID();

							CString SMPName = pSMP->GetName();
							actSMP = id;
							CString msg("确定删除名字为[");
							msg += SMPName;
							msg += "]的模板";

							if(AfxMessageBox(msg,MB_YESNO|MB_ICONQUESTION|MB_DEFBUTTON2) != IDNO)
							{
								///delete relations
								CPaletteDoc *pDoc = m_nPalDoc;
								CGoObject* pObj ;
								POSITION pos = pDoc->GetFirstObjectPos();
								while(pos != NULL)
								{
									pObj = pDoc->GetNextObject(pos);
									CGoObject* pParent = pObj->GetParent();
									if (pParent && pParent->IsKindOf(RUNTIME_CLASS(CRecordNode))) 
									{
										CRecordNode* pRecNode = (CRecordNode*)pParent;
										CCellObject* pCellObj = pRecNode->getCellObj();
										if(pCellObj == 0)		return;
										SMETYPE type = SME_NULL;
										type = pCellObj->getSMEType();
										CCellSMP* pSmp1 = (CCellSMP*)pCellObj;
										FollowList fList = pSmp1->GetList();
										FollowList::iterator it1;
										for(it1 = fList.begin();it1 != fList.end();it1++)
										{
											FOLLOW follow =(*it1).second;
											CString Name = follow.Name;
											CString RecvMsg;
											if(Name == SMPName)
											{
												fList.erase(it1);
												pSmp1->SetList(fList);
												break;
											}
										}
									}
								}
								///end of delete relations
								GetSelection()->SelectObject(pParent);
								GetSelection()->DeleteObjects();
								GetApp()->ClearDoc(actSMP);
								goto end;
							}//endif							
						}//end case smp
					}//end switch
				}//endif
			}
			break;
		}

	{
		CString tmp;
	CGoObject* pObj = GetDocument()->PickInDocument(&dc, pointLP, FALSE);
	if(pObj == 0)
		goto end;

	CGoObject* pParent = pObj->GetParent();
    if (pParent && pParent->IsKindOf(RUNTIME_CLASS(CRecordNode))) 
	{
    CRecordNode* pRecNode = (CRecordNode*)pParent;
		CCellObject* pCellObj = pRecNode->getCellObj();
		if(pCellObj == 0)			goto end;
		SMETYPE type = SME_NULL;
		type = pCellObj->getSMEType();
		
		switch(type)
		{
			case SME_SMP:
				{
						CCellSMP *pSMP = (CCellSMP*)pCellObj;					
						long id = pSMP->GetCellID();

						CString SMPName = pSMP->GetName();
						actSMP = id;
							CChildFrame *pFrame = (CChildFrame*)m_nViewsList[id];
							pFrame->ActivateFrame();//<1000>
						CSCEView* pView = (CSCEView*)pFrame->GetActiveView();
						CD1PalFrame *pff = m_pLeftFrame;
						pff->ActivateFrame();
						pff->SetActiveView(pff->GetActiveView(),FALSE);
						CRect rc(0,0,200,200);
						DoSelectionInBox(&rc);
						GetSelection()->SelectObject(pParent);
				}
				break;
		}
		
		
	}
		}
end:		m_nSelection = SME_NULL;
						
CGoGridView::OnLButtonUp(nFlags, point);
}


BOOL CGoPaletteView::DoLButtonDblClk(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC)
{

	CString tmp;
	// coded to pick any object, whether selectable or not...
	CGoObject* pObj = GetDocument()->PickInDocument(pDC, pointLP, FALSE);
	if(pObj == 0)
		return FALSE;

	CGoObject* pParent = pObj->GetParent();
    if (pParent && pParent->IsKindOf(RUNTIME_CLASS(CRecordNode))) 
	{
        CRecordNode* pRecNode = (CRecordNode*)pParent;
		CCellObject* pCellObj = pRecNode->getCellObj();
		tmp.Format("pCellObj Name:%s",pCellObj->getCellName());
		if(pCellObj == 0){
			return FALSE;
		}
		SMETYPE type = SME_NULL;
		type = pCellObj->getSMEType();

		tmp.Format("type:%d",type);
		
		switch(type){
			case SME_SMP:
				pCellObj->doDlg();
				break;
		}
	}

	return TRUE;
}

void CGoPaletteView::OnKeyDown(UINT nChar, UINT nRepCnt, UINT nFlags) 
{

	SHORT x = GetKeyState(VK_CONTROL);
  switch (nChar) 
	{
	case VK_DELETE: 
		{
			CGoSelection * pSelection = GetSelection();
			CGoObject *pObj = pSelection->PrimarySelection();
			CGoObject* pParent = pObj->GetParent();
			if (pParent && pParent->IsKindOf(RUNTIME_CLASS(CRecordNode))) 
			{
				CRecordNode* pRecNode = (CRecordNode*)pParent;
				CCellObject* pCellObj = pRecNode->getCellObj();
				if(pCellObj == 0)		return;
				SMETYPE type = SME_NULL;
				type = pCellObj->getSMEType();
				CCellSMP* pSmp1 = (CCellSMP*)pCellObj;
				switch(type)
				{
				case SME_SMP:
					{
						CCellSMP *pSMP = (CCellSMP*)pCellObj;					
						long id = pSMP->GetCellID();

						CString SMPName = pSMP->GetName();
						actSMP = id;
						CString msg("确定删除名字为[");
						msg += SMPName;
						msg += "]的模板";

						if(AfxMessageBox(msg,MB_YESNO|MB_ICONQUESTION|MB_DEFBUTTON2) != IDNO)
						{
						///delete relations
							CPaletteDoc *pDoc = m_nPalDoc;
							CGoObject* pObj ;
							POSITION pos = pDoc->GetFirstObjectPos();
							while(pos != NULL)
							{
								pObj = pDoc->GetNextObject(pos);
								CGoObject* pParent = pObj->GetParent();
								if (pParent && pParent->IsKindOf(RUNTIME_CLASS(CRecordNode))) 
								{
									CRecordNode* pRecNode = (CRecordNode*)pParent;
									CCellObject* pCellObj = pRecNode->getCellObj();
									if(pCellObj == 0)		return;
									SMETYPE type = SME_NULL;
									type = pCellObj->getSMEType();
									CCellSMP* pSmp1 = (CCellSMP*)pCellObj;
									FollowList fList = pSmp1->GetList();
									FollowList::iterator it1;
									for(it1 = fList.begin();it1 != fList.end();it1++)
									{
										FOLLOW follow =(*it1).second;
										CString Name = follow.Name;
										CString RecvMsg;
										if(Name == SMPName)
										{
											fList.erase(it1);
											pSmp1->SetList(fList);
											break;
										}
									}
								}
							}

///end of delete relations
							GetSelection()->SelectObject(pParent);
							GetSelection()->DeleteObjects();
							GetApp()->ClearDoc(actSMP);
						}
					}
				}
			}
		  break;
		}	
      default:
	    CGoView::OnKeyDown(nChar, nRepCnt, nFlags);
        break;
    }

		CGoView::OnKeyDown(nChar,nRepCnt,nFlags);
}



////

void CGoPaletteView::DeleteSMP() 
{
		{
			CGoSelection * pSelection = GetSelection();
			CGoObject *pObj = pSelection->PrimarySelection();
			CGoObject* pParent = pObj->GetParent();
			if (pParent && pParent->IsKindOf(RUNTIME_CLASS(CRecordNode))) 
			{
				CRecordNode* pRecNode = (CRecordNode*)pParent;
				CCellObject* pCellObj = pRecNode->getCellObj();
				if(pCellObj == 0)		return;
				SMETYPE type = SME_NULL;
				type = pCellObj->getSMEType();
				CCellSMP* pSmp1 = (CCellSMP*)pCellObj;
				switch(type)
				{
				case SME_SMP:
					{
						CCellSMP *pSMP = (CCellSMP*)pCellObj;					
						long id = pSMP->GetCellID();

						CString SMPName = pSMP->GetName();
						actSMP = id;
						CString msg("确定删除名字为[");
						msg += SMPName;
						msg += "]的模板";

						if(AfxMessageBox(msg,MB_YESNO|MB_ICONQUESTION|MB_DEFBUTTON2) != IDNO)
						{
						///delete relations
							CPaletteDoc *pDoc = m_nPalDoc;
							CGoObject* pObj ;
							POSITION pos = pDoc->GetFirstObjectPos();
							while(pos != NULL)
							{
								pObj = pDoc->GetNextObject(pos);
								CGoObject* pParent = pObj->GetParent();
								if (pParent && pParent->IsKindOf(RUNTIME_CLASS(CRecordNode))) 
								{
									CRecordNode* pRecNode = (CRecordNode*)pParent;
									CCellObject* pCellObj = pRecNode->getCellObj();
									if(pCellObj == 0)		return;
									SMETYPE type = SME_NULL;
									type = pCellObj->getSMEType();
									CCellSMP* pSmp1 = (CCellSMP*)pCellObj;
									FollowList fList = pSmp1->GetList();
									FollowList::iterator it1;
									for(it1 = fList.begin();it1 != fList.end();it1++)
									{
										FOLLOW follow =(*it1).second;
										CString Name = follow.Name;
										CString RecvMsg;
										if(Name == SMPName)
										{
											fList.erase(it1);
											pSmp1->SetList(fList);
											break;
										}
									}
								}
							}

///end of delete relations
							GetSelection()->SelectObject(pParent);
							GetSelection()->DeleteObjects();
							GetApp()->ClearDoc(actSMP);
						}
					}
				}
			}
		}	
}


////
void CGoPaletteView::OnActivate(long ObjID)
{
	if(this == NULL)
		return;
	CString tmp;
	CGoObject* pObj ;//= GetDocument()->PickInDocument(pDC, pointLP, FALSE);
	CDocument *pDoc = GetDocument();
	if(!GetDocument())return;

	CRect rc(0,0,200,200);
	DoSelectionInBox(&rc);

	POSITION pos = GetDocument()->GetFirstObjectPos();
	while(pos != NULL)
	{
			pObj = GetDocument()->GetNextObject(pos);
			
			CGoObject* pParent = pObj->GetParent();
			if (pParent && pParent->IsKindOf(RUNTIME_CLASS(CRecordNode))) 
			{
        CRecordNode* pRecNode = (CRecordNode*)pParent;
				CCellObject* pCellObj = pRecNode->getCellObj();
				if(pCellObj == 0)		return;
			
			SMETYPE type = SME_NULL;
			type = pCellObj->getSMEType();

			m_nSelection = SME_NULL;
			CCellSMP* pSmp = (CCellSMP*)pCellObj;
			if(pSmp->GetCellID() == ObjID)
			{
				GetSelection()->SelectObject(pParent);
				break;
			}
		}
	}
	
}

void CGoPaletteView::SetEditControl(CGoTextEdit* pEdit)
{
    CGoGridView::SetEditControl(pEdit);
    if (pEdit)
        ((CSCEApp*)AfxGetApp())->MainFrame()->SetInLineEditView(this);
    else
        ((CSCEApp*)AfxGetApp())->MainFrame()->SetInLineEditView(NULL);
}



/////////////////////////////////////////////////////////////////////////////
// CD1PalFrame
//
// Change History
//
// 21-Aug-96	JLV	Improve Docking support in OnSize
//
//--


IMPLEMENT_DYNCREATE(CD1PalFrame, CFrameWnd)

BEGIN_MESSAGE_MAP(CD1PalFrame, CFrameWnd)
    //{{AFX_MSG_MAP(CD1PalFrame)
    ON_WM_SIZE()
    ON_WM_CREATE()
    ON_WM_DESTROY()
 		ON_WM_KEYDOWN()
   //}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CD1PalFrame construction/destruction

CD1PalFrame::CD1PalFrame()
{
    // The palette bar (a dialog) is the parent window
	//CGoPaletteBar* pBar = Demo1GetApp()->MainFrame()->GetPaletteBar();
}

CD1PalFrame::~CD1PalFrame()
{
}

/////////////////////////////////////////////////////////////////////////////
// CD1PalFrame Implementation -- Override parent class

BOOL CD1PalFrame::OnCreateClient(LPCREATESTRUCT /*lpcs*/, CCreateContext* pContext)
{
			m_pLeftFrame = this;
#if _MFC_VER >= 0x0400
	return CFrameWnd::OnCreateClient(NULL, pContext);
#else
    ASSERT (!m_wndTab.m_hWnd);
    VERIFY(m_wndTab.Create(this, "View  1", pContext));
    return TRUE;
#endif

}


/////////////////////////////////////////////////////////////////////////////
CWnd* CD1PalFrame::CreateView(CRuntimeClass* pNewViewClass, const CString& pLabel, 
                                BOOL tabOnly /* = FALSE */ )
{                                                                 
#if _MFC_VER >= 0x0400
	return NULL; //*******PARENTWND::
#else
    // add a new tabbed view to the existing catalog frame...
    ASSERT (m_wndTab.m_hWnd); 
    return m_wndTab.CreateView(pNewViewClass, pLabel, NULL, 0, tabOnly);
#endif

}

/////////////////////////////////////////////////////////////////////////////
void CD1PalFrame::OnSize(UINT nType, int cx, int cy)
{
    // Call the parent class.

    CFrameWnd::OnSize(nType, cx, cy);

		#ifdef _PAL
    CRect rectTab;
    Demo1GetApp()->MainFrame()->GetPaletteBar()->GetTabCtrl()->GetItemRect(0,&rectTab);
    CRect rectParent;
    Demo1GetApp()->MainFrame()->GetPaletteBar()->GetTabCtrl()->GetClientRect(&rectParent);  
    
    int PAD = 2;
    //MoveWindow(DOCKPAD, TOPBAR+DOCKPAD, 
	//	rect.Width()-2*DOCKPAD, rect.Height()-TOPBAR-(2*DOCKPAD));  // need to pad here if docking window...
    MoveWindow(rectParent.left+PAD, rectTab.bottom+PAD, 
        rectParent.Width()-2*PAD, rectParent.Height()-rectTab.bottom-(2*PAD));

    // from POG
/*    CWnd* pParent = GetParent();
    if (pParent && Demo1GetApp()->MainFrame()->GetPaletteBar()) {
        CRect rect;
        const int nNTbBorderSpace = 5;
	    Demo1GetApp()->MainFrame()->GetPaletteBar()->GetClientRect(rect);
		rect.left += nNTbBorderSpace;
		rect.right -= nNTbBorderSpace;
		rect.top += nNTbBorderSpace;
		rect.bottom -= nNTbBorderSpace;

        MoveWindow(rect);
    }
  */
#endif
}

/////////////////////////////////////////////////////////////////////////////
BOOL CD1PalFrame::LoadFrame(UINT nIDResource,
                DWORD dwDefaultStyle,
                CWnd* pParentWnd,
                CCreateContext* pContext)
{
    DWORD style = WS_CHILD | WS_VISIBLE;    // not WS_OVERLAPPEDWINDOW
#ifdef _PAL
      return CFrameWnd::LoadFrame( nIDResource,
                style,
                Demo1GetApp()->MainFrame()->GetPaletteBar()->GetTabCtrl(), // pParentWnd,
                pContext);
#endif
			return TRUE;
}

//////////////////////////////////////////////////////////////////////
void CD1PalFrame::OnDestroy() 
{
    CFrameWnd::OnDestroy();
}

//int m_nSelection = 0;

void CMainFrame::OnButtonSmpDraw() 
{
	m_nSelection = SME_SMP;

}

void CMainFrame::OnUpdateButtonSmpDraw(CCmdUI* pCmdUI) 
{
	if(!GetApp()->m_bActive)
		pCmdUI->Enable(FALSE);//!m_pSelection->IsEmpty());   
	if(GetApp()->m_bActive && ccc < c10)
		{
		pCmdUI->Enable(TRUE);
		ccc++;
	}
	if(m_nSelection == SME_SMP)
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);
	
	
}

void CMainFrame::OnButtonSmpDrawDel()
{
		m_nSelection = SME_SMP_NIL;

}

void CMainFrame::OnUpdateButtonSmpDrawDel(CCmdUI* pCmdUI)
{
	if(!GetApp()->m_bActive)
	
	
		pCmdUI->Enable(FALSE);//!m_pSelection->IsEmpty());   
	
	if(GetApp()->m_bActive && ccc < c10)
		{
		pCmdUI->Enable(TRUE);
		ccc++;
	}
	if(m_nSelection == SME_SMP_NIL)
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);

}
	
void CMainFrame::OnEditCut()
{
	m_nSelection = SME_SMP_DELETE;
}

void CMainFrame::OnUpdateEditCut(CCmdUI* pCmdUI)
{
    // Enable the menu item if at least 1 object is selected.
//	if(!GetApp()->m_bActive)
//			pCmdUI->Enable(FALSE);//!m_pSelection->IsEmpty());   
	/*
	if(GetApp()->m_bActive && ccc < c10)
		{
		pCmdUI->Enable(TRUE);
		ccc++;
	}
/*
	if(m_nSelection == SME_SMP_DELETE)
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);
		*/
}

LRESULT CMainFrame::DefWindowProc(UINT message, WPARAM wParam, LPARAM lParam) 
{
	switch(message)
	{
		case WM_SYSCOMMAND:
		{
			switch(wParam & 0xFFF0)
			{
			case SC_CLOSE:
				if(GetApp()->OnExitButton() == IDCANCEL)
					return 1L;
			}
			break;
		}
	}	
	return CGoMDIFrameWnd::DefWindowProc(message, wParam, lParam);
}

/////////////////////////////////////////////////////////////////////////////
// CUIToolBar

CUIToolBar::CUIToolBar()
{	
	m_nColumns = 2;
	m_cxLeftBorder = 2;
	m_cyTopBorder = 2;
	m_cxRightBorder = 2;
	m_cyBottomBorder = 2;
}

CUIToolBar::~CUIToolBar()
{
}


BEGIN_MESSAGE_MAP(CUIToolBar, CToolBar)
	//{{AFX_MSG_MAP(CUIToolBar)
		// NOTE - the ClassWizard will add and remove mapping macros here.
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CUIToolBar message handlers
void CUIToolBar::SetColumns(UINT nColumns)
{ 
	m_nColumns = nColumns;
	int nCount = GetToolBarCtrl().GetButtonCount();

	for (int i = 0; i < nCount; i++)
	{
		UINT nStyle = GetButtonStyle(i);
		BOOL bWrap = (((i + 1) % nColumns) == 0);
		if (bWrap)
			nStyle |= TBBS_WRAPPED;
		SetButtonStyle(i, nStyle);
	}

	Invalidate();
	GetParentFrame()->RecalcLayout();

	this->ModifyStyle(WS_SYSMENU, 0, 0);
}


BOOL CUIToolBar::SetHorizontal()
{
	m_bVertical=FALSE;
	SetColumns(8);
	return TRUE;
}

BOOL CUIToolBar::SetVertical()
{
	m_bVertical=TRUE;
	SetColumns(2);
	return TRUE;
}




CSize CUIToolBar::CalcFixedLayout(BOOL bStretch,BOOL bHorz)
{ 
	if(!bHorz&&(m_dwStyle&CBRS_SIZE_DYNAMIC)&&
		!(m_dwStyle&CBRS_FLOATING))
	{
		CSize size;
		size=CControlBar::CalcFixedLayout(bStretch,bHorz);
		CRect rect;
		rect.SetRectEmpty();
		CalcInsideRect(rect, bHorz);
		return size;
	} 
	else 
	{
		if(m_bVertical) 
			SetHorizontal();
		return CToolBar::CalcFixedLayout(bStretch,bHorz);
	}
}



BOOL CMainFrame::CreatePaletteBar()
{
	if (!m_wndNodes.Create(this, WS_CHILD | WS_VISIBLE | CBRS_SIZE_FIXED |
		CBRS_TOP | CBRS_TOOLTIPS, IDR_SELECTION) ||
		!m_wndNodes.LoadToolBar(IDR_SELECTION))
	{
		TRACE0("Failed to create toolbar\n");
		return FALSE;       // fail to create
	}

	m_wndNodes.SetWindowText(_T("元素栏"));
	m_wndNodes.EnableDocking(0);

	// Create the Palette.  We are using hardcoded numbers for ease here
	// normally the location would be read in from an ini file.
	CPoint pt(GetSystemMetrics(SM_CXSCREEN) - 100,
		GetSystemMetrics(SM_CYSCREEN) / 4);

	m_wndNodes.SetColumns(2);
	FloatControlBar(&m_wndNodes, pt);

	ShowControlBar(&m_wndNodes, FALSE, FALSE);
	return TRUE;
}

void CMainFrame::OnBuildCompile()
{
	GetApp()->Compile();
	//m_nPalDoc->Compile();
}
void CMainFrame::OnLinkXml()
{
		
	ShowControlBar(&m_wndMyBar2, TRUE, FALSE);
	GetApp()->CreateXML();

}

void CMainFrame::OnSettings()
{
	m_nPalDoc->OnSettings();
}


void CMainFrame::OnUpdateButtonSettings(CCmdUI* pCmdUI) 
{
	if(!GetApp()->m_bActive)
		{
		pCmdUI->Enable(FALSE);
		m_wndPaletteBar.ShowWindow(SW_HIDE);
		}
	if(GetApp()->m_bActive && ccc < c10)
		{
		pCmdUI->Enable(TRUE);
		ShowControlBar(&m_wndPaletteBar,TRUE,FALSE);

		ccc++;
	}
}


void CMainFrame::OnUpdateButtonBuild(CCmdUI* pCmdUI) 
{
	if(!GetApp()->m_bActive)
		pCmdUI->Enable(FALSE);
	if(GetApp()->m_bActive && ccc < 10)
		{
		pCmdUI->Enable(TRUE);
		ccc++;
	}
}


void CMainFrame::OnUpdateButtonLink(CCmdUI* pCmdUI) 
{
	if(!GetApp()->m_bActive)
		pCmdUI->Enable(FALSE);
	if(GetApp()->m_bActive && ccc < 10)
		{
		pCmdUI->Enable(TRUE);
		ccc++;
	}
}



void CMainFrame::CurrentService(CString Name,CString msg)
{
	long l1,l2,l3;
	l1 = Name.GetLength();
	l2 = msg.GetLength();
	l3 = 50 - l1 - l2;
	CString hh = "";
	for(int i=0;i<l3;i++)
		hh += " ";
	msg = //hh + 
		Name + msg;
	m_wndStatusBar.SetPaneText(1,msg);
}

void CGoPaletteView::Msg(CString msg)
{
		CString t;
	t.LoadString(AFX_IDS_APP_TITLE);
	::MessageBox(GetSafeHwnd(),//NULL,
		msg, t, 
  MB_ICONINFORMATION | MB_OK);

}
