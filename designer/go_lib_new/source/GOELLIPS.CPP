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

// goellips.cpp : implementation of the CGoEllipse class
//   

// This class draws an ellipse that fills the bounding rectangle
 
#include "gostdafx.h"
#include "go.h"
#include "goellips.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGoEllipse

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoEllipse, CGoDrawable, 2)

/////////////////////////////////////////////////////////////////////////////
CGoEllipse::CGoEllipse()
{
    // this empty constructor should be used by serialization only
}

/////////////////////////////////////////////////////////////////////////////
CGoEllipse::CGoEllipse(CPoint location, CSize size) : CGoDrawable (location, size)
{
}

/////////////////////////////////////////////////////////////////////////////
CGoEllipse::~CGoEllipse()
{
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoEllipse::DrawObject(CDC* pDC)
{
    if (!CGoObject::IsVisible()) return TRUE;

// set up the pen

    CPen *pPen, *pOldPen;
    PreparePen(pDC, pPen, pOldPen);

// set up the brush
    
    CBrush *pBrush, *pOldBrush;
    PrepareBrush(pDC, pBrush, pOldBrush);
                   
    pDC->Ellipse(GetBoundingRect());
    
// Clean up and exit
    
    PostPen(pDC, pPen, pOldPen);  
    PostBrush(pDC, pBrush, pOldBrush);
        
    return TRUE;
}

///////////////////////////////////////////////////////////////////////////// 
BOOL CGoEllipse::PtInObject(CClientDC* pDC, CPoint ptToCheckLP, CPoint ptToCheckDP)
{
    // return if the point is inside the ellipse

	// setup 
	CPoint pt = ptToCheckLP;
	CRect rect = GetBoundingRect();
	int x1 = rect.left;
	int x2 = rect.right;
	int y1 = rect.top;
	int y2 = rect.bottom;

	// Determine radii                       
	double a = (x2 - x1) / 2;
	double b = (y2 - y1) / 2;
	
	// Determine x, y
	double x = pt.x - (x1 + x2) / 2;
	double y = pt.y - (y1 + y2) / 2;
	
	// Apply ellipse formula
	return ((x * x) / (a * a) + (y * y) / (b * b) <= 1);
}

/////////////////////////////////////////////////////////////////////////////
void CGoEllipse::Serialize(CArchive& ar)
{
    CGoDrawable::Serialize(ar);
    if (ar.IsStoring())
    {       
    }
    else
    {
    }
}
                               
