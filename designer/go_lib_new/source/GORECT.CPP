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

// gorect.cpp : implementation of the CGoRectangle class
//   

// This class encapsulates all of the useful parts of Windows Pens and
// Brushes.  Drawable objects (Rectangles, Circles, etc) can be derived
// from this class to quickly pick up a useful set of drawing options.

// Note that there isn't any requirement in the library that requires a
// drawable to be a subclass of Drawable, drawable objects can be derived
// directly from CGoObject if desired.
  
#include "gostdafx.h"
#include "go.h"
#include "gorect.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGoRectangle

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoRectangle, CGoDrawable, 2)

/////////////////////////////////////////////////////////////////////////////
CGoRectangle::CGoRectangle()
{
    // this empty constructor should be used by serialization only
}

/////////////////////////////////////////////////////////////////////////////
CGoRectangle::CGoRectangle(CRect* pRect) : CGoDrawable(pRect)
{
}

/////////////////////////////////////////////////////////////////////////////
CGoRectangle::CGoRectangle(CPoint location, CSize size) : CGoDrawable (location, size)
{
}

/////////////////////////////////////////////////////////////////////////////
CGoRectangle::~CGoRectangle() {}    // Null destructor
                                                 
/////////////////////////////////////////////////////////////////////////////
CGoObject* CGoRectangle::Copy() const
{   
    CGoObject* pObject = CGoDrawable::Copy();       // call the base class to create the object
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGoRectangle)));                  
    CGoRectangle* pDrawable =(CGoRectangle*) pObject;

    return pObject;
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoRectangle::DrawObject(CDC* pDC)
{
    if (!CGoObject::IsVisible()) return TRUE;

// set up the pen

    CPen *pPen, *pOldPen;
    PreparePen(pDC, pPen, pOldPen);

// set up the brush
    
    CBrush *pBrush, *pOldBrush;
    PrepareBrush(pDC, pBrush, pOldBrush);
                   
// Draw the Area                   
                   
    pDC->Rectangle(m_rectBounding);

// Clean up and exit
    
    PostPen(pDC, pPen, pOldPen);  
    PostBrush(pDC, pBrush, pOldBrush);
        
    return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
void CGoRectangle::Serialize(CArchive& ar)
{
    if (ar.IsStoring())
    {
        CGoDrawable::Serialize(ar);
    }
    else
    {
        CGoDrawable::Serialize(ar);
    }
}
                             
