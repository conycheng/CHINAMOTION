/*
 *  Copyright © Northwoods Software Corporation, 1995-2002. All Rights
 *  Reserved.
 *
 *  Restricted Rights: Use, duplication, or disclosure by the U.S.
 *  Government is subject to restrictions as set forth in subparagraph
 *  (c) (1) (ii) of DFARS 252.227-7013, or in FAR 52.227-19, or in FAR
 *  52.227-14 Alt. III, as applicable.
 *
 *  This software is proprietary to and embodies the confidential
 *  technology of Northwoods Software Corporation. Possession, use, or
 *  copying of this software and media is authorized only pursuant to a
 *  valid written license from Northwoods or an authorized sublicensor.
 */

// goview.cpp : implementation of the CGoView class 
//

#include "gostdafx.h"
#include "go.h"
#include "goapp.h"
#include "gocliapp.h"
#include "math.h"
#include "goview.h"
#include "gohandle.h"   // here?  or in .h? 
#include "gotext.h"
#include "goedit.h"
#include "goarea.h"
#include "gorect.h"
#include "goport.h"
#include "gocalout.h" //+ curber add.

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

static int nScrollAmount = 20;
static const int SCALE_MAX = 1000;

static int nScrollInset;       // these could be in the App...
static UINT nScrollDelay;
static UINT nScrollInterval;

#ifdef EVALKIT
#pragma message( "Building GO++ with EVALKIT defined" )
static CGoText evaltext;
static BOOL     bEvaltextInit = FALSE;
#endif


/////////////////////////////////////////////////////////////////////////////
// CGoView

IMPLEMENT_DYNCREATE(CGoView, CScrollView)

#ifndef AVOID_OLE
CLIPFORMAT CGoView::m_cfObjectDescriptor=NULL;
#endif

BEGIN_MESSAGE_MAP(CGoView, CScrollView)
    //{{AFX_MSG_MAP(CGoView)
	ON_WM_RBUTTONDOWN()       //+ curber add
    ON_WM_LBUTTONDOWN()
    ON_WM_LBUTTONUP()
    ON_WM_MOUSEMOVE()
    ON_WM_LBUTTONDBLCLK()
    ON_MESSAGE(WM_DOREFRESH, OnDoRefresh)
    ON_WM_SIZE()
    ON_WM_SYSCOLORCHANGE()
    ON_WM_TIMER()
    ON_WM_CREATE()
	ON_WM_KEYDOWN()
    //}}AFX_MSG_MAP
    // Standard printing commands
    ON_COMMAND(ID_FILE_PRINT, CView::OnFilePrint)
    ON_COMMAND(ID_FILE_PRINT_PREVIEW, CView::OnFilePrintPreview)
    // Text Edit hooks
    ON_EN_UPDATE(IDC_TEXTEDIT, OnEnUpdate)
//    ON_EN_MAXTEXT(IDC_TEXTEDIT, OnEnMaxText)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CGoView construction/destruction

CGoView::CGoView()
{
    // TODO: add construction code here
    m_pCurrentObject = NULL;
    m_bInitialized = FALSE;
    m_pointermode = PointerModeNone;
	//+ curber add.
	g_Debug.Output("File:%s Line:%d  Set Pointer=%d\n", __FILE__, __LINE__, m_pointermode);	
	//+ end.
    m_iScale = 100 ; // set scale to 100%
    
    m_nClearHandleCount = 0;            // initialize 
    m_pSelection = new CGoSelection();
    m_pSelection->SetView(this);        // so the selection knows what the view is
    
    m_pDragObject = new CGoRectangle (CPoint (0,0), CSize(100,100));
    m_pDragObject->SetStockBrush(HOLLOW_BRUSH); // just the outline
    m_pBirdsEyeGoRect = NULL;

    m_pEditText = NULL;
    m_bAbortInputAction = FALSE; 
    
    m_nNewControlID = 2000;     // Should be set by users of CGoControl, via SetBaseControlID
    m_nGdiBatchLimit = 25;      // 10 is default. 

    m_pHandleRight = m_pHandleBottom = NULL;
    m_pGrayRight = m_pGrayBottom = NULL;

#ifndef AVOID_OLE
    m_prevDropEffect = DROPEFFECT_NONE;
    m_prevNonNoneDropEffect = DROPEFFECT_NONE;
    m_bInDrag = FALSE;
    if (!m_cfObjectDescriptor)
        m_cfObjectDescriptor = (CLIPFORMAT)::RegisterClipboardFormat(_T("Object Descriptor"));
#endif

    // set up the autoscrolling parameters...

    // get scroll metrics from win.ini
    static const TCHAR szWindows[] = _T("windows");
    static const TCHAR szScrollDelay[] = _T("DragScrollDelay");
    static const TCHAR szScrollInset[] = _T("DragScrollInset");
    static const TCHAR szScrollInterval[] = _T("DragScrollInterval");

    nScrollInset = GetProfileInt(szWindows, szScrollInset, DD_DEFSCROLLINSET);
    nScrollDelay = GetProfileInt(szWindows, szScrollDelay, DD_DEFSCROLLDELAY);
    nScrollInterval = GetProfileInt(szWindows, szScrollInterval, DD_DEFSCROLLINTERVAL);

    m_nTimerEventId = 0;
    m_nTimerId = 0;
    m_pTimerObj = NULL;
    m_hMagnifyCursor = NULL;
}

CGoView::~CGoView()
{
    if (m_pSelection != NULL) delete m_pSelection;
    m_pSelection = NULL;
    
    delete m_pDragObject;
    m_pDragObject = NULL;
    delete  m_pBirdsEyeGoRect;
    m_pBirdsEyeGoRect = NULL;

    DeleteContents();       // delete all CGoObject-derived objects that have been added to view
                        
    m_pHandleRight = m_pHandleBottom = NULL;
    m_pGrayRight = m_pGrayBottom = NULL;
}   
 
////////////////////////////////////////////////////////////
int CGoView::OnCreate(LPCREATESTRUCT lpCreateStruct)
{
    if (CScrollView::OnCreate(lpCreateStruct) == -1)
        return -1;

	// following two lines avoid flicker on resize (needs to be in frame too)
	DWORD dwStyle = ::GetClassLong(m_hWnd, GCL_STYLE);
	::SetClassLong(m_hWnd, GCL_STYLE, dwStyle & ~(CS_HREDRAW | CS_VREDRAW));

    return 0;
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::DeleteContents()
{
    while (!m_oblistObjects.IsEmpty())
    {
        CGoObject* pObject =(CGoObject*)m_oblistObjects.RemoveHead();
        delete pObject;     // Area destructor handles areas correctly...
    }
}

/////////////////////////////////////////////////////////////////////////////

void CGoView::CloseView()
{
    // Send a "close" message to the window containing this View.
    GetParent()->SendMessage(WM_CLOSE);
}

/////////////////////////////////////////////////////////////////////////////

void CGoView::OnUpdate(CView* view, LPARAM flag, CObject* pHint)
{
    // The document has informed this view that some data has changed.
    
    if (!GetSafeHwnd()) return; // not safe if deleting view

    CClientDC dc(this);
    
    CGoDocument* pDocument = GetDocument();

    switch (flag) 
    {
        case Update_Selection:
            return;


        case Update_ClearSelectionHandles:
            // the counter here will be 1 if a drag is in progress, and we know
            // the handles are already turned off anyway.
            if (m_nClearHandleCount == 0) m_pSelection->ClearSelectionHandles((CGoObject*)pHint);
            return;
            
        case Update_RestoreSelectionHandles:
            // the counter here will be 1 if a drag is in progress, and we know
            // the handles are already turned off anyway.
            if (m_nClearHandleCount == 0) m_pSelection->RestoreSelectionHandles((CGoObject*)pHint);
            return;

        case Update_Delete:
            // when an object is being deleted, first, we must make sure it has no selection handles
            
            m_pSelection->ClearSelection((CGoObject*)pHint);            
            if (pHint == m_pCurrentObject) m_pCurrentObject = NULL;
            
            if (m_pEditText)    // if text is being edited...
            {
                CGoObject* pText = (CGoObject*)m_pEditText->GetTextObject(); // cast down to object to avoid gotext.h
                ASSERT(pText);
                if (pText == pHint) m_pEditText = NULL; // if text object is being deleted, exit edit mode
            }    

            // then fall through the Update_Object code so that it will be erased...
            
        case  Update_Object:
        {
            if (!m_bInitialized) 
            {
                TRACE(_T("CGoView::OnUpdate, CGoView::OnInitialUpdate has not been called"));
                return;
            }

            ASSERT(pHint->IsKindOf(RUNTIME_CLASS(CGoObject)));
                // The hint is that a node as been added (or changed).
                // So, invalidate its rectangle.
            CGoObject* pObject =(CGoObject*)pHint;
            OnPrepareDC(&dc);
            
            CRect rect = pObject->GetBoundingRect();
            dc.LPtoDP(&rect);
            // the conversion to pixels may have resulted in a too-small rectangle, we
            // need to "adjust" the rectangle.  Note: these are DP coordinates.
            rect.top = rect.top - 1;        // make box 1 pixel taller
            rect.bottom = rect.bottom + 1;  // and 1 pixel lower
            rect.left = rect.left - 1;      // make box 1 pixel wider to left
            rect.right = rect.right + 1;    // and 1 pixel wider to right
            
            CClientApp* theapp = (CClientApp*)AfxGetApp();    
            if (theapp->GetDoubleBuffer())
                InvalidateRect(&rect, FALSE); //dbl //no need to clear area if double buffering...
            else
                InvalidateRect(&rect, pObject->IsClearOnUpdate()); 
            
                
            if (pObject->IsPrevRectValid()) {
                rect = pObject->GetPrevBoundingRect();                      
                dc.LPtoDP(&rect);
                rect.top = rect.top - 1;        // make box 1 pixel taller
                rect.bottom = rect.bottom + 1;  // and 1 pixel lower
                rect.left = rect.left - 1;      // make box 1 pixel wider to left
                rect.right = rect.right + 1;    // and 1 pixel wider to right
                InvalidateRect(rect, theapp->GetDoubleBuffer() ? FALSE : TRUE); //dbl // true says to erase area
            }     
                    
            return;
        }
        
        case  Refresh_Display:
        {
            ASSERT(m_hWnd);     // Assert that the window exists.
            Invalidate(TRUE);
            return;
        } 
        
        case  Update_Serialize_Hook:
        {
            ClearSelection();   // obsolete.  not used anymore
            return;
        }
        
        
        case  Update_New_Document_Size:
        {
            NewDocSize();   // New Document size
            return;
        }

        case  Update_Window:
        {
            UpdateWindow();   // do draw NOW!
            return;
        }

        
    } // end switch
}

/////////////////////////////////////////////////////////////////////////////
//  A view's OnInitialUpdate() overrideable function is called immediately
//  after the frame window is created, and the view within the frame
//  window is attached to its document.  This provides the scroll view the
//  opportunity to set its size (m_pTotalSize) based on the document size.

void CGoView::OnInitialUpdate()
{
    SetScale(m_iScale);
    m_bInitialized = TRUE;
    
    ViewHandles();  // these are View-resize handles, not object selection handles     

    // use the following trick to find out how my logical units to a pixel.

    CPoint Pixel(100,100);
    CClientDC dc(this);
    OnPrepareDC(&dc);
    dc.DPtoLP(&Pixel);
    m_sizePixelLP.cx = Pixel.x;
    m_sizePixelLP.cy = Pixel.y;
                                       
}                   

void CGoView::ViewHandles()
{

    return; // NO-OP this until it's really finished    - jake just-pre-BL9 FVP integration

    // Resize handles can be created on the edges of the view to allow resize
    // of the document area.

    // can be called to create or reset size of handles

//    int handle_size = (HANDLE_SIZE*2)*100/GetScale();   // make handle width a function of scale
    int handle_size = 1250/GetScale();  // 12.5 * 100 (5 pixels?)
    
    CSize sizeDoc = GetDocument()->GetDocumentSize();
    CPoint locHandleRight  (sizeDoc.cx, 0);
    CSize szHandleRight (handle_size, abs(sizeDoc.cy));
    CPoint locHandleBottom  (0, -sizeDoc.cy);
    CSize szHandleBottom (abs(sizeDoc.cx), handle_size);

    CSize szBoxRight (30000,30000);
    CSize szBoxBottom (30000,30000);
                                           
    if (!m_pHandleRight) // if this is the first time here, create the objects
    {
        ASSERT (m_pGrayRight == NULL);  // gray box to right of document
        m_pGrayRight = new CGoRectangle(locHandleRight, szBoxRight);
        m_pGrayRight->SetStockPen(NULL_PEN);
        m_pGrayRight->SetStockBrush(GoNoStock);
        m_pGrayRight->SetBrushColor(::GetSysColor (COLOR_APPWORKSPACE));
        AddObjectAtTail(m_pGrayRight); // add to view

        ASSERT (m_pGrayBottom == NULL); 
        m_pGrayBottom = new CGoRectangle(locHandleBottom, szBoxBottom);
        m_pGrayBottom->SetStockPen(NULL_PEN);
        m_pGrayBottom->SetStockBrush(GoNoStock);
        m_pGrayBottom->SetBrushColor(::GetSysColor (COLOR_APPWORKSPACE));
        AddObjectAtTail(m_pGrayBottom); // add to view

        m_pHandleRight = new CGoHandle(locHandleRight, szHandleRight, CGoAppMixIn::CURSOR_SIZEWE);
        AddObjectAtTail(m_pHandleRight); // add to view

        ASSERT (m_pHandleBottom == NULL);
        m_pHandleBottom = new CGoHandle(locHandleBottom, szHandleBottom, CGoAppMixIn::CURSOR_SIZENS);
        AddObjectAtTail(m_pHandleBottom);

    }
    else
    {
        m_pHandleRight->SetBoundingRect (locHandleRight, szHandleRight);
        m_pHandleBottom->SetBoundingRect(locHandleBottom, szHandleBottom);

        // just in case colors changed...

        m_pGrayRight->SetBrushColor(::GetSysColor (COLOR_APPWORKSPACE));
        m_pGrayBottom->SetBrushColor(::GetSysColor (COLOR_APPWORKSPACE));
    }

}

/////////////////////////////////////////////////////////////////////////////////
void CGoView::SetCursorToDefault()
{   
    // overridable to control cursor
    // set it back to arrow, or whatever this application wants

    ((CClientApp*)AfxGetApp())->SetCursor(CGoAppMixIn::CURSOR_ARROW);
}

/////////////////////////////////////////////////////////////////////////////////
COLORREF CGoView::GetPrimarySelectionColor()
{   
    return ((CClientApp*)AfxGetApp())->GetPrimarySelectionColor();
}

/////////////////////////////////////////////////////////////////////////////////
COLORREF CGoView::GetSecondarySelectionColor()
{   
    return ((CClientApp*)AfxGetApp())->GetSecondarySelectionColor();
}

///////////////////////////////////////////////////////////////////////////////
//
// Support for MM_ANISOTROPIC mapping mode.  
//
// the source for OnPrepareDC and SetScale are taken directly from the
// MS example called "ISO".
//
void CGoView::OnPrepareDC(CDC* pDC, CPrintInfo* pInfo)
{                                  
    // now add in consideration for scrolling
    CScrollView::OnPrepareDC(pDC, pInfo) ;

    CClientApp* theapp = (CClientApp*) AfxGetApp();
    theapp->OnPrepareDC(pDC, pInfo, m_iScale);


    // save whether this is a print preview or not.    
    if (pInfo != NULL) {
        m_bPrintPreview = pInfo->m_bPreview;                 
    }
    else {
        m_bPrintPreview = FALSE;
    }    

} 

////////////////////////////////////////////////////////////////////////////////
void CGoView::NewDocSize()
{
    // the scale code does all the SetScrollSizes work...
    SetScale(GetScale());   
}

//
// Calculate the logical units to device units conversion and setup the page sizes...
//

void CGoView::SetScale(int percent, float clientRectFactor)
{
    CGoDocument* pDoc = GetDocument() ;  
    BOOL bRedraw = (percent != m_iScale);

#ifdef _DEBUG
    int percentSave = percent;
#endif
    percent = max(pDoc->MinScale(), percent);  // don't get too small
    percent = min(pDoc->MaxScale(), percent);  // or too big

#ifdef _DEBUG
    if (percentSave != percent) 
        TRACE(_T("CGoView::SetScale. scale set to %d, requested value was %d\n"),
              percent, percentSave);
#endif
    
    m_logPixelsPerUnit = pDoc->GetUnitSize() ;
    //The document and lines sizes are cx*units and cy*units
    CSize sizeDoc =  pDoc->GetDocumentSize() ;
    CSize sizeDocLine = pDoc->GetDocumentLineSize() ;
    
    {   
        // Put in block so that the dc is deleted before the 
        // SetScrollSizes call.        
//        CClientDC dc(this) ;
        
//** the following code is commented out simply because Windows is not accurate enough in
//** reporting of HORSIZE.  We are using built-in constants instead...
        
//        m_fdevPixelsPerUnit_x = (float)( 10.0 * dc.GetDeviceCaps(HORZRES) /
//                                       dc.GetDeviceCaps(HORZSIZE) );
//        m_fdevPixelsPerUnit_y = (float)( 10.0 * dc.GetDeviceCaps(VERTRES) / 
//                                       dc.GetDeviceCaps(VERTSIZE) );

        CClientApp* theapp = (CClientApp*) AfxGetApp();
        CSize szRes = theapp->GetPixelsPerCM();
        m_fdevPixelsPerUnit_x = (float)szRes.cx;
        m_fdevPixelsPerUnit_y = (float)szRes.cy;   
    
        // By default we would like to have 1*unit == 1 centimeter when
        // the iScale is 100
        // if the iScale is 200 then 1* unit == 2 cm and so on...
        // Convert sizeDoc from logical size to centimeters.
     
        m_iScale = percent ;           
        
        // compute MAX scale based on biggest allowable doc size of 30000 (only on Win 95) 2Gb on NT

        long cx = max(sizeDoc.cx, m_logPixelsPerUnit*10);  // handle docs smaller than a unit
        long maxScale = (long)(1.0 / ((LONG)(cx / m_logPixelsPerUnit) *
                             m_fdevPixelsPerUnit_x / 100 / pDoc->MaxDoc()));
        if (m_iScale > maxScale && maxScale < pDoc->MaxScale()) {
            TRACE(_T("CGoView::SetScale. X scale forced to %d, requested value was %d\n"),
                  m_iScale, maxScale);
            m_iScale = maxScale;
        }
        // now do Y
        long cy = max(sizeDoc.cy, m_logPixelsPerUnit*10);  // handle docs smaller than a unit
        maxScale = (long)(1.0 / ((LONG)(cy / m_logPixelsPerUnit) *
                             m_fdevPixelsPerUnit_y / 100 / pDoc->MaxDoc()));
        if (m_iScale > maxScale && maxScale < pDoc->MaxScale()) {
            TRACE(_T("CGoView::SetScale. Y scale forced to %d, requested value was %d\n"),
                  m_iScale, maxScale);
            m_iScale = maxScale;
        }

        sizeDoc.cx =  (int) ((LONG)(sizeDoc.cx / m_logPixelsPerUnit) *
                             m_fdevPixelsPerUnit_x * m_iScale / 100 );
        sizeDoc.cy =  (int) ((LONG)(sizeDoc.cy / m_logPixelsPerUnit) *
                             m_fdevPixelsPerUnit_y * m_iScale / 100 ); 
        sizeDocLine.cx =  (int) ((LONG)(sizeDocLine.cx / m_logPixelsPerUnit) *
                                 m_fdevPixelsPerUnit_x * m_iScale / 100 );
        sizeDocLine.cy =  (int) ((LONG)(sizeDocLine.cy / m_logPixelsPerUnit) *
                                 m_fdevPixelsPerUnit_y * m_iScale / 100 ); 
    }
    
    // The page size is based on the clientRect, which is already in device
    // coordinates.  We don't need to convert this from logical coordinates
    // OR scale this value!
    // We use 80% of the client rect size, so that some of the adjacent
    // page will still be visible on scroll.
    CRect clientRect;
    GetClientRect(&clientRect);
    CSize sizeDocPage((int) (clientRect.right * clientRectFactor), 
                      (int) (clientRect.bottom * clientRectFactor));

    // SizeDocLine (the amount of scroll per "line") is 
    // If the view is zoomed, instead of using the Document value for this, use
    // the calculation 1.0 - ClientRectFactor (20% by default)
    // note: this  80/20 default is too hard coded, needs work.

    CSize sizeDocLineZoom((int) (clientRect.right * (1.0-clientRectFactor)), 
                      (int) (clientRect.bottom * (1.0-clientRectFactor)));
    if (percent != 100) sizeDocLine = sizeDocLineZoom;
            
    // Tell the scroll class that we are using MM_TEXT when we are really 
    // using MM_ISOTROPIC.  All interactions with the CScrollView functions 
    // requre DEVICE co-ordindates instead of logical
    SetScrollSizes( MM_TEXT, sizeDoc, sizeDocPage, sizeDocLine) ;
    ViewHandles();

    // The following pair of handles calls will re-scale any existing selection handles 

    if (bRedraw) {
        // only redraw if scale has really changed.
        ClearSelectionHandles();
        RestoreSelectionHandles();
        CClientApp* theapp = (CClientApp*)AfxGetApp();    
        Invalidate(!theapp->GetDoubleBuffer()); // don't erase if double buffering
    }
} 

/////////////////////////////////////////////////////////////////////////////
void CGoView::SetScaleToFit(int nMinScale)
{
    CGoDocument* pDoc = GetDocument() ;  
    
    m_logPixelsPerUnit = pDoc->GetUnitSize() ;
    //The document and lines sizes are cx*units and cy*units
    CSize sizeDoc =  pDoc->GetMinLayoutSize() ;

    CClientApp* theapp = (CClientApp*) AfxGetApp();
    CSize szRes = theapp->GetPixelsPerCM();

    CRect rect;
    GetClientRect(&rect); //with scroll bars
    GetWindowRect(&rect); //without scroll bars
    CSize sizeView(rect.right-rect.left, rect.bottom-rect.top);

    int xScale = ((sizeView.cx / szRes.cx) * m_logPixelsPerUnit * 100)  / sizeDoc.cx;
    int yScale = ((sizeView.cy / szRes.cy) * m_logPixelsPerUnit * 100)  / sizeDoc.cy;
    
    int nScale = min(xScale, yScale);  // get the smaller of the two

    // special case empty document - go to scale 100.
    if (pDoc->IsEmpty()) nScale = 100;
    
    ScrollToPosition(CPoint(0,0));  // maybe this logic should be in SetScale... 

    SetScale(max(nScale, nMinScale));  // but don't go below minimum

}

/////////////////////////////////////////////////////////////////////////////
void CGoView::SetScaleToShowWholeDoc()
{
    CGoDocument* pDoc = GetDocument() ;  
    
    m_logPixelsPerUnit = pDoc->GetUnitSize() ;
    //The document and lines sizes are cx*units and cy*units
    CSize sizeDoc =  pDoc->GetDocumentSize();

    CRect rect(0,0,sizeDoc.cx,-sizeDoc.cy);
    ZoomToRect(&rect);

}


/////////////////////////////////////////////////////////////////////////////
// Birds Eye View Mode

void CGoView::DoBirdsEyeView(BOOL bScaleToFit)
{
    if (m_pBirdsEyeGoRect) return;  // don't allow Bird's Eye View to start twice

    m_ptPreBirdsEyeScrollPos = GetScrollPosition( );    // in DP

    {
        CClientDC dc(this);
        OnPrepareDC(&dc);
    
        // Get the view size in device points.

        GetClientRect(&m_rectPreBirdsEye);
        m_rectBirdsEye = m_rectPreBirdsEye; // save a copy (for XOR mouse tracking)

        // Convert device points (view) to logical points (viewport on the document).

        dc.DPtoLP(&m_rectPreBirdsEye);
    }  // deallocate dc

    m_nScalePreBirdsEye = GetScale();
    m_bXorRectBirdsEye = FALSE;     // have not drawn an XOR rect yet

    // Scale view so all can be seen
    if (bScaleToFit) SetScaleToFit();

    ASSERT (!m_pBirdsEyeGoRect);
    // allocate a rectangle to stick into the view
    m_pBirdsEyeGoRect = new CGoRectangle (CPoint (0,0), CSize(100,100));
    m_pBirdsEyeGoRect->SetStockBrush(HOLLOW_BRUSH); // just the outline
    m_pBirdsEyeGoRect->SetPenStyle(PS_DOT);
    m_pBirdsEyeGoRect->SetStockPen(GoNoStock);

    // add "you were here" rectangle to this new view
    m_pBirdsEyeGoRect->SetBoundingRect(&m_rectPreBirdsEye);
    AddObjectAtTail(m_pBirdsEyeGoRect);

    // set up the cursor
    if (m_hMagnifyCursor == NULL)
    {
#ifdef _AFXDLL
        // code borrowed from MFC Print Preview 
        HINSTANCE hInst = AfxFindResourceHandle(
            MAKEINTRESOURCE(AFX_IDC_MAGNIFY), RT_GROUP_CURSOR);
        m_hMagnifyCursor = ::LoadCursor(hInst,
            MAKEINTRESOURCE(AFX_IDC_MAGNIFY));
#else
		m_hMagnifyCursor = AfxGetApp()->LoadCursor(AFX_IDC_MAGNIFY);
#endif
    }

    // now, update the screen with the wait cursor
    // this serves to indicate something is happening, as well
    // as avoiding problems with the XOR zoom rect that might
    // get painted before the switch happens.
    {
#if (_MFC_VER > 0x0300)
        CWaitCursor cursor;  
#endif      
        UpdateWindow();
    }
    
    // Wait cursor removed at end of scope above
    ::SetCursor(m_hMagnifyCursor);
    m_pointermode = PointerModeBirdsEye;
	//+ curber add.
	g_Debug.Output("File:%s Line:%d  Set Pointer=%d\n", __FILE__, __LINE__, m_pointermode);	
	//+ end.

}

/////////////////////////////////////////////////////////////////////////////
void CGoView::EndBirdsEyeView(BOOL bReset)
{
    SetCursorToDefault();   // set it back to arrow, or whatever this application wants

    // can be called when temporary birds eye state ends, or when it
    // might have ended  (but already did elsewhere)

    delete m_pBirdsEyeGoRect;   // deleting object will remove from view
    m_pBirdsEyeGoRect  = NULL;


    // optionally reset to pre-birdseye state
    if (bReset && m_pointermode == PointerModeBirdsEye) {
        SetScale(m_nScalePreBirdsEye);
        ScrollToPosition(m_ptPreBirdsEyeScrollPos);   // DP
    }

    m_pointermode = PointerModeNone;
//+ curber add.
	g_Debug.Output("File:%s Line:%d  Set Pointer=%d\n", __FILE__, __LINE__, m_pointermode);	
//+ end.
    EndBirdsEyeViewHook();   // for end modal state notification
}

void CGoView::EndBirdsEyeViewHook()
{
    return;
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::EndBirdsEyeZoomOn(CRect* rectZoom)   
{ 
    EndBirdsEyeView();
    ZoomToRect(rectZoom);
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::ZoomToRect(CRect* rectZoom)
{
    // calc new zoom pos/scale

    CGoDocument* pDoc = GetDocument();
    m_logPixelsPerUnit = pDoc->GetUnitSize() ;

    CPoint ptTopLeft = rectZoom->TopLeft();     // save for 'scroll to' below
    rectZoom->NormalizeRect();
    CSize sizeDoc = rectZoom->Size(); // size of area to zoom to
    sizeDoc.cx = max(1, sizeDoc.cx);  //avoid divide by zero below
    sizeDoc.cy = max(1, sizeDoc.cy);

    CClientApp* theapp = (CClientApp*) AfxGetApp();
    CSize szRes = theapp->GetPixelsPerCM();

    CRect rect;
    GetClientRect(&rect);
    CSize sizeView(rect.right, rect.bottom);

    int xScale = ((sizeView.cx / szRes.cx) * m_logPixelsPerUnit * 100)  / sizeDoc.cx;
    int yScale = ((sizeView.cy / szRes.cy) * m_logPixelsPerUnit * 100)  / sizeDoc.cy;
    
    int nScale = min(xScale, yScale);  // get the smaller of the two

    SetScale(max(nScale, 5));  // but don't go below minimum

    ScrollToPoint(ptTopLeft);   // DP
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::ZoomToSelection()
{
    if (m_pSelection->IsEmpty()) return;    // no-op if no selection

    CRect rectZoom(m_pSelection->PrimarySelection()->GetBoundingRect());
    for (POSITION pos = m_pSelection->GetFirstSelectedPos(); pos != NULL; ) 
    {
        CGoObject* pObject = m_pSelection->GetNextSelected(pos);
        CRect rect = pObject->GetBoundingRect();
        if (rect.left < rectZoom.left)     rectZoom.left = rect.left;
        if (rect.right > rectZoom.right)   rectZoom.right = rect.right;
        if (rect.top > rectZoom.top)       rectZoom.top = rect.top;
        if (rect.bottom < rectZoom.bottom) rectZoom.bottom = rect.bottom;
    }
    
    ZoomToRect(&rectZoom);
}


/////////////////////////////////////////////////////////////////////////////
void CGoView::EndBirdsEyeCenterOn(CPoint ptZoom)
{
    EndBirdsEyeView();

    // reset scale to pre-birdseye state, then scroll to new position

    SetScale(m_nScalePreBirdsEye);

    // calculate center point
    CPoint ptCenter = ptZoom;
    ptCenter.x = ptCenter.x - ((m_rectPreBirdsEye.right - m_rectPreBirdsEye.left) /2);
    ptCenter.x = max(0,ptCenter.x);
    ptCenter.y = ptCenter.y - ((m_rectPreBirdsEye.bottom - m_rectPreBirdsEye.top) /2);
    ptCenter.y = min(0,ptCenter.y);

    ScrollToPoint(ptCenter);

}

/////////////////////////////////////////////////////////////////////////////
// CGoView drawing

void CGoView::OnDraw(CDC* pDC)
{
#ifdef _DEBUG
    CClientApp* theapp2 = (CClientApp*) AfxGetApp();    
    DWORD t1 = theapp2->StartTimer(_T(""),CClientApp::tflagDoDraw);
#endif
    
    CGoDocument* pDocument = GetDocument();
    pDocument->SetCurrentDrawView(this);

    // Get the invalidated rectangle of the view, or in the case
    // of printing, the clipping region of the printer dc.
    CRect rectClip;
    pDC->GetClipBox(&rectClip);
  
    // Note: CScrollView::OnPaint() will have already adjusted the
    // viewport origin before calling OnDraw(), to reflect the
    // currently scrolled position.     
     
    CClientApp* theapp = (CClientApp*) AfxGetApp();
    CPalette* pPal = theapp->GetCPalette();
    CPalette* pOldPal;
    if (pPal) 
    {
        pOldPal = pDC->SelectPalette (pPal, FALSE);
        pDC->RealizePalette();
    }
    
    CDC dc;                 //dbl  dc for Bitmap
    int nSavedBMdc = -1;    

    CDC* pDrawDC = pDC;     //dbl
    CBitmap bitmap;         //dbl
    CBitmap* pOldBitmap;    //dbl
    CPalette* pOldPalBM;    //dbl
    CRect rectDP = rectClip;
    //GetRectDP(&rectDP);   // removed 7/9/97 to fix print preview
    pDC->LPtoDP(&rectDP);   // added   7/9/97 to fix print preview

    //dbl...                                                
    // Can't double buffer if printing

    BOOL bMetafile = pDC->IsKindOf(RUNTIME_CLASS(CMetaFileDC));
    if (bMetafile) {
        // force the cliprect to be the full doc.
        rectClip.top = 0;
        rectClip.left = 0;
        CSize   sizeDoc = pDocument->GetDocumentSize();
        rectClip.right = sizeDoc.cx;
        rectClip.bottom = -sizeDoc.cy;
    }
    if (!pDC->IsPrinting() && theapp->GetDoubleBuffer() &&!bMetafile)
    {
        if (dc.CreateCompatibleDC(pDC))
        {
            int nSavedBMdc = dc.SaveDC();

            if (bitmap.CreateCompatibleBitmap(pDC, rectDP.Width(), rectDP.Height()))
            {
                OnPrepareDC(&dc, NULL);
                pDrawDC = &dc;
                if (pPal) 
                {
                    pOldPalBM = dc.SelectPalette (pPal, FALSE);
                    dc.RealizePalette();
                }
                
                //offset origin
                dc.OffsetViewportOrg(-rectDP.left, -rectDP.top);
                pOldBitmap = dc.SelectObject(&bitmap);
                dc.SetBrushOrg(rectDP.left % 8, rectDP.top % 8);
                // clip
                dc.IntersectClipRect(rectClip);
            }
        }
        
        CBrush brush;
        if (!brush.CreateSolidBrush(pDocument->GetPaperColor()))
        {
            if (nSavedBMdc != -1) dc.RestoreDC(nSavedBMdc);
            TRACE0("CGOView::OnDraw Create bg brush failed\n");
            return;
        }
        brush.UnrealizeObject();  // needed because of SetBrushOrg
        pDrawDC->FillRect(rectClip, &brush);    // fill with paper color
    }
    //..dbl

    // Now the bitmap (or view if no double buffering) is filled with the appropriate 
    // background color, giving a derived class a chance to scribble in it (e.g., grid marks).
    
#ifdef EVALKIT    
    // don't allow override of the watermark function under evaluation
    CGoView::DoDrawBackgroundDecoration(pDrawDC);    
#endif
    DoDrawBackgroundDecoration(pDrawDC);
       
    //** if (m_nGdiBatchLimit) GdiSetBatchLimit(m_nGdiBatchLimit); //** Win32 batch limit.  need to experiment.
    
    theapp->InvalidateStockCache();  // invalidate Pen/Brush cache
    int nSavedDC = pDrawDC->SaveDC();
    
    // Draw the Objects in the Document and then the Objects in the View.
    
    DoDrawDocumentObjects(pDocument, rectClip, pDrawDC);
    DoDrawViewObjects(rectClip, pDrawDC);
                                 
    pDrawDC->RestoreDC(nSavedDC);

    if (pDrawDC != pDC)
    {
        int nSavedDC = pDC->SaveDC();
        pDC->SetViewportOrg(0,0);
        pDC->SetWindowOrg(0,0);
        pDC->SetMapMode(MM_TEXT);
        dc.SetViewportOrg(0,0);
        dc.SetWindowOrg(0,0);
        dc.SetMapMode(MM_TEXT);
        pDC->BitBlt(rectDP.left, rectDP.top, rectDP.Width(), rectDP.Height(), 
                    &dc, 0, 0, SRCCOPY);
        dc.SelectObject(pOldBitmap);
        if (pPal) dc.SelectPalette (pOldPalBM, TRUE);
        pDC->RestoreDC(nSavedDC);
    }                                 
                                 
    if (pPal) pDC->SelectPalette (pOldPal, TRUE);
    if (nSavedBMdc != -1) dc.RestoreDC(nSavedBMdc);

    // repaint edit control, in case we just scribbled on it...
    if (m_pEditText) {
        m_pEditText->Invalidate();
    }

    pDocument->SetCurrentDrawView(NULL);
    
#ifdef _DEBUG
    theapp2->EndTimer(_T("OnDraw"),t1,CClientApp::tflagDoDraw);
#endif
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::DoDrawDocumentObjects(CGoDocument* pDocument, CRect rectClip, CDC* pDrawDC)
{
    for (POSITION pos = pDocument->GetFirstObjectPos(); pos != NULL; )
    {
        CGoObject* pObject = (CGoObject*) pDocument->GetNextObjectAtTop(pos);
        CRect rectNode = pObject->GetBoundingRect();

        // Skip an Object that does not intersect the View clipping rectangle.
        
        if (rectNode.top < rectClip.bottom) continue;
        if (rectNode.bottom > rectClip.top) continue;
        if (rectNode.left > rectClip.right) continue;
        if (rectNode.right < rectClip.left) continue;
        
        // Have the Object draw itself.

        pObject->DrawObject(pDrawDC);
    }
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::DoDrawBackgroundDecoration(CDC* pDC)
{
#ifdef EVALKIT
    if (!bEvaltextInit) {
        bEvaltextInit = TRUE;
        evaltext.SetVisible(TRUE);
        evaltext.SetAlignment(TextTopLeft);
       //evaltext.SetMultiline(TRUE);
        evaltext.SetLocation(50,-250);
        evaltext.SetString(_T("Evaluation Copy of GO++ from Northwoods Software"));
        evaltext.SetLineWidth(0);
        evaltext.SetWeight(FW_BOLD);
        evaltext.SetUnderline(FALSE);
        evaltext.SetItalic(FALSE);
        evaltext.SetEditable(FALSE);
        evaltext.SetFaceName(_T("Arial"));
        evaltext.SetBkMode(OPAQUE);
        evaltext.SetTextColor(RGB(211,255,211));
        evaltext.SetBkColor(RGB(255,255,255));
        evaltext.SetLineHeight(100);
    }
    evaltext.DrawObject(pDC);
#endif
  
    return;
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::DoDrawViewObjects(CRect rectClip, CDC* pDrawDC)
{
    for (POSITION pos = GetFirstObjectPos(); pos != NULL; )
    {
        CGoObject* pObject = (CGoObject*) GetNextObject(pos);
        CRect rectNode = pObject->GetBoundingRect();

        // Skip an Object that does not intersect the View clipping rectangle.
        
        if (rectNode.top < rectClip.bottom) continue;
        if (rectNode.bottom > rectClip.top) continue;
        if (rectNode.left > rectClip.right) continue;
        if (rectNode.right < rectClip.left) continue;

        pObject->DrawObject(pDrawDC);
    }
}

/////////////////////////////////////////////////////////////////////////////
LRESULT CGoView::OnDoRefresh(WPARAM wParam, LPARAM lParam)
{
    ASSERT(m_hWnd);     // Assert that the window exists.
    Invalidate(TRUE);
    return 0L;
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::OnSysColorChange()
{
    ViewHandles();    // update color of out-of-bounds area.
    GetDocument()->OnSysColorChange();  // tell document that this is happening
}

/////////////////////////////////////////////////////////////////////////////

void CGoView::OnSize(UINT nType, int cx, int cy)
{
    // Once the View has been fully initialized, give derived classes access
    // to changes in the View dimensions.

    if (m_bInitialized)
        DoSize(nType, cx, cy);
    else
        CScrollView::OnSize(nType, cx, cy);
}

void CGoView::DoSize(UINT nType, int cx, int cy)
{
    // Call the base class implementation of OnSize.

    CScrollView::OnSize(nType, cx, cy);

}

void CGoView::PopToTop()
{
    // An overridable function that allows a view specific definition of
    // what "bring me to the front" means.
    
    GetParentFrame()->BringWindowToTop();
    
}          

void CGoView::OnActivateView(BOOL bActivate, CView* pActivateView, CView* pDeactiveView)
{
    CScrollView::OnActivateView(bActivate, pActivateView, pDeactiveView);
    //  [De]Activate any selection handles
    if (bActivate)
    { 
        CGoSelection* pSel = GetSelection();
        for (POSITION pos = pSel->GetFirstSelectedPos(); pos != NULL; ) { 
            CGoObject* pObj = pSel->GetNextSelected(pos);
            pSel->ActivateHandles(pObj);
        }        
    }
    else
    { 
        CGoSelection* pSel = GetSelection();
        for (POSITION pos = pSel->GetFirstSelectedPos(); pos != NULL; ) { 
            CGoObject* pObj = pSel->GetNextSelected(pos);
            pSel->DeactivateHandles(pObj);
        }        
    }
}

/////////////////////////////////////////////////////////////////////////////
// Support for Objects owned by a view

/////////////////////////////////////////////////////////////////////////////
POSITION CGoView::GetFirstObjectPos() const
{
    return m_oblistObjects.GetHeadPosition();
}

/////////////////////////////////////////////////////////////////////////////

CGoObject* CGoView::GetNextObject(POSITION& pos) const
{
    return(CGoObject*)m_oblistObjects.GetNext(pos);  
}

/////////////////////////////////////////////////////////////////////////////

POSITION CGoView::AddObjectAtHead(CGoObject* pObject) 
{
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGoObject)));
    pObject->m_pView = this;        
    POSITION pos = m_oblistObjects.AddHead(pObject);
//    pObject->SetDocument(GetDocument());    // set child document to same as Area document
    pObject->SetUpdateNeeded(TRUE);
    return pos;
}

/////////////////////////////////////////////////////////////////////////////

POSITION CGoView::AddObjectAtTail(CGoObject* pObject) 
{
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGoObject)));
    pObject->m_pView = this;
    POSITION pos = m_oblistObjects.AddTail(pObject);
//    pObject->SetDocument(GetDocument());    // set child document to same as Area document
    pObject->SetUpdateNeeded(FALSE);            // adding on top in View plane, no need to clear area.
    return pos;                                               
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::RemoveObject(CGoObject* pObject)
{
    pObject->SetClearOnUpdate(TRUE);
    OnUpdate (NULL, Update_Object, pObject);   // only update this view
    //OnUpdate (NULL, Update_Delete, pObject);   // only update this view (this version if view objects can be selectable)

    POSITION pos;
    if (pObject->m_pParentArea == NULL)
    {
        if (pos = m_oblistObjects.Find(pObject))
            m_oblistObjects.RemoveAt(pos);
    }
    else
    {
        CGoArea* pParentArea = (CGoArea*) pObject->m_pParentArea;
        if (pos = pParentArea->m_oblistObjects.Find(pObject))
            pParentArea->m_oblistObjects.RemoveAt(pos);
        //  can't clear the m_pParentArea here, since a DeleteObject may need this.
    }

    pObject->m_pView = NULL;
}

/////////////////////////////////////////////////////////////////////////////
CGoObject* CGoView::PickInView(CClientDC* pDC, CPoint ptToCheckLP, BOOL bSelectableOnly)
{
    // Return the topmost selectable object in the View at "ptToCheckLP".
    // Return NULL if there is no object at ptToCheckLP.
    
    // ptToCheckLP is in Logical Units.

    CPoint ptToCheckDP;
    ptToCheckDP.x = ptToCheckLP.x;
    ptToCheckDP.y = ptToCheckLP.y;
    
    pDC->LPtoDP(&ptToCheckDP);  // PtInObject needs both LP and DP.

    // Iterate thru the Objects in the View.

    for (POSITION pos = m_oblistObjects.GetTailPosition(); pos != NULL; )
    {
        CGoObject* pObject =(CGoObject*) m_oblistObjects.GetPrev(pos);
        
        // Ignore an invisible Object.
        
        if (!pObject->IsVisible()) continue;
        
        // Test if the point is within the Object.

        if (!pObject->PtInObject(pDC, ptToCheckLP, ptToCheckDP)) continue;
            
        // Look for the inner-most object of an Area (visual recursion).
            
        if (pObject->IsKindOf(RUNTIME_CLASS(CGoArea)))
        {
            CGoArea* pArea = (CGoArea*) pObject;
            CGoObject* pObjectInArea = pArea->PickInArea(pDC, ptToCheckLP, bSelectableOnly);
    
            if (pObjectInArea != NULL) return pObjectInArea;
        }
        
        // Return the identified Object if it is selectable or
        // if the caller doesn't care about selectability.
        
        if (!bSelectableOnly) return pObject;
        if (pObject->IsSelectable()) return pObject;
    }
    
    // Return NULL if no Object is found.

    return NULL;
}

/////////////////////////////////////////////////////////////////////////////
// CGoView printing

BOOL CGoView::OnPreparePrinting(CPrintInfo* pInfo)
{
    // default preparation
    return DoPreparePrinting(pInfo);
}

void CGoView::OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo)
{
    // add extra initialization before printing
    // Set length of document based on printer DC
    
    m_nWidthLoMM = pDC->GetDeviceCaps(HORZSIZE) * 10;   // Millimeters * 10
    m_nHeightLoMM = pDC->GetDeviceCaps(VERTSIZE) * 10;
    
    // assume mapping mode in LOMETRIC
    
    CGoDocument* pDocument = GetDocument();
    CSize szDoc(0,0);

    // instead of simply using GetDocumentSize(), we actually compute the
    // minimum area we need to print from (0,0) to (max-x, max-y)
    
    for (POSITION pos = pDocument->GetFirstObjectPos(); pos != NULL; )
    {
        CGoObject* pObject =(CGoObject*) pDocument->GetNextObjectAtTop(pos);
        CRect rectNode = pObject->GetBoundingRect();
        if (rectNode.bottom < szDoc.cy) szDoc.cy = rectNode.bottom;
        if (rectNode.right  > szDoc.cx) szDoc.cx = rectNode.right;   
    }

    m_nPagesWide = (abs(szDoc.cx) / m_nWidthLoMM) + 1;  
    m_nPagesHigh = (abs(szDoc.cy) / m_nHeightLoMM) + 1;
    
    pInfo->SetMaxPage(m_nPagesWide * m_nPagesHigh);
    pInfo->m_nCurPage = 1;                      // Start preview at page 1 
}

void CGoView::OnPrint(CDC* pDC, CPrintInfo* pInfo)
{
    // pages print out like this...
    //
    //      1   2   3 ... m_nPagesWide
    //      4   5   6
    
        
    int x = ((pInfo->m_nCurPage - 1) % m_nPagesWide) * m_nWidthLoMM;
    int y = -(int)((pInfo->m_nCurPage - 1) / m_nPagesWide) * m_nHeightLoMM;
    CPoint pt(x,y);
    
    pDC->LPtoDP(&pt);
    pDC->SetViewportOrg(-pt.x, -pt.y);      //?? why the negative values?
    
    // do some page decoration
    
    pDC->MoveTo(x,y);       //upper left "-"
    pDC->LineTo(x+50,y);
    pDC->MoveTo(x,y);       //upper left "|"
    pDC->LineTo(x,y-50);
    
    pDC->MoveTo(x+m_nWidthLoMM,y);      //upper right "-"
    pDC->LineTo(x+m_nWidthLoMM-50,y);
    pDC->MoveTo(x+m_nWidthLoMM,y);      //upper right "|"
    pDC->LineTo(x+m_nWidthLoMM,y-50);
    
    pDC->MoveTo(x,y-m_nHeightLoMM+3);       //lower left "-"  (+3 is fudge to avoid falling
    pDC->LineTo(x+50,y-m_nHeightLoMM+3);    //                  off the bottom)
    pDC->MoveTo(x,y-m_nHeightLoMM+3);       //lower left "|"
    pDC->LineTo(x,y+50-m_nHeightLoMM+3);
    
    pDC->MoveTo(x+m_nWidthLoMM,y-m_nHeightLoMM+3);      //lower right "-"
    pDC->LineTo(x+m_nWidthLoMM-50,y-m_nHeightLoMM+3);
    pDC->MoveTo(x+m_nWidthLoMM,y-m_nHeightLoMM+3);      //lower right "|"
    pDC->LineTo(x+m_nWidthLoMM,y+50-m_nHeightLoMM+3);
    
    CString iter;
    iter.Format(_T("%d"), pInfo->m_nCurPage);    // format iteration number
    
    // set up a very small, Arial font
    LOGFONT lf;
    memset (&lf, 0, sizeof(LOGFONT));
    lf.lfHeight = 30; 
    lf.lfWeight = FW_NORMAL;
    CString sFaceName(_T("Arial"));
    _tcscpy(lf.lfFaceName, sFaceName);
    CFont font;
    font.CreateFontIndirect(&lf); 
    
    CFont* pOldFont = pDC->SelectObject(&font);
    int nOldAlign = pDC->SetTextAlign(TA_RIGHT);
    
    BOOL status = pDC->TextOut(x+m_nWidthLoMM-10, y-10, iter);
//    CString str (iter);
//    status = pDC->TextOut(x+m_nWidthLoMM-10, y-10, str);
//    status = pDC->TextOut(x+100, y-100, str);
    pDC->SetTextAlign(nOldAlign);
    pDC->SelectObject(pOldFont);    

    OnDraw(pDC);
}

void CGoView::OnEndPrinting(CDC* /*pDC*/, CPrintInfo* /*pInfo*/)
{
    // TODO: add cleanup after printing
}

/////////////////////////////////////////////////////////////////////////////
// CGoView diagnostics

#ifdef _DEBUG
void CGoView::AssertValid() const
{
    CScrollView::AssertValid();
}

void CGoView::Dump(CDumpContext& dc) const
{
    dc << _T("\n-----------Dump of View------------");
    CScrollView::Dump(dc);
    
    /* can't be here if dump is const (8-26-97)
	CClientDC cdc(this);   
    
    dc << _T("\n display size (mm) X: ") << cdc.GetDeviceCaps(HORZSIZE);
    dc << _T(" Y: ") << cdc.GetDeviceCaps(VERTSIZE);
    dc << _T("\n display size (pixels) X: ") << cdc.GetDeviceCaps(HORZRES);
    dc << _T(" Y: ") << cdc.GetDeviceCaps(VERTRES);
                         
    CRect rect;                      
    GetClientRect(&rect);
    dc << _T("\n  client rectangle: ") << rect;
    
    CSize wExt;
    wExt = cdc.GetWindowExt();
    CSize vExt;
    vExt = cdc.GetViewportExt();
    
    dc << _T("\n Window Extent: ") << wExt;
    dc << _T("\n Viewpt Extent: ") << vExt; 
	*/
    dc << _T("\n-----------Objects in View (Handles)------------");
    for (POSITION pos = GetFirstObjectPos(); pos != NULL; ) 
    {
        CGoObject* pObject =(CGoObject*) GetNextObject(pos);
        pObject->Dump(dc);  
    }


}

CGoDocument* CGoView::GetDocument() // non-debug version is inline
{
    if (m_pDocument != NULL)
        ASSERT(m_pDocument->IsKindOf(RUNTIME_CLASS(CGoDocument)));

    return(CGoDocument*) m_pDocument;
}

#endif //_DEBUG 
/////////////////////////////////////////////////////////////////////////////
//Drag and Drop Support

BOOL CGoView::DropObject(CGoView* pSourceView, CGoObject* pSourceObject, CPoint pPoint, UINT nFlags)
{
    CGoSelection* pSel = pSourceView->GetSelection();
    
    ScreenToClient(&pPoint);
    CClientDC dc(this);
    OnPrepareDC(&dc);
    dc.DPtoLP(&pPoint);
    
    for (POSITION pos = pSel->GetFirstSelectedPos(); pos != NULL; ) 
    {
        CGoObject* pCatObject = pSel->GetNextSelected(pos);
        if (pCatObject == NULL) return FALSE;
    
        // must copy root object, not a child that happens to be selected (perhaps via RedirectSelection)
        while (pCatObject->GetParent()) pCatObject = pCatObject->GetParent(); // find "root"
        
        CGoObject* pNewNode = pCatObject->Copy();           // make copy of the selection object
        
        if (!pNewNode) continue;  // it is OK for Copy() to fail.
        pNewNode->SetSpotLocation(CGoObject::spotCenter, pPoint.x, pPoint.y); // set real location for drag
        pPoint.x += 70;                                    // offset for cascade if multiple objects.
        pPoint.y -= 70;    
        CGoDocument* pDocument = GetDocument();
        pDocument->AddObjectToDocument(pNewNode);
    }
    
    // now, if this is a Move and not a Copy, delete the original selection
    
    
    
    return 0;
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoView::DropObjectAnimateDraw(CGoView* pSourceView, CGoObject* pSourceObject, CPoint pPoint) 
{
    // point is passed in screen coordinates
    ScreenToClient(&pPoint);
    CClientDC dc(this);
    OnPrepareDC(&dc);
    dc.DPtoLP(&pPoint);

    // Center the object around the point and draw it
    pSourceObject->SetSpotLocation(CGoObject::spotCenter, pPoint.x, pPoint.y);
    pSourceObject->DrawObject(&dc);
    UpdateWindow();
    
    return TRUE;    // tell caller that the display is dirty, we need a call to DOA-Clear   
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoView::DropObjectAnimateClear(CGoView* pSourceView, CGoObject* pSourceObject, CPoint pPoint)    
{
    // the caller of D_O_A_Draw above guarantees that for each call above, this
    // Clear routine will be called.  The Object will be unchanged by the caller, 
    // so its position and size can be assumed to be unchanged.
    
    // This routine needs to Invalidate the rectangle defined by the object
    // so the screen can be updated via the normal processes.
    
    CRect rect = pSourceObject->GetBoundingRect();
    CClientDC dc(this);
    OnPrepareDC(&dc);
    dc.LPtoDP(&rect);
    // the conversion to pixels may have resulted in a too-small rectangle, we
    // need to "adjust" the rectangle.  Note: these are DP coordinates.
    rect.top = rect.top - 1;        // make box 1 pixel taller
    rect.bottom = rect.bottom + 1;  // and 1 pixel lower
    rect.left = rect.left - 1;      // make box 1 pixel wider to left
    rect.right = rect.right + 1;    // and 1 pixel wider to right
                
    InvalidateRect(&rect, TRUE);    // TRUE forces clear area
    UpdateWindow();                 // force the update to happen now so the DOA_Draw can
                                    // leaves its bits "on top" of the view without
                                    // really being in the document
    return TRUE;    //?status?
    
}



/////////////////////////////////////////////////////////////////////////////
// CGoView Timer management
///////////////////////////////////////////////////////////////////////////// 

// Views or objects within a view can register a timer event.

BOOL CGoView::GoSetTimer(UINT nElapse, CGoObject* pObject)
{
    // Current implementation only allows one active timer...

    //?? maybe we could use the address of the object for the timer id

    m_pTimerObj = pObject;
    if (m_nTimerEventId == 0) m_nTimerEventId = GetNewControlID();
    m_nTimerId = SetTimer (m_nTimerEventId, nElapse, NULL);
    return (m_nTimerId != 0);
}

BOOL CGoView::GoCancelTimer(CGoObject* pObject)
{
    //** support for view-only timers needs work...
    m_pTimerObj = NULL;

    if (!::IsWindow(m_hWnd)) return FALSE;
    BOOL status = FALSE;
    if (m_nTimerId) status = KillTimer(m_nTimerId);
    m_nTimerId = 0;
    return status;
}

void CGoView::OnTimer(UINT nIDEvent) 
{
    BOOL bContinue = FALSE;
    if (m_pTimerObj) {
        // deliver timer event to object.
        bContinue = m_pTimerObj->DoTimer(this);
    }
    else
    {
        // or to the view...
        bContinue = DoTimer();  // call view default
    }
    if (!bContinue) GoCancelTimer(m_pTimerObj);

    //?? should we also do this...
    //CScrollView::OnTimer(nIDEvent);
}

BOOL CGoView::DoTimer()
{
    return FALSE;
}

/////////////////////////////////////////////////////////////////////////////
// CGoView Selection management
///////////////////////////////////////////////////////////////////////////// 

CGoSelection* CGoView::GetSelection() const 
{
    return m_pSelection;
}

/////////////////////////////////////////////////////////////////////////////
CGoObject* CGoView::DoPickInDocument(CClientDC* pDC, CPoint ptToCheckLP, BOOL bSelectableOnly)
{
    return GetDocument()->PickInDocument(pDC, ptToCheckLP, bSelectableOnly);
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::DoSelectionInBox (CRect* rect)                                              
{    
    // The default DoSelectionInBox only selects Objects at the Document level
    // (not those within Areas) and only if the are contained completely within 
    // the box. 
    
#ifdef _DEBUG
    CClientApp* theapp =(CClientApp*)AfxGetApp();    
    DWORD t1 = theapp->StartTimer(_T(""),CClientApp::tflagDoSelectionInBox);
#endif

    CGoDocument* pDocument = GetDocument();
    for (POSITION pos = pDocument->GetFirstObjectPos(); pos != NULL; )
    {
        CGoObject* pObject = pDocument->GetNextObjectAtTop(pos);   
        BOOL bSelectableChildren = FALSE;
        if (pObject->IsKindOf(RUNTIME_CLASS(CGoArea)))
        {
            bSelectableChildren = ((CGoArea*)pObject)->GetGrabChildSelection();
        }
        if ((!pObject->IsVisible()) || (!pObject->IsSelectable() && !bSelectableChildren)) continue;
        if (pObject->IsKindOf(RUNTIME_CLASS(CGoHandle))) continue; // skip handles
        CRect rectNode = pObject->GetBoundingRect();
        // if rectangles to not touch, continue with next object
        
        if ((rectNode.top < rect->top) &&
            (rectNode.bottom > rect->bottom) &&
            (rectNode.left > rect->left) &&
            (rectNode.right < rect->right)) m_pSelection->ExtendSelection(pObject);
    }

#ifdef _DEBUG
    theapp->EndTimer(_T("DoSelectionInBox"),t1,CClientApp::tflagDoSelectionInBox);
#endif
       
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::ClearSelection()
{
    m_pSelection->ClearSelection();
}

void CGoView::RestoreSelectionHandles()
{ 
    // Only restore handles when count goes to zero

    m_nClearHandleCount--; 
    if (m_nClearHandleCount == 0) 
        GetDocument()->UpdateAllViews(NULL, Update_RestoreSelectionHandles, NULL);
}


void CGoView::ClearSelectionHandles()
{
    // only call to supress handles on the first call

    if (m_nClearHandleCount == 0) 
        GetDocument()->UpdateAllViews(NULL, Update_ClearSelectionHandles, NULL);
    m_nClearHandleCount++;
    
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::SetValidPorts()
{

// A "Link" has just been started by the user, we must set the ValidLink
// state for each port in the document.  This is done once to avoid lots of
// calls to ValidLink.  Then, PickNearestPort can simply ask each port if
// it is a valid port to connect to.

// this loop looks through the object list in the document.  

    CGoDocument* pDocument = GetDocument();
    for (POSITION pos = pDocument->GetFirstObjectPos(); pos != NULL; )
    {
        CGoObject* pObject =(CGoObject*) pDocument->GetNextObject(pos);
        if (pObject->IsKindOf(RUNTIME_CLASS(CGoPort)))
        {
            CGoPort* pPort =(CGoPort*)pObject;
            pPort->SetValidLink(ValidLink(m_pTempPortMD, pPort));  //  valid from here to there?
        }   
        
    }
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::SetValidPorts2()
{

// A "Link" has just been started by the user, we must set the ValidLink
// state for each port in the document.  This is done once to avoid lots of
// calls to ValidLink.  Then, PickNearestPort can simply ask each port if
// it is a valid port to connect to.

// this loop looks through the object list in the document.  

    CGoDocument* pDocument = GetDocument();
    for (POSITION pos = pDocument->GetFirstObjectPos(); pos != NULL; )
    {
        CGoObject* pObject =(CGoObject*) pDocument->GetNextObject(pos);
        if (pObject->IsKindOf(RUNTIME_CLASS(CGoPort)))
        {
            CGoPort* pPort =(CGoPort*)pObject;
            pPort->SetValidLink(ValidLink(pPort, m_pTempPortMD));  //  valid from here to there?
        }   
        
    }
}

/////////////////////////////////////////////////////////////////////////////
CGoPort* CGoView::PickNearestPort(CClientDC* pDC, CPoint pPoint, int nGravity)
{

// returns the nearest Port, if any port is within the tolerance.

    int grav = nGravity;
    if (grav == -1)    // if -1, then default to application value
    {
        CClientApp* theapp =(CClientApp*)AfxGetApp();
        grav = theapp->GetPortGravity();  
    }

// pPoint is in Logical Units
    
    CGoDocument* pDocument = GetDocument();
    double smallestDist = (double)(grav);
    CGoPort* pClosestPort = NULL;

// this loop looks through the object list in the document.  

    for (POSITION pos = pDocument->GetFirstObjectPos(); pos != NULL; )
    {
        CGoObject* pObject =(CGoObject*) pDocument->GetNextObject(pos);
        if (pObject->IsKindOf(RUNTIME_CLASS(CGoPort)))
            {
            CGoPort* pPort =(CGoPort*)pObject;
            if (pPort->IsValidLink())  // must be valid from here to there...
            {
                CPoint toPoint = pPort->GetToLinkPoint();   // get the spot an 'to' Link connects to
                // now, calculate the distance from the mouse point the this port's point
                double xPart =  pPoint.x - toPoint.x;
                double yPart =  pPoint.y - toPoint.y;
                xPart = xPart * xPart;
                yPart = yPart * yPart;
                double dist = sqrt(xPart + yPart);
                if (dist <= smallestDist) {
                    smallestDist = dist;
                    pClosestPort = pPort;
                }
            }   
        }
    }

// pClosestPort will still be NULL if no distance smaller the tolerance was found

return pClosestPort;
}

/////////////////////////////////////////////////////////////////////////////

CGoHandle* CGoView::SelectedHandleTest(CClientDC* pDC, CPoint pPoint)
{
    // Handles are objects in the View, so the View-specific Pick-At is called.

    // pPoint is logical coordinates

    CGoHandle* pHandle = NULL;      // return NULL if the object is not a Handle
    
//    if (m_pSelection->IsEmpty())    // Optimization - can't be a handle if there is no selection
//        return pHandle;

    CGoObject* pObject = PickInView(pDC, pPoint, TRUE);  // TRUE = selectable objects only
    
    // if the object is a Handle object, then return a pointer to it
    if (pObject && pObject->IsKindOf(RUNTIME_CLASS(CGoHandle)))
        pHandle = (CGoHandle*) pObject;

    return pHandle;
}

/////////////////////////////////////////////////////////////////////////////

CGoPort* CGoView::PortTest(CClientDC* pDC, CPoint pPoint)
{
    // pPoint is logical coordinates

    CGoPort* pPort = NULL;      // return NULL if the object is not a Port
    
    CGoObject* pObject = DoPickInDocument(pDC, pPoint, FALSE); // FALSE = pick anything
    
    // if the object is a Port object, then return a pointer to it
    if (pObject && pObject->IsKindOf(RUNTIME_CLASS(CGoPort)))
        pPort = (CGoPort*) pObject;

    return pPort;
}

void CGoView::ScrollToPoint(CPoint pointLP)
{
    if (m_nMapMode == MM_TEXT)    // if text mode, we need to convert LP to DP
    {
        DocToClient(pointLP);
#if (_MFC_VER > 0x0300)     
        pointLP += GetDeviceScrollPosition(); // offset by current scroll amount
#else
        CPoint ptDSP = GetDeviceScrollPosition();
        pointLP.x += ptDSP.x;
        pointLP.y += ptDSP.y;
#endif      
    }

    ScrollToPosition(pointLP);
}


void CGoView::ScrollToObject(CGoObject* pObject)
{
    // Typically called when an object has been selected to make it visible

    // if the object is entirely visible, do nothing.

    // if the view is larger than the object, but the object
    // is not entire visible, scroll to it, and preferably only
    // scroll vertically or horizontally if possible.

    ASSERT(pObject);

    CRect rect;
    GetClientRectLP(&rect);           // find client window
    CPoint ptCur = rect.TopLeft();
    CSize szMax;
    szMax.cx = rect.right - rect.left;
    szMax.cy = rect.bottom - rect.top;

    rect = pObject->GetBoundingRect(); // re-use rectangle for object

    int yScrollTop = 0;
    int yScrollBot = 0;
    int yScrollAmt = 0;
    
    int xyExtra = 35;

    yScrollTop = rect.top - ptCur.y;    // if negative, object is below top of view
    yScrollBot = rect.bottom - (ptCur.y + szMax.cy);  // if negative, falls off bottom

    if (yScrollTop > 0 || yScrollBot < 0) {  // nothing to do?
        // check for off the top
        if (yScrollTop > 0) yScrollAmt = yScrollTop + xyExtra; // amount to scroll plus a little...
        // check for off the bottom
        if (yScrollBot < 0 && yScrollAmt == 0) {
            yScrollAmt = yScrollBot - xyExtra;
            if (yScrollTop > yScrollAmt) yScrollAmt = yScrollTop + xyExtra;    // oops, can't scroll off top.
        }
    }
    int xScrollLeft = 0;
    int xScrollRight = 0;
    int xScrollAmt = 0;

    xScrollLeft = -(rect.left - ptCur.x);    // if negative, object is below Left of view
    xScrollRight = -(rect.right - (ptCur.x + szMax.cx));  // if negative, falls off right

    if (xScrollLeft > 0 || xScrollRight < 0) {   // nothing to do?
        // check for off the Left
        if (xScrollLeft > 0) xScrollAmt = xScrollLeft + xyExtra; // amount to scroll plus a little...
        // check for off the right
        if (xScrollRight < 0 && xScrollAmt == 0) {
            xScrollAmt = xScrollRight - xyExtra;
            if (xScrollLeft > xScrollAmt) xScrollAmt = xScrollLeft + xyExtra;    // oops, can't scroll off Left.
        }
    }

    if (yScrollAmt == 0 && xScrollAmt == 0) return;

    ptCur.y += yScrollAmt;
    ptCur.x -= xScrollAmt;

    if (m_nMapMode == MM_TEXT)    // if text mode, we need to convert LP to DP
    {
        DocToClient(ptCur);
#if (_MFC_VER > 0x0300)     
        ptCur += GetDeviceScrollPosition(); // offset by current scroll amount
#else
        CPoint ptDSP = GetDeviceScrollPosition();
        ptCur.x += ptDSP.x;
        ptCur.y += ptDSP.y;
#endif      
    }

    ScrollToPosition(ptCur);
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::AutoScroll(CPoint pointDP)
{

    // This scrolling code was stolen from OLEDROP2.CPP: COleDropTarget::OnDragScroll

    CPoint point = pointDP;

    // get client rectangle of destination window
    CRect rectClient;
    GetClientRect(&rectClient);
    CRect rect = rectClient;

    // hit-test against inset region
    UINT nTimerID = MAKEWORD(-1, -1);
    rect.InflateRect(-nScrollInset, -nScrollInset);
//  CSplitterWnd* pSplitter = NULL;
    if (rectClient.PtInRect(point) && !rect.PtInRect(point))
    {
        // determine which way to scroll along both X & Y axis
        if (point.x < rect.left)
            nTimerID = MAKEWORD(SB_LINEUP, HIBYTE(nTimerID));
        else if (point.x >= rect.right)
            nTimerID = MAKEWORD(SB_LINEDOWN, HIBYTE(nTimerID));
        if (point.y < rect.top)
            nTimerID = MAKEWORD(LOBYTE(nTimerID), SB_LINEUP);
        else if (point.y >= rect.bottom)
            nTimerID = MAKEWORD(LOBYTE(nTimerID), SB_LINEDOWN);
        ASSERT(nTimerID != MAKEWORD(-1, -1));

        // check for valid scroll first
//      pSplitter = CView::GetParentSplitter(pView, FALSE);
        BOOL bEnableScroll = FALSE;
//      if (pSplitter != NULL)
//          bEnableScroll = pSplitter->DoScroll(pView, nTimerID, FALSE);
//      else
//          bEnableScroll = pView->OnScroll(nTimerID, 0, FALSE);
            bEnableScroll = OnScroll(nTimerID, 0, FALSE);
        if (!bEnableScroll)
            nTimerID = MAKEWORD(-1, -1);
    }

/*
    if (nTimerID == MAKEWORD(-1, -1))
    {
        if (m_nTimerID != MAKEWORD(-1, -1))
        {
            // send fake OnDragEnter when transition from scroll->normal
            COleDataObject dataObject;
            dataObject.Attach(m_lpDataObject, FALSE);
            OnDragEnter(pWnd, &dataObject, dwKeyState, point);
            m_nTimerID = MAKEWORD(-1, -1);
        }
        return FALSE;
    }
*/
    // save tick count when timer ID changes
    DWORD dwTick = GetTickCount();
    if (nTimerID != m_nTimerID)
    {
        m_dwLastTick = dwTick;
        m_nScrollDelay = nScrollDelay;
    }

    // scroll if necessary
    if (dwTick - m_dwLastTick > (DWORD)m_nScrollDelay)
    {
//      if (pSplitter != NULL)
//          pSplitter->DoScroll(pView, nTimerID, TRUE);
//      else
//          pView->OnScroll(nTimerID, 0, TRUE);
        OnScroll(nTimerID, 0, TRUE);
        m_dwLastTick = dwTick;
        m_nScrollDelay = 10; //curber modify. nScrollInterval -> 10;
		//+ curber add.
		g_Debug.Output("m_nScrollDelay=%d\n",m_nScrollDelay);	
		//+ end.

    }

/*
    if (m_nTimerID == MAKEWORD(-1, -1))
    {
        // send fake OnDragLeave when transitioning from normal->scroll
        OnDragLeave(pWnd);
    }
*/
    m_nTimerID = nTimerID;
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::DoMoveSelection(CClientDC* pDC, CPoint pointDP, CPoint pointLP, int nEvent,
                                    BOOL bAutoScroll /* = TRUE */)
{
    // DoMoveSelection is the overridable function called by DoMouseMove and DoLButtonUp
    // when a drag of a selection is in progress.  The default action is provided by
    // MoveSelection().
    CSize offset = pointLP - m_pCurrentObject->GetTopLeft();    // current offset
    offset = offset - m_offsetMove;                             // desired offset
    
    // Check to see if Autoscroll is required...
    
    if (bAutoScroll)
        AutoScroll(pointDP);
    
    // now, if the object hasn't moved off the edge of the document, move it.
    //** note that this operation is based on the object that the mouse went down
    //** on and doesn't account for other objects that are in the selection.
    //
    CSize sizeDoc = GetDocument()->GetDocumentSize();   
    if ((pointLP.x > 0) && (pointLP.y < 0) &&                   // if not off left or top
        (pointLP.x < sizeDoc.cx) && (abs(pointLP.y) < sizeDoc.cy))   // or off right or bottom
    {
        MoveSelection(offset, pointLP, nEvent);
    }
    else if (nEvent == WM_LBUTTONUP)
    {
        // oops, button up and the cursor is outside of the view
        // must "warp" the logical position back into the view
        // so the MoveSelection can be called one last time. This is
        // the only way GridView can "snap" at the end of a move, for example.
        
        if (pointLP.x < 0) pointLP.x = 15;  // off the left
        if (pointLP.y > 0) pointLP.y = -15; // off the top
        if (pointLP.x > sizeDoc.cx) pointLP.x = sizeDoc.cx - 15;        // off the right
        if (abs(pointLP.y) > sizeDoc.cy) pointLP.y = - sizeDoc.cy + 15; // off the bottom
        MoveSelection(offset, pointLP, nEvent);
    }
} 

/////////////////////////////////////////////////////////////////////////////
void CGoView::MoveSelection(CSize sizeOffset, CPoint pointLP, int nEvent)
{
    // pointLP and nEvent aren't used here, but are provided for overrides.

    for (POSITION pos = m_pSelection->GetFirstSelectedPos(); pos != NULL; ) 
    {
        CGoObject* pObject = m_pSelection->GetNextSelected(pos);
        if (pObject->IsDraggable()) //** need:  && pObject->ParentIsNotSelected() here
            pObject->SetLocationOffset(pObject->GetTopLeft(), sizeOffset);
    }
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::DoDragSelection(CClientDC* pDC, CPoint pointDP, CPoint pointLP, int nEvent)
{
    // DoDragSelection is not used directly by CGoView, but is provided to allow
    // "Copy selection to here" function, either within a window or across
    // view boundaries.
    
    if (nEvent == WM_LBUTTONUP)
    {
        DoDropSelection(pDC, pointDP, pointLP, WM_MOUSEMOVE);
        return;
    }

    //  usually called from MouseMove Code

    // if this is the first mouse move of a new drag, we need to set the size for the
    // object to be animated in the destination
    if (m_bFirstMouseMove)
    {
        CGoSelection* pSel = GetSelection();
        CGoObject* pSourceObject = pSel->PrimarySelection();
        CSize sz = pSourceObject->GetSize();
        m_pDragObject->SetSize(sz); 
        m_bFirstMouseMove = FALSE;  // next call to MouseMove will be not be the first for this operation
    }

    CPoint point (pointDP);
    ClientToScreen(&point);
    CWnd* pWin = WindowFromPoint(point);
    int cursor = CGoAppMixIn::CURSOR_NODROP; // assume nodrop

    if (m_bDirtyDropView) 
        m_pViewDirty->DropObjectAnimateClear(this, m_pDragObject, m_PtDirty);
    m_bDirtyDropView = FALSE;
    
    if (pWin->IsKindOf(RUNTIME_CLASS(CGoView)))                      
    {
        CGoView* pView =(CGoView*) pWin;
        CGoSelection* pSel = GetSelection();
        CGoObject* pSourceObject = pSel->PrimarySelection();
        if (pView->DropObjectAllowed(this, pSourceObject, point))  // Let View decide whether a drop is legal
        {
            cursor = CGoAppMixIn::CURSOR_ICON;
            if (m_bDirtyDropView = pView->DropObjectAnimateDraw(this, m_pDragObject, point))
            {
                cursor = CGoAppMixIn::CURSOR_ARROW; // normal cursor
                m_pViewDirty = pView;
                m_PtDirty = point;
            }
        }
    }
    
    if (cursor == CGoAppMixIn::CURSOR_ARROW) {
        SetCursorToDefault();   // set it back to arrow, or whatever this application wants
    }
    else {    
        ((CClientApp*)AfxGetApp())->SetCursor(cursor);  
    }
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::DoDropSelection(CClientDC* pDC, CPoint pointDP, CPoint pointLP, int nEvent) 
{
//  usually called from ButtonUp Code

    if (m_bDirtyDropView) 
        m_pViewDirty->DropObjectAnimateClear(this, m_pDragObject, m_PtDirty);
    m_bDirtyDropView = FALSE;
    
    CPoint point (pointDP);
    ClientToScreen(&point);
    CWnd* pWin = WindowFromPoint(point);
    if (pWin->IsKindOf(RUNTIME_CLASS(CGoView)))                      
    {
        CGoView* pView =(CGoView*) pWin;
        CGoSelection* pSel = GetSelection();
        CGoObject* pSourceObject = pSel->PrimarySelection();
        if (pView->DropObjectAllowed(this, pSourceObject, point))
            pView->DropObject(this, pSourceObject, point, m_nLButtonDownFlags);
    }
    else
    {
        DropFail(); 
    }
}


/////////////////////////////////////////////////////////////////////////////////
void CGoView::DropFail() 
{
    MessageBeep(MB_ICONASTERISK);   // try MB_ICONASTERISK in place of -1..
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::GeometryUpdatedSelection()
{                                       
    // The GeometryUpdated Hook on CGoObject allows higher level override classes
    // to detect the end of a drag or resize without trapping GeometryChange;
    
    for (POSITION pos = m_pSelection->GetFirstSelectedPos(); pos != NULL; ) {
        CGoObject* pObject = m_pSelection->GetNextSelected(pos);
        pObject->GeometryUpdated(); 
    }
}

/////////////////////////////////////////////////////////////////////////////

void CGoView::HandleResizing(CClientDC* pDC, CPoint pPoint, int nEvent)
{
    // Arguments:
    //
    //      nEvent: WM_LBUTTONDOWN, WM_LBUTTONUP or WM_MOUSEMOVE
    //
    // Implicit Inputs:
    //
    //      m_pCurrentObject
    //
    //      m_handlesHit:  TopLeft, TopMiddle, TopRight, SideRight, 
    //           BottomRight, BottomMiddle, BottomLeft, SideLeft

    if ((m_pCurrentObject == NULL) || (!m_pCurrentObject->IsResizable())) return; 
    
    // Initialize XOR rectangle if first time through...
    if (nEvent == WM_LBUTTONDOWN) m_rectXOR = m_pCurrentObject->GetBoundingRect();
                                  
    // Initialize a rectangle...
    CRect beforeRect;
    beforeRect.CopyRect(m_rectXOR);

    // The object's HandleResizing(...) will return TRUE if it has updated m_rectXOR and
    // would like the view to handle drawing the XOR'd rectangle.  If the Object is handling
    // whatever screen updating is necessary, it returns FALSE and no action is taken here.

    if (m_pCurrentObject->HandleResizing(pDC, this, &m_rectXOR, pPoint, m_handlesHit, nEvent))
    {
        if (nEvent != WM_LBUTTONDOWN)
            DrawXorRect(pDC, &beforeRect);  // erase the old ghost
        if (nEvent != WM_LBUTTONUP)
            DrawXorRect(pDC, &m_rectXOR);   // draw the new ghost
    }
    else UpdateWindow();    // assume object took some action that requires an update
}   

/////////////////////////////////////////////////////////////////////////////
// CGoView Drawing Routines

void CGoView::DrawXorRect(CClientDC* pDC, CRect* pRect)
{   
    POINT poly[5];
    CPen penGhost;
    penGhost.CreatePen(PS_SOLID, 1, RGB(128, 128, 128));    // grey ghost
    //penGhost.CreateStockObject(BLACK_PEN);  // why doesn't black work?
    CPen* pOldPen = pDC->SelectObject(&penGhost);           // save old pen
    int oldROP = pDC->SetROP2(R2_XORPEN);
    poly[0].x = pRect->left;
    poly[0].y = pRect->top;
    poly[1].x = pRect->right;
    poly[1].y = pRect->top;
    poly[2].x = pRect->right;
    poly[2].y = pRect->bottom;
    poly[3].x = pRect->left;
    poly[3].y = pRect->bottom;
    poly[4].x = pRect->left;
    poly[4].y = pRect->top;
    //TRACE("DRAWXORRECT: Point = %d,%d; Size = %d,%d\n",
    //      pRect->left, pRect->top, pRect->right - pRect->left, pRect->bottom - pRect->top);
    pDC->Polyline(poly, 5);
    pDC->SetROP2(oldROP);
    pDC->SelectObject(pOldPen); 
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::DrawXorBox(CClientDC* pDC, CPoint pt1, CPoint pt2, CRect* pRectAspect)
{
    // pt1 and pt2 and aspectRect are in LP

    CRect rect;
    if (pRectAspect) {
        // adjust pt2 based on aspect ratio of input rectangle
        rect.CopyRect(pRectAspect);
        rect.NormalizeRect();
        CSize size = rect.Size();
        if (size.cy == 0) size.cy = 1;  // avoid div by zero (would require 0 size view)
        double aspect = (double)size.cx / size.cy;
        double xFlip = 1.0;
        if (pt2.x > pt1.x) xFlip=-1.0;
        if (pt2.y > pt1.y) {
            pt2.y = long(pt1.y - (xFlip*((pt2.x - pt1.x)) / aspect));
        }
        else
        {
            pt2.y = long(pt1.y + (xFlip*((pt2.x - pt1.x)) / aspect));
        }
        
    }
    
    // re-use rect here
    rect.left =  min(pt1.x, pt2.x);
    rect.right = max(pt1.x, pt2.x);
    rect.top =   max(pt1.y, pt2.y);
    rect.bottom =  min(pt1.y, pt2.y);
    DrawXorRect(pDC, &rect); 

    m_rectBirdsEye = rect;  // not a wonderful way to doo this, but we need this rect
                            // at the end of a birds eye drag
}

CGoLink* CGoView::NewLink(CGoPort* pFrom, CGoPort* pTo)
{
    
    CGoLink* pLink = new CGoLink(pFrom, pTo);
    
    CGoDocument* pDocument = GetDocument();
    pDocument->AddObjectToDocument(pLink);
    return pLink;
} 

void CGoView::NoNewLink(CGoPort* pFrom, CGoPort* pInvalidTo)
{
    return; // hook for derived class to know a link creation has ended without a "to" port.                                      
}

BOOL CGoView::StartNewLink(CGoPort* pPort, CPoint pointLP)
{
    if (!pPort->GetUserCreatedLinks()) return FALSE;        // return if this port is "off"
    BOOL bValidSrc = ValidSourcePort((CGoPort*)pPort);      // true if valid source
    BOOL bValidDst = ValidDestinationPort((CGoPort*)pPort); // true if valid destination
    if (bValidSrc || bValidDst) 
    {
        SetCapture();
        m_pTempPortMD = pPort;                                      // Port from mouse down pt
        m_pTempPortMM = new CGoPort(pointLP, -1, PSNone, PSNone);   // will track moving mouse               

        if (bValidSrc) {
            m_pointermode = PointerModeCreateLink;
		//+ curber add.
			g_Debug.Output("File:%s Line:%d  Set Pointer=%d\n", __FILE__, __LINE__, m_pointermode);	
		//+ end.
            m_pTempLink = new CGoLink(m_pTempPortMD, m_pTempPortMM); // link between the two ports
            SetValidPorts();                                // set up the cached values of ValidLink() calls...
        }
        else {
            m_pointermode = PointerModeCreateLinkFrom;
		//+ curber add.
			g_Debug.Output("File:%s Line:%d  Set Pointer=%d\n", __FILE__, __LINE__, m_pointermode);	
		//+ end.
            m_pTempLink = new CGoLink(m_pTempPortMM, m_pTempPortMD);      // link between the two ports
            SetValidPorts2();                               // set up the cached values of ValidLink() calls...
        }
        AddObjectAtTail(m_pTempLink);
        m_pLastSnapToPort = NULL;                       // haven't snapped to port yet
    }
    return (bValidSrc || bValidDst);
}
/////////////////////////////////////////////////////////////////////////////
// Helpers for text editing...

//  This override allows us to intercept accelerators which should go to
//  the in-place text edit field
BOOL CGoView::OnCmdMsg(UINT nID, int nCode, void* pExtra,
        AFX_CMDHANDLERINFO* pHandlerInfo)
{    
    if (m_pEditText && (pHandlerInfo == NULL) && (nCode == CN_COMMAND))
    {
        switch (nID)
        {
            case ID_EDIT_COPY:
                m_pEditText->Copy();    
                return TRUE;
                break;
                
            case ID_EDIT_CUT:
                m_pEditText->Cut();    
                return TRUE;
                break;
                
            case ID_EDIT_PASTE:
                m_pEditText->Paste();    
                return TRUE;
                break;
                
            case ID_EDIT_CLEAR:
                {
                //  If there is a selection, delete it; 
                //  else delete the character to the right of the text cursor

                int start, end;
                m_pEditText->GetSel(start, end);

                if (end == start)
                    m_pEditText->SetSel(start, end+1);
                
                m_pEditText->Clear();
                return TRUE;
                }               
                break;
                
            case ID_EDIT_UNDO:
                m_pEditText->Undo();    
                return TRUE;
                break;
                
            default:
                break;
        }
    }
    return CScrollView::OnCmdMsg(nID, nCode, pExtra, pHandlerInfo);
}

afx_msg void CGoView::OnEnUpdate()
{
    if (m_pEditText) m_pEditText->OnEnUpdate();
}

//----------------------------------------

void CGoView::SetEditControl(CGoTextEdit* pEdit) 
{
    m_pEditText = pEdit;
    if (!pEdit) {
    // if the text edit control is being set to NULL, we must abort any operation
    // that might be able to take place in the LButtonDown code.
        m_bAbortInputAction = TRUE;
    }
} 
     
/////////////////////////////////////////////////////////////////////////////
void CGoView::DoEndEdit()
{
    if (m_pEditText)
    {
        CGoText* pText = m_pEditText->GetTextObject();
        ASSERT(pText);
        pText->DoEndEdit(this);
        m_pEditText = NULL;  // redundant, but just to be safe
    }
}

/////////////////////////////////////////////////////////////////////////////
// GoControl Hooks

int CGoView::GetNewControlID()
{
    int val = m_nNewControlID;
    m_nNewControlID++;
    return val;
}

void CGoView::SetBaseControlID(int nBase)
{
    m_nNewControlID = nBase;
}


void CGoView::GetRectDP(CRect* pRect)
{
    // a routine that returns the DP of the LP rectangle passed in
    
    CClientDC dc(this);
    OnPrepareDC(&dc);
    dc.LPtoDP(pRect);
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::GetClientRectLPZero(CRect* pRect)
{
    GetClientRectLP(pRect);
    
    // Convert the CRect back to the view.
    
    pRect->right = pRect->right - pRect->left;
    pRect->left = 0;
    pRect->bottom = pRect->bottom - pRect->top;
    pRect->top = 0;
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::GetClientRectLP(CRect* pRect)
{
    // Return the view (CWnd) size in logical points.
    // Get the view size in device points.

    GetClientRect(pRect);

    // Convert device points (view) to logical points (viewport on the document).
    ClientToDoc(pRect);
}

/////////////////////////////////////////////////////////////////////////////
// CGoView message handlers
void CGoView::OnRButtonDown(UINT nFlags, CPoint point)
{
    CClientDC dc(this);
    OnPrepareDC(&dc);
    CPoint pointLP = point;
    dc.DPtoLP(&pointLP);
    m_bDirtyDropView = FALSE;   // haven't written in another View yet.
    m_bFirstMouseMove = TRUE;   // next call to MouseMove will be first for this operation
    m_nLButtonDownFlags = nFlags;   // save flags
    m_bAbortInputAction = FALSE;

    // now that we've done the customary setup, call an overridable member to do the work...
    DoRButtonDown(nFlags, point, pointLP, &dc);
}
void CGoView::DoRButtonDown(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC)
{
//+ curber add.
	g_Debug.Output("RButtonDown Pointer=%d\n",m_pointermode);	
//+ end.
	
	
    CGoObject* pObject = DoPickInDocument(pDC, pointLP, TRUE); // TRUE = pick selectable object	
    if (pObject != NULL) 
    {
		//-BOOL bSelected = m_pSelection->IsInSelection(pObject);
		//-if(bSelected){
			// Èç¹ûÊó±ê×ó¼üÑ¹ÏÂ¹â±ê´¦ÊÇÒ»¸öPort,ÄÇÃ´ÈÏÎªÓÃ»§Ïë´´Á¢Ò»¸öCGoLink¡£
			CGoPort* pPort = PortTest(pDC, pointLP);   
			if (pPort != NULL){
				//µ¯³öËùÓÐSCE¶ÔÏóÔªËØÃûList
				pPort->DoRButtonDown(nFlags, pointDP, pointLP, pDC, this);
				//+ curber add.
					g_Debug.Output("Port RButtonDown! popmenu");	
				//+ end.
				return;
				//if(StartNewLink(pPort, pointLP)) return;
			}

			//Èç¹ûÊó±êÊÇ·ñÔÚÒ»¸öCGoObjectÉÏÃæ,¶øÇÒCGoObjectÊÇSelected,
			//ÄÇÃ´¾Íµ¯³öµ±Ç°CGoObjectµÄÊôÐÔ²Ëµ¥

			//ÏÂÃæµ¯³öÊôÐÔ²Ëµ¥			
			pObject->DoRButtonDown(nFlags, pointDP, pointLP, pDC, this);               			
			
			//+ curber add.
				g_Debug.Output("RButtonDown! popmenu");	
			//+ end.
		//-}
    }

     
  
	return;
}

void CGoView::OnLButtonDown(UINT nFlags, CPoint point)
{   

    // When the user presses the mouse button, she may be
    // starting a new node, or selecting or de-selecting a node.

    // CScrollView changes the viewport origin and mapping mode.
    // It's necessary to convert the point from device coordinates
    // to logical coordinates, such as are stored in the document.
    CClientDC dc(this);
    OnPrepareDC(&dc);
    CPoint pointLP = point;
    dc.DPtoLP(&pointLP);
    m_bDirtyDropView = FALSE;   // haven't written in another View yet.
    m_bFirstMouseMove = TRUE;   // next call to MouseMove will be first for this operation
    m_nLButtonDownFlags = nFlags;   // save flags
    m_bAbortInputAction = FALSE;

    // now that we've done the customary setup, call an overridable member to do the work...
    DoLButtonDown(nFlags, point, pointLP, &dc);
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::DoLButtonDown(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC)
{  
//+ curber add.
	g_Debug.Output("LButtonDown Pointer=%d\n",m_pointermode);	
//+ end.
	
    if (m_bAbortInputAction) return;    // can be set by exit edit mode action

    BOOL bControl = (nFlags & MK_CONTROL) > 0 ? TRUE : FALSE;
    BOOL bShifted = (nFlags & MK_SHIFT)   > 0 ? TRUE : FALSE;

    if (m_nClearHandleCount != 0) 
    {
        // This interlock counter should really be zero here.  The only 
        // time I've seen it wrong is when I hit a breakpoint while dragging an
        // object, but this should trace the error and fix it...
        TRACE0("CGOView: LButtonDown with count =/= 0\n");
        m_nClearHandleCount = 0;
    }       

    // Make a decision about what is to be done with this mouse down...
    
    m_pointMouseDown = pointLP; // save for potential drag
    m_pointMouseMove = pointLP; // save for potential drag
    m_nTimerID = MAKEWORD(-1, -1);  // for autoscroll

    if (m_pointermode == PointerModeBirdsEye) {

        if (m_bXorRectBirdsEye) {
            DrawXorRect(pDC, &m_rectBirdsEye);  //draw last box
            m_bXorRectBirdsEye = FALSE;         
        }
        SetCapture();
        //m_pointermode = PointerModeDragBoxBirdsEye;
        DrawXorBox(pDC, m_pointMouseDown, m_pointMouseMove, &m_rectPreBirdsEye);  //draw first box
        return;
    }  

    CGoHandle* pHandle = SelectedHandleTest(pDC, pointLP);
    
    if (pHandle != NULL)
    {   // a handle has been grabbed...
        SetCapture();
        m_handlesHit = pHandle->GetHandleType ();                                                   
        m_pCurrentObject = pHandle->GetHandleFor();     // get the object this handle is attached to

		//+ curber add. ½ûÖ¹Resize CGoCallout¡£
		if(m_pCurrentObject->IsKindOf(RUNTIME_CLASS(CGoCallout))){
			g_Debug.Output("File:%s Line:%d  Resize Callout\n", __FILE__, __LINE__);	
			return;
		}
		//+ end.

        m_pointermode = PointerModeResize;
		//+ curber add.
		g_Debug.Output("File:%s Line:%d  Set Pointer=%d\n", __FILE__, __LINE__, m_pointermode);	
		//+ end.
        ClearSelectionHandles();                // erase handles for drag
        UpdateWindow();                         // Update the windows before drawing XOR box
        HandleResizing(pDC, pointLP, WM_LBUTTONDOWN);
        return;
    }

    // something other than a handle grabbed...
    // Èç¹ûÊó±ê×ó¼üÑ¹ÏÂ¹â±ê´¦ÊÇÒ»¸öPort,ÄÇÃ´ÈÏÎªÓÃ»§Ïë´´Á¢Ò»¸öCGoLink¡£
    CGoPort* pPort = PortTest(pDC, pointLP);
    
    if (pPort != NULL)
    {
        if (StartNewLink(pPort, pointLP)) return;
    }

    m_pCurrentObject = DoPickInDocument(pDC, pointLP, TRUE); // TRUE = pick selectable object

    if (m_pCurrentObject != NULL) 
    {
        SetCapture();
        // This may be a Fake Button, check to see if the object wants Button protocol
        BOOL bButton = m_pCurrentObject->DoLButtonDown(nFlags, pointDP, pointLP, pDC, this);
        if (bButton)
        {
            m_pointermode = PointerModeButton;
		//+ curber add.
			g_Debug.Output("File:%s Line:%d  Set Pointer=%d\n", __FILE__, __LINE__, m_pointermode);	
		//+ end.
            m_bInsideButton = TRUE;
            UpdateWindow();                     // Must force the update so user sees feedback on quick clicks
        }
        else
        {
            m_pointermode = PointerModeSelection;
		//+ curber add.
			g_Debug.Output("File:%s Line:%d  Set Pointer=%d\n", __FILE__, __LINE__, m_pointermode);	
		//+ end.
        }
        return;
    }
    else
    {
        if (!bShifted) ClearSelection();   // mouse down on white space... start drag-selection box
        if (m_bAbortInputAction) return;
        UpdateWindow();     // about to draw in XOR mode, make sure handles are erased before doing this
        SetCapture();
        m_pointermode = PointerModeDragBoxSelection;
		//+ curber add.
			g_Debug.Output("File:%s Line:%d  Set Pointer=%d\n", __FILE__, __LINE__, m_pointermode);	
		//+ end.
        DrawXorBox(pDC, m_pointMouseDown, m_pointMouseMove);         //draw first box
    }
}

void CGoView::DoUncapturedMouseMove(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC)
{
    // call this handler if no object found under cursor on uncaptured mouse move
    return; // just here for override hook.
}
/////////////////////////////////////////////////////////////////////////////
void CGoView::OnMouseMove(UINT nFlags, CPoint point)
{

    CClientDC dc(this);
    // CScrollView changes the viewport origin and mapping mode.
    // It's necessary to convert the point from device coordinates
    // to logical coordinates, such as are stored in the document.
    OnPrepareDC(&dc);
    CPoint pointLP = point;
    dc.DPtoLP(&pointLP);
    // now that we've done the customary setup, call an overridable member to do the work...
			
    DoMouseMove(nFlags, point, pointLP, &dc);
}

/////////////////////////////////////////////////////////////////////////////
void CGoView::DoMouseMove(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC)
{
//+ curber add.
	g_Debug.Output("Move Pointer=%d\n",m_pointermode);	
//+ end.
    CGoDocument* pDocument = GetDocument();

    BOOL bControl = (nFlags & MK_CONTROL) > 0 ? TRUE : FALSE;
    BOOL bShifted = (nFlags & MK_SHIFT)   > 0 ? TRUE : FALSE;

    if (GetCapture() != this)
    {
        // Bird's Eye Zoom Mode takes over the screen...
        if (m_pointermode == PointerModeBirdsEye) {
            
            if (m_bXorRectBirdsEye) {
                // erase previous
                DrawXorRect(pDC, &m_rectBirdsEye);
            }

            m_bXorRectBirdsEye = TRUE;
            // calculate from center point
            CPoint ptTopLeft = pointLP;
            ptTopLeft.x = ptTopLeft.x - ((m_rectPreBirdsEye.right - m_rectPreBirdsEye.left) /2);
            ptTopLeft.x = max(0,ptTopLeft.x);
            ptTopLeft.y = ptTopLeft.y - ((m_rectPreBirdsEye.bottom - m_rectPreBirdsEye.top) /2);
            ptTopLeft.y = min(0,ptTopLeft.y);

            int w = m_rectPreBirdsEye.right - m_rectPreBirdsEye.left;
            int h = abs(m_rectPreBirdsEye.bottom - m_rectPreBirdsEye.top);
            m_rectBirdsEye.left = ptTopLeft.x;
            m_rectBirdsEye.right = ptTopLeft.x + w; 
            m_rectBirdsEye.top = ptTopLeft.y;
            m_rectBirdsEye.bottom = ptTopLeft.y - h;
            DrawXorRect(pDC, &m_rectBirdsEye);
            return;
        }          

        // if there is an object under the mouse, give it a chance to affect the cursor
        CGoObject* pObject = PickInView(pDC, pointLP, FALSE);   // check view too. FALSE = pick anything
        // check view first, don't worry about parent objects here.
        if (pObject && pObject->DoUncapturedMouseMove(nFlags, pointDP, pointLP, pDC, this))
		{
			return;	// view object (probably a resize handle) took the event.
		}
        else
        {
            pObject = DoPickInDocument(pDC, pointLP, FALSE); // FALSE = pick anything
            if (pObject) 
                while (pObject && !pObject->DoUncapturedMouseMove(nFlags, pointDP, pointLP, pDC, this)) 
                {
                    // object didn't want call, check parent
                    pObject = pObject->GetParent(); // find "root"
                }
            else 
            {
                SetCursorToDefault();   // set it back to arrow, or whatever this application wants
                DoUncapturedMouseMove(nFlags, pointDP, pointLP, pDC);    // call the view's handler if no object found
            }    
        }                       
        return; // If this window (view) didn't capture the mouse,
                // then the user isn't drawing in this window.
    }
    
    switch (m_pointermode) {  
        case PointerModeSelection:  // check for drag movement
        { 
            if (m_pCurrentObject == NULL)
                break;
            if ((abs(m_pointMouseDown.x - pointLP.x) > 10) |
                (abs(m_pointMouseDown.y - pointLP.y) > 10)) 
            {
                if (bShifted) // if shifted, only add to the selection
                {
                     m_pCurrentObject = m_pSelection->ExtendSelection(m_pCurrentObject);
                }
                else  // if not shifted, only change if object is not in current selection
                {
                    if (!m_pSelection->IsInSelection(m_pCurrentObject))
                        m_pCurrentObject = m_pSelection->SelectObject(m_pCurrentObject);
                }
                // Leave if user deleted object upon selection
                if (m_pCurrentObject == NULL)
                    break;
                m_offsetMove = m_pointMouseDown - m_pCurrentObject->GetTopLeft();
                m_pointermode = PointerModeMove; // and fall thru to move code in case below.
			//+ curber add.
				g_Debug.Output("File:%s Line:%d  Set Pointer=%d\n", __FILE__, __LINE__, m_pointermode);	
			//+ end.

				//+ curber add. ½ûÖ¹ÒÆ¶¯CGoCallout£¬Ö»¿ÉÒÔÒÆ¶¯Balloon¡£
				if(m_pCurrentObject->IsKindOf(RUNTIME_CLASS(CGoCallout))){
					g_Debug.Output("File:%s Line:%d  Move Callout\n", __FILE__, __LINE__);	
					m_pointermode = PointerModeNone;
					break;
				}
				//+ end.

                ClearSelectionHandles();    // erase handles for drag
                UpdateWindow(); // do the Draw NOW, don't wait for Windows to deliver message
                                // Otherwise the update can erase part of the first XOR Box
            }
            else
            {
                break;  
            }
        // NOTE that if mode was just switched to PointerModeMove above, we fall through to the "case" below
        // to move the object.
        }

        case PointerModeMove: 
        {
            if (bControl)
            {
                DoDragSelection(pDC, pointDP, pointLP, WM_MOUSEMOVE);   // start a drag-copy
                m_pointermode = PointerModeClone;                    // change modes
			//+ curber add.
				g_Debug.Output("File:%s Line:%d  Set Pointer=%d\n", __FILE__, __LINE__, m_pointermode);	
			//+ end.
            }
            else
            {
                DoMoveSelection(pDC, pointDP, pointLP, WM_MOUSEMOVE);
                UpdateWindow(); // do the Draw NOW, don't wait for Windows to deliver message
            }
            if (m_pCurrentObject && m_pCurrentObject->IsNonStandardMove())	// new 8/5/97
				m_offsetMove = pointLP - m_pCurrentObject->GetTopLeft();    // new 8/5/97 to fix moving callouts
            break;          
        }                                   

        case PointerModeClone: 
        {
            DoDragSelection(pDC, pointDP, pointLP, WM_MOUSEMOVE);   // continue a drag-copy
            break;          
        }                                   
                
        case PointerModeResize:
            HandleResizing(pDC, pointLP, WM_MOUSEMOVE);
            break;
                
        case PointerModeCreateLink:
        {
            // Check first to see if Autoscroll is required...
            AutoScroll(pointDP);
            
            // now do gravity snapping.
            CGoPort* pSnapToPort = PickNearestPort(pDC, pointLP);      //see if there is a port to snap to
            
            if (pSnapToPort) 
            {
                // if the snapToPort is the same as last time, avoid the redraw to minimize flashing
                if (pSnapToPort != m_pLastSnapToPort)
                {   
                    CPoint SnapPt = pSnapToPort->GetToLinkPoint();
                    m_pTempPortMM->SetToSide(pSnapToPort->GetToSide());     // adopt style of snap port
                    m_pTempPortMM->SetLocation(SnapPt);
                }
                m_pLastSnapToPort = pSnapToPort;                            // save the snap-to port
            }
            else  // no port to snap to, simply draw link to mouse location
            {                                                          
                m_pTempPortMM->SetLocation(pointLP);                       // set location of invisible port
                m_pTempPortMM->SetToSide(PSNone);                           // set no snap point
                m_pLastSnapToPort = NULL;                                   // 
            }
            break;
        }

        case PointerModeCreateLinkFrom:    // creating a backwards link (starting at To port)
        {
            // Check first to see if Autoscroll is required...
            AutoScroll(pointDP);
            
            // now do gravity snapping.
            CGoPort* pSnapToPort = PickNearestPort(pDC, pointLP);      //see if there is a port to snap to
            
            if (pSnapToPort) 
            {
                // if the snapToPort is the same as last time, avoid the redraw to minimize flashing
                if (pSnapToPort != m_pLastSnapToPort)
                {   
                    CPoint SnapPt = pSnapToPort->GetFromLinkPoint();
                    m_pTempPortMM->SetFromSide(pSnapToPort->GetFromSide());     // adopt style of snap port
                    m_pTempPortMM->SetLocation(SnapPt);
                }
                m_pLastSnapToPort = pSnapToPort;                            // save the snap-to port
            }
            else  // no port to snap to, simply draw link to mouse location
            {                                                          
                m_pTempPortMM->SetLocation(pointLP);                       // set location of invisible port
                m_pTempPortMM->SetFromSide(PSNone);                         // set no snap point
                m_pLastSnapToPort = NULL;                                   // 
            }
            break;
        }
            
        case PointerModeBirdsEye:
        {
            // doing drag-box selection
            DrawXorBox(pDC, m_pointMouseDown, m_pointMouseMove, &m_rectPreBirdsEye);         //erase old
            m_pointMouseMove = pointLP;
            DrawXorBox(pDC, m_pointMouseDown, m_pointMouseMove, &m_rectPreBirdsEye);        // draw new 
            break;
        }

        case PointerModeDragBoxSelection:
        {
            // doing drag-box selection
            DrawXorBox(pDC, m_pointMouseDown, m_pointMouseMove);         //erase old
            m_pointMouseMove = pointLP;
            DrawXorBox(pDC, m_pointMouseDown, m_pointMouseMove);        // draw new 
            break;
        }

        case PointerModeButton:
        {
            // Must look to see if the cursor has left or entered the button region
            CGoObject* pObject = DoPickInDocument(pDC, pointLP, TRUE); // TRUE = pick selectable object
            if (!m_pCurrentObject) return;  // WVR added this!!! 30 Apr 96
            if (pObject == m_pCurrentObject)
            {
                // cursor is inside button, deliver Enter if this is new state
                if (!m_bInsideButton) m_pCurrentObject->DoButtonDownEnter(nFlags, pointDP, pointLP, pDC, this);
                UpdateWindow();                     // Must force the update so user sees feedback on quick clicks
                m_bInsideButton = TRUE;
            }
            else
            {
                // cursor is outside button, deliver Leave if this is new state
                if (!m_bInsideButton) m_pCurrentObject->DoButtonDownLeave(nFlags, pointDP, pointLP, pDC, this);
                UpdateWindow();                     // Must force the update so user sees feedback on quick clicks
                m_bInsideButton = FALSE;
            }
        }
        
    } // end switch

    m_pointMouseMove = pointLP; // 
    return;
}

///////////////////////////////////////////////////////////////////// ////////
void CGoView::OnLButtonUp(UINT nFlags, CPoint point)
{
    CClientDC dc(this);

    // CScrollView changes the viewport origin and mapping mode.
    // It's necessary to convert the point from device coordinates
    // to logical coordinates, such as are stored in the document.
    OnPrepareDC(&dc);  // set up mapping mode and viewport origin
    CPoint pointLP = point;
    dc.DPtoLP(&pointLP);

    // now that we've done the customary setup, call an overridable member to do the work...
    
    DoLButtonUp(nFlags, point, pointLP, &dc);
    m_pCurrentObject = NULL; 
}
    
/////////////////////////////////////////////////////////////////////////////
void CGoView::DoLButtonUp(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC)
{
//+ curber add.
	g_Debug.Output("LButtonUp Pointer=%d\n",m_pointermode);	
//+ end.
    // No action is needed if this window (view) didn't capture the mouse.
    
    if (GetCapture() != this)
        return;

    CGoDocument* pDocument = GetDocument();

    BOOL bControl = (nFlags & MK_CONTROL) > 0 ? TRUE : FALSE;
    BOOL bShifted = (nFlags & MK_SHIFT)   > 0 ? TRUE : FALSE;
    
    switch (m_pointermode) {    
        case PointerModeSelection: {
            if (m_pCurrentObject) 
            {
				// Add following line for Mercury Interactive who needs button up events in OCX
				m_pCurrentObject->DoLButtonUp(nFlags, pointDP, pointLP, pDC, this);
                if (bShifted || bControl)
                    m_pSelection->ToggleSelection(m_pCurrentObject);    
                else
                { // this is a simple "Click" on an object here
                    CGoObject* pObj = m_pSelection->SelectObject(m_pCurrentObject);
                    while (pObj && !pObj->DoLButtonClick(nFlags, pointDP, pointLP, pDC, this)) 
                    {
                        // object didn't want call, check parent
                        pObj = pObj->GetParent(); // find "root"
                    }
                }
            }                                    
            break;                  
            }
                
        case PointerModeMove: {
			m_pCurrentObject->DoLButtonUp(nFlags, pointDP, pointLP, pDC, this);
            DoMoveSelection(pDC, pointDP, pointLP, WM_LBUTTONUP);
            GeometryUpdatedSelection();
            RestoreSelectionHandles();  // restore handles now that drag is done
            if (m_pCurrentObject && m_pCurrentObject->IsKindOf(RUNTIME_CLASS(CGoPort)))  // drag port hack
                        ClearSelection();
            break; 
            }

        case PointerModeClone: 
        {
            DoDragSelection(pDC, pointDP, pointLP, WM_LBUTTONUP);   // continue a drag-copy 
            RestoreSelectionHandles();  // restore handles now that copy is done
            break;          
        }                                   
                
        case PointerModeResize:  // resizing
            HandleResizing(pDC, pointLP, WM_LBUTTONUP);
            GeometryUpdatedSelection();
            RestoreSelectionHandles();  // restore handles now that resizing is done
            break;
            
        case PointerModeCreateLink:
        {
            CGoPort* pFrom = m_pTempPortMD; //new
                        
            delete m_pTempLink;
            delete m_pTempPortMM;
            m_pTempLink = NULL;
            m_pTempPortMM = NULL;
            m_pointermode = PointerModeNone;    // make sure no uses m_pTempPortMM again.
		//+ curber add.
			g_Debug.Output("File:%s Line:%d  Set Pointer=%d\n", __FILE__, __LINE__, m_pointermode);	
		//+ end.
                
            CGoPort* pTo = PickNearestPort(pDC, pointLP);  // see if there is a port to snap to

            if ((pTo) && (pFrom != pTo)) { 
                m_pCurrentObject = NewLink(pFrom,(CGoPort*) pTo);
            }
            else {
				CGoObject* pObject = DoPickInDocument(pDC, pointLP, TRUE); // TRUE = pick selectable object
				if (pObject != NULL)
					pObject->DoLButtonUp(nFlags, pointDP, pointLP, pDC, this);
                // Report that no link was created, but check to see if there
                // might have been an invalid port under the mouse on ButtonUp just
                // in case there is something to do...
                
                CGoPort* pInvalidToPort = PortTest(pDC, pointLP);               
                
                // pInvalidPort is NULL if anything other than a port at pointLP.
                NoNewLink(pFrom, pInvalidToPort);
            }
            
            break;
        }           
            
        case PointerModeCreateLinkFrom:
        {
            CGoPort* pTo = m_pTempPortMD;
                        
            delete m_pTempLink;
            delete m_pTempPortMM;
            m_pTempLink = NULL;
            m_pTempPortMM = NULL;
            m_pointermode = PointerModeNone;    // make sure no uses m_pTempPortMM again.
		//+ curber add.
			g_Debug.Output("File:%s Line:%d  Set Pointer=%d\n", __FILE__, __LINE__, m_pointermode);	
		//+ end.                
            CGoPort* pFrom = PickNearestPort(pDC, pointLP);  // see if there is a port to snap to

            if ((pFrom) && (pFrom != pTo)) { 
                m_pCurrentObject = NewLink(pFrom, pTo);
            }
            else {
                // Report that no link was created, but check to see if there
                // might have been an invalid port under the mouse on ButtonUp just
                // in case there is something to do...
                
                CGoPort* pInvalidFromPort = PortTest(pDC, pointLP);               
                
                // pInvalidPort is NULL if anything other than a port at pointLP.
                NoNewLink(pInvalidFromPort, pTo);
            }
            
            break;
        }           

        case PointerModeBirdsEye:
        {
            DrawXorBox(pDC, m_pointMouseDown, m_pointMouseMove, &m_rectPreBirdsEye); // last erase
            if (m_pointMouseDown != m_pointMouseMove)    // ignore if just a click
            {
                // zoom on rectangle saved in DrawXorBox
                EndBirdsEyeZoomOn(&m_rectBirdsEye);
            }
            else
            {
                // click means to center at old zoom on this point.
                EndBirdsEyeCenterOn(m_pointMouseDown);
            }

            break;
        }

        case PointerModeDragBoxSelection:
        {
            DrawXorBox(pDC, m_pointMouseDown, m_pointMouseMove);         // last erase
            if (m_pointMouseDown != m_pointMouseMove)    // ignore if just a click
            { 
                // have to build a rectangle where left < right and top > bottom.
                int x1 = m_pointMouseDown.x;
                int x2 = m_pointMouseMove.x; 
                int y1 = m_pointMouseDown.y;
                int y2 = m_pointMouseMove.y; 
                CRect rect;
                rect.left = (x1 < x2) ? x1 : x2;
                rect.right = (x1 > x2) ? x1 : x2;
                rect.top = (y1 > y2) ? y1 : y2;
                rect.bottom = (y1 < y2) ? y1 : y2;
                DoSelectionInBox (&rect);
            }
            else
                OnClickOnBackground(m_pointMouseMove);
            break;
        } 

        case PointerModeButton:
        {
            if (m_pCurrentObject == NULL) break;    // button was deleted...

            // Must look to see if the cursor has left or entered the button region
            CGoObject* pObject = DoPickInDocument(pDC, pointLP, TRUE); // TRUE = pick selectable object
            if (pObject == m_pCurrentObject)
            {
                // cursor is inside button, deliver Enter if this is new state
                if (!m_bInsideButton) m_pCurrentObject->DoButtonDownEnter(nFlags, pointDP, pointLP, pDC, this);
                UpdateWindow();                     // Must force the update so user sees feedback on quick clicks
                m_bInsideButton = TRUE;
            }
            else
            {
                // cursor is outside button, deliver Leasve if this is new state
                if (m_bInsideButton) m_pCurrentObject->DoButtonDownLeave(nFlags, pointDP, pointLP, pDC, this);
                UpdateWindow();                     // Must force the update so user sees feedback on quick clicks
                m_bInsideButton = FALSE;
            }
            // Now, deliver the Button up Event
            if (m_pCurrentObject)
                m_pCurrentObject->DoLButtonUp(nFlags, pointDP, pointLP, pDC, this);
        }
        
    } // end switch             
    
    m_pointermode = PointerModeNone;
//+ curber add.
	g_Debug.Output("File:%s Line:%d  Set Pointer=%d\n", __FILE__, __LINE__, m_pointermode);	
//+ end.
    ReleaseCapture();   // Release the mouse capture established at

    return;
}

///////////////////////////////////////////////////////////////////// ////////
void CGoView::OnLButtonDblClk(UINT nFlags, CPoint point)
{
    CClientDC dc(this);

    // CScrollView changes the viewport origin and mapping mode.
    // It's necessary to convert the point from device coordinates
    // to logical coordinates, such as are stored in the document.
    OnPrepareDC(&dc);  // set up mapping mode and viewport origin
    CPoint pointLP = point;
    dc.DPtoLP(&pointLP);

    // now that we've done the customary setup, call an overridable member to do the work...
    
    CGoObject* pObject = DoPickInDocument(&dc, pointLP, FALSE); // FALSE = pick anything           
    
    // Climb the Area hierarchy until an Object handles the double-click.
    
    while (pObject)
    {
        if (pObject->DoLButtonDblClk(nFlags, point, pointLP, &dc, this)) return;
        pObject = pObject->m_pParentArea;
    }
    
    // If no Object handled the double-click, give the View a chance.
    
    DoLButtonDblClk(nFlags, point, pointLP, &dc);
}
                         
BOOL CGoView::DoLButtonDblClk(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC)
{
    return FALSE;
}

/////////////////////////////////////////////////////////////////////////////
//
// Keyboard Handling for common operations
//
void CGoView::OnKeyDown(UINT nChar, UINT nRepCnt, UINT nFlags) 
{
    switch (nChar) {
      case VK_PRIOR: {
        SHORT x = GetKeyState(VK_CONTROL);
        if (x & 0x8000)
            OnScroll(MAKEWORD(SB_PAGELEFT, SB_THUMBPOSITION), 0, TRUE);  // horizontal
        else
            OnScroll(MAKEWORD(SB_THUMBPOSITION, SB_PAGEUP), 0, TRUE);  // vertical
        break;
      }
      case VK_NEXT: {
        SHORT x = GetKeyState(VK_CONTROL);
        if (x & 0x8000)
            OnScroll(MAKEWORD(SB_PAGERIGHT, SB_THUMBPOSITION), 0, TRUE);  // horizontal
        else
            OnScroll(MAKEWORD(SB_THUMBPOSITION, SB_PAGEDOWN), 0, TRUE);  // vertical
        break;
      }
      case VK_ESCAPE: {
        CancelActionInProgress(0, CPoint(0, 0));
        break;
      }
      default:
	    CScrollView::OnKeyDown(nChar, nRepCnt, nFlags);
        break;
    }
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoView::CancelActionInProgress(UINT nFlags, CPoint pointDP)
{
    // Something has happened (like a chorded cancel on RButton) that requires that
    // we cancel a create link, drag selection or some other modal action that may
    // be in progress.
    
    if (GetCapture() != this)
        return FALSE;

    CClientDC dc(this);

    // CScrollView changes the viewport origin and mapping mode.
    // It's necessary to convert the point from device coordinates
    // to logical coordinates, such as are stored in the document.
    OnPrepareDC(&dc);  // set up mapping mode and viewport origin
    CPoint pointLP = pointDP;
    dc.DPtoLP(&pointLP);


    switch (m_pointermode) {    
        case PointerModeSelection: {
            break;                  
            }
                
        case PointerModeMove: {
            DoMoveSelection(&dc, pointDP, pointLP, WM_LBUTTONUP);
            GeometryUpdatedSelection();
            RestoreSelectionHandles();  // restore handles now that drag is done
            if (m_pCurrentObject && m_pCurrentObject->IsKindOf(RUNTIME_CLASS(CGoPort)))  // drag port hack
                        ClearSelection();
            break; 
            }

        case PointerModeClone: 
        {
            DoDragSelection(&dc, pointDP, pointLP, WM_LBUTTONUP);   // continue a drag-copy 
            RestoreSelectionHandles();  // restore handles now that copy is done
            break;          
        }                                   
                
        case PointerModeResize:  // resizing
            HandleResizing(&dc, pointLP, WM_LBUTTONUP);
            GeometryUpdatedSelection();
            RestoreSelectionHandles();  // restore handles now that resizing is done
            break;
            
        case PointerModeCreateLink:
        {
            delete m_pTempLink;
            delete m_pTempPortMM;
            m_pTempLink = NULL;
            m_pTempPortMM = NULL;    
            m_pointermode = PointerModeNone;    // make sure no uses m_pTempPortMM again.
		//+ curber add.
			g_Debug.Output("File:%s Line:%d  Set Pointer=%d\n", __FILE__, __LINE__, m_pointermode);	
		//+ end.            
            NoNewLink(m_pTempPortMD, NULL);    
            break;
        }           
            
         case PointerModeCreateLinkFrom:
        {
            delete m_pTempLink;
            delete m_pTempPortMM;
            m_pTempLink = NULL;
            m_pTempPortMM = NULL;    
            m_pointermode = PointerModeNone;    // make sure no uses m_pTempPortMM again.
		//+ curber add.
			g_Debug.Output("File:%s Line:%d  Set Pointer=%d\n", __FILE__, __LINE__, m_pointermode);	
		//+ end.            
            NoNewLink(NULL, m_pTempPortMD);    
            break;
        }           

       case PointerModeDragBoxSelection:
        {
            // doing drag-box selection
            DrawXorBox(&dc, m_pointMouseDown, m_pointMouseMove);         // last erase
            break;
        } 

        case PointerModeButton:
        {
            // deliver Leave if not already outside
            if (m_bInsideButton) m_pCurrentObject->DoButtonDownLeave(nFlags, pointDP, pointLP, &dc, this);
            UpdateWindow();                     // Must force the update so user sees feedback on quick clicks
            m_bInsideButton = FALSE;

            // Now, deliver the Button up Event
            m_pCurrentObject->DoLButtonUp(nFlags, pointDP, pointLP, &dc, this);
        }
        
    } // end switch             
    
    m_pointermode = PointerModeNone;
//+ curber add.
	g_Debug.Output("File:%s Line:%d  Set Pointer=%d\n", __FILE__, __LINE__, m_pointermode);	
//+ end.
    ReleaseCapture();   // Release the mouse capture established at
    return TRUE;        // TRUE means an action was cancelled
}


///////////////////////////////////////////////////////////////////// ////////
// The following routines support drag and drop via OLE 2.0
// These routines are not used by GO itself (which does not implement drag and drop via OLE)
// These routines are currently use by FVP DFD abd Catalog views
//

void CGoView::DocToClient(CPoint& point)
{
    CClientDC dc(this);
    OnPrepareDC(&dc);
    dc.LPtoDP(&point); // convert logical point to device point
}

void CGoView::ClientToDoc(CPoint& point)
{
    CClientDC dc(this);
    OnPrepareDC(&dc);
    dc.DPtoLP(&point); // convert device point to logical point
}

void CGoView::DocToClient(CRect* rect)
{
    CClientDC dc(this);
    OnPrepareDC(&dc);
    dc.LPtoDP(rect); // convert logical point to device point
}

void CGoView::ClientToDoc(CRect* rect)
{
    CClientDC dc(this);
    OnPrepareDC(&dc);
    dc.DPtoLP(rect); // convert device point to logical point
}

void CGoView::DocToClient(CSize& size)
{
    CClientDC dc(this);
    OnPrepareDC(&dc);
    dc.LPtoDP(&size); // convert logical point to device point
}

void CGoView::ClientToDoc(CSize& size)
{
    CClientDC dc(this);
    OnPrepareDC(&dc);
    dc.DPtoLP(&size); // convert device point to logical point
}

#ifndef AVOID_OLE

BOOL CGoView::OnDrop(COleDataObject* pDataObject,
    DROPEFFECT dropEffect, CPoint point)
{
    ASSERT_VALID(this);
    CPoint pointLP = point;
    ClientToDoc(pointLP);
    //TRACE("OnDrop: Point = %d,%d\n", pointLP.x, pointLP.y);
                    
    // If move within the view
    if ((dropEffect & DROPEFFECT_MOVE) && m_bInDrag)
    {    
        CClientDC dc(this);                                              
        //  Existing GO++ code handle local move just fine...
        CGoView::DoMoveSelection(&dc, point, pointLP, WM_LBUTTONUP, FALSE);
        GeometryUpdatedSelection();
        m_bInDrag = FALSE;  // This indicates to DoDragSelection that the move was within view
        m_prevDropEffect = DROPEFFECT_NONE;
        m_prevNonNoneDropEffect = DROPEFFECT_NONE;
        return TRUE;
    }

    // clean up focus rect
    OnDragLeave();

    // offset point as appropriate for dragging
    GetObjectInfo(pDataObject, &m_dragSize, &m_dragOffset);
    { // DCs are scarce; use it only while needed
        CClientDC dc(NULL);
        dc.HIMETRICtoDP(&m_dragSize);
        dc.HIMETRICtoDP(&m_dragOffset);
    }
    point -= m_dragOffset;
    ClientToDoc(point);

    if (((dropEffect & DROPEFFECT_MOVE) && DoPasteItem(FALSE, pDataObject, &point, 
            &pointLP, DROPEFFECT_MOVE)) ||
        ((dropEffect & DROPEFFECT_COPY) && DoPasteItem(FALSE, pDataObject, &point, 
            &pointLP, DROPEFFECT_COPY)) ||
        ((dropEffect & DROPEFFECT_LINK) && DoPasteItem(TRUE,  pDataObject, &point, 
            &pointLP, DROPEFFECT_LINK)))
    {
        // Make this the active view
        //GetParentFrame()->ActivateFrame();
        return TRUE;
    }

    return FALSE;
}

/////////////////////////////////////////////////////////////////////////////
// This routine is taken from MSVC\OLE2\SAMPLES\OLE2UI\OLESTD.C
/*
 * OleStdGetObjectDescriptorData
 *
 * Purpose:
 *  Fills and returns a OBJECTDESCRIPTOR structure.
 *  See OBJECTDESCRIPTOR for more information.
 *
 * Parameters:
 *  clsid           CLSID   CLSID of object being transferred
 *  dwDrawAspect    DWORD   Display Aspect of object
 *  sizel           SIZEL   Size of object in HIMETRIC
 *  pointl          POINTL  Offset from upper-left corner of object where mouse went
 *                          down for drag. Meaningful only when drag-drop is used.
 *  dwStatus        DWORD   OLEMISC flags
 *
 * Return Value:
 *  HBGLOBAL         Handle to OBJECTDESCRIPTOR structure.
 */
static HGLOBAL OleStdGetObjectDescriptorData(
    CLSID     clsid,
    DWORD     dwDrawAspect,
    SIZEL     sizel,
    POINTL    pointl,
    DWORD     dwStatus)
{
    HGLOBAL            hMem = NULL;
    IBindCtx   FAR    *pbc = NULL;
    LPOBJECTDESCRIPTOR lpOD;
    DWORD              dwObjectDescSize;

    // Allocate space for OBJECTDESCRIPTOR and the additional string data
    dwObjectDescSize = sizeof(OBJECTDESCRIPTOR);
    hMem = GlobalAlloc(GMEM_MOVEABLE | GMEM_SHARE, dwObjectDescSize);
    if (NULL == hMem)
        goto error;

    lpOD = (LPOBJECTDESCRIPTOR)GlobalLock(hMem);

    lpOD->dwFullUserTypeName = 0;  // zero offset indicates that string is not present

    lpOD->dwSrcOfCopy = 0;  // zero offset indicates that string is not present

    // Initialize the rest of the OBJECTDESCRIPTOR
    lpOD->cbSize       = dwObjectDescSize;
    lpOD->clsid        = clsid;
    lpOD->dwDrawAspect = dwDrawAspect;
    lpOD->sizel        = sizel;
    lpOD->pointl       = pointl;
    lpOD->dwStatus     = dwStatus;

    GlobalUnlock(hMem);
    return hMem;

error:
   if (hMem)
   {
       GlobalUnlock(hMem);
       GlobalFree(hMem);
   }
   return NULL;
}

HGLOBAL CGoView::SetObjectInfo(CClientDC* pDC /* = NULL */, CPoint* ulc /* = NULL */)
{
    //  Get the size of the dragged object(s) and the offset of the mouse from the upper
    //  left corner of the dragged object.  These are used in drawing the "ghost" rectangle                
    SIZEL sizel = {0,0};
    POINTL pointl = {0,0};

    if (pDC)
    {
        CRect rect(m_pointMouseDown, CSize(0,0));
        CGoSelection* pSel = GetSelection();
        for (POSITION pos = pSel->GetFirstSelectedPos(); pos != NULL; ) { 
            CRect orect;
            CGoObject* pSrc = pSel->GetNextSelected(pos);
            orect = pSrc->GetBoundingRect();
            if (orect.top > rect.top) rect.top = orect.top;
            if (orect.bottom < rect.bottom) rect.bottom = orect.bottom;
            if (orect.left < rect.left) rect.left = orect.left;   
            if (orect.right > rect.right) rect.right = orect.right;   
        }        
        CSize sz(rect.right - rect.left, rect.top - rect.bottom);
        pDC->LPtoHIMETRIC(&sz);  
        sizel.cx = sz.cx;
        sizel.cy = sz.cy;
        CPoint upperleft(rect.left, rect.top);
        CSize offset = m_pointMouseDown - upperleft;
        if (ulc)
        {
            ulc->x = rect.left;
            ulc->y = rect.top;
        }
        pDC->LPtoHIMETRIC(&offset);
        pointl.x = offset.cx;
        pointl.y = abs(offset.cy);
    }                                                            
    //  Set an OBJECTDESCRIPTOR to work with drag and drop  
    HGLOBAL hODesc = OleStdGetObjectDescriptorData(
        CLSID_NULL, 
        DVASPECT_CONTENT,
        sizel,
        pointl,
        0);
    return hODesc;
}

BOOL CGoView::GetObjectInfo(COleDataObject* pDataObject, CSize* pSize, CSize* pOffset)
{
    ASSERT(pSize != NULL);                                    
    
    // get object descriptor data
    HGLOBAL hObjDesc = pDataObject->GetGlobalData(CGoView::GetcfObjectDescriptor());
    if (hObjDesc == NULL)
    {
        if (pOffset != NULL)
            *pOffset = CSize(0, 0); // fill in defaults instead
        *pSize = CSize(0, 0);
        return FALSE;
    }
    ASSERT(hObjDesc != NULL);

    // otherwise, got CF_OBJECTDESCRIPTOR ok.  Lock it down and extract size.
    LPOBJECTDESCRIPTOR pObjDesc = (LPOBJECTDESCRIPTOR)GlobalLock(hObjDesc);
    ASSERT(pObjDesc != NULL);
    pSize->cx = (int)pObjDesc->sizel.cx;
    pSize->cy = (int)pObjDesc->sizel.cy;
    if (pOffset != NULL)
    {
        pOffset->cx = (int)pObjDesc->pointl.x;
        pOffset->cy = (int)pObjDesc->pointl.y;
    }
    GlobalUnlock(hObjDesc);
    GlobalFree(hObjDesc);

    // successfully retrieved pSize & pOffset info
    return TRUE;
}            

DROPEFFECT CGoView::SetDropEffect(DWORD grfKeyState)
{          
    //  This routine must be overriden by all views implementing drag and drop via these routines
    return DROPEFFECT_NONE;
}

void CGoView::DropSiteAnimate(CPoint point)
{
    //  This routine may be overriden in order to animate the drop site
    return;
}

void CGoView::DropSiteUnanimate()
{
    //  This routine may be overriden in order to animate the drop site
    return;
}
                      
BOOL CGoView::DoPasteItem(BOOL bLink, COleDataObject* pDataObject,
                            CPoint* pPoint, CPoint* pPointLP, DROPEFFECT de,
                            CLIPFORMAT cfFormat /* = (CLIPFORMAT)NULL */)
{          
    //  This routine must be overriden by all views implementing drag and drop via these routines
    return FALSE;
}

DROPEFFECT CGoView::OnDragEnter(COleDataObject* pDataObject,
    DWORD grfKeyState, CPoint point)
{
    ASSERT(m_prevDropEffect == DROPEFFECT_NONE);
    //TRACE("OnDragEnter:\n");

    GetObjectInfo(pDataObject, &m_dragSize, &m_dragOffset);

    // Place this in a block so that the DC gets released
    {               
        CClientDC dc(NULL);
        dc.HIMETRICtoDP(&m_dragSize);
        dc.HIMETRICtoDP(&m_dragOffset);
    }
                                   
    //  This covers the case for a local move, if the selection was made invisible
    //  when the cursor left the window                                   
    m_prevNonNoneDropEffect = SetDropEffect(grfKeyState);    
    
    return OnDragOver(pDataObject, grfKeyState, point);
}

DROPEFFECT CGoView::OnDragOver(COleDataObject* pDataObject,
    DWORD grfKeyState, CPoint point)
{
    CPoint pointLP = point;
    CPoint origpoint = point;
    ClientToDoc(pointLP);
    //TRACE("OnDragOver: Point = %d,%d\n", pointLP.x, pointLP.y);
    point -= m_dragOffset;  // adjust target rect by original cursor offset

    // check for point outside logical area -- i.e. in hatched region
    // GetTotalSize() returns the size passed to SetScrollSizes
    //** was CRect rectScroll(CPoint(0, 0), GetTotalSize());
   CRect rectScroll(CPoint(0, 0), CSize(32000,32000));


    DROPEFFECT de = DROPEFFECT_NONE;
    DROPEFFECT tryingde = SetDropEffect(grfKeyState);    
    if (rectScroll.PtInRect(origpoint))
    {
        m_prevNonNoneDropEffect = tryingde;
        de = m_prevNonNoneDropEffect;
    }

    if (point == m_dragPoint && de == m_prevDropEffect)
        return de;

    // otherwise, cursor has moved -- need to update the drag feedback

    // If this is a local move, move the real Ed object
    if (m_bInDrag && (de == DROPEFFECT_MOVE))
    {
        CClientDC dc(this);
        if (m_prevDropEffect != DROPEFFECT_MOVE && m_prevDropEffect != DROPEFFECT_NONE)
        {                                             
            // erase previous focus rect
            //TRACE("OVER BEFORE: Point = %d,%d; Size = %d,%d\n",
            //        m_dragPoint.x, m_dragPoint.y, m_dragSize.cx, m_dragSize.cy);
            dc.DrawFocusRect(CRect(m_dragPoint, m_dragSize));
        }
        // CScrollView changes the viewport origin and mapping mode.
        // It's necessary to convert the point from device coordinates
        // to logical coordinates, such as are stored in the document.
        m_dragPoint = point;
        //  Existing GO++ code handles local move just fine...
        CGoView::DoMoveSelection(&dc, point, pointLP, WM_MOUSEMOVE, FALSE);
        UpdateWindow(); // do the Draw NOW, don't wait for Windows to deliver message
        m_prevDropEffect = de;
    }
    else
    {
        if (m_prevDropEffect != DROPEFFECT_NONE)
        {                                             
            //  If this *was* a local move, cancel it
            if ((m_prevDropEffect & DROPEFFECT_MOVE) && m_bInDrag)
                CancelLocalMove();
            else
            {
                // erase previous focus rect
                //TRACE("OVER BEFORE: Point = %d,%d; Size = %d,%d\n",
                //        m_dragPoint.x, m_dragPoint.y, m_dragSize.cx, m_dragSize.cy);
                CClientDC dc(this);
                dc.DrawFocusRect(CRect(m_dragPoint, m_dragSize));
            }
        }
        m_prevDropEffect = de;
        if (m_prevDropEffect != DROPEFFECT_NONE)
        {   
            {
                //TRACE("Animate:  Point = %d,%d\n", pointLP.x, pointLP.y);
                DropSiteAnimate(pointLP);
            }
            m_dragPoint = point;
            //TRACE("OVER AFTER:  Point = %d,%d; Size = %d,%d\n",
            //        m_dragPoint.x, m_dragPoint.y, m_dragSize.cx, m_dragSize.cy);
            CClientDC dc(this);
            dc.DrawFocusRect(CRect(point, m_dragSize));
        }
    }
    return de;
}

BOOL CGoView::OnScroll(UINT nScrollCode, UINT nPos, BOOL bDoScroll)
{   
    return CScrollView::OnScroll(nScrollCode, nPos, bDoScroll);
}

void CGoView::CancelLocalMove()
{                              
    //  If we are transitioning from a local move to an inter-view move,
    //  refresh the display to send the moving stuff back to where it started
    CPoint point = m_pointMouseDown;
    DocToClient(point);
    point -= m_dragOffset;  // adjust target rect by original cursor offset
    CClientDC dc(this);                                              
    CGoView::DoMoveSelection(&dc, point, m_pointMouseDown, WM_MOUSEMOVE, FALSE);
    //  Clear the state in the MoveSelection function so that it doesn't affect 
    //  the next local move...
    CancelMoveSelection();
    UpdateWindow(); // do the Draw NOW, don't wait for Windows to deliver message
}

void CGoView::OnDragLeave()
{
    //TRACE("OnDragLeave:\n");
    if (m_bInDrag && m_prevNonNoneDropEffect == DROPEFFECT_MOVE)
    {                             
        //  If we are transitioning from a local move to an inter-view move,
        //  move the stuff back to where it came from
        CancelLocalMove();
    }    
    else if (m_prevDropEffect != DROPEFFECT_NONE)
    {
        //TRACE("LEAVE:      Point = %d,%d; Size = %d,%d\n",
        //        m_dragPoint.x, m_dragPoint.y, m_dragSize.cx, m_dragSize.cy);
        { // DCs are scarce; use it only while needed
            CClientDC dc(this);
            dc.DrawFocusRect(CRect(m_dragPoint,m_dragSize)); // erase previous focus rect
        }
        DropSiteUnanimate();
    }
    m_prevDropEffect = DROPEFFECT_NONE;
    m_prevNonNoneDropEffect = DROPEFFECT_NONE;
}

#endif   /* AVOID_OLE */

// Overridable
void CGoView::OnClickOnBackground(CPoint point)
{ 
}
