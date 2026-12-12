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

// go3drect.cpp : implementation of the CGo3DRect and CGo3DNoteRect classes
//   

// This class 

#include "gostdafx.h"
#include "go.h"
#include "goapp.h"
#include "gocliapp.h"
#include "go3drect.h"
#include "godoc.h"
#include "goview.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGo3DRect

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGo3DRect, CGoRectangle, 2)

/////////////////////////////////////////////////////////////////////////////
CGo3DRect::CGo3DRect()
{
    // this empty constructor should be used by serialization only
}

/////////////////////////////////////////////////////////////////////////////
CGo3DRect::CGo3DRect(CPoint location, CSize size) : CGoRectangle(location, size)
{
    Init();
} 

void CGo3DRect::Init()
{
    SetStockBrush(LTGRAY_BRUSH);
    SetStockPen(NULL_PEN);
    SetState(Go3DButtonStateUp);
}   
                                                 
/////////////////////////////////////////////////////////////////////////////
CGo3DRect::~CGo3DRect() {}  // Null destructor

/////////////////////////////////////////////////////////////////////////////
CGoObject* CGo3DRect::Copy() const
{   
    CGoObject* pObject = CGoRectangle::Copy();      // call the base class to create the object
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGo3DRect)));                  
    CGo3DRect* pRect =(CGo3DRect*) pObject;
    
    //** incomplete

    return pRect;
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGo3DRect::DrawObject(CDC* pDC)
{
    // Draw the button background

    CGoRectangle::DrawObject(pDC);
    
    // Draw the dark border
    
    CRect rect = GetBoundingRect();
    pDC->LPtoDP(&rect);

    CClientApp* theApp = (CClientApp*) AfxGetApp();
    CPen *pPen = theApp->AllocPen(BLACK_PEN);
    pDC->SelectObject(pPen);                        // a stock pen does not need to be restored
    
    int xl = rect.left;
    int xr = rect.right;
    int yt = rect.top;
    int yb = rect.bottom;

    // Pens do not draw the final pixel of a line, so we need to go "one too far" 
    // in the numbers below
    
    CPoint pt1 (xl, yt);
    CPoint pt2 (xr, yt+1);
    CPoint pt3 (xl+1, yb);
    pDC->DPtoLP(&pt1);
    pDC->DPtoLP(&pt2);
    pDC->DPtoLP(&pt3);
    
    pDC->MoveTo(pt3.x, pt1.y);  // top line
    pDC->LineTo(pt2.x, pt1.y);

    pDC->MoveTo(pt3.x, pt3.y);  // bottom line
    pDC->LineTo(pt2.x, pt3.y);

    pDC->MoveTo(pt2.x, pt2.y);  // right side
    pDC->LineTo(pt2.x, pt3.y);

    pDC->MoveTo(pt1.x, pt2.y);  // left side
    pDC->LineTo(pt1.x, pt3.y);    
    
    // Now, do either the pressed or not pressed highlighting.
    
    switch (m_nState) {  
        case Go3DButtonStateUp:
        {
            // button up
            
            // first, do the dark shadow on the bottom and right hand sides
            // use a fill because there is no stock GRAY_PEN
            //** if I move this up higher, I don't need to set NULL_PEN...
            
            CBrush *pBrush = theApp->AllocBrush(GRAY_BRUSH);
            pDC->SelectObject(pBrush);                        // a stock brush does not need to be restored
            pPen = theApp->AllocPen(NULL_PEN);
            pDC->SelectObject(pPen);                        // a stock pen does not need to be restored
            
            CPoint pt4 (xr+1, yb+1);
            pDC->DPtoLP(&pt4);
            CPoint pt5 (xr-2, yb-2);
            pDC->DPtoLP(&pt5);
        
            pDC->Rectangle(pt3.x, pt5.y, pt4.x, pt4.y);
            pDC->Rectangle(pt5.x, pt2.y, pt4.x, pt4.y);
        
            pPen = theApp->AllocPen(WHITE_PEN);
            pDC->SelectObject(pPen);                        // a stock pen does not need to be restored
            
            CPoint pt6 (xr-1, yb-1);
            pDC->DPtoLP(&pt6);
        
            pDC->MoveTo(pt3.x, pt2.y);  // top line
            pDC->LineTo(pt6.x, pt2.y);
            pDC->MoveTo(pt3.x, pt2.y);  // left side
            pDC->LineTo(pt3.x, pt6.y);
            break;  
        }    

        case Go3DButtonStateDown:
        case Go3DButtonStateToggled:
        {
            CBrush *pBrush = theApp->AllocBrush(GRAY_BRUSH);
            pDC->SelectObject(pBrush);                        // a stock brush does not need to be restored
            pPen = theApp->AllocPen(NULL_PEN);
            pDC->SelectObject(pPen);                        // a stock pen does not need to be restored
            
            CPoint pt7 (xl+3, yt+3);
            pDC->DPtoLP(&pt7);

            pDC->Rectangle(pt3.x, pt2.y, pt2.x, pt7.y);
            pDC->Rectangle(pt3.x, pt2.y, pt7.x, pt3.y);

            break;  
        } 

        default:
        {
            TRACE0("CGo3DRect::DrawObject, invalid state\n");
        }
        
    } // end switch
    
    return TRUE;    
} 

/////////////////////////////////////////////////////////////////////////////
void CGo3DRect::SetState(int nState)
{
    m_nState = nState;
    if (m_nState != Go3DButtonStateToggled)
    {
        SetStockBrush(LTGRAY_BRUSH);
    }
    else
    {
        SetStockBrush(GoNoStock);
        //** incomplete here.  We should really use 50% BTNHIGHLIGHT and 50% BTNFACE in a patterned brush
        SetBrushColor(::GetSysColor(COLOR_BTNHIGHLIGHT));
    }    
    SetUpdateNeeded(TRUE);
}

/////////////////////////////////////////////////////////////////////////////
int CGo3DRect::GetState()
{
    return m_nState;
}

/////////////////////////////////////////////////////////////////////////////
void CGo3DRect::Serialize(CArchive& ar)
{
    if (ar.IsStoring())
    {
        CGoRectangle::Serialize(ar);
        ar << m_nState;
    }
    else
    {
        CGoRectangle::Serialize(ar);
        ar >> m_nState;
    }
}

                             
/////////////////////////////////////////////////////////////////////////////
// CGo3DNoteRect

// Each time we change what gets serialized, we change the
// schema number.

IMPLEMENT_SERIAL(CGo3DNoteRect, CGoRectangle, 2)

/////////////////////////////////////////////////////////////////////////////
CGo3DNoteRect::CGo3DNoteRect()
{
    // this empty constructor should be used by serialization only
}

/////////////////////////////////////////////////////////////////////////////
CGo3DNoteRect::CGo3DNoteRect(CPoint location, CSize size) : CGoRectangle(location, size)
{
    Init();
} 

void CGo3DNoteRect::Init()
{
    SetStockBrush(WHITE_BRUSH);
    SetStockPen(BLACK_PEN);
    SetStyle(CGo3DNoteRectStyleDefault);
}   
                                                 
/////////////////////////////////////////////////////////////////////////////
CGo3DNoteRect::~CGo3DNoteRect() {}  // Null destructor

/////////////////////////////////////////////////////////////////////////////
CGoObject* CGo3DNoteRect::Copy() const
{   
    CGoObject* pObject = CGoRectangle::Copy();      // call the base class to create the object
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGo3DNoteRect)));                  
    CGo3DNoteRect* pRect =(CGo3DNoteRect*) pObject;
    
    //** incomplete

    return pRect;
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGo3DNoteRect::DrawObject(CDC* pDC)
{
    // Draw the button background
    if (!CGoObject::IsVisible()) return TRUE;
    
    
    CRect rect (GetBoundingRect());
    pDC->LPtoDP(&rect);                 // convert rect to PIXELS!!
    int xl = rect.left;
    int xr = rect.right;
    int yt = rect.top;
    int yb = rect.bottom;
    
    // set up the pen

    CPen *pPen, *pOldPen;
    PreparePen(pDC, pPen, pOldPen);

    // set up the brush
    
    CBrush *pBrush, *pOldBrush;
    PrepareBrush(pDC, pBrush, pOldBrush);
                   
    // Draw the Area                   
    
    int pad = 4;
    CRect rectbox (xl, yt, xr-pad, yb-pad); // leave some space on bottom and right               
    pDC->DPtoLP(&rectbox);
    pDC->Rectangle(&rectbox); 

    // Clean up
    
    PostPen(pDC, pPen, pOldPen);  
    PostBrush(pDC, pBrush, pOldBrush);

    // The little fold at bottom right is drawn using pixel layout, so it doesn't scale.
    // avoid problems here by not drawing it below scale of 70.
        
	CGoView* pView;
	if (GetDocument()) pView = GetDocument()->GetCurrentDrawView();
	else pView = GetView();
	int nScale =100;
	if (pView) nScale = pView->GetScale();

	if (nScale < 70) return TRUE;    // don't draw at really small scales

    // Now, do either the pressed or not pressed highlighting.
    
    switch (m_nStyle) {  
        case CGo3DNoteRectStyleDefault:
        {
            
            CClientApp* theApp = (CClientApp*) AfxGetApp();
            CBrush *pBrush = theApp->AllocBrush(GRAY_BRUSH);
            pDC->SelectObject(pBrush);                        // a stock brush does not need to be restored
            pPen = theApp->AllocPen(NULL_PEN);
            pDC->SelectObject(pPen);                        // a stock pen does not need to be restored
            
            CPoint pt[6];
            
            pt[0].x = xr-pad;
            pt[0].y = yt;
            pt[1].x = xr;
            pt[1].y = yt+pad;
            pt[2].x = xr;
            pt[2].y = yb;
            pt[3].x = xl+pad+1;
            pt[3].y = yb;
            pt[4].x = xl+1;
            pt[4].y = yb-pad;
            pt[5].x = xr-pad;
            pt[5].y = yb-pad;

            pDC->DPtoLP(pt, 6);    // convert to logical
            pDC->Polygon(pt, 6);   // draw the shadow on the right and bottom

            // now, do the triangle'e shadow
            
            int fold = 14;
            pt[0].x = xr-fold-pad;
            pt[0].y = yb-pad-2;            
            pt[1].x = xr-fold-pad;
            pt[1].y = yb-fold-pad+2;
            pt[2].x = xr-fold-pad-pad-1;
            pt[2].y = yb-fold-pad+2;
            pBrush = theApp->AllocBrush(LTGRAY_BRUSH);
            pDC->SelectObject(pBrush);                        // a stock brush does not need to be restored
            pDC->DPtoLP(pt, 3);    // convert to logical
            pDC->Polygon(pt, 3);   // draw the shadow

            // now, do the folded triangle in the corner
            
            pPen = theApp->AllocPen(BLACK_PEN);
            pDC->SelectObject(pPen);                        // a stock pen does not need to be restored
            CPoint pt2;
            
            pt2.x = xr-pad-2;       // 1
            pt2.y = yb-fold-pad;
            pDC->DPtoLP(&pt2);
            pDC->MoveTo(pt2);
            
            pt2.x = xr-fold-pad;    // 2
            pt2.y = yb-pad-2;
            pDC->DPtoLP(&pt2);
            pDC->LineTo(pt2);
 
            pt2.x = xr-fold-pad;    // 3    
            pt2.y = yb-fold-pad;
            pDC->DPtoLP(&pt2);      
            pDC->LineTo(pt2);
 
            pt2.x = xr-pad-2;       // 4
            pt2.y = yb-fold-pad;
            pDC->DPtoLP(&pt2);
            pDC->LineTo(pt2);
            break;  
        }    

        default:
        {
            TRACE0("CGo3DNoteRect::DrawObject, invalid style\n");
        }
        
    } // end switch
    
    return TRUE;    
} 

/////////////////////////////////////////////////////////////////////////////
void CGo3DNoteRect::SetStyle(int nStyle)
{
    m_nStyle = nStyle;
    SetUpdateNeeded(TRUE);
}

/////////////////////////////////////////////////////////////////////////////
int CGo3DNoteRect::GetStyle()
{
    return m_nStyle;
}

/////////////////////////////////////////////////////////////////////////////
void CGo3DNoteRect::Serialize(CArchive& ar)
{
    if (ar.IsStoring())
    {
        CGoRectangle::Serialize(ar);
        ar << m_nStyle;
    }
    else
    {
        CGoRectangle::Serialize(ar);
        ar >> m_nStyle;
    }
}
                             
