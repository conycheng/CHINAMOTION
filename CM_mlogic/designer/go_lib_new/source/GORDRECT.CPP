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

// gordrect.cpp : implementation of the CGoRoundRectangle class
//   

// interface to the Windows RoundRect
  
#include "gostdafx.h"
#include "go.h"
#include "gordrect.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGoRoundRectangle

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoRoundRectangle, CGoDrawable, 2)

/////////////////////////////////////////////////////////////////////////////
CGoRoundRectangle::CGoRoundRectangle()
{
    // this empty constructor should be used by serialization only
}

/////////////////////////////////////////////////////////////////////////////
CGoRoundRectangle::CGoRoundRectangle(CRect* pRect) : CGoDrawable(pRect)
{
}

/////////////////////////////////////////////////////////////////////////////
CGoRoundRectangle::CGoRoundRectangle(CPoint location, CSize size, CPoint corner) : CGoDrawable (location, size)
{
    m_ptCorner = corner;
}

/////////////////////////////////////////////////////////////////////////////
CGoRoundRectangle::~CGoRoundRectangle() {}    // Null destructor
                                                 
/////////////////////////////////////////////////////////////////////////////
CGoObject* CGoRoundRectangle::Copy() const
{   
    CGoObject* pObject = CGoDrawable::Copy();       // call the base class to create the object
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGoRoundRectangle)));                  
    CGoRoundRectangle* pRdRect =(CGoRoundRectangle*) pObject;

    pRdRect->m_ptCorner = m_ptCorner;

    return pObject;
}

/////////////////////////////////////////////////////////////////////////////
CPoint CGoRoundRectangle::SetCorner(CPoint corner)
{
    // Set a new corner size
    CPoint retPt = m_ptCorner;
    m_ptCorner = corner;
    SetUpdateNeeded(TRUE);
    return retPt;
}


/////////////////////////////////////////////////////////////////////////////
BOOL CGoRoundRectangle::DrawObject(CDC* pDC)
{
    if (!CGoObject::IsVisible()) return TRUE;

// set up the pen

    CPen *pPen, *pOldPen;
    PreparePen(pDC, pPen, pOldPen);

// set up the brush
    
    CBrush *pBrush, *pOldBrush;
    PrepareBrush(pDC, pBrush, pOldBrush);
                   
// Draw the Area                   
                   
    pDC->RoundRect(m_rectBounding, m_ptCorner);

// Clean up and exit
    
    PostPen(pDC, pPen, pOldPen);  
    PostBrush(pDC, pBrush, pOldBrush);

    return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
void CGoRoundRectangle::Serialize(CArchive& ar)
{
    if (ar.IsStoring())
    {
        CGoDrawable::Serialize(ar);
        ar << m_ptCorner;
    }
    else
    {
        CGoDrawable::Serialize(ar);
        ar >> m_ptCorner;
    }
}
                             
