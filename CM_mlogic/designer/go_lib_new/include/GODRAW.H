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

// godraw.h : interface of the CGoDrawable class

#ifndef _GODRAW_H_
#define _GODRAW_H_

#include "godll.h"
#include "goobject.h"

/////////////////////////////////////////////////////////////////////////////
// class CGoDrawable
//

//:Pen and Brush support
//Drawable objects require the use of the Pen and/or the Brush GDI resources.  
//CGoDrawable provides generic support for Windows Pen and Brush drawing 
//functions for a set of derived classes that draw various shapes and lines. 
//Because CGoDrawable is an abstract class, one would never instantiate a 
//CGoDrawable object
//<p>
//The CGoDrawable Constructor Defaults to:
//<UL>
//<LI>StockPen = BLACK_PEN
//<LI>PenStyle = PS_SOLID
//<LI>PenWidth = 0
//<LI>PenColor = Black (RGB = 0,0,0)
//</UL>
//<P>
//So the default uses the BLACK_PEN Stock Pen.
//<P>
//The CGoDrawable constructor defaults Brush settings to:
//<UL>
//<LI>StockBrush = WHITE_BRUSH
//<LI>BrushColor = RGB(255, 255, 255)   (white)
//</UL>
//<P>
//Thus, the WHITE stock brush is used by default.


class CLASS_DECL_GODLL CGoDrawable : public CGoObject
{
    DECLARE_SERIAL_EXTDLL(CGoDrawable)
public:
    CGoDrawable();
    //:constructor
    CGoDrawable(CRect* pRect);
    //:constructor
    CGoDrawable(CPoint location, CSize size);
    //:constructor
    virtual ~CGoDrawable();
    //:destructor
    virtual CGoObject* Copy() const;    
    //:create a copy of this

/* Implementation */

protected:                  

    WORD m_wStockPen;               // One of NULL, BLACK_PEN, NULL_PEN, WHITE_PEN
    WORD m_wPenStyle;               // pen Style for border
    WORD m_wPenWidth;               // pen Width for border
    WORD m_wStockBrush;         // One of NULL, BLACK_BRUSH, DKGRAY_BRUSH, HOLLOW_BRUSH, LTGRAY_BRUSH, 
                                // NULL_BRUSH, or WHITE_BRUSH

    COLORREF m_colorPen;        // pen Color for border
    COLORREF m_colorBrush;      // Color for CreateSolidBrush

/* Operations */

public:

    virtual BOOL DrawObject(CDC* pDC);
    //:Defines what sort of drawable this is. 
    //!param: pDC - pointer to a CDC device context
    //You must override this function when you derive from CGoDrawable.
    
    int SetStockPen(int nStockPen);
    //:to use a Windows Stock pen, or a allow a non-stock Pen
    //!param: nStockPen - GoNoStock, BLACK_PEN, NULL_PEN, WHITE_PEN
    // If you want to use Style, Width and Color attributes, you must set this to GoNoStock.
    //Returns the previous setting.
    int SetPenStyle(int nPenStyle);
    //:to set the pen style (solid, dash, etc.)
    //!param: nPenStyle - PS_SOLID, PS_DASH, PS_DOT, PS_DASHDOT, PS_DASHDOTDOT, PS_NULL
    //Returns the previous setting.
    int SetPenWidth(int nPenWidth);
    //:to set the pen width.
    //!param: nPenWidth - width of pen
    //Returns the previous setting.
    //Note that the only valid style when setting PenWidth > 1 is PS_INSIDEFRAME and that CGoDrawable in fact forces this PenStyle when PenWidth > 1 (to enforce all the bits staying inside the bounding rectangle).
    COLORREF SetPenColor(COLORREF penColor);
    //:to set the pen color.
    //!param: penColor - e.g. RGB(255,255,255)
    //Returns the previous setting.
    int GetStockPen() { return (int)m_wStockPen; }
    //:returns the current stock Pen
    int GetPenStyle() { return (int)m_wPenStyle; } 
    //:returns the current Pen style
    int GetPenWidth() { return (int)m_wPenWidth; }
    //:returns the current Pen Width
    COLORREF GetPenColor() { return m_colorPen; }
    //:returns the current Pen Color

    int SetStockBrush(int nStockBrush);
    //:Selects a Windows Stock Brush.
    //!param: nStockBrush - GoNoStock, BLACK_BRUSH, DKGRAY_BRUSH, HOLLOW_BRUSH, LTGRAY_BRUSH,  or WHITE_BRUSH
    //Note: NULL_BRUSH is also supported, but is the same as HOLLOW_BRUSH.
    //Windows supports many different types of brushes. GO++ currently only supports brushes that can be created with the CreateSolidBrush and CreateStockBrush Windows calls.
    //If a valid Stock Brush is set up, it is used. 
    COLORREF SetBrushColor(COLORREF brushColor);
    //:Selects a Brush Color
    //!param: brushColor - e.g. RGB(255,255,255)
    //To use Color, set the Stock Brush to GoNoStock
    
    int GetStockBrush() {return (int)m_wStockBrush; } 
    //:returns the current stock Brush  

    COLORREF GetBrushColor() { return m_colorBrush; }
    //:returns the current Brush Color 
        
/* Helper functions */

protected:
 
    virtual void PreparePen(CDC* pDC, CPen*& pPen, CPen*& pOldPen);
    //:to set up Pen for drawing
    //!param: pDC - pointer to a CDC device context
    //!param: pPen - a CPen* (the new pen to use)
    //!param: pOldPen - a CPen* (context for saving the previous pen)
    virtual void PostPen(CDC* pDC, CPen* pPen, CPen* pOldPen);
    //:when done with Pen
    //!param: pDC - pointer to a CDC device context
    //!param: pPen - a CPen* (the new pen to cleanup)
    //!param: pOldPen - a CPen* (context for restoring the previous pen)
    virtual void PrepareBrush(CDC* pDC, CBrush*& pBrush, CBrush*& pOldBrush); 
    //:to set up Brush for drawing
    //!param: pDC - pointer to a CDC device context
    //!param: pBrush - a CBrush* (the new Brush to use)
    //!param: pOldBrush - a CBrush* (context for saving the previous Brush)
    virtual void PostBrush(CDC* pDC, CBrush* pBrush, CBrush* pOldBrush);
    //:when done with Brush
    //!param: pDC - pointer to a CDC device context
    //!param: pBrush - a CBrush* (the new Brush to cleanup)
    //!param: pOldBrush - a CBrush* (context for restoring the previous Brush)

private:
    void Init();
    //:Internal Method

#ifdef _DEBUG
public:
    virtual void AssertValid() const;
    //:Debug support
    virtual void Dump(CDumpContext& dc) const;
    //:Debug support
#endif
    
public:
    virtual void Serialize(CArchive& ar);
    //:Serialization support
    //!param: ar - the CArchive pointer
};

#endif //  _GODRAW_H_
