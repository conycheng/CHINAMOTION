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

// gogridvw.cpp : implementation of the CGoGridView class 

#include "gostdafx.h"
#include "goapp.h"
#include "gocliapp.h"   // for palette colors
#include "gogridvw.h"  
#include "gohandle.h"  

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

//------------------------------------------------------------------------------
// CGoGridView
//------------------------------------------------------------------------------

IMPLEMENT_DYNCREATE(CGoGridView, CGoView)

BEGIN_MESSAGE_MAP(CGoGridView, CGoView)
    //{{AFX_MSG_MAP(CGoGridView)
    //}}AFX_MSG_MAP
END_MESSAGE_MAP()

//------------------------------------------------------------------------------
// CGoGridView construction/destruction
//------------------------------------------------------------------------------

CGoGridView::CGoGridView()
{
    CClientApp* theapp = (CClientApp*)AfxGetApp();                                  
    int nUnit = theapp->GetPixelsPerUnit();         // default is 100. 
    int nScale = nUnit/100;                         // "1" in default case

    m_pointGridOrigin = GoGridOrigin;
    m_nGridWidthLoMM = GoGridWidth * nScale;
    m_nGridHeightLoMM = GoGridHeight * nScale;
    m_nGridSkewLoMM = GoGridSkew;

    m_GridStyle = GridInvisible;

    m_nObjectSpot = GoGridObjectSpot;

    m_snapMove = NoSnap;     
    m_snapResize = NoSnap;
    
    m_pStartPoints = NULL; 
    m_bSnapTopLeft = FALSE;
}

CGoGridView::~CGoGridView()
{
}    

//------------------------------------------------------------------------------
// CGoGridView Attribute Functions
//------------------------------------------------------------------------------

void CGoGridView::SetGridOrigin(CPoint pointOrigin)
{
    if (m_pointGridOrigin != pointOrigin)
    {
        m_pointGridOrigin = pointOrigin; 
        OnGridChange(ChangeDimensions);
    }
}

CPoint CGoGridView::GetGridOrigin() const 
{
    return m_pointGridOrigin;
}

//----------------------------------------

void CGoGridView::SetGridWidth(int nWidth)
{
    if (m_nGridWidthLoMM != nWidth)
    {
        m_nGridWidthLoMM = nWidth; 
        OnGridChange(ChangeDimensions);
    }
}

int CGoGridView::GetGridWidth() const 
{
    return m_nGridWidthLoMM;
}

//----------------------------------------

void CGoGridView::SetGridHeight(int nHeight)
{
    if (m_nGridHeightLoMM != nHeight)
    {
        m_nGridHeightLoMM = nHeight; 
        OnGridChange(ChangeDimensions);
    }
}

int CGoGridView::GetGridHeight() const 
{
    return m_nGridHeightLoMM;
}

//----------------------------------------

void CGoGridView::SetGridSkew(int nHeight)
{
    if (m_nGridSkewLoMM != nHeight)
    {
        m_nGridSkewLoMM = nHeight; 
        OnGridChange(ChangeDimensions);
    }
}

int CGoGridView::GetGridSkew() const 
{
    return m_nGridSkewLoMM;
}

//----------------------------------------

CPoint CGoGridView::GetGridLocation(int nRow, int nCol)
{
    // Calculate the location of a grid point.

    int nColSkew = 0;
    if ((nCol & 1) == 1) nColSkew = m_nGridSkewLoMM;

    int x = m_pointGridOrigin.x + nCol*m_nGridWidthLoMM;
    int y = m_pointGridOrigin.y + nColSkew - nRow*m_nGridHeightLoMM;

    return (CPoint(x,y));
}

//----------------------------------------

void CGoGridView::SetGridStyle(GridStyle styleCode)
{
    if (m_GridStyle != styleCode)
    {
        m_GridStyle = styleCode; 
        OnGridChange(ChangeStyle);
    }
}

CGoGridView::GridStyle CGoGridView::GetGridStyle() const 
{
    return m_GridStyle;
}

//----------------------------------------

void CGoGridView::SetObjectSpot(CGoObject::SpotNumber nSpot)
{
    if (m_nObjectSpot != nSpot)
    {
        m_nObjectSpot = nSpot; 
        OnGridChange(ChangeSpot);
    }
}

CGoObject::SpotNumber CGoGridView::GetObjectSpot() const
{
    return m_nObjectSpot;
}

//----------------------------------------

void CGoGridView::SetSnapMove(AutoSnap snapCode)
{
    if (m_snapMove != snapCode)
    {
        m_snapMove = snapCode; 
        OnGridChange(ChangeSnap);
    }
}

CGoGridView::AutoSnap CGoGridView::GetSnapMove() const 
{
    return m_snapMove;
}

//----------------------------------------

void CGoGridView::SetSnapResize(AutoSnap snapCode)
{
    if (m_snapResize != snapCode)
    {
        m_snapResize = snapCode; 
        OnGridChange(ChangeSnap);
    }
}

CGoGridView::AutoSnap CGoGridView::GetSnapResize() const 
{
    return m_snapResize;
}

//------------------------------------------------------------------------------
// CGoGridView Operations
//------------------------------------------------------------------------------

// SnapObject - snap one object to the nearest grid point.

void CGoGridView::SnapObject(CGoObject* pObject)
{
    SnapObject(pObject, m_nObjectSpot);
}

void CGoGridView::SnapObject(CGoObject* pObject, CGoObject::SpotNumber nSpot)
{
    // Find the nearest grid point.

    CPoint pointNearest = CalcSnapToForObject(pObject, pObject->GetSpotLocation(nSpot));
        //CalcNearestGridPosition(pObject->GetSpotLocation(nSpot));
    
    // Snap the Object Spot to that grid point.
    
    pObject->SetSpotLocation(nSpot, pointNearest);
}

// SnapObjects - Snap all objects to the nearest grid point.

void CGoGridView::SnapAllObjects()
{
    SnapAllObjects(m_nObjectSpot);
}

void CGoGridView::SnapAllObjects(CGoObject::SpotNumber nSpot)
{
    CGoDocument* pDocument = GetDocument();

    for (POSITION pos = pDocument->GetFirstObjectPos(); pos != NULL; )
    {
        // Get only top-level objects (i.e., don't look inside Areas).
        
        CGoObject* pObject = pDocument->GetNextObjectAtTop(pos);
        
        // Skip handles.
        
        if (pObject->IsKindOf(RUNTIME_CLASS(CGoHandle))) continue;
        
        // Snap one object to the grid.
        
        SnapObject(pObject, nSpot);
    }   
}

CPoint CGoGridView::CalcSnapToForObject(CGoObject* pObj, CPoint pointSpot)
{
    CPoint pt;
    if (pObj->CalcSnapPoint(this, pt, pointSpot)) return pt;    
    
    //:snap point calculation override
    return CalcNearestGridPosition(pointSpot);

}


//------------------------------------------------------------------------------
// CGoGridView Overridables
//------------------------------------------------------------------------------

void CGoGridView::OnGridChange(GridChange nHint)
{
    // Ignore a change during view construction.
    
    if (!m_hWnd) return;
    
    // Dispatch on the type of grid change.

    switch (nHint)
    {
        case ChangeDimensions: // some room here for optimization if grid isn't visible
        case ChangeStyle:
        {
            // Refresh the entire window to cause the grid to
            // be redisplayed (or erased).
            
            Invalidate(TRUE);   // TRUE = erase background
            break;
        }

        case ChangeSpot:
        case ChangeSnap:
            break;
    }
}

//------------------------------------------------------------------------------
// CGoGridView Implementation
//------------------------------------------------------------------------------

//----------------------------------------
// Override parent class
//----------------------------------------

void CGoGridView::DoDrawBackgroundDecoration(CDC* pDC)
{
    CGoView::DoDrawBackgroundDecoration(pDC);  // Need this for Evaluation background

    // Display the grid at the back of the view.
    
    CClientApp* theapp = (CClientApp*)AfxGetApp();                                  
    int nUnit = theapp->GetPixelsPerUnit();         // default is 100. 
    int nScale = nUnit/100;                         // "1" in default case

    switch (m_GridStyle)
    {
        // Dots
        
        case GridDot:
            DrawGridPoints(3*nScale, pDC);
            break;
            
        // Crosses
        
        case GridCross:
            DrawGridPoints(15*nScale, pDC);
            break;
            
        // Lines
        
        case GridLine:
            if (m_nGridSkewLoMM == 0)
                DrawGridLines(pDC);
            else
                DrawGridPoints(15*nScale, pDC);
            break;
    }
}

//----------------------------------------

BOOL CGoGridView::DrawGridPoints(int nRadius, CDC* pDC)
{
    CGoDocument* pDocument = GetDocument();

    // Get the invalidated rectangle of the view 
    // or the clipping region of the printer DC.

    CRect rectClip;
    pDC->GetClipBox(&rectClip);

    // Set up a solid black pen.

    CPen penSolidBlack;
    penSolidBlack.CreatePen(PS_SOLID, 1, RGB(0,0,0));
    CPen* pOldPen = pDC->SelectObject(&penSolidBlack);
    
    // Draw all grid points, row by row.
    
    int     nOriginX = m_pointGridOrigin.x;
    int     nOriginY = m_pointGridOrigin.y;
    CSize   sizeDoc = pDocument->GetDocumentSize();
    
    for (int nCol=0; (nOriginX + nCol*m_nGridWidthLoMM) < sizeDoc.cx; nCol++)
    {
        int nColSkew = 0;
        if ((nCol & 1) == 1) nColSkew = m_nGridSkewLoMM;

        for (int nRow = 0; (nOriginY + nColSkew - nRow*m_nGridHeightLoMM) > -sizeDoc.cy; nRow++)
        {
            // Calculate the coordinates of the grid point rectangle.

            int nCrossLeft = nOriginX + nCol*m_nGridWidthLoMM - nRadius;
            int nCrossRight = nOriginX + nCol*m_nGridWidthLoMM + nRadius;
            int nCrossTop = nOriginY + nColSkew - nRow*m_nGridHeightLoMM + nRadius;
            int nCrossBottom = nOriginY + nColSkew - nRow*m_nGridHeightLoMM - nRadius;

            // Skip grid points that are outside the clipping rectangle.

            if (nCrossTop < rectClip.bottom) continue;
            if (nCrossBottom > rectClip.top) continue;
            if (nCrossLeft > rectClip.right) continue;
            if (nCrossRight < rectClip.left) continue;
            
            // Draw the vertical stroke ("|").

            pDC->MoveTo((nOriginX + nCol*m_nGridWidthLoMM), nCrossTop);
            pDC->LineTo((nOriginX + nCol*m_nGridWidthLoMM), nCrossBottom);
            
            // Draw the horizontal stroke ("-").

            pDC->MoveTo(nCrossLeft, (nOriginY + nColSkew - nRow*m_nGridHeightLoMM));
            pDC->LineTo(nCrossRight, (nOriginY + nColSkew - nRow*m_nGridHeightLoMM));
        }
    }

    // Restore the previous pen.
    
    if (pOldPen) pDC->SelectObject(pOldPen);
        
    return TRUE;
}

//----------------------------------------

BOOL CGoGridView::DrawGridLines(CDC* pDC)
{
    CGoDocument* pDocument = GetDocument();

    // Get the invalidated rectangle of the view 
    // or the clipping region of the printer DC.

    CRect rectClip;
    pDC->GetClipBox(&rectClip);

    // Set up a dotted black pen.

    CPen penDottedBlack;
    penDottedBlack.CreatePen(PS_DOT, 1, RGB(0,0,0));
    CPen* pOldPen = pDC->SelectObject(&penDottedBlack);
    
    // Draw all grid points, row by row.
    
    int     nOriginX = m_pointGridOrigin.x;
    int     nOriginY = m_pointGridOrigin.y;
    CSize   sizeDoc = pDocument->GetDocumentSize();

    // Draw vertical lines, limited by the clipping rectangle.
    
    for (int nCol=0; (nOriginX + nCol*m_nGridWidthLoMM) < sizeDoc.cx; nCol++)
    {
        if ((nOriginX + nCol*m_nGridWidthLoMM) < rectClip.left) continue;
        if ((nOriginX + nCol*m_nGridWidthLoMM) > rectClip.right) break;

        pDC->MoveTo((nOriginX + nCol*m_nGridWidthLoMM), __min(nOriginY, rectClip.top));
        pDC->LineTo((nOriginX + nCol*m_nGridWidthLoMM), __max(-sizeDoc.cy, rectClip.bottom));
    }
    
    // Draw horizontal lines, limited by the clipping rectangle.

    for (int nRow = 0; (nOriginY - nRow*m_nGridHeightLoMM) > -sizeDoc.cy; nRow++)
    {
        if ((nOriginY - nRow*m_nGridHeightLoMM) > rectClip.top) continue;
        if ((nOriginY - nRow*m_nGridHeightLoMM) < rectClip.bottom) break;
        
        pDC->MoveTo(__max(nOriginX, rectClip.left), (nOriginY - nRow*m_nGridHeightLoMM));
        pDC->LineTo(__min(sizeDoc.cx, rectClip.right), (nOriginY - nRow*m_nGridHeightLoMM));
    }

    // Restore the previous pen.
    
    if (pOldPen) pDC->SelectObject(pOldPen);
        
    return TRUE;
}

//----------------------------------------

void CGoGridView::MoveSelection(CSize sizeOffset, CPoint pointLP, int nEvent)
{
    BOOL bSnapJump = (nEvent == WM_MOUSEMOVE) && (m_snapMove == SnapJump);
    BOOL bSnapJumpDone = (nEvent == WM_LBUTTONUP) && (m_snapMove == SnapJump);
    BOOL bSaveJumpStart;
    BOOL bSnapAfter = (nEvent == WM_LBUTTONUP) && (m_snapMove != NoSnap);
    
    // SnapJump initialization
    
    if (bSnapJump)
       if (bSaveJumpStart = (m_pStartPoints == NULL))
            m_pStartPoints = new POINT[m_pSelection->GetSelectedCount()];
    
    // Move the selected objects, one at a time.    

    POSITION pos = m_pSelection->GetFirstSelectedPos();

    for (int obj = 0; pos != NULL; obj++)
    {
        CGoObject* pObject = m_pSelection->GetNextSelected(pos);

        if (pObject->IsDraggable()) //** need:  && pObject->ParentIsNotSelected() here
        {
            // If this is not a jumpy move, simply move the Object by a small offset.
            
            if (!bSnapJump)
            {
                pObject->SetLocationOffset(pObject->GetTopLeft(), sizeOffset);
                
                // On LButtonUp, optionally snap the object to the grid.
                
                if (bSnapAfter) SnapObject(pObject);
            }
            
            // Otherwise, move the object from one grid point to the next.
                
            else
            {
                // Determine the current Object Spot location.

                CPoint  pointBefore = pObject->GetSpotLocation(m_nObjectSpot);
                
                // Save the starting Spot location.
                
                if (bSaveJumpStart)
                {
                    m_pStartPoints[obj].x = pointBefore.x;
                    m_pStartPoints[obj].y = pointBefore.y;
                }
                
                // Find the nearest grid point of the offset Object.

                CSize   sizeTotalOffset = pointLP - m_pointMouseDown;
                CPoint  pointSpotOffset(m_pStartPoints[obj].x + sizeTotalOffset.cx,
                                        m_pStartPoints[obj].y + sizeTotalOffset.cy);
                
                CPoint  pointAfter = CalcSnapToForObject(pObject, pointSpotOffset);
                
                // Set a new Object location only if the mouse has moved enough
                // to cause the Object to be closer to a new grid point.
                
                if (pointAfter != pointBefore)
                    pObject->SetSpotLocation(m_nObjectSpot, pointAfter);
            }            
        }
    }    
    
    // Delete the saved starting Spot locations on LButtonUp.
    
    if (bSnapJumpDone)
    {
        delete m_pStartPoints;
        m_pStartPoints = NULL;
    }
}

//----------------------------------------

void CGoGridView::CancelMoveSelection()
{
    // Delete the saved starting Spot locations.
    
    if (m_snapMove == SnapJump)
    {
        delete m_pStartPoints;
        m_pStartPoints = NULL;
    }
}

//----------------------------------------

void CGoGridView::HandleResizing(CClientDC* pDC, CPoint pPoint, int nEvent)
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
    
    // Determine whether resizing should snap to grid lines.
    
    if (((nEvent == WM_MOUSEMOVE) && (m_snapResize == SnapJump)) ||
        ((nEvent == WM_LBUTTONUP) && (m_snapResize != NoSnap)))
    {
        // Make believe that the mouse moved to the nearest grid line.
        
        switch (m_handlesHit)
        {
            case TopLeft:
            case TopRight:
            case BottomLeft:
            case BottomRight:
            {
                SnapPointHorizontal(pPoint);
                SnapPointVertical(pPoint);
                break;
            }
    
            case TopMiddle:
            case BottomMiddle:
            {
                SnapPointVertical(pPoint);
                break;
            }
    
            case SideLeft:
            case SideRight:
            {
                SnapPointHorizontal(pPoint);
                break;
            }
        }
    }
    
    // Finish up with standard CGoView resizing.
     
    CGoView::HandleResizing(pDC, pPoint, nEvent);
}

//----------------------------------------
// Helper functions
//----------------------------------------

CPoint CGoGridView::CalcNearestGridPosition(CPoint pointSpot)
{
    UINT nRow, nColumn;
    
    return CalcNearestGridPosition(pointSpot, nRow, nColumn);
}

CPoint CGoGridView::CalcNearestGridPosition(CPoint pointSpot, UINT& rnRow, UINT& rnColumn)
{
    // Determine the four nearest grid points:
    //
    //    A +
    //              + C
    //
    //           *            "*" is the Object Spot
    //    B +
    //              + D
    
    UINT nColAB, nColCD, nRowA, nRowB, nRowC, nRowD;
    
    CalcNearestColumns(pointSpot, nColAB, nColCD);
    CalcNearestRows(pointSpot, nColAB, nRowA, nRowB);
    CalcNearestRows(pointSpot, nColCD, nRowC, nRowD);
    
    // Use the Pythagorean Theorem to pick the nearest point.
    
    int nABx = m_pointGridOrigin.x + ((int)nColAB * m_nGridWidthLoMM);
    int nAy = m_pointGridOrigin.y + (((int)nColAB & 1) * m_nGridSkewLoMM) - ((int)nRowA * m_nGridHeightLoMM);
    int nBy = m_pointGridOrigin.y + (((int)nColAB & 1) * m_nGridSkewLoMM) - ((int)nRowB * m_nGridHeightLoMM);
    int nCDx = m_pointGridOrigin.x + ((int)nColCD * m_nGridWidthLoMM);
    int nCy = m_pointGridOrigin.y + (((int)nColCD & 1) * m_nGridSkewLoMM) - ((int)nRowC * m_nGridHeightLoMM);
    int nDy = m_pointGridOrigin.y + (((int)nColCD & 1) * m_nGridSkewLoMM) - ((int)nRowD * m_nGridHeightLoMM);
    
    float fABcx = (float)pointSpot.x - (float)nABx;     // Convert to float before multiplication.
    float fAcy = -(float)pointSpot.y - (-(float)nAy);
    float fSpotToA = fABcx * fABcx + fAcy * fAcy;
    float fBcy = -(float)nBy - (-(float)pointSpot.y);
    float fSpotToB = fABcx * fABcx + fBcy * fBcy;
    float fCDcx = (float)nCDx - (float)pointSpot.x;
    float fCcy = -(float)pointSpot.y - (-(float)nCy);
    float fSpotToC = fCDcx * fCDcx + fCcy * fCcy;
    float fDcy = -(float)nDy - (-(float)pointSpot.y);
    float fSpotToD = fCDcx * fCDcx + fDcy * fDcy;
    
    float nShortest = __min(fSpotToA, __min(fSpotToB, __min(fSpotToC, fSpotToD)));
   
    CPoint pointNearest;
    
    if (fSpotToA == nShortest || m_bSnapTopLeft)
    {
        rnRow = nRowA;
        rnColumn = nColAB;
        pointNearest.x = nABx;
        pointNearest.y = nAy;
    }
    else
    {
        if (fSpotToB == nShortest) 
        {
            rnRow = nRowB;
            rnColumn = nColAB;
            pointNearest.x = nABx;
            pointNearest.y = nBy;
        }
        else 
        {
            if (fSpotToC == nShortest)
            {
                rnRow = nRowC;
                rnColumn = nColCD;
                pointNearest.x = nCDx;
                pointNearest.y = nCy;
            }
            else
            {
                rnRow = nRowD;
                rnColumn = nColCD;
                pointNearest.x = nCDx;
                pointNearest.y = nDy;
            }
        }
    }
    
    // Return the nearest point.
    
    return (pointNearest);    
}

//----------------------------------------
    
void CGoGridView::CalcNearestColumns(CPoint pointSpot, UINT& rnLeftColumn, UINT& rnRightColumn)
{
    int nColumn = (pointSpot.x - m_pointGridOrigin.x) / m_nGridWidthLoMM;
    
    if (nColumn < 0)
    {
        rnLeftColumn = 0;
        rnRightColumn = 0;
    }
    else
    {
        rnLeftColumn = nColumn;
        rnRightColumn = nColumn + 1;
    }
}

void CGoGridView::CalcNearestRows(CPoint pointSpot, UINT nColumn, UINT& rnUpperRow, UINT& rnLowerRow)
{
    int nSkew = (int)(nColumn & 1) * m_nGridSkewLoMM;
    int nRow = (m_pointGridOrigin.y + nSkew - pointSpot.y) / m_nGridHeightLoMM;
    
    if (nRow <= 0)
    {
        rnUpperRow = 0;
        rnLowerRow = 0;
    }
    else
    {
        rnUpperRow = nRow;
        rnLowerRow = nRow + 1;
    }
}

//----------------------------------------

void CGoGridView::SnapPointHorizontal(CPoint& pPoint)
{
    UINT nLeftColumn, nRightColumn;
    
    CalcNearestColumns(pPoint, nLeftColumn, nRightColumn);

    int nLeftx = m_pointGridOrigin.x + (nLeftColumn * m_nGridWidthLoMM);
    int nRightx = m_pointGridOrigin.x + (nRightColumn * m_nGridWidthLoMM);
    
    if (abs(pPoint.x - nLeftx) < abs(pPoint.x - nRightx))
        pPoint.x = nLeftx;
    else    
        pPoint.x = nRightx;
}

void CGoGridView::SnapPointVertical(CPoint& pPoint)
{
    UINT nUpperRow, nLowerRow;
    
    CalcNearestRows(pPoint, 0, nUpperRow, nLowerRow);

    int nUppery = m_pointGridOrigin.y - (nUpperRow * m_nGridHeightLoMM);
    int nLowery = m_pointGridOrigin.y - (nLowerRow * m_nGridHeightLoMM);
    
    if (abs(pPoint.y - nUppery) < abs(pPoint.y - nLowery))
        pPoint.y = nUppery;
    else    
        pPoint.y = nLowery;
}

//------------------------------------------------------------------------------
// CGoGridView message handlers
//------------------------------------------------------------------------------

