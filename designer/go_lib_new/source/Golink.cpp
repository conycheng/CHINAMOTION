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

// golink.cpp : implementation of the CGoLink class
//   

// This class adds the smarts to CGoStroke to be a link between two ports.
// The AutoStroke member contains the logic for what the stroke looks like.
 
#include "gostdafx.h"
#include "go.h"  
#include "goapp.h"
#include "gocliapp.h"
#include "goimpl.h"

#include "math.h"
#include "golink.h"
#include "goport.h"
#include "goselect.h"
#include "goview.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif


/////////////////////////////////////////////////////////////////////////////
// CGoLink

int CGoLink::MinLinkSegment = 12;
int CGoLink::MaxLinkSegment = 45;
int CGoLink::CalcLinkSegment = 3;
int CGoLink::ArrowheadSize = 20; //curber modify 50 -> 10


// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoLink, CGoStroke, VERSIONABLE_SCHEMA|4)

/////////////////////////////////////////////////////////////////////////////
CGoLink::CGoLink()
{
    // this empty constructor should be used by serialization only
}

/////////////////////////////////////////////////////////////////////////////
CGoLink::CGoLink(CGoPort* pFrom, CGoPort* pTo) : CGoStroke(1)
{   
    m_pFrom = pFrom;            // from object
    m_pTo = pTo;                // to object

    pFrom->AddLink(this);
    pTo->AddLink(this);
    
    SetDraggable(FALSE);

    // no arrowheads by default (set BOOLs directly to avoid double call to Autostroke)
    m_bArrowFrom = FALSE;           // arrowhead on from port
    m_bArrowTo = FALSE;             // arrowhead on to port

    AutoStroke();                   // calculate the stroke 
}                                                  

/////////////////////////////////////////////////////////////////////////////
CGoLink::~CGoLink()
{
    if (m_pFrom != NULL) m_pFrom->RemoveLink(this);
    if (m_pTo != NULL)   m_pTo->RemoveLink(this);
}

/////////////////////////////////////////////////////////////////////////////

void CGoLink::SetArrowHeads (BOOL bFrom, BOOL bTo)
{
    m_bArrowFrom = bFrom;       // arrowhead on from port
    m_bArrowTo = bTo;           // arrowhead on to port
    AutoStroke();               // calculate the stroke 
}

/////////////////////////////////////////////////////////////////////////////
CPoint CGoLink::GetArrowToEndPt()
{
	return m_pTo->GetToLinkPoint();
}

/////////////////////////////////////////////////////////////////////////////
CPoint CGoLink::GetArrowToAnchorPt()
{
    // this won't be right for every possible link routing algorithm
	int num = NumPoints();
	if (num < 3) return GetStartPoint();

    if (GetPoint(num-2) != GetEndPoint()) // handle the case of the last 2 points on top of each other
        return GetPoint(num-2);
    else
        return GetPoint(num-3);
}

/////////////////////////////////////////////////////////////////////////////
CPoint CGoLink::GetArrowFromEndPt()
{
	return m_pFrom->GetFromLinkPoint();
}

/////////////////////////////////////////////////////////////////////////////
CPoint CGoLink::GetArrowFromAnchorPt()
{
    // this won't be right for every possible link routing algorithm
	int num = NumPoints();
	if (num < 3) return GetEndPoint();

    if (GetPoint(0) != GetPoint(1)) // handle the case of the first 2 points on top of each other
        return GetPoint(1);
    else
        return GetPoint(2);
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoLink::DrawObject(CDC* pDC)
{
    if (!CGoObject::IsVisible()) return TRUE;

    // first, call stroke to connect the points.
    
    CGoStroke::DrawObject(pDC);   
    
    // now, draw an arrow heads.

    if (m_bArrowTo)
    {
        CPoint  endPt = GetArrowToEndPt(); 
        CPoint  prevPt = GetArrowToAnchorPt();
		DrawArrowHead(pDC, prevPt, endPt);
    }

    if (m_bArrowFrom)
    {
        CPoint  endPt = GetArrowFromEndPt();  
        CPoint  prevPt = GetArrowFromAnchorPt();
		DrawArrowHead(pDC, prevPt, endPt);
    }

    return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
void CGoLink::DrawArrowHead(CDC* pDC, CPoint prevPt, CPoint endPt)
{
	if (prevPt == endPt)
		return;
	LPPOINT head = new POINT[3];     // head[0], head[1], head[2] -- for debugger poking
    
    CalculateFilledArrowhead(prevPt.x, prevPt.y, endPt.x, endPt.y, GetPenWidth(), head);

    // the call to CGoStroke::DrawObject above has set the Pen color,
    // and left it that way IF the Pen was a Stock Object.
    // so we just need to set the brush now, and the pen if GoNoStock.

    // set up the brush and draw the polygon for the arrow head

    CPen *pPen, *pOldPen;
	WORD ps = m_wPenStyle;					// save pen style
	m_wPenStyle = PS_INSIDEFRAME;			
	WORD pw = m_wPenWidth;					// save pen width
	m_wPenWidth = 0;			

    if (GetStockPen() == GoNoStock)         // set up Pen if needed
    {
        PreparePen(pDC, pPen, pOldPen);
		
    }

    CBrush *pBrush, *pOldBrush;
    PrepareBrush(pDC, pBrush, pOldBrush);   // set up brush  

    pDC->Polygon(head, 3);                  // draw arrowhead
    delete [] head;

    PostBrush(pDC, pBrush, pOldBrush);      // restore brush
    if (GetStockPen() == GoNoStock)         // restore Pen if needed
    {
        PostPen(pDC, pPen, pOldPen);    
    }
	m_wPenStyle = ps;						// restore pen style
	m_wPenWidth = pw;						// restore pen width

}

/////////////////////////////////////////////////////////////////////////////
void CGoLink::GainedSelection(CGoSelection* pSelection)
{
    // the link has gained selection, it is time to set up resize handles
    
    if (!IsResizable()) {
        //pSelection->CreateBoundingHandle (this);
        CClientApp* pApp = (CClientApp*)AfxGetApp(); 
        COLORREF color;
        if (pSelection->PrimarySelection() == this)
            color = pApp->GetPrimarySelectionColor();
        else        
            color = pApp->GetSecondarySelectionColor();

        // if application is using highlight color and width for some other purpose, we
        // just lost those attributes.  App should override LostSelection in it's onw link
        // class to restore these attributes.

        SetHighlightColor(color);
        SetHighlightWidth(GetPenWidth()+10);
        
        return;
    }
       
// Create a Handle the two midpoints on the 4 point line
    
	int iStart = 1;
	int iEnd = NumPoints()-1;
	// skip the two endpoints, unless that's all there is...
	if (NumPoints() == 2) 
	{
		iStart = 0;
		iEnd = 2;
	}

    CPoint point;
    for (int i=iStart; i < iEnd; i++)
    {
        point = GetPoint(i);
        pSelection->CreateResizeHandle (this, point.x, point.y, i + GO_Handles_Last, TRUE);
    }           
    
    return;
                                                           
} 

/////////////////////////////////////////////////////////////////////////////
void CGoLink::LostSelection(CGoSelection* pSelection)
{
    if (!IsResizable()) {
        SetHighlightWidth(0);   // don't worry about color.
    }
    else
    {   // rely on base class
        CGoObject::LostSelection(pSelection);
    }
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoLink::HandleResizing(CClientDC* pDC, CGoView* pView, CRect* pRect, CPoint pPoint, 
                             int nHandleHit, int nEvent, int, int)
{
    
    ASSERT (nEvent == WM_LBUTTONDOWN);      // should only get here on a mouse down

    // This hook is used to start an unhook-relink operation.


    CGoPort* pPort = m_pFrom;
    if (nHandleHit == 1 + GO_Handles_Last) pPort = m_pTo;

    Unlink();   // over-ridable to allow deletion of (this) link.

    CPoint point;
    point.x = pPoint.x;
    point.y = pPoint.y;
    pView->StartNewLink(pPort, point);

    return FALSE;   // don't let the view draw the XOR'd rectangle    
}

void CGoLink::Unlink()
{
    delete this;
}

/////////////////////////////////////////////////////////////////////////////
// there two functions can be overriden to limit the points that can be selected 
// along a stroke.

// this change is made so that just the middle stroke of a link is selectable,
// not the two short segments on the end.

int CGoLink::GetFirstPickPoint()
{
	if (NumPoints() >= 4) 
		return 1;	// normal 3 segment link
	else
		return 0;	// port to port link
}

int CGoLink::GetLastPickPoint()
{
	if (NumPoints() >= 4) 
	    return NumPoints()-1;
	else
		return NumPoints();
}

/////////////////////////////////////////////////////////////////////////////
void CGoLink::AutoStroke()
{
    CPoint fromPt, toPt;
    int fromDir, toDir;
    
    // fromPt is an x,y to start from.  fromDir is an angle that the first link must 
    //    obey (0,90,180,270 for now)
    //
    //   0 - right
    //  90 - up
    // 180 - left
    // 270 - down
    
    fromPt  = m_pFrom->GetFromLinkPoint();
    fromDir = m_pFrom->GetFromLinkDir();
    
    toPt    = m_pTo->GetToLinkPoint();
    toDir   = m_pTo->GetToLinkDir();
                           
    // draw a line between the two points.
    
    StartStroke();
    AddPoint(fromPt);
    
    // MinLinkSegment = minimum length of initial/final link segment
    // MaxLinkSegment = maximum length of initial/final link segment
    // CalcLinkSegment = divisor to calculate initial/final link segment
    
    // Minimize "Z-shaped" links by adjusting the initial & final link
    // segments when the x and y deltas are small.
        
    int xseg = abs(fromPt.x - toPt.x) / CalcLinkSegment;
    int yseg = abs(fromPt.y - toPt.y) / CalcLinkSegment;
        
    if (xseg > MaxLinkSegment) xseg = MaxLinkSegment;
    else if (xseg < MinLinkSegment) xseg = MinLinkSegment;      
        
    if (yseg > MaxLinkSegment) yseg = MaxLinkSegment;
    else if (yseg < MinLinkSegment) yseg = MinLinkSegment;
    
    // now, we have the minimum X offsets for the normal case.  It is
    // time to see if the port would like to increase that minimum offset
    
    int fromMinXOffset = m_pFrom->GetMinXOffset();
    if (m_bArrowFrom) fromMinXOffset = 50 + 25 + GetPenWidth();  // 50 and penwidth from arrowhead code. 25 is heuristic
    int xsegFrom = __max(xseg, fromMinXOffset);
    
    int toMinXOffset = m_pTo->GetMinXOffset(); 
    if (m_bArrowTo) toMinXOffset = 50 + 25 + GetPenWidth();
    int xsegTo = __max(xseg, toMinXOffset);
    
    // draw the initial offset in initial direction
    int cx = 0;
    int cy = 0;

    if (fromDir == 0) cx = xsegFrom;
    if (fromDir == 90) cy = yseg;
    if (fromDir == 180) cx = - xsegFrom;
    if (fromDir == 270) cy = - yseg;
    
	// skip this point if the delta is 0,0
    if (cx != 0 || cy != 0) 
	{
		fromPt += CSize(cx, cy);
		AddPoint(fromPt);
	}
                                        
    // calculate the offset from the "to" point                                     
    fromPt = toPt;      // copy to point    
    cx = cy = 0;
    if (toDir == 0) cx = xsegTo;
    if (toDir == 90) cy = yseg;
    if (toDir == 180) cx = - xsegTo;
    if (toDir == 270) cy = - yseg;
    
	// skip this point if the delta is 0,0
    if (cx != 0 || cy != 0) 
	{
	    fromPt += CSize(cx, cy);
	    AddPoint(fromPt);
	}
                              
    // now finish up                              
    AddPoint(toPt);
    FinishStroke();
    
}

/////////////////////////////////////////////////////////////////////////////
void CGoLink::FinishStroke()
{

	// do bounding box for link
	CGoStroke::FinishStroke();

	// now, add in arrowhead size
    if (m_bArrowTo)
    {
        // add to bounding rect for arrowhead
        CPoint  endPt = GetArrowToEndPt(); 
        CPoint  prevPt = GetArrowToAnchorPt();
        LPPOINT head = new POINT[3];     // head[0], head[1], head[2] -- for debugger poking
    
        CalculateFilledArrowhead(prevPt.x, prevPt.y, endPt.x, endPt.y, GetPenWidth(), head);
        CRect rectLine = GetBoundingRect();
        CRect rectArrow (head[0].x, head[0].y, head[0].x, head[0].y);
    
        for (int i=1; i<3 ; i++)
        {
            if (head[i].x < rectArrow.left)     rectArrow.left = head[i].x;
            if (head[i].x > rectArrow.right)    rectArrow.right = head[i].x;
            if (head[i].y > rectArrow.top)      rectArrow.top = head[i].y;
            if (head[i].y < rectArrow.bottom)   rectArrow.bottom = head[i].y;
        }

		// adjust the end point of the link to really terminate at the back
		// arrow, not at the port.

		// back of arrow is line from head[0] to head[2]
		// line segment is GetPoint(end) to GetPoint(end-1)
		CPoint ptX;
		if (intersect(GetPoint(NumPoints()-1), GetPoint(NumPoints()-2), ptX, 
			head[0].x, head[0].y, head[2].x, head[2].y)) {
			SetPointX(NumPoints()-1, ptX);
		}

        delete [] head;
    
        if (rectArrow.left < rectLine.left)
            rectLine.left = rectArrow.left;
        if (rectArrow.right > rectLine.right)
            rectLine.right = rectArrow.right;
        if (rectArrow.top > rectLine.top)
            rectLine.top = rectArrow.top;
        if (rectArrow.bottom < rectLine.bottom)
            rectLine.bottom = rectArrow.bottom;
    
        m_bChangingBoundingRect = TRUE;     // set this to true to tell GeometryChange not to record
                                            // a change in position.
        SetBoundingRect(rectLine.left, rectLine.top, rectLine.right, rectLine.bottom);
        m_bChangingBoundingRect = FALSE;
    }

    if (m_bArrowFrom)
    {
        // add to bounding rect for arrowhead
    
        CPoint  endPt = GetArrowFromEndPt();
        CPoint  prevPt = GetArrowFromAnchorPt();
        LPPOINT head = new POINT[3];     // head[0], head[1], head[2] -- for debugger poking
    
        CalculateFilledArrowhead(prevPt.x, prevPt.y, endPt.x, endPt.y, GetPenWidth(), head);
        CRect rectLine = GetBoundingRect();
        CRect rectArrow (head[0].x, head[0].y, head[0].x, head[0].y);
    
        for (int i=1; i<3 ; i++)
        {
            if (head[i].x < rectArrow.left)     rectArrow.left = head[i].x;
            if (head[i].x > rectArrow.right)    rectArrow.right = head[i].x;
            if (head[i].y > rectArrow.top)      rectArrow.top = head[i].y;
            if (head[i].y < rectArrow.bottom)   rectArrow.bottom = head[i].y;
        }

		// back of arrow is line from head[0] to head[2]
		// line segment is GetPoint(0) to GetPoint(1)
		CPoint ptX;
		if (intersect(GetPoint(0), GetPoint(1), ptX, 
			head[0].x, head[0].y, head[2].x, head[2].y)) {
			SetPointX(0, ptX);
		}

        delete [] head;
    
        if (rectArrow.left < rectLine.left)
            rectLine.left = rectArrow.left;
        if (rectArrow.right > rectLine.right)
            rectLine.right = rectArrow.right;
        if (rectArrow.top > rectLine.top)
            rectLine.top = rectArrow.top;
        if (rectArrow.bottom < rectLine.bottom)
            rectLine.bottom = rectArrow.bottom;
    
        m_bChangingBoundingRect = TRUE;     // set this to true to tell GeometryChange not to record
                                            // a change in position.
        SetBoundingRect(rectLine.left, rectLine.top, rectLine.right, rectLine.bottom);
        m_bChangingBoundingRect = FALSE;
    }

	// if we're not going to put an arrow head on the end of the line, terminate
	// the line where the head of the arrow would have gone rather than at the
	// port.
	if (!m_bArrowFrom)
		SetPointX(0, GetArrowFromEndPt());
	if (!m_bArrowTo)
		SetPointX(NumPoints()-1, GetArrowToEndPt());
}

 
/////////////////////////////////////////////////////////////////////////////
void CGoLink::PortChange()
{

// called by port when a port gets a GeometryChange Notification.

    AutoStroke();           // calculate the stroke
}

/////////////////////////////////////////////////////////////////////////////
void CGoLink::PortMarkedDelete()                                            
{ 

// called by port when a port gets a SetDeleteNeeded Call

// Links need two vertices to continue on in the document.  It is possible that 
// the Link could create it's own port (or, perhaps, simulate one) so that it
// could be reconnected via dragging.  

// but, for now, do the simple thing and delete the Link.

//  CGoObject::SetDeleteNeeded();   // rely on base class to do deletion bookkeeping

// No matter what, the Link has to call back to the port and unhook itself.

    if (m_pFrom != NULL) m_pFrom->RemoveLink(this);
    m_pFrom = NULL;
    
    if (m_pTo != NULL)   m_pTo->RemoveLink(this);
    m_pTo = NULL;
    
    delete this;
}

/////////////////////////////////////////////////////////////////////////////
void CGoLink::Serialize(CArchive& ar)
{
    CGoStroke::Serialize(ar);
    if (ar.IsStoring())
    {       
        ar << m_pFrom;
        ar << m_pTo;
        ARC_BOOL(m_bArrowTo);
        ARC_BOOL(m_bArrowFrom);
    }
    else
    {
        ar >> m_pFrom;
        ar >> m_pTo;
        DEARC_BOOL(m_bArrowTo);
        DEARC_BOOL(m_bArrowFrom);
        m_pFrom->AddLink(this);
        m_pTo->AddLink(this);
    }
}
                               
/////////////////////////////////////////////////////////////////////////////
//  Arrow Head code
/////////////////////////////////////////////////////////////////////////////

struct pr_double {double x,y;};
#ifndef PI
#define PI 3.1415
#endif
#define DEGREES (180.0 / PI)
#define RADIANS (PI / 180.0)
#define SIN_20 (sin((20 * RADIANS)))
#define COS_20 (cos((20 * RADIANS)))
#define TAN_20 (tan((20 * RADIANS)))
#define SIN_25 (sin((25 * RADIANS)))
#define COS_25 (cos((25 * RADIANS)))
#define TAN_25 (tan((25 * RADIANS)))


void CGoLink::CalculateFilledArrowhead(int x0, int y0, int x1, int y1, int t, LPPOINT head)

/*
 * FUNCTION:
 *      Calculate all points needed for a filled arrowhead.
 * INPUTS:
 *      x0,y0 = start of the line.
 *      x1,y1 = end of the line, and where the arrowhead is being placed
 *      t = thickness of the line.
 *      head = returns the points needed for the arrowhead
 * RESULTS:
 *      Return the head points needed for the arrowhead.
 * NOTES:
 *
 */
{
    double cosine,sine;
//    double head_length;    --jake was defined in original code but not used.
    int i;
    struct pr_double init_head[6];
    int length,width;        // was "Docunit"
    double line_length;

//    head_length= CalculateHeadLength(t);        /* length arrowhead should be */ 

// Calculate the length of the line that the arrowhead is being placed on.  If
// the line is smaller than zero, make it one.  One is a very small value, and
// will  avoid any divide by zero problems.
//
    line_length = (double)Distance(x0,y0,x1,y1);
    if (line_length <= 0.0)
        line_length = 1.0;
// find angle of the line
//
    cosine = (x1 - x0)/line_length;
    sine = (y1 - y0)/line_length;

// Start doing calculations for the arrowhead.  We start by setting up an
// unrotated arrowhead.  The length and width, are the real length and width of
// the arrowhead.  Length is the distance from the tip of the arrowhead to the
// back of the arrowhead along the arrowhead's stem.  Width is the width of
// half of the arrowhead.  That is the distance from the back point of the
// arrowhead to the center of the arrowhead's stem, (this distance is
// perpendicular to the stem).
//
 
    length = ArrowheadSize + t;	// +(t) added 10/1/98
    width = Round((TAN_20 * length) + (t));	// +(t) added 10/1/98

// This is what the unrotated arrowheads's points are.  The arrowhead is
// centered on the x-axis, with its tip on (0,0), and the back of the arrowhead
// extending in the negative x direction.
//
    init_head[0].x = -length;
    init_head[0].y =  width;
    init_head[1].x =  0.0;
    init_head[1].y =  0.0;
    init_head[2].x = -length;
    init_head[2].y = -width;

// Rotate and translate the unrotated arrowhead.  Put it at the end of the line,
// and make it have the same angle.
//
    for (i = 0; i < 3; i++)
    {
        head[i].x = Round(cosine*init_head[i].x - sine*init_head[i].y) + x1;
        head[i].y = Round(sine*init_head[i].x + cosine*init_head[i].y) + y1;
    }
}

/////////////////////////////////////////////////////////////////////////////
float CGoLink::Distance(int x1,int y1, int x2, int y2)
/*
 * FUNCTION:
 *      Finds the distance between 2 points
 * INPUTS:
 *      x1,y1 = the first point
 *      x2,y2 = the second point
 * RESULTS:
 *      returns the distance

 * NOTES:
 *      This is based on the Moler-Morrison algorithm, as presented in
 *      Tom Duff's SIGGRAPH '84 Tutorial: "Numerical Methods in Computer
 *      Graphics".
*/
{
                                   
                                   
    // the following straight-forward code was taken from GoView.
    // the fancy Moler-Morrison algo didn't seem to work...
                                            
    double xPart =  x1 - x2;   
    double yPart =  y1 - y2;
    xPart = xPart * xPart;
    yPart = yPart * yPart;
    double dist = sqrt(xPart + yPart);
    return (float)dist;

/*
        float p,q,r,s,temp;
        int i;

        p = (float)(x2 - x1);
        q = (float)(y2 - y1);

        if (p < (float)0) p = -p;
        if (q < (float)0) q = -q;

        if (p < q)
        {
            temp = q;
            q = p;
        }
        if (p != (float)0.0)
        {
            for (i = 1; i <= 4; i++)
            {
                r = q / p;
                r = r * r;
                s = r + (float)4.0;
                r = r / s;
                p = p + ((float)2.0 * r * p);
                q = q * r;
            }
        }
        return(p); 
*/        
}

int CGoLink::Round(double x)
/*
 * FUNCTION:
 *      Rounds the double value to an integer.
 * INPUTS:
 *      x = number to be rounded
 * RESULTS:
 *      the integer value
 * NOTES:
*/
{
        int i;
        int value;

        i = (int)x;

        if (x-i >= 0.5)
            value = i+1;
        else
            value = i;

        return(value);
} 

BOOL CGoLink::intersect(CPoint pt1, CPoint pt2, CPoint& ptX, int x1,int y1, int x2,int y2)
{
    double xk = (double)pt1.x;
    double yk = (double)pt1.y;
    double xl = (double)pt2.x;
    double yl = (double)pt2.y;
    double xm = (double)x1;
    double ym = (double)y1;
    double xn = (double)x2;
    double yn = (double)y2;

    // first, check to see if the segments intersect by parameterization 
    //        on s and t
    // if s & t are both between [0..1], then the segments intersect

	if (((xn-xm)*(yl-yk)-(yn-ym)*(xl-xk)) == 0)
		return FALSE;
    double s = (((xn-xm)*(ym-yk)-(yn-ym)*(xm-xk))/((xn-xm)*(yl-yk)-(yn-ym)*(xl-xk)));
    double t = (((xl-xk)*(ym-yk)-(yl-yk)*(xm-xk))/((xn-xm)*(yl-yk)-(yn-ym)*(xl-xk)));
    
    if (((s < 1) && (s > 0)) && ((t < 1) && (t > 0))) {
        // ! intersection !
        double a = -(yl-yk);
        double b = xl-xk;
        double c = -(yn-ym);
        double d = xn-xm;
        double e = -(a*xk)-(b*yk);
        double f = -(c*xm)-(d*ym);

		if ((a*d-c*b) == 0)
			return FALSE;
        ptX.x = (int)(-(e*d-b*f)/(a*d-c*b));
        ptX.y = (int)(-(a*f-c*e)/(a*d-c*b));

        return TRUE;
    }
    return FALSE;
}
