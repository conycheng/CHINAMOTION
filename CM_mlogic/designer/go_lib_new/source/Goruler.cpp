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

// GoRuler.cpp : implementation of the CGoRuler class
//   

// interface to the CGoRuler
  
#include "gostdafx.h"
#include "go.h"
#include "goview.h"
#include "goruler.h"
#include "godoc.h"
#include "gotext.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGoRuler

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoRuler, CGoRectangle, 2)

/////////////////////////////////////////////////////////////////////////////
CGoRuler::CGoRuler()
{
    // this empty constructor should be used by serialization only
}

/////////////////////////////////////////////////////////////////////////////
CGoRuler::CGoRuler(CRect* pRect) : CGoRectangle(pRect)
{
    Init();
}

/////////////////////////////////////////////////////////////////////////////
CGoRuler::CGoRuler(CPoint location, CSize size) : CGoRectangle (location, size)
{
    Init();
}

/////////////////////////////////////////////////////////////////////////////
CGoRuler::~CGoRuler() {}    // Null destructor


/////////////////////////////////////////////////////////////////////////////
void CGoRuler::Init()
{

    // make it "wood" color

    m_rgbBrush = RGB(243,204,115);
    m_rgbPen = RGB(0,0,0);          //** Pen color not implemented yet

    SetBrushColor(m_rgbBrush);
    SetStockBrush(GoNoStock);
    m_sFont = CGoText::DefaultFaceName;

    m_sAdvert = _T("GO++ from Northwoods Software -- www.nwoods.com");

    m_nScale = 0;  // default to mm
}
                                                 
/////////////////////////////////////////////////////////////////////////////
CGoObject* CGoRuler::Copy() const
{   
    CGoObject* pObject = CGoRectangle::Copy();       // call the base class to create the object
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGoRuler)));                  
    CGoRuler* pRuler =(CGoRuler*) pObject;

    pRuler->m_sFont = m_sFont;
    pRuler->m_sAdvert = m_sAdvert;
    pRuler->m_nScale = m_nScale; 
    pRuler->m_rgbBrush = m_rgbBrush;
    pRuler->m_rgbPen = m_rgbPen;

    return pObject;
}

/////////////////////////////////////////////////////////////////////////////
void CGoRuler::SetFont(const CString& sFont)
{
    m_sFont = sFont;
    SetUpdateNeeded(TRUE);
}

/////////////////////////////////////////////////////////////////////////////
void CGoRuler::SetScale(int nScale)
{
    if (nScale > 2) nScale = 0; // larger than max, reset to 0
    m_nScale = nScale;
    SetUpdateNeeded(TRUE);
}

/////////////////////////////////////////////////////////////////////////////
void CGoRuler::SetRulerColor(COLORREF rgb)
{
    m_rgbBrush = rgb;
    SetUpdateNeeded(TRUE);
}

/////////////////////////////////////////////////////////////////////////////
void CGoRuler::SetPenColor(COLORREF rgb)
{
    m_rgbPen = rgb;
    SetUpdateNeeded(TRUE);

}

/////////////////////////////////////////////////////////////////////////////
void CGoRuler::SetAdvertisement(const CString& sAdvert)
{
    m_sAdvert = sAdvert;
    SetUpdateNeeded(TRUE);
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoRuler::DrawObject(CDC* pDC)
{
    if (!CGoObject::IsVisible()) return TRUE;

    // first, fill the background
    CGoRectangle::DrawObject(pDC);

    int nUnits = GetDocument()->GetUnitSize();  // number of units per CM
    CRect rect = GetBoundingRect();
    
    // determine whether horizontal or vertical
    BOOL bHorizontal = TRUE;
    int length = GetWidth();          
    int height = GetHeight();
    if (GetHeight() > GetWidth()) {
        bHorizontal = FALSE;
        length = GetHeight();
        height = GetWidth(); 
    }
    
    // Now, draw the ruler's markings.
    
	CGoView* pView = NULL;
    int nScale = 100;  // assume 100 if we can't get view for some reason.
    if (m_pDocument) pView = m_pDocument->GetCurrentDrawView();
	if (pView) nScale = pView->GetScale();

    double fScaleFactor = 100.0 / nScale;

    CFont font;
    int nFontSize = int(((double)nUnits/2.7)*fScaleFactor);
    BOOL bOK = font.CreateFont(nFontSize, 0, 0, 0, FW_NORMAL, 0, 0, 0, 
        ANSI_CHARSET, OUT_TT_PRECIS, CLIP_TT_ALWAYS, DEFAULT_QUALITY, 
        DEFAULT_PITCH, m_sFont);
    CFont* pOldFont = pDC->SelectObject(&font);
    if (!pOldFont) TRACE0("CGoText: Error doing SelectObject on Font\n");
    int nOldMode = pDC->SetBkMode(TRANSPARENT);
    
    CString sScale = _T("mm");
    int nScaleMultiplier = 1;
    int nXUnits = nUnits;
    int nSmallMarksPerUnit = 10;


    switch (m_nScale) {

    case 0: // mm (default)
    default:
        nScaleMultiplier = 10;
        break;

    case 1: // cm
        sScale = _T("cm");

        break;                            

    case 2: // inches
        sScale = _T("in");
        nSmallMarksPerUnit = 16;
        nXUnits = (int)((float)nUnits * 2.539998628401); // cm per inch
        break;
    }
    

    // mark off centimeters
    //int nMarkSize = min (int((double)nUnits/2*fScaleFactor), height);  // 5 MM tall
    int nMarkSize = min (nUnits/2, height);  // 5 MM tall
    int top,top2,topNum;
    if (bHorizontal) {
        top = rect.top;
        top2 = rect.top - nMarkSize;
        topNum = top2 + nUnits/10;// + (nFontSize);
    }
    else {
        top = rect.right;
        top2 = rect.right - nMarkSize;
        topNum = rect.top - nUnits/10;
    }

    // put units at left hand side of ruler.
    // Y offset is below "numbers" on rule.
    pDC->ExtTextOut(rect.left + nUnits/10, topNum, 
                ETO_CLIPPED, &rect, sScale, NULL );

    // write the advertisement

    if (bHorizontal) {
        pDC->ExtTextOut(rect.left + nUnits*2, topNum-(nFontSize*2), 
                ETO_CLIPPED, &rect, m_sAdvert, NULL );
    }


    // "x" moves along length of ruler, either across or down

    int xStart,yStart,xEnd,yEnd;
    int i = 0;
    for (int x = nXUnits; x < length; x = x + nXUnits) {
        CString sMeasure;
        sMeasure.Format(_T("%d"), x/nXUnits * nScaleMultiplier);
        CSize size = pDC->GetOutputTextExtent(sMeasure);

        int xText,yText;

        if (bHorizontal) {
            xText = x + rect.left - nUnits/15 - size.cx;
            yText = topNum;
            xStart = x + rect.left;
            yStart = top;
            xEnd = xStart;
            yEnd = top2;
        }
        else {
            xText = top - nUnits/15 - nMarkSize - size.cx;
            yText = rect.top - x + (size.cy/2);
            xStart = top2;
            yStart = rect.top - x; 
            xEnd =   top;  
            yEnd =   yStart;  
        }
        
        i++;  // iteration counter
        if ((nScale < 50) && (i/2*2 != i)) continue;

        if ((nScale >= 25) ||
           ((nScale < 25) && (i/5*5 == i) && (m_nScale != 2)) ||
           ((nScale < 25) && (i/6*6 == i) && (m_nScale == 2))) {

            // draw the unit number (measure) and Mark
            pDC->MoveTo(xStart, yStart);
            pDC->LineTo(xEnd, yEnd);

            pDC->ExtTextOut(xText, yText, ETO_CLIPPED, &rect, sMeasure, NULL );
        }
    
    }

    if (nScale < 100) {
        if (pOldFont) pDC->SelectObject(pOldFont);
        pDC->SetBkMode(nOldMode);
        return TRUE;
    }

    // mark off half CM or half inch
    nMarkSize = min (nUnits/3, height);  // 3.33 MM tall?
    for (x = nXUnits/2; x < length; x = x + nXUnits) {
        if (bHorizontal) {
            xStart = x + rect.left;
            yStart = top;
            xEnd = xStart;
            yEnd = rect.top - nMarkSize;
        }
        else {
            xStart = top - nMarkSize;
            yStart = rect.top - x; 
            xEnd =   top;  
            yEnd =   yStart;  
        }
        pDC->MoveTo(xStart, yStart);
        pDC->LineTo(xEnd, yEnd);
    }

    // mark off MM or 16ths inch  (use two loops to avoid round off problems with inchs)

    nMarkSize = min (nUnits/5, height);  // 2 MM tall?
    top2 = rect.top - nMarkSize;
    int nInchOrCM = -1;
    while (nInchOrCM > -2) {
        nInchOrCM++;
        for (int i = 1; i < nSmallMarksPerUnit; i++) {
            x = (nInchOrCM * nXUnits) + i * (nXUnits / nSmallMarksPerUnit); 
            if (x > length) {
                nInchOrCM = -2;
                break;
            }
            //if (i/2*2 == i) continue;   // skip middle point
            int nMid = nSmallMarksPerUnit/2;
            if (i/nMid*nMid == i) continue;   // skip middle point
            if (bHorizontal) {
                xStart = x + rect.left;
                yStart = top;
                xEnd = xStart;
                yEnd = rect.top - nMarkSize;
            }
            else {
                xStart = top - nMarkSize;
                yStart = rect.top - x; 
                xEnd =   top;  
                yEnd =   yStart;  
            }
            pDC->MoveTo(xStart, yStart);
            pDC->LineTo(xEnd, yEnd);
        }
    }
    //** 8ths inch should be a little taller mark

// Clean up and exit
    
    if (pOldFont) pDC->SelectObject(pOldFont);
    pDC->SetBkMode(nOldMode);
    return TRUE;
}


/////////////////////////////////////////////////////////////////////////////
BOOL CGoRuler::DoLButtonDblClk(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView)
{
    int nScale = GetScale();
    nScale++;
    SetScale(nScale);   // if SetScale see number too large, it sets to 0

    return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
void CGoRuler::Serialize(CArchive& ar)
{
    if (ar.IsStoring())
    {
        CGoRectangle::Serialize(ar);
        ar << m_sFont;
        ar << m_sAdvert;
        ar << m_nScale;   // 0 (mm) 1 (cm) 2 (inches)
        ar << m_rgbBrush;
        ar << m_rgbPen;
    }
    else
    {
        CGoRectangle::Serialize(ar);
        ar >> m_sFont;
        ar >> m_sAdvert;
        ar >> m_nScale;   // 0 (mm) 1 (cm) 2 (inches)
        ar >> m_rgbBrush;
        ar >> m_rgbPen;
    }
}
                             
