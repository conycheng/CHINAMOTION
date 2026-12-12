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

// gopoly.cpp : implementation of the CGoPolygon class
//   

// This class changes the draw logic of CGoStroke to create a 
// Polygon instead of a set of points.
 
#include "gostdafx.h"
#include "go.h"
#include "gopoly.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGoPolygon

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoPolygon, CGoStroke, VERSIONABLE_SCHEMA|4)

/////////////////////////////////////////////////////////////////////////////
CGoPolygon::CGoPolygon()
{
    // this empty constructor should be used by serialization only
    m_nPolyFillMode = ALTERNATE;
}

/////////////////////////////////////////////////////////////////////////////
CGoPolygon::CGoPolygon(UINT nPenWidth, int nStockBrush) : CGoStroke (nPenWidth)
{                                                                              
    SetStockBrush(nStockBrush);
    m_nPolyFillMode = ALTERNATE;
}

/////////////////////////////////////////////////////////////////////////////
CGoPolygon::~CGoPolygon()
{
}

/////////////////////////////////////////////////////////////////////////////
int CGoPolygon::SetPolyFillMode(int nMode)
{
    int prev = m_nPolyFillMode;
    
    ASSERT (nMode == WINDING || nMode == ALTERNATE);
    m_nPolyFillMode = nMode;
    return prev;
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoPolygon::DrawObject(CDC* pDC)
{
    if (!IsVisible()) return TRUE;    

// set up the pen

    CPen *pPen, *pOldPen;
    PreparePen(pDC, pPen, pOldPen);

// set up the brush
    
    CBrush *pBrush, *pOldBrush;
    PrepareBrush(pDC, pBrush, pOldBrush);

    int nPoints = NumPoints();
	//+ curber add.
	//	g_Debug.Output("File:%s Line:%d  ¶à±ßÐÍµÄPointÊý=%d\n", __FILE__, __LINE__, nPoints);	
	//+ end.

    LPPOINT polypt = new POINT[nPoints];
            
    for (int i=0; i < nPoints; i++) 
        polypt[i] = GetPoint(i);
    
    if (m_nPolyFillMode == WINDING) pDC->SetPolyFillMode(WINDING);   // ALTERNATE is the default, and only other choice
    pDC->Polygon(polypt, nPoints);
    if (m_nPolyFillMode == WINDING) pDC->SetPolyFillMode(ALTERNATE); // switch it back
    
    delete [] polypt;
    
// Clean up and exit
    
    PostPen(pDC, pPen, pOldPen);  
    PostBrush(pDC, pBrush, pOldBrush);
        
    return TRUE;
}

///////////////////////////////////////////////////////////////////////////// 
BOOL CGoPolygon::PtInObject(CClientDC* pDC, CPoint ptToCheckLP, CPoint ptToCheckDP)
{
    // First, do the simple point-in-object (Bounding Rectangle) check.
    if (!CGoObject::PtInObject(pDC, ptToCheckLP, ptToCheckDP)) return FALSE;
    
    // the object is inside the rectangle, see if it is inside the polygon
    // by creating a polygon region and testing for a hit there.

    int nPoints = NumPoints();

    CPoint* polypt = (CPoint*)new BYTE[nPoints * sizeof(CPoint)];
            
    for (int i=0; i < nPoints; i++)
        polypt[i] = GetPoint(i);
    
    CRgn rgnPolygon;
    if (!rgnPolygon.CreatePolygonRgn(polypt, nPoints, m_nPolyFillMode))
    {
        TRACE0("CGoPolygon::PtInObject, Error creating Region\n");
        delete [] polypt;
        return TRUE; // some error, return true since we know the pointer is inside bounding rect.
    }

    delete [] polypt;

    return rgnPolygon.PtInRegion (ptToCheckLP.x, ptToCheckLP.y);
}

/////////////////////////////////////////////////////////////////////////////
CGoObject* CGoPolygon::Copy() const
{                     
    CGoObject* pObject = CGoStroke::Copy();     // call the base class to create the object
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGoPolygon)));                  
    CGoPolygon* pPoly =(CGoPolygon*) pObject;

    // Now, copy the relavent attributes

    pPoly->m_nPolyFillMode = m_nPolyFillMode;
    return pObject;
}

/////////////////////////////////////////////////////////////////////////////
void CGoPolygon::Serialize(CArchive& ar)
{
    CGoStroke::Serialize(ar);
    if (ar.IsStoring())
    {
        ar << (WORD)m_nPolyFillMode;       
    }
    else
    {   
        WORD w;
        ar >> w;
        m_nPolyFillMode = w;
    }
}
                               
