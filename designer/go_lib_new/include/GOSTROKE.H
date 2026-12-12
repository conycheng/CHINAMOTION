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

// gostroke.h : interface of the CGoStroke class

#ifndef _GOSTROKE_H_
#define _GOSTROKE_H_

#include "godll.h"
#include "godraw.h"

/////////////////////////////////////////////////////////////////////////////
// class CGoStroke
//
// code started as scribble example
//
//:a series of connected points, straight line or PolyBezier.
//CGoStroke is derived from CGoDrawable, so it includes all of the Pen support (width, color and style).
//Support is included for a "Highlight" stroke, which can appear like a magic marker stroke over the thinner interior stroke.

class CLASS_DECL_GODLL CGoStroke : public CGoDrawable
{
    DECLARE_SERIAL_EXTDLL(CGoStroke)
public:
    CGoStroke();
    //:Constructor
    CGoStroke(UINT nPenWidth);
    //:Constructor
    //!param: nPenWidth - Pen Width of stroke
    virtual ~CGoStroke(); 
    //:Destructor

    void SetHighlightWidth(int nWidth);
    //:to set the Highlight width.
    //!param: nWidth - width of pen used for Highlight
    //Note that Highlight is drawn first, so it needs to be wider than the stroke to be seen.
    int GetHighlightWidth() {return m_nHighlightWidth;}
    //:returns the Highlight width.

    void SetHighlightColor(COLORREF rgb);
    //:to set the Highlight pen color.
    //!param: rgb - e.g. RGB(255,255,255)
    COLORREF GetHighlightColor() {return m_lHighlightColor;}
    //:returns the Highlight color

    void SetPolyBezier(BOOL bBezier);
    //:enable the use of PolyBezier to draw the stroke
    //!param: bBezier - Set to TRUE to enable Bezier drawing
    //Note that the number of points in the stroke must be one more than three times the number of 
    //splines to be drawn, because each Bézier spline requires two control points and an endpoint, 
    //and the initial spline requires an additional starting point.
    //<p>Note that PtInObject is not implemented for Bezier drawing.
    //<p>Design note:  PolyBezier support was added to Stroke instead of creating a CGoPolyBezier that
    //was derived from CGoStroke.  The reason for this is that we anticipate that support for Bezier 
    //Links will be added at some point, and Link derives from Stroke..
    BOOL GetPolyBezier();
    //:returns the state of PolyBezier drawing

    virtual BOOL PtInObject(CClientDC* pDC, CPoint ptToCheckLP, CPoint ptToCheckDP);
    //:Called from Pick code to determine if point is inside shape.
    //!param: pDC - pointer to a CDC device context 
    //!param: ptToCheckLP - CPoint to check (logical)
    //!param: ptToCheckDP - CPoint to check (pixels)

    virtual CGoObject* Copy() const;
    //: create a copy of this
        
protected:

/* Attributes */
    BOOL                m_bChangingBoundingRect;
    //:flag used when changing the bounding rectangle and you want to avoid GeometryChange.
private:
    int                 m_nHighlightWidth;
    COLORREF            m_lHighlightColor;
    BOOL                m_bPolyBezier;
public:
    static int n_xslop;
    //:margin of error on a hit text
    static int n_yslop;
    //:margin of error on a hit text

private:
    CDWordArray         m_dwaPoints;   // series of connected points  (2 elements for 1 point)

/* Operations */

public:
    virtual BOOL DrawObject(CDC* pDC);
    //:Draws the stroke with the current Pen Pen and Highlight settings
    //!param: pDC - pointer to a CDC device context 
    //this method is called by the View to update the screen when needed.
    virtual void GeometryChange(CRect* pRectPrevious);      
    //:called when object moved/resized

    /* removed in V2.1 virtual BOOL DrawXorObject(CDC* pDC); */
    /* removed in V2.1 virtual void HighlightXOR(CDC* pDC, CRect* pRect); */
    virtual void GainedSelection(CGoSelection* pSelection); 
    //:Internal method - handles selection events

    virtual BOOL HandleResizing(CClientDC* pDC, CGoView* pView, CRect* pRect, CPoint pPoint, 
        int nHandleHit, int nEvent, 
        int nMinWidth = MIN_OBJECT_ON_RESIZE, int nMinHeight = MIN_OBJECT_ON_RESIZE);  
    //:Internal method - handles resizing events

    int     NumPoints();
    //:returns the number of points in the stroke
    CPoint  GetStartPoint() {return GetPoint(0); }
    //:returns the first point in the stroke
    CPoint  GetEndPoint() {return GetPoint(NumPoints()-1); }
    //:returns the last point in the stroke

    virtual void StartStroke();
    //:defines the start of a stroke. 
    //If  a previous set of points have been defined, they are deleted.
    void    AddPoint(CPoint point);
    //:adds a point to the stroke
   //!param: point - CPoint to add to stroke list (logical)
    //<p>Example
    //<p>    
    // //     Create a new stroke with a highlight
    //<br>    CGoStroke* s = new CGoStroke(0);
    //<br>    s->StartStroke();
    //<br>    s->AddPoint(CPoint(50,-100));     // start point
    //<br>    s->AddPoint(CPoint(500,-100));    // middle point
    //<br>    s->AddPoint(CPoint(500,-550));    // last point
    //<br>    s->FinishStroke();
    //<br>    s->SetHighlightWidth(15);
    //<br>    s->SetHighlightColor(RGB(255,255,0));
    //<br>    GetDocument()->AddObjectAtTail(s);

    void    RemovePoint(int i) {m_dwaPoints.RemoveAt(i*2,2); }  
    //:pulls a point out of the stroke list
    //!param: i - identifies which point to change
    // Use with caution.  Callers should at least call FinishStroke when done with this.
    virtual void FinishStroke();
    //:tell GO++ that all the points have been added.
    //FinishStroke tells the stroke to compute the bounding rectangle for the stroke.

// Helper functions
    void SetPoint(int i, CPoint point);
    //:set an existing point to a new location
    //!param: i - identifies which point to change
    //!param: point - the new x.y location of the point
    void SetPointX(int i, CPoint point);
    //:set an existing point to a new location
    //!param: i - identifies which point to change
    //!param: point - the new x.y location of the point
    // sets the point, but does not recompute bounding box.  Only for code that
    // plans to recompute bounding box itself...

    CPoint GetPoint(int i);
    //:returns the x,y location of the indicated point
    //!param: i - identifies which point to return

    virtual int GetFirstPickPoint();
    //:overridable that allows changing the first point used in the Pick algorithm.
    virtual int GetLastPickPoint();
    //:overridable that allows changing the last point used in the Pick algorithm.
    
public:
    virtual void Serialize(CArchive& ar);
    //:Serialization support
};

/////////////////////////////////////////////////////////////////////////// 

#endif //  _GOSTROKE_H_
