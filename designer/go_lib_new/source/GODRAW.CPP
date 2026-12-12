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

// godraw.cpp : implementation of the CGoDrawable class
//   

// This class encapsulates all of the useful parts of Windows Pens and
// Brushes.  Drawable objects (Rectangles, Circles, etc) can be derived
// from this class to quickly pick up a useful set of drawing options.

// Note that there isn't any requirement in the library that requires a
// drawable to be a subclass of Drawable, drawable objects can be derived
// directly from CGoObject if desired.
  
#include "gostdafx.h"
#include "go.h"
#include "goimpl.h"

#include "goapp.h"      // for pen and brush cache access
#include "gocliapp.h"
#include "godraw.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGoDrawable

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoDrawable, CGoObject, VERSIONABLE_SCHEMA|5)

/////////////////////////////////////////////////////////////////////////////
CGoDrawable::CGoDrawable()
{
    // this empty constructor should be used by serialization only
}

/////////////////////////////////////////////////////////////////////////////
CGoDrawable::CGoDrawable(CRect* pRect) : CGoObject(pRect)
{
    Init();
} 

/////////////////////////////////////////////////////////////////////////////
CGoDrawable::CGoDrawable(CPoint location, CSize size) : CGoObject(location, size)
{
    Init();
} 

/////////////////////////////////////////////////////////////////////////////
void CGoDrawable::Init()
{
    m_wStockPen = BLACK_PEN;
    m_wPenStyle = PS_SOLID;
    m_wPenWidth = 0;
    CClientApp* theApp = (CClientApp*) AfxGetApp();
    m_colorPen = theApp->GetPaletteIndexBlack(); //black
    
    m_wStockBrush = WHITE_BRUSH;
    m_colorBrush = theApp->GetPaletteIndexWhite(); //white
}

/////////////////////////////////////////////////////////////////////////////
CGoDrawable::~CGoDrawable() {}   // Null destructor                                              

/////////////////////////////////////////////////////////////////////////////
CGoObject* CGoDrawable::Copy() const
{   
    CGoObject* pObject = CGoObject::Copy();     // call the base class to create the object
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGoDrawable)));                  
    CGoDrawable* pDrawable =(CGoDrawable*) pObject;

    pDrawable->m_wStockPen = m_wStockPen;   
    pDrawable->m_wPenStyle = m_wPenStyle;   
    pDrawable->m_wPenWidth = m_wPenWidth;   
    pDrawable->m_colorPen = m_colorPen; 
    pDrawable->m_wStockBrush = m_wStockBrush;   
    pDrawable->m_colorBrush = m_colorBrush; 

    return pObject;
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoDrawable::DrawObject(CDC* pDC)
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

//////////////////////////////////////////////////////////////////////////////
void CGoDrawable::PreparePen(CDC* pDC, CPen*& pPen, CPen*& pOldPen) 
{   
    CClientApp* theApp = (CClientApp*) AfxGetApp();
    pPen = theApp->AllocPen(m_wStockPen);               // allocates a CPen from lookaside list
    if (pPen == NULL) return;                           // return NULL if needed Pen is already selected into DC

    // if the Allocated Pen was a "Stock" Object, then the CPen is ready to go
    
    if (m_wStockPen == GoNoStock) {
        // use the pen attributes to create a pen
        if (!pPen->CreatePen(m_wPenStyle, m_wPenWidth, m_colorPen))
        {
            theApp->DeallocPen(pPen, m_wStockPen);  // create failed
            pOldPen = NULL;
            return;
        }
    }           
    pOldPen = pDC->SelectObject(pPen);
}

void CGoDrawable::PostPen(CDC* pDC, CPen* pPen, CPen* pOldPen) 
{
    if (!pPen) return;  // a pre-allocated stock pen, can just return here
    
    if (m_wStockPen == GoNoStock) 
    {
        pDC->SelectObject(pOldPen); // a non-stock pen, select the previous (stock)
        CClientApp* theApp = (CClientApp*) AfxGetApp();
        theApp->DeallocPen(pPen, m_wStockPen);
    }
    else ASSERT(TRUE);  // this shouldn't happen
}

//////////////////////////////////////////////////////////////////////////////
void CGoDrawable::PrepareBrush(CDC* pDC, CBrush*& pBrush, CBrush*& pOldBrush) 
{
    CClientApp* theApp = (CClientApp*) AfxGetApp();
    pBrush = theApp->AllocBrush(m_wStockBrush);
    if (pBrush == NULL) return;        // error, or same Brush as last time

    // if the Allocated Brush was a "Stock" Object, then the CBrush is ready to go

    if (m_wStockBrush == GoNoStock) {
        // use the brush attributes to create a brush
        if (!pBrush->CreateSolidBrush(m_colorBrush))
        {
            theApp->DeallocBrush(pBrush, m_wStockBrush);
            pOldBrush = NULL;
            return;
        }
    }       
    pOldBrush = pDC->SelectObject(pBrush);
}

void CGoDrawable::PostBrush(CDC* pDC, CBrush* pBrush, CBrush* pOldBrush) 
{
    if (!pBrush) return;    // a pre-allocated stock brush, can just return here  
    if (m_wStockBrush == GoNoStock) 
    {
        pDC->SelectObject(pOldBrush); // a non-stock brush, select the previous (stock) brush back
        CClientApp* theApp = (CClientApp*) AfxGetApp();
        theApp->DeallocBrush(pBrush, m_wStockBrush);
    }
    else ASSERT(TRUE);
}

//////////////////////////////////////////////////////////////////////////////
// Public members for Pen and Brush handling
//////////////////////////////////////////////////////////////////////////////

int CGoDrawable::SetStockPen(int nStockPen) 
{
    if (m_wStockPen == (WORD)nStockPen) return m_wStockPen; // if not really a change...

    ASSERT ((nStockPen >= WHITE_PEN && nStockPen <= NULL_PEN) || nStockPen == GoNoStock);
    int tmp = m_wStockPen;
    SetUpdateNeeded(TRUE);
    m_wStockPen = nStockPen;
    return tmp;
}

int CGoDrawable::SetPenStyle(int nPenStyle) 
{
    if (m_wPenStyle == (WORD)nPenStyle) return m_wPenStyle; // if not really a change...

    int tmp = m_wPenStyle;
    SetUpdateNeeded(TRUE);
    m_wPenStyle = nPenStyle;
    if (m_wPenWidth > 1) m_wPenStyle = PS_INSIDEFRAME;  // to avoid overspilling bounding rect
    return tmp;
}

int CGoDrawable::SetPenWidth(int nPenWidth) 
{
    if (m_wPenWidth == (WORD)nPenWidth) return m_wPenWidth; // if not really a change...

    int tmp = m_wPenWidth;
    SetUpdateNeeded(TRUE);
    m_wPenWidth = nPenWidth;
    
    if (m_wPenWidth > 1) SetPenStyle(PS_INSIDEFRAME);   // to avoid overspilling bounding rect
    return tmp;
}

COLORREF CGoDrawable::SetPenColor(COLORREF penColor)
{                                                  
    CClientApp* theApp = (CClientApp*) AfxGetApp();
    COLORREF color2 = theApp->GetPaletteIndex(penColor); 
    if (m_colorPen == color2) return m_colorPen;  // if not really a change...
    
    SetUpdateNeeded(TRUE);

    COLORREF tmp = m_colorPen;
    m_colorPen = color2; 
    return tmp;
}

int CGoDrawable::SetStockBrush(int nStockBrush) 
{
    if (m_wStockBrush == (WORD)nStockBrush) return m_wStockBrush;   // if not really a change...

    ASSERT ((nStockBrush >= WHITE_BRUSH && nStockBrush <= NULL_BRUSH) || nStockBrush == GoNoStock);

    int tmp = m_wStockBrush;
    SetUpdateNeeded(TRUE);
    m_wStockBrush = nStockBrush;
    return tmp;
}

COLORREF CGoDrawable::SetBrushColor(COLORREF brushColor)
{                                                  
    CClientApp* theApp = (CClientApp*) AfxGetApp();
    COLORREF color2 = theApp->GetPaletteIndex(brushColor);
    if (m_colorBrush == color2) return m_colorBrush;    // if not really a change...

    COLORREF tmp = m_colorBrush;
    SetUpdateNeeded(TRUE);
    m_colorBrush = color2;
    return tmp;
}

/////////////////////////////////////////////////////////////////////////////
// CGoDrawable diagnostics

#ifdef _DEBUG
void CGoDrawable::AssertValid() const
{

}

void CGoDrawable::Dump(CDumpContext& dc) const
{
//  dc << _T(" refcnt: ") << m_nRefCnt << _T(" MaxW:") << m_nWidthWhenAllocated;
//  CPalette::Dump(dc);

    CGoObject::Dump(dc);
    COLORREF PalIndexBit = PALETTEINDEX(0);
    if ( (m_colorPen & PalIndexBit) >  0)
    {
        // if the PALETTEINDEX bit is set, this is a palette index, not an RGB 
        COLORREF tmp = m_colorPen & ~PalIndexBit;
        dc << _T(" Pen Idx:") << tmp;
    }
    else
    {
        dc << _T("Pen RGB:") << m_colorPen;
    }

}

#endif //_DEBUG
 

/////////////////////////////////////////////////////////////////////////////
void CGoDrawable::Serialize(CArchive& ar)
{
    if (ar.IsStoring())
    {
        CGoObject::Serialize(ar);
        
        ARC_WORD(m_wStockPen);
        ARC_WORD(m_wPenStyle);
        ARC_WORD(m_wPenWidth);
        ar << m_colorPen;
        ARC_WORD(m_wStockBrush);
        ar << m_colorBrush;
    }
    else
    {
		WORD stock = 0;
        int nVersion = ar.GetObjectSchema();
		// we now need to handle DC_BRUSH and DC_PEN as standard stock objects
		// but these might conflict with older allocated custom objects

        CGoObject::Serialize(ar);
        
        //DEARC_WORD(m_wStockPen);
		ar >> stock;
		if (nVersion < 5 && stock >= 17)
		    stock += GO_STOCK_LAST-17;
		m_wStockPen = stock;

        DEARC_WORD(m_wPenStyle);
        DEARC_WORD(m_wPenWidth);
        ar >> m_colorPen;

        //DEARC_WORD(m_wStockBrush);
		ar >> stock;
		if (nVersion < 5 && stock >= 17)
			stock += GO_STOCK_LAST-17;
		m_wStockBrush = stock;

        ar >> m_colorBrush;
        
    }
}
                             
