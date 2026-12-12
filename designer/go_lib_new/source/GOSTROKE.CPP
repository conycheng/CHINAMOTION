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

// gostroke.cpp : implementation of the CGoStroke class
//   
  
#include "gostdafx.h"
#include "go.h"
#include "gostroke.h"
#include "goselect.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif


////////////////////////////////////////////////////////////////////////////
// CGoStroke
//

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoStroke, CGoDrawable, VERSIONABLE_SCHEMA|4)


int CGoStroke::n_xslop = 10;
int CGoStroke::n_yslop = 10;

/////////////////////////////////////////////////////////////////////////////
CGoStroke::CGoStroke()
{
    // this empty constructor should be used by serialization only
    m_bChangingBoundingRect = FALSE;
}

/////////////////////////////////////////////////////////////////////////////
CGoStroke::CGoStroke(UINT nPenWidth) : CGoDrawable(CPoint (0,0), CSize(0,0))
{
    SetPenWidth (nPenWidth);
    m_nHighlightWidth = 0;               // default, no highlight
    m_lHighlightColor = RGB(0,255,0);    // bright green
    m_bChangingBoundingRect = FALSE;
    m_bPolyBezier = FALSE;               // 
}

CGoStroke::~CGoStroke()
{
}

/////////////////////////////////////////////////////////////////////////////
void CGoStroke::GeometryChange(CRect* pRectPrevious)
{
    // recalculate all the points after a drag operation.  Note, CGoLink should never go through here...

    if (!m_bChangingBoundingRect) 
    {
        CPoint ptNew = GetLocation();
        CPoint ptPrev = pRectPrevious->TopLeft();
        CSize sizeOffset = (ptNew - ptPrev);
        
        for (int i=0; i < NumPoints(); i++) {  
            SetPointX(i, GetPoint(i)+sizeOffset);
        }
    }
}

/////////////////////////////////////////////////////////////////////////////
CGoObject* CGoStroke::Copy() const
{                     
    CGoObject* pObject = CGoDrawable::Copy();     // call the base class to create the object
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGoStroke)));                  
    CGoStroke* pStroke =(CGoStroke*) pObject;

    // Now, copy the relavent attributes

    pStroke->m_bChangingBoundingRect = m_bChangingBoundingRect;
    pStroke->m_nHighlightWidth = m_nHighlightWidth;
    pStroke->m_lHighlightColor = m_lHighlightColor;
    pStroke->m_bPolyBezier = m_bPolyBezier;

    // copy all the points
    pStroke->m_dwaPoints.RemoveAll();
    for (int i=0; i < m_dwaPoints.GetSize(); i++) {  
        pStroke->m_dwaPoints.Add(m_dwaPoints.GetAt(i));
    }

    return pObject;
}


/////////////////////////////////////////////////////////////////////////////
void CGoStroke::AddPoint(CPoint point)
{
    m_dwaPoints.Add(point.x);
    m_dwaPoints.Add(point.y);
}

void CGoStroke::SetPoint(int i, CPoint point)
{
    m_dwaPoints.SetAt(i*2,   point.x);
    m_dwaPoints.SetAt(i*2+1, point.y);
    
    FinishStroke();  // An expensive way but easy to set the bounding rectangle...
}

void CGoStroke::SetPointX(int i, CPoint point)
{
    // sets the point, but does not recompute bounding box.  Only for code that
    // plans to recompute bounding box itself...
    m_dwaPoints.SetAt(i*2,   point.x);
    m_dwaPoints.SetAt(i*2+1, point.y);
}

CPoint CGoStroke::GetPoint(int i) 
{
    return CPoint(m_dwaPoints[i*2], m_dwaPoints[i*2+1]); 
}

int CGoStroke::NumPoints() 
{
    return m_dwaPoints.GetSize()/2;
}


/////////////////////////////////////////////////////////////////////////////
BOOL CGoStroke::DrawObject(CDC* pDC)
{

    ////////////////////////////////////////////////////////
    // highlight support 
    ////////////////////////////////////////////////////////
    if (m_nHighlightWidth > 0) {
        CPen penHiLight;
        if (!penHiLight.CreatePen(PS_SOLID, m_nHighlightWidth, m_lHighlightColor))
            return FALSE;
        CPen* pOldPen = pDC->SelectObject(&penHiLight);

        //** this breakup into multiple draws doesn't work for Beziers.  therefore, 100 point maximum Bezier.

        int nPoints = NumPoints();
#define INNER_LOOP 100
        int j = 0;
        while (nPoints > 0) 
        {
            int nLoop = (nPoints > INNER_LOOP) ? INNER_LOOP : nPoints;
            POINT polypt[INNER_LOOP];
        
            for (int i=0; i < nLoop; i++) 
            {
                 polypt[i] = GetPoint(j);
                 j++;
            }
            if (!m_bPolyBezier)
                pDC->Polyline(polypt, nLoop);
            else
                pDC->PolyBezier(polypt, nLoop);
            nPoints = nPoints - nLoop;
        }
        pDC->SelectObject(pOldPen);
    }

    ////////////////////////////////////////////////////////
    // Normal draw
    ////////////////////////////////////////////////////////
    
    // set up the pen

    CPen *pPen, *pOldPen;
    PreparePen(pDC, pPen, pOldPen);

    int nPoints = NumPoints();
#define INNER_LOOP 100
    int j = 0;
    while (nPoints > 0) 
    {
        int nLoop = (nPoints > INNER_LOOP) ? INNER_LOOP : nPoints;
        POINT polypt[INNER_LOOP];
        
        for (int i=0; i < nLoop; i++) 
        {
             polypt[i] = GetPoint(j);
             j++;
        }
        if (!m_bPolyBezier)
            pDC->Polyline(polypt, nLoop);
        else
            pDC->PolyBezier(polypt, nLoop);
        nPoints = nPoints - nLoop;
    }
    PostPen(pDC, pPen, pOldPen);   

    return TRUE;
}

/* Obsolete?  Delete after V2.1 if no one complains...

/////////////////////////////////////////////////////////////////////////////
BOOL CGoStroke::DrawXorObject(CDC* pDC)
{
    CPen penStroke;
    if (!penStroke.CreatePen(PS_SOLID, 1, RGB(128,128,128)))
        return FALSE;
    CPen* pOldPen = pDC->SelectObject(&penStroke);
    int oldROP = pDC->SetROP2(R2_XORPEN);
    pDC->MoveTo(GetPoint(0));
    for (int i=1; i < NumPoints(); i++)
    {
        pDC->LineTo(GetPoint(i));
    }   
    pDC->SetROP2(oldROP);
    pDC->SelectObject(pOldPen);
    return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
void CGoStroke::HighlightXOR(CDC* pDC, CRect* pRect)
{
    CPen penStroke;
    if (!penStroke.CreatePen(PS_SOLID, 5, RGB(128,128,128)))
        return;
    CPen* pOldPen = pDC->SelectObject(&penStroke);
    int oldROP = pDC->SetROP2(R2_XORPEN);
    pDC->MoveTo(GetPoint(0));
    for (int i=1; i < NumPoints(); i++)
    {
        pDC->LineTo(GetPoint(i));
    }   
    pDC->SetROP2(oldROP);
    pDC->SelectObject(pOldPen);
    return;
}                                                                     

*/

/////////////////////////////////////////////////////////////////////////////

void CGoStroke::GainedSelection(CGoSelection* pSelection)
{
    // the stroke has gained selection, it is time to set up resize handles
    //SetHighlightColor(RGB(0,0,255));

    if (!IsResizable()) {
        pSelection->CreateBoundingHandle (this);    
        // Should use HighlightXOR here?  (need to override LostSelection if we do...)
        return;
    }
       
// Create a Handle for each point on the line...
    
    CPoint point;
    for (int i=0; i < NumPoints(); i++)
    {
        point = GetPoint(i);
        pSelection->CreateResizeHandle (this, point.x, point.y, i + GO_Handles_Last, TRUE);

        // Note that Stroke use the index+GO_Handles_Last of the point for the nHandleType Parameter...
        // We use index + GO_Handles_Last so that funny resize cursors don't appear...
    }
    
//	SetUpdateNeeded(TRUE); //curber+
    return;

}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoStroke::HandleResizing(CClientDC* pDC, CGoView* pView, CRect* pRect, CPoint pPoint, 
                               int nHandleHit, int nEvent, int, int)
{

    SetPoint (nHandleHit - GO_Handles_Last, pPoint);        // force the point in the Stroke to the new location
    SetUpdateNeeded(TRUE);

    // if this is the Button Up event, set the object to the new size...

//  if (nEvent == WM_LBUTTONUP)
//      SetBoundingRect(pRect); // the new size

    return FALSE;   // let the view draw the XOR'd rectangle    
}

/////////////////////////////////////////////////////////////////////////////
/////////////////////////////////////////////////////////////////////////////
static BOOL bPtOnLine;
static CPoint ptToCheck;

/////////////////////////////////////////////////////////////////////////////
void CALLBACK CheckPoint(int xPos, int yPos, LPSTR lphdc)
{ 

// check for point within 'slop' units of xpos, ypos    
// since this check is made in LP mode, it is sensitive to MAPPING_MODE

    if ((abs(ptToCheck.x - xPos) <= CGoStroke::n_xslop) &&
        (abs(ptToCheck.y - yPos) <= CGoStroke::n_yslop))
    {
        bPtOnLine = TRUE;
    }
}

/////////////////////////////////////////////////////////////////////////////                   
BOOL CGoStroke::PtInObject(CClientDC* pDC, CPoint ptToCheckLP, CPoint ptToCheckDP)
{
    //** Bezier hit testing must be improved.

    if (GetPolyBezier()) return CGoObject::PtInObject(pDC, ptToCheckLP, ptToCheckDP);

    // first, so a bounding box check with the bounding box expanded by "slop"

    // a simple check to see if the point to check
    // is contained within the bounding rectangle for this object.

    CRect rectNode = GetBoundingRect();

    // note that PtInRect only works for DP mode
    pDC->LPtoDP(&rectNode);
    rectNode.InflateRect(1,1);  // 1 pixel either way on bounding box check
    CPoint pt;
    pt.x = ptToCheckDP.x;
    pt.y = ptToCheckDP.y;
    if(!rectNode.PtInRect(pt)) return FALSE;
                    
//  n_xslop = 5;
//  n_yslop = 10;

    bPtOnLine = FALSE;
    ptToCheck.x = ptToCheckLP.x;
    ptToCheck.y = ptToCheckLP.y;
    
    FARPROC lpProc;
#ifndef _WIN32
    lpProc = ::MakeProcInstance((FARPROC)CheckPoint, 
                                (HINSTANCE)AfxGetInstanceHandle()); 
#else
    lpProc = (FARPROC)CheckPoint;
#endif

    // for each segment of the stroke, call LineDDA to get all the points along the line...
        
    int nFirstPoint = GetFirstPickPoint();
    int nLastPoint = GetLastPickPoint();

    CPoint ptStart = GetPoint(nFirstPoint);
    CPoint ptEnd;
    for (int i=nFirstPoint+1; i < nLastPoint; i++)
    {
        ptEnd = GetPoint(i);
        ::LineDDA(ptStart.x, ptStart.y, ptEnd.x, ptEnd.y, (LINEDDAPROC)lpProc, NULL);
        ptStart = ptEnd;
    }   

#ifndef _WIN32
    ::FreeProcInstance((FARPROC)lpProc);
#endif

    return bPtOnLine;
}

/////////////////////////////////////////////////////////////////////////////
// there two functions can be overriden to limit the points that can be selected 
// along a stroke.

int CGoStroke::GetFirstPickPoint()
{
    return 0;
}

int CGoStroke::GetLastPickPoint()
{
    return NumPoints();
}

/////////////////////////////////////////////////////////////////////////////
void CGoStroke::Serialize(CArchive& ar)
{
    CGoDrawable::Serialize(ar);
    if (ar.IsStoring())
    {
        m_dwaPoints.Serialize(ar);
        ar << m_nHighlightWidth;
        ar << m_lHighlightColor;
        ar << m_bPolyBezier;
    }
    else
    {
        // Loading, different versions of data on disk are possible

        int nVersion = ar.GetObjectSchema();
        switch(nVersion)        
        {
        case 3: 
            m_dwaPoints.Serialize(ar);
            m_nHighlightWidth = 0; 
            m_lHighlightColor = RGB(0,0,0);
            m_bPolyBezier = FALSE;
            break;        
        default:            
        case 4:
            // read in current version of this object
            m_dwaPoints.Serialize(ar);
            ar >> m_nHighlightWidth;
            ar >> m_lHighlightColor;
            ar >> m_bPolyBezier;
            break;        
        }
    }
}
 
void CGoStroke::StartStroke()
{
    m_dwaPoints.RemoveAll();
} 
 
/////////////////////////////////////////////////////////////////////////////
void CGoStroke::FinishStroke()
{
    // Calculate the bounding rectangle.  It's needed for smart
    // repainting.
    
    CRect rect;
    rect.SetRectEmpty();
    ASSERT (NumPoints() > 0);
    CPoint point = GetPoint(0);
    rect = CRect(point.x, point.y, point.x, point.y);

    for (int i=1; i < NumPoints(); i++)
    {
        // If the point lies outside of the accumulated bounding
        // rectangle, then inflate the bounding rect to include it.	
        point = GetPoint(i);
		//+ curber add. 
		g_Debug.Output("Point(%d):%d,%d\n", i, point.x, point.y);	    
		//+ end.	
        rect.left     = min(rect.left, point.x);
        rect.right    = max(rect.right, point.x);
        rect.top      = max(rect.top, point.y);
        rect.bottom   = min(rect.bottom, point.y);
    }

    // Add the pen width to the bounding rectangle.  This is necessary
    // to account for the width of the stroke when invalidating
    // the screen.
    int nGrow = GetPenWidth();  
    //if (nGrow == 0) nGrow = 1;  // force the rectangle to be a little bigger so
    nGrow = nGrow + 3;            // it doesn't get lost in the noise of Mapping Mode conversions.

    if (m_nHighlightWidth > nGrow) nGrow = m_nHighlightWidth; // use highlight if bigger?

    rect.left   = rect.left  - nGrow;
    rect.right  = rect.right + nGrow;
    rect.top    = rect.top   + nGrow;
    rect.bottom = rect.bottom - nGrow;
    
    // &&&&& code did the following FOREVER...
    //m_bChangingBoundingRect = TRUE;     // set this to true to tell GeometryChange not to record
                                        // a change in position.
    //SetBoundingRect(&rect);
    //m_bChangingBoundingRect = FALSE;

    // &&&&&... and was changed to the following on 11/12/96 to fix problem in hide/show labels in FVP
    // code copied from SetBoundingRect, with a little left out at the bottom
    m_rectPrevBounding = m_rectBounding;  // save old one
    SetPrevRectValid(TRUE);
	//+ curber add. 
	g_Debug.Output("CGoStroke::SetBoundingRectForce():%d,%d,%d,%d\n", rect.left, rect.top, rect.right, rect.bottom);	    
	//+ end.
    SetBoundingRectForce(rect.left, rect.top, rect.right, rect.bottom);
    SetUpdateNeeded(FALSE);     // False says "do not clear new rectangle on Invalidate
    SetPrevRectValid(FALSE);
    
    // &&&&& this stuff left out. (i.e. not copied from SetBoundingRect
    //GeometryChange(&m_rectPrevBounding);            // Give object a chance to do what it must
    //if (m_pParentArea) m_pParentArea->GeometryChangeChild(this);
    
    return;
}

/////////////////////////////////////////////////////////////////////////////
void CGoStroke::SetHighlightWidth(int nWidth)
{
    if (nWidth < m_nHighlightWidth) {
        SetUpdateNeeded(TRUE);               // erase (if getting smaller)
    }
    m_nHighlightWidth = nWidth;              // set new width
    if (NumPoints() > 0) 
    {
        FinishStroke();                          // new bounding rect
        SetUpdateNeeded(TRUE);                   // erase and paint again
    }
}

/////////////////////////////////////////////////////////////////////////////
void CGoStroke::SetHighlightColor(COLORREF rgb)
{
    m_lHighlightColor = rgb;
    SetUpdateNeeded(TRUE);                   // erase and paint again
}

/////////////////////////////////////////////////////////////////////////////
void CGoStroke::SetPolyBezier(BOOL bBezier)
{
    if (m_bPolyBezier == bBezier) return;  
    m_bPolyBezier = bBezier;
    SetUpdateNeeded(TRUE);
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoStroke::GetPolyBezier()
{
    return m_bPolyBezier;
}