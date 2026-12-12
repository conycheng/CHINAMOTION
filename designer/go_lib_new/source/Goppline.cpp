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

// goppline.cpp : implementation of the CGoPolyPolyline class
//   

// This class changes the draw logic of CGoStroke to create a 
// Polygon instead of a set of points.
 
#include "gostdafx.h"
#include "go.h"
#include "goppline.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGoPolyPolyline

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoPolyPolyline, CGoStroke, VERSIONABLE_SCHEMA|4)

/////////////////////////////////////////////////////////////////////////////
CGoPolyPolyline::CGoPolyPolyline()
{
    // this empty constructor should be used by serialization only
    m_dbgTrace = FALSE;
}

/////////////////////////////////////////////////////////////////////////////
CGoPolyPolyline::CGoPolyPolyline(UINT nPenWidth) : CGoStroke (nPenWidth)
{   
    m_dbgTrace = FALSE;
}

/////////////////////////////////////////////////////////////////////////////
CGoPolyPolyline::~CGoPolyPolyline()
{
}

/////////////////////////////////////////////////////////////////////////////
CGoObject* CGoPolyPolyline::Copy() const
{                     
    CGoObject* pObject = CGoStroke::Copy();     // call the base class to create the object
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGoPolyPolyline)));                  
    CGoPolyPolyline* pPoly =(CGoPolyPolyline*) pObject;

    // Now, copy the relavent attributes

    //pStroke->m_sizeCurrOffset = m_sizeCurrOffset;  
    pPoly->m_bMoveTo = FALSE;
    pPoly->m_dwSegments.RemoveAll();
    for (int i=0; i < m_dwSegments.GetSize(); i++) {  
        pPoly->m_dwSegments.Add(m_dwSegments.GetAt(i));
    }

    return pObject;
}

/////////////////////////////////////////////////////////////////////////////
void CGoPolyPolyline::StartStroke()
{
    m_bMoveTo = FALSE;
    m_dwSegments.RemoveAll();
    CGoStroke::StartStroke();
}

/////////////////////////////////////////////////////////////////////////////
void CGoPolyPolyline::FinishStroke()
{

    if (m_bMoveTo) {
        if (m_dbgTrace) TRACE(_T("FinishStroke with a MoveTo last, missing a Lineto?\n"));
        m_dwSegments.RemoveAt(m_dwSegments.GetUpperBound());    // remove last segment 
        RemovePoint(NumPoints()-1);      // remove last point
    }

    m_bMoveTo = FALSE;  // in case Finish is called again.
    CGoStroke::FinishStroke();
}

/////////////////////////////////////////////////////////////////////////////
void CGoPolyPolyline::MoveTo(CPoint pt)
{
    if (!m_bMoveTo) {
        m_dwSegments.Add(1);
        AddPoint(pt);
        if (m_dbgTrace) TRACE(_T("\nMoveTo...[%d]: %d,%d"),NumPoints(),pt.x,pt.y);
    } else {
        // Overwrite previous Moveto
        int nLast = NumPoints()-1;
        SetPointX(nLast, pt);
        if (m_dbgTrace) TRACE(_T("\nDouble MoveTo...[%d]: %d,%d"),NumPoints(),pt.x,pt.y);
    }
    
    m_bMoveTo = TRUE;
}


/////////////////////////////////////////////////////////////////////////////
void CGoPolyPolyline::LineTo(CPoint pt)
{
    m_bMoveTo = FALSE;
    int nLast = m_dwSegments.GetUpperBound();
    ASSERT(nLast >= 0);

    int nPoints = m_dwSegments.GetAt(nLast);
    m_dwSegments.SetAt(nLast, nPoints+1);
    AddPoint(pt);
    if (m_dbgTrace) TRACE(_T("\nLineTo...[%d]: %d,%d"),NumPoints(),pt.x,pt.y);

}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoPolyPolyline::DrawObject(CDC* pDC)
{
    if (!IsVisible()) return TRUE;    

// set up the pen

    CPen *pPen, *pOldPen;
    PreparePen(pDC, pPen, pOldPen);

    int nPoints = NumPoints();

    LPPOINT polypt = new POINT[nPoints];
    LPDWORD polyNumPts = new DWORD[nPoints];   // bigger than needed
    
    // Set up vector of Points
    for (int i=0; i < nPoints; i++) {
        polypt[i] = GetPoint(i);
    }

    // set up vector of segment counts
    for (i=0; i < m_dwSegments.GetSize(); i++) {  
        polyNumPts[i] = m_dwSegments.GetAt(i);
        if (polyNumPts[i] == 1) {
           if (m_dbgTrace) TRACE(_T("Polypolyline segment with only 1 point\n"));
        }
    }
    
    BOOL bOK = pDC->PolyPolyline(polypt, polyNumPts, m_dwSegments.GetSize() );

    
    delete [] polypt;
    delete [] polyNumPts;
    
// Clean up and exit
    
    PostPen(pDC, pPen, pOldPen);  
        
    return TRUE;
}

///////////////////////////////////////////////////////////////////////////// 
BOOL CGoPolyPolyline::PtInObject(CClientDC* pDC, CPoint ptToCheckLP, CPoint ptToCheckDP)
{
    // First, do the simple point-in-object (Bounding Rectangle) check.
    if (!CGoObject::PtInObject(pDC, ptToCheckLP, ptToCheckDP)) return FALSE;
    
    // the object is inside the rectangle, see if it is inside the polygon
    // by creating a polygon region and testing for a hit there.

    return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
void CGoPolyPolyline::Serialize(CArchive& ar)
{
    CGoStroke::Serialize(ar);
    if (ar.IsStoring())
    {
    }
    else
    {   
    }
}
                               
