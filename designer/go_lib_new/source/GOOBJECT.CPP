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

// goobject.cpp : implementation of the CGoObject class
//   
  
#include "gostdafx.h"
#include "go.h"
#include "goobject.h"
#include "godoc.h"
#include "goselect.h"
#include "goview.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif
                                    

// CGoObject static definitions
                                    
CRect   CGoObject::m_rectPrevBounding;  // previous size, position (Used in OnUpdate)

/////////////////////////////////////////////////////////////////////////////
// CGoObject

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoObject, CObject, 2)

/////////////////////////////////////////////////////////////////////////////
CGoObject::CGoObject()
{
    // this empty constructor should be used by serialization only 
    m_pView = NULL;
    m_pParentArea = NULL;
    m_pDocument = NULL;
}

/////////////////////////////////////////////////////////////////////////////
CGoObject::CGoObject(CRect* pRect)
{
    Init(pRect);
}

CGoObject::CGoObject(CPoint point)
{
    // creates a null-sized object at point
    CRect rect(point.x, point.y, point.x, point.y); 
    Init(&rect);
}

CGoObject::CGoObject(CPoint location, CSize size)
{
    CRect rect(location.x, location.y, 
               location.x + size.cx, location.y - size.cy); 
    Init (&rect);
}

void CGoObject::Init (CRect* pRect)
{
    m_rectBounding.CopyRect(pRect);
    m_wFlags = flagVisible | flagSelectable | flagDraggable | flagResizable;
    m_pParentArea = NULL;
    m_pDocument = NULL;
    m_pView = NULL;
}

/////////////////////////////////////////////////////////////////////////////
CGoObject::~CGoObject()
{
    // Make sure the object is not still a part of a document
     
    if (m_pDocument) m_pDocument->RemoveObject(this);
    if (m_pView) m_pView->RemoveObject(this);
}

/////////////////////////////////////////////////////////////////////////////
CGoObject* CGoObject::Copy() const
{                     
    // First, create the shell of the object in the form of "this"...
    
    CRuntimeClass* objClass = GetRuntimeClass();
    CGoObject* pObject =(CGoObject*)objClass->CreateObject(); 

    // Now, copy the relavent attributes

    pObject->m_rectBounding.CopyRect(m_rectBounding);
    pObject->m_wFlags = m_wFlags;
    pObject->m_pDocument = NULL;
    pObject->m_pView = NULL;
    pObject->m_pParentArea  = NULL; 
    return pObject;
}
 
/////////////////////////////////////////////////////////////////////////////
// CGoObject diagnostics

#ifdef _DEBUG
void CGoObject::AssertValid() const
{
    ASSERT(m_rectBounding.top >= m_rectBounding.bottom);
    ASSERT(m_rectBounding.right >= m_rectBounding.left);

    CObject::AssertValid();
}

void CGoObject::Dump(CDumpContext& dc) const
{
    dc << _T("\n");
    CGoObject* pPar = m_pParentArea;
    if (pPar == NULL) dc << _T("\n");   // extra blank line for top level object
    
    while (pPar != NULL) {          // "tab" in for child objects
        AFX_DUMP0(dc, "  ");
        pPar = pPar->m_pParentArea;
    }    

    CObject::Dump(dc);
    
    //dc << m_rectBounding;
    while (pPar != NULL) {          // "tab" in for child objects
        AFX_DUMP0(dc, "  ");
        pPar = pPar->m_pParentArea;
    }
    AFX_DUMP0(dc, "  ");	// + 1

    dc << _T("(LT ") << m_rectBounding.left << _T(",") << m_rectBounding.top;
    dc << _T(" RB ") << m_rectBounding.right << _T(",") << m_rectBounding.bottom << _T(")");
    
    if ((m_wFlags & flagVisible) == 0) dc << _T(" xVis"); // Can't use IsVisible() within a const function.
    if (!IsSelectable()) dc << _T(", xSel");
    if (!IsDraggable()) dc << _T(", xDrag");
    if (!IsResizable()) dc << _T(", xResz");
}

#endif //_DEBUG
 
/////////////////////////////////////////////////////////////////////////////
BOOL CGoObject::IsVisible()
{
    return ((m_wFlags & flagVisible) != 0);
}
 
/////////////////////////////////////////////////////////////////////////////
BOOL CGoObject::DrawObject(CDC* pDC)
{
    CPen pen;

// virtual function that should be overridden.  Draw a box with an X just to
// avoid confusion if called.

    if (!pen.CreatePen(PS_SOLID, 1, RGB(255,0,0)))
        return FALSE;   
    CPen* pOldPen = pDC->SelectObject(&pen);
    pDC->Rectangle(m_rectBounding);    
    pDC->MoveTo(m_rectBounding.TopLeft());
    pDC->LineTo(m_rectBounding.BottomRight());
    pDC->MoveTo(m_rectBounding.right, m_rectBounding.top);
    pDC->LineTo(m_rectBounding.left, m_rectBounding.bottom);
    pDC->SelectObject(pOldPen);
  
    return TRUE;
}

void CGoObject::GeometryChange(CRect* pRectPrevious)        // called when object moved/resized
{
    // default does nothing.
}

void CGoObject::GeometryChangeChild(CGoObject* pChildObject)
{
    // default does nothing - this is a hook for CGoArea.
}

void CGoObject::SetUpdateNeeded(BOOL bFlag)
{
// the following is commented out because it wasn't fast enough. left here to remind me of that.
//  if (m_pDocument) m_pDocument->UpdateAllViews(NULL, Update_ClearSelectionHandles, NULL);
    if (m_pDocument && !SuspendUpdates()) 
    {
        if (m_pParentArea == NULL || !m_pParentArea->IsSuspendChildUpdates()) 
        {
            SetClearOnUpdate(bFlag);
            if (!m_pDocument->UpdatesSuspended()) m_pDocument->UpdateAllViews(NULL, Update_Object, this);
        }
    }
    else if (m_pView) 
    {
        SetClearOnUpdate(bFlag);
        m_pView->OnUpdate(NULL, Update_Object, this);
    }
    
//  if (m_pDocument) m_pDocument->UpdateAllViews(NULL, Update_RestoreSelectionHandles, NULL);
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoObject::PtInObject(CClientDC* pDC, CPoint ptToCheckLP, CPoint ptToCheckDP)
{
    // a simple check to see if the point to check 
    // is contained within the bounding rectangle for this object.
    
    // Objects that wish to have smarter selection should override this function.
    
    // NB:  Note that the DP coordinates are vestigal, and probably wrong.
    
    CRect rectNode = GetBoundingRect();
                
    if (ptToCheckLP.y > rectNode.top) return FALSE;
    if (ptToCheckLP.y < rectNode.bottom) return FALSE;
    if (ptToCheckLP.x < rectNode.left) return FALSE;
    if (ptToCheckLP.x > rectNode.right) return FALSE;
            
    return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
//
// This SetBoundingRect does all the update correctly, every other member
// function that modifies the location or size of an object should call here.

void CGoObject::SetBoundingRect(int nLeft, int nTop, int nRight, int nBottom)
{
//+ curber add. 
	g_Debug.Output("SetBoundingRect(%d,%d,%d,%d)\n", nLeft, nTop, nRight,nBottom);	    
//+ end.

if ((m_rectBounding.left   == nLeft) &&
    (m_rectBounding.top    == nTop)	 &&
    (m_rectBounding.right  == nRight) &&
    (m_rectBounding.bottom == nBottom))	return;	// hasn't changed - no-op    

    ASSERT(nTop >= nBottom);
    ASSERT(nRight >= nLeft);
	
	m_rectPrevBounding = m_rectBounding;  // save old one
    SetPrevRectValid(TRUE);
    m_rectBounding.left   = nLeft;
    m_rectBounding.top    = nTop;
    m_rectBounding.right  = nRight;
    m_rectBounding.bottom = nBottom;
    
    SetUpdateNeeded(FALSE);     // False says "do not clear new rectangle on Invalidate
    SetPrevRectValid(FALSE);
    
    GeometryChange(&m_rectPrevBounding);            // Give object a chance to do what it must
    
    if (m_pParentArea) m_pParentArea->GeometryChangeChild(this);
}                                                                            

void CGoObject::SetBoundingRectForce(int nLeft, int nTop, int nRight, int nBottom)
{
//+ curber add. 
	g_Debug.Output("SetBoundingRectForce(%d,%d,%d,%d)\n", nLeft, nTop, nRight,nBottom);	    
//+ end.
    ASSERT(nTop >= nBottom);
    ASSERT(nRight >= nLeft);
	
    // this form of SetBoundingRect is not for normal use.  it does none of the
    // work necessary to keep the screen up to date.
    m_rectBounding.left   = nLeft;
    m_rectBounding.top    = nTop;
    m_rectBounding.right  = nRight;
    m_rectBounding.bottom = nBottom;    
    
}

/////////////////////////////////////////////////////////////////////////////
void CGoObject::SetBoundingRect(CRect* pRect)
{
//+ curber add. 
	g_Debug.Output("SetBoundingRect(CRect(%d,%d,%d,%d))\n", pRect->left, pRect->top, pRect->right,pRect->bottom);	    
//+ end.
    SetBoundingRect(pRect->left, pRect->top, pRect->right, pRect->bottom);
}

/////////////////////////////////////////////////////////////////////////////
void CGoObject::SetBoundingRect(CPoint loc, CSize size)
{
//+ curber add. 
	g_Debug.Output("SetBoundingRect(CPoint(%d,%d),CSize=%d)\n", loc.x, loc.y, size);	    
//+ end.
    SetBoundingRect(loc.x, loc.y, loc.x + size.cx, loc.y - size.cy);
}

/////////////////////////////////////////////////////////////////////////////
CPoint CGoObject::GetSpotLocation(CGoObject::SpotNumber nSpot)
{
    ASSERT((nSpot >= spotCenter) && (nSpot <= spotLeftCenter));

    // This default implementation assumes that the object is rectangular,
    // with spots numbered as follows (see SpotNumbers enum):
    //
    //      1   2   3
    //
    //      8   0   4
    //
    //      7   6   5
    
    CPoint  pointSpot;
    CPoint  pointTopLeft = GetTopLeft();
    
    switch (nSpot) {
        case spotCenter:        // 0
            pointSpot.x = pointTopLeft.x + (GetWidth()/2);
            pointSpot.y = pointTopLeft.y - (GetHeight()/2);
            break;
            
        case spotTopLeft:       // 1
            pointSpot = pointTopLeft;
            break;
            
        case spotTopCenter:     // 2
            pointSpot.x = pointTopLeft.x + (GetWidth()/2);
            pointSpot.y = pointTopLeft.y;
            break;
            
        case spotTopRight:      // 3
            pointSpot.x = pointTopLeft.x + GetWidth();
            pointSpot.y = pointTopLeft.y;
            break;
            
        case spotRightCenter:   // 4
            pointSpot.x = pointTopLeft.x + GetWidth();
            pointSpot.y = pointTopLeft.y - (GetHeight()/2);
            break;
            
        case spotBottomRight:   // 5
            pointSpot.x = pointTopLeft.x + GetWidth();
            pointSpot.y = pointTopLeft.y - GetHeight();
            break;
            
        case spotBottomCenter:  // 6
            pointSpot.x = pointTopLeft.x + (GetWidth()/2);
            pointSpot.y = pointTopLeft.y - GetHeight();
            break;
            
        case spotBottomLeft:    // 7
            pointSpot.x = pointTopLeft.x;
            pointSpot.y = pointTopLeft.y - GetHeight();
            break;
            
        case spotLeftCenter:    // 8
            pointSpot.x = pointTopLeft.x;
            pointSpot.y = pointTopLeft.y - (GetHeight()/2);
            break;
    }
    
    return pointSpot;
}

/////////////////////////////////////////////////////////////////////////////
void CGoObject::SetLocation(CPoint pPoint)
{
    SetLocation(pPoint.x, pPoint.y);
}

void CGoObject::SetLocation(int x, int y)
{
     CSize sizeThis = GetSize();
     SetBoundingRect(x, y, x + sizeThis.cx, y - sizeThis.cy);
}                                        

/////////////////////////////////////////////////////////////////////////////
void CGoObject::SetLocationOffset(CPoint pPoint, CSize pOffset)
{
     SetLocationOffset(pPoint.x, pPoint.y, pOffset.cx, pOffset.cy);
}

void CGoObject::SetLocationOffset(CPoint pPoint, int cx, int cy)
{
    SetLocationOffset(pPoint.x, pPoint.y, cx, cy);
}     

void CGoObject::SetLocationOffset(int x, int y, int cx, int cy)
{
     CSize sizeThis = GetSize();
     int nLeft   = x + cx;
     int nTop    = y + cy;
     SetBoundingRect(nLeft, nTop, nLeft + sizeThis.cx, nTop - sizeThis.cy);
}         

/////////////////////////////////////////////////////////////////////////////

void CGoObject::SetSpotLocation(SpotNumber nThisSpot, CPoint point)
{
     SetSpotLocationOffset(nThisSpot, point.x, point.y, 0, 0);
}

void CGoObject::SetSpotLocation(SpotNumber nThisSpot, CGoObject* pOtherObject,
                                SpotNumber nOtherSpot)
{
     CPoint pointOtherSpot = pOtherObject->GetSpotLocation(nOtherSpot);
     
     SetSpotLocationOffset(nThisSpot, pointOtherSpot.x, pointOtherSpot.y,  0, 0);
}

void CGoObject::SetSpotLocation(SpotNumber nThisSpot, int x, int y)
{
     SetSpotLocationOffset(nThisSpot, x, y,  0, 0);
}

void CGoObject::SetSpotLocationOffset(SpotNumber nThisSpot, CPoint point,
                                      int cx, int cy)
{
     SetSpotLocationOffset(nThisSpot, point.x, point.y, cx, cy);
}

void CGoObject::SetSpotLocationOffset(SpotNumber nThisSpot, CGoObject* pOtherObject,
                                      SpotNumber nOtherSpot, int cx, int cy)
{
     CPoint pointOtherSpot = pOtherObject->GetSpotLocation(nOtherSpot);
     
     SetSpotLocationOffset(nThisSpot, pointOtherSpot.x, pointOtherSpot.y, cx, cy);
}

void CGoObject::SetSpotLocationOffset(SpotNumber nThisSpot, int x, int y, int cx, int cy)
{
     CPoint pointThisLocation = GetTopLeft();
     CPoint pointThisSpot = GetSpotLocation(nThisSpot);

     int    nLeft = x + cx - (pointThisSpot.x - pointThisLocation.x);
     int    nTop = y + cy - (pointThisSpot.y - pointThisLocation.y);

     CSize  sizeThis = GetSize();

     SetBoundingRect(nLeft, nTop, nLeft + sizeThis.cx, nTop - sizeThis.cy);
}         

/////////////////////////////////////////////////////////////////////////////
void CGoObject::SetSize(CSize pSize)
{
    SetSize(pSize.cx, pSize.cy);
}

void CGoObject::SetSize(int cx, int cy)
{
     SetBoundingRect(m_rectBounding.left, m_rectBounding.top, 
                     m_rectBounding.left + cx, m_rectBounding.top - cy);
}                                                                            

/////////////////////////////////////////////////////////////////////////////
// Boolean Flag handling

void CGoObject::SetVisible(BOOL bFlag)
{
     if (bFlag)
     {
        if (IsVisible()) return;            // no-op if already visible (avoids any flash on screen)
        m_wFlags = m_wFlags | flagVisible;  // 'OR' in Visible bit
        SetUpdateNeeded(FALSE);             // now visible, draw region
     }
     else
     {
        if (!IsVisible()) return;           // no-op if already not visible (avoids any flash on screen)
        m_wFlags = m_wFlags & ~flagVisible; // 'AND NOT' Visible
        SetUpdateNeeded(TRUE);              // now invisible, erase and redraw region
     }
}

/////////////////////////////////////////////////////////////////////////////
void CGoObject::SetSelectable(BOOL bFlag)
{
     if (bFlag)
        m_wFlags = m_wFlags | flagSelectable;   // 'OR' in Selectable bit
     else
        m_wFlags = m_wFlags & ~flagSelectable;  // 'AND NOT' Selectable
}

/////////////////////////////////////////////////////////////////////////////
void CGoObject::SetResizable(BOOL bFlag)
{
     if (bFlag)
        m_wFlags = m_wFlags | flagResizable;    // 'OR' in Resizable bit
     else
        m_wFlags = m_wFlags & ~flagResizable;   // 'AND NOT' Resizable
}

/////////////////////////////////////////////////////////////////////////////
void CGoObject::SetDraggable(BOOL bFlag)
{
     if (bFlag)
        m_wFlags = m_wFlags | flagDraggable;    // 'OR' in Draggable bit
     else
        m_wFlags = m_wFlags & ~flagDraggable;   // 'AND NOT' Draggable
}

/////////////////////////////////////////////////////////////////////////////
void CGoObject::SetPrevRectValid(BOOL bFlag)
{
     if (bFlag)
        m_wFlags = m_wFlags | flagPrevRectValid;    // 'OR' in PrevRectValid bit
     else
        m_wFlags = m_wFlags & ~flagPrevRectValid;   // 'AND NOT' PrevRectValid
}

/////////////////////////////////////////////////////////////////////////////
void CGoObject::SetSuspendChildUpdates(BOOL bFlag)
{
     if (bFlag)
        m_wFlags = m_wFlags | flagSuspendChildUpdates;  // 'OR' in SuspendChildUpdates bit
     else
        m_wFlags = m_wFlags & ~flagSuspendChildUpdates; // 'AND NOT' SuspendChildUpdates
}

/////////////////////////////////////////////////////////////////////////////
void CGoObject::SetSuspendUpdates(BOOL bFlag)
{
     if (bFlag)
        m_wFlags = m_wFlags | flagSuspendUpdates;  // 'OR' in SuspendUpdates bit
     else {
        m_wFlags = m_wFlags & ~flagSuspendUpdates; // 'AND NOT' SuspendUpdates
        SetUpdateNeeded(FALSE);                     // loss of info here on whether this should be TRUE or FALSE?
     }                                                    //not a problem if double_buffer on...
}

/////////////////////////////////////////////////////////////////////////////
void CGoObject::SetClearOnUpdate(BOOL bFlag)
{
     if (bFlag)
        m_wFlags = m_wFlags | flagClearOnUpdate;    // 'OR' in ClearOnUpdate bit
     else
        m_wFlags = m_wFlags & ~flagClearOnUpdate;   // 'AND NOT' ClearOnUpdate
}

/////////////////////////////////////////////////////////////////////////////
void CGoObject::Set4ResizeHandles(BOOL bFlag)
{
     if (bFlag)
        m_wFlags = m_wFlags | flag4ResizeHandles;    // 'OR' in 4ResizeHandlese bit
     else
        m_wFlags = m_wFlags & ~flag4ResizeHandles;   // 'AND NOT' 4ResizeHandles
}

/////////////////////////////////////////////////////////////////////////////
void CGoObject::SetNonStandardMove(BOOL bFlag)
{
     if (bFlag)
        m_wFlags = m_wFlags | flagNonStandardMove;    // 'OR' in NonStandardMove bit
     else
        m_wFlags = m_wFlags & ~flagNonStandardMove;   // 'AND NOT' NonStandardMove
}

/////////////////////////////////////////////////////////////////////////////
void CGoObject::SetNoLayout(BOOL bFlag){
     if (bFlag)
        m_wFlags = m_wFlags | flagNoLayout;         // 'OR' in NoLayout bit
     else
        m_wFlags = m_wFlags & ~flagNoLayout;        // 'AND NOT' NoLayout
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoObject::HandleResizing(CClientDC* pDC, CGoView* pView, CRect* pRect, CPoint pPoint, 
                               int nHandleHit, int nEvent, int nMinWidth, int nMinHeight)
{

    // Initialize a rectangle...
    CRect beforeRect;
    beforeRect.CopyRect(pRect);
    
    switch (nHandleHit) {
        case TopLeft:
            pRect->left = pPoint.x;
            pRect->top = pPoint.y;
            break;
        case TopMiddle:
            pRect->top = pPoint.y;
            break;  
        case TopRight:
            pRect->right = pPoint.x;
            pRect->top = pPoint.y;
            break;  
        case SideRight:
            pRect->right = pPoint.x;
            break;  
        case BottomRight:
            pRect->right = pPoint.x;
            pRect->bottom = pPoint.y;
            break;  
        case BottomMiddle:
            pRect->bottom = pPoint.y;
            break;  
        case BottomLeft:
            pRect->left = pPoint.x;
            pRect->bottom = pPoint.y;
            break;  
        case SideLeft:
            pRect->left = pPoint.x;
            break;
    }
            
    // Apply minimum size
        
    if ((pRect->left != beforeRect.left)     && ((pRect->Width())  < nMinWidth))  
        pRect->left = beforeRect.right - nMinWidth;
    if ((pRect->right != beforeRect.right)   && ((pRect->Width())  < nMinWidth))  
        pRect->right = beforeRect.left + nMinWidth;
    if ((pRect->top != beforeRect.top)       && ((pRect->Height()) > -nMinHeight))  
        pRect->top = beforeRect.bottom + nMinHeight;
    if ((pRect->bottom != beforeRect.bottom) && ((pRect->Height()) > -nMinHeight))  
    pRect->bottom = beforeRect.top - nMinHeight;
        

    // if this is the Button Up event, set the object to the new size...

    if (nEvent == WM_LBUTTONUP)
        SetBoundingRect(pRect); // the new size

    return TRUE;    // let the view draw the XOR'd rectangle    
}

/////////////////////////////////////////////////////////////////////////////
void CGoObject::DrawXorRect(CDC* pDC)
{   
    POINT poly[5];
    CPen penGhost;
    penGhost.CreatePen(PS_SOLID, 1, RGB(128, 128, 128));    // grey ghost
    CPen* pOldPen = pDC->SelectObject(&penGhost);           // save old pen
    int oldROP = pDC->SetROP2(R2_XORPEN);
    CRect rect = m_rectBounding;
    poly[0].x = rect.left;
    poly[0].y = rect.top;
    poly[1].x = rect.right;
    poly[1].y = rect.top;
    poly[2].x = rect.right;
    poly[2].y = rect.bottom;
    poly[3].x = rect.left;
    poly[3].y = rect.bottom;
    poly[4].x = rect.left;
    poly[4].y = rect.top;
    pDC->Polyline(poly, 5);
    pDC->SetROP2(oldROP);
    pDC->SelectObject(pOldPen);  
}

/////////////////////////////////////////////////////////////////////////////

void CGoObject::GainedSelection(CGoSelection* pSelection)
{
    // the object has gained selection, it is time to set up resize handles
    // or whatever the object uses as selection highlighting.
    
    // by default, the object has 8 resize handles if resizable or a 
    // colored bounding rect if not.

    if (!IsResizable()) { //Èç¹ûobjectÊÇ²»ÄÜ¸Ä±ä´óÐ¡µÄ£¬ÄÇÃ´¾Í»­Ò»¸öÎ§ÈÆµÄ¾ØÐÎ¿ð£¬±íÊ¾Ñ¡ÖÐ.
        pSelection->CreateBoundingHandle (this);
		g_Debug.Output("CreateBoundingHandle()!\n");
        return;
    }

    int nWidth = GetWidth();
    int nHeight = GetHeight();

    CRect rect = GetBoundingRect();
    
//+ curber add. 
	g_Debug.Output("GetBoundingRect(): %d,%d,%d,%d\n", rect.left, rect.top, rect.right, rect.bottom);
//+ end.

    int x1 = rect.left;
    int x2 = rect.left + (nWidth/2);
    int x3 = rect.right;
    
    int y1 = rect.top;
    int y2 = rect.top - (nHeight/2);
    int y3 = rect.bottom;
    
    // Create the 4 handles on the outside corners
	//´´Á¢ËÄ¸ö½ÇµÄResizeHandle.
    pSelection->CreateResizeHandle (this, x1, y1, TopLeft,      TRUE);
    pSelection->CreateResizeHandle (this, x3, y1, TopRight,     TRUE);
    pSelection->CreateResizeHandle (this, x3, y3, BottomRight,  TRUE);
    pSelection->CreateResizeHandle (this, x1, y3, BottomLeft,   TRUE);
	g_Debug.Output("CreateResizeHandle() on the outside corners!\n");
    // if desired, create the 4 midpoint handles
    //   (note that if this property is changed while the object 
    //    is selected, the number of handles is not changed.)
    
    if (!Is4ResizeHandles())
    { //´´Á¢ËÄ±ßµÄÖÐ¼äÎ»ÖÃµÄResizeHandle
        pSelection->CreateResizeHandle (this, x2, y1, TopMiddle,    TRUE);
        pSelection->CreateResizeHandle (this, x3, y2, SideRight,    TRUE);
        pSelection->CreateResizeHandle (this, x2, y3, BottomMiddle, TRUE);
        pSelection->CreateResizeHandle (this, x1, y2, SideLeft,     TRUE);  
		g_Debug.Output("CreateResizeHandle() on the midpoint corners!\n");

    }

    return;
}

void CGoObject::LostSelection(CGoSelection* pSelection)
{
    pSelection->DeleteHandles (this);
    return;
}

void CGoObject::HideSelectionHandles(CGoSelection* pSelection)
{
    // The hide and show cycle can not just set the handles invisible,
    // because part of the "Show" action requires that the handles may
    // be in a new position (as the result of a move, for example).
    
    // This hook exists so that an object's handles can be hidden
    // without the object actually being told that its selection
    // is gone.
    
    pSelection->DeleteHandles (this);
    return;
}

void CGoObject::ShowSelectionHandles(CGoSelection* pSelection)
{
    GainedSelection(pSelection);
    return;
}

/////////////////////////////////////////////////////////////////////////////
// support for doing buttons

BOOL CGoObject::DoUncapturedMouseMove(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView)
{
    return FALSE;
}

BOOL CGoObject::DoLButtonClick(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView)
{
    return FALSE;
}

BOOL CGoObject::DoLButtonDblClk(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView)
{
    return FALSE;
}

BOOL CGoObject::DoRButtonDown(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView)
{
    return FALSE;
}

BOOL CGoObject::DoLButtonDown(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView)
{
    return FALSE;
}
                    
BOOL CGoObject::DoButtonDownLeave(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView)
{
    return FALSE;
}
                    
BOOL CGoObject::DoButtonDownEnter(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView)
{
    return FALSE;
}
                    
BOOL CGoObject::DoLButtonUp(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView)
{
    return FALSE;
} 
                    
/////////////////////////////////////////////////////////////////////////////
void CGoObject::Serialize(CArchive& ar)
{
    if (ar.IsStoring())
    {
        ar << m_rectBounding;
        ar << m_wFlags;
        ar << m_pParentArea; 
    }
    else
    {
        ar >> m_rectBounding;
        ar >> m_wFlags;        
        ar >> m_pParentArea;
        ASSERT(ar.m_pDocument->IsKindOf(RUNTIME_CLASS(CGoDocument)));
        m_pDocument = (CGoDocument*)ar.m_pDocument;
    }
}
                                 
