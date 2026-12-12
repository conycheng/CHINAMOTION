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

// goport.cpp : implementation of the CGoPort class
//   
  
#include "gostdafx.h"      
#ifdef _WIN32
#include "afxcmn.h"
#endif
#include "go.h"
#include "goapp.h"
#include "gocliapp.h"
#include "goport.h"
#include "godoc.h"
#include "goview.h"
#include "golink.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

static CSize StaticSize(0,0);
static int portFudge = -1;

CBitmap*     CGoPort::m_pPortBitmap = NULL;       // must be initialized by class derived from CGoPort  
CBitmap*     CGoPort::m_pPortBitmapMask = NULL;   // ditto
  
// m_nScaleNoDraw means "do not draw port below this scale factor"
// m_nScaleFakeDraw means "draw a triangle shape in the correct location below this scale factor"
// m_nScaleNoDraw is checked first.

int CGoPort::m_nScaleNoDraw = 40;
int CGoPort::m_nScaleFakeDraw = 40;


/////////////////////////////////////////////////////////////////////////////
// CGoPort

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoPort, CGoObject, 2)

/////////////////////////////////////////////////////////////////////////////
// Constructors

CGoPort::CGoPort()
{
    // this empty constructor should be used by serialization only
    m_bUserCreatedLinks = TRUE;     // Mouse down starts link creation
}

CGoPort::CGoPort(CPoint location, int nBitMapId, int nToSide, int nFromSide)
    : CGoObject(location, StaticSize)
{   
    SetSelectable (FALSE);          // CGoObject attributes
    SetResizable  (FALSE);          // fixed sized object
    m_bUserCreatedLinks = TRUE;     // Mouse down starts link creation

    m_nBitmapId = nBitMapId;
        
    ASSERT((nFromSide >= 0) && (nFromSide < GO_PortSides_Last));
    m_nFromSide = nFromSide;    // top, right, left, bottom

    ASSERT((nToSide >= 0) && (nToSide < GO_PortSides_Last));
    m_nToSide = nToSide;        // top, right, left, bottom                                                                                      
}

/////////////////////////////////////////////////////////////////////////////
void CGoPort::Initialize()
{
    InitSize();
    SetValidLink(FALSE);            // Valid link must be set by view on each mouse down  
}

/////////////////////////////////////////////////////////////////////////////
void CGoPort::InitSize()
{
    // CGoPort attributes
    
    m_nBitmapId = GetBitmapId();    // load in case this Get.. is an override
    
    ASSERT((m_nBitmapId >= -1) && (m_nBitmapId < PortMax()));

    if (m_nBitmapId >= 0) {
        m_nWidth = GetPortWidth();
        m_nHeight = GetPortHeight();
    }
    else
    {
        m_nWidth = 0;   // -1 is special NULL port
        m_nHeight = 0;
    }                        
    Measure();                      // Do the pixel->logical mapping 
}

/////////////////////////////////////////////////////////////////////////////
int CGoPort::GetBitmapId()
{
    return m_nBitmapId;
}

/////////////////////////////////////////////////////////////////////////////
void CGoPort::SetBitmapId (int nBitmapId)
{
    // No-op if the bitmap hasn't changed.

    if (m_nBitmapId == nBitmapId) return;

    int nOldW = m_nWidth;       // save old width
    int nOldH = m_nHeight;      // save old height
    SetUpdateNeeded(TRUE);      // clear old region 

    m_nBitmapId = nBitmapId;    // New ID
    InitSize();                 // Set new pixel widths and measure

    // Now, if the new bitmap is bigger, need to update newer region
    if ((nOldW < m_nWidth) || (nOldH < m_nHeight))
    {
        SetUpdateNeeded(TRUE);  // clear new region 
    }
}

/////////////////////////////////////////////////////////////////////////////
// Destructor

CGoPort::~CGoPort()
{
    for (POSITION pos = m_oblistLinks.GetHeadPosition(); pos != NULL; ) 
    {
        CGoLink* pLink =(CGoLink*) m_oblistLinks.GetNext(pos);
        ASSERT(pLink->IsKindOf(RUNTIME_CLASS(CGoLink)));
        pLink->PortMarkedDelete();  
    }   
    ASSERT(m_oblistLinks.IsEmpty());  
	
} 

/////////////////////////////////////////////////////////////////////////////
void CGoPort::AppRunDown()
{
    delete m_pPortBitmap;       // delete on NULL a no-op
    delete m_pPortBitmapMask;
    m_pPortBitmap = NULL;
    m_pPortBitmapMask = NULL;

}

/////////////////////////////////////////////////////////////////////////////
CGoObject* CGoPort::Copy() const
{   
    CGoObject* pObject = CGoObject::Copy();     // call the base class to create the object
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGoPort)));                  
    CGoPort* pPort =(CGoPort*) pObject; 
    pPort->m_nWidth  = m_nWidth;
    pPort->m_nHeight = m_nHeight;
    pPort->m_nFromSide   = m_nFromSide;   // top, right, left, bottom
    pPort->m_nToSide   = m_nToSide;   // top, right, left, bottom
    pPort->m_nBitmapId   = m_nBitmapId;
    return pObject;
}

/////////////////////////////////////////////////////////////////////////////
void CGoPort::Measure()
{
    // The same as measure, but called when we have no DC

    // use the application's main window to create a DC
    // Then, we can measure the text.
    
    CClientDC dc(AfxGetApp()->m_pMainWnd);
    Measure(&dc);
}

/////////////////////////////////////////////////////////////////////////////
void CGoPort::Measure(CDC* pDC)
{
    // will compute width and height in logical coordinates, given the pixel sizes of the bitmap

    // Measures the width of the bounding box, given the height of a single
    // line of text.                               
    
    CClientApp* theapp = (CClientApp*) AfxGetApp();
    theapp->OnPrepareDC(pDC, NULL, 100);
    
    CPoint size(m_nWidth, m_nHeight);
    pDC->DPtoLP(&size);
    SetSize(size.x, abs(size.y));
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoPort::DrawObject(CDC* pDC)
{
    if (!IsVisible() || m_nBitmapId == -1) return TRUE;

    CBitmap* pBitmap= GetPortBitmap();
    CBitmap* pBitmapMask = GetPortBitmapMask();

	CGoView* pView;
	if (m_pDocument) pView = m_pDocument->GetCurrentDrawView();
	else pView = m_pView;
	int nScale =100;
	if (pView) nScale = pView->GetScale();

	if (nScale < m_nScaleNoDraw) return TRUE; 

    if (pDC->IsPrinting() || nScale < m_nScaleFakeDraw)
    {
     	CPen pen; 
     	pen.CreateStockObject(BLACK_PEN);
     	CBrush brush; 
     	brush.CreateStockObject(LTGRAY_BRUSH);
     	CPen* pOldPen = pDC->SelectObject(&pen);
        CBrush* pOldBrush = pDC->SelectObject(&brush);
        
        CRect rect = GetBoundingRect();
        POINT points[3];
        points[0].x = rect.left;
        points[0].y = rect.top;
        points[1].x = rect.right;
        points[2].y = rect.bottom;
       
        if (m_nToSide == PSTop) {  // draw arrow pointing down
	        points[1].y = rect.top;
	        points[2].x = rect.left + abs(rect.Width())/2;
        }
        else // draw arrow pointing to right.
        {
	        points[1].y = rect.top - abs(rect.Height())/2;
	        points[2].x = rect.left;
        }   
        
        pDC->Polygon(points, 3);
        if (pOldPen) pDC->SelectObject(pOldPen);
        if (pOldBrush) pDC->SelectObject(pOldBrush);
        return TRUE;
	}
	else if (pBitmap != NULL && pBitmapMask != NULL)
    {

		// we have both a regular port bitmap and a tranparency mask

		//----- code segment from gometafile
		CDC dcMemSrc, dcMemMask;
        CPoint bmOffset(GetPortOffset(), 0);
        CSize sizeLP(GetWidth(), -GetHeight());	
        CSize sizeBitmapDP(m_nWidth, m_nHeight);
	    CRect rect = CGoObject::GetBoundingRect();
		int status;

		status = dcMemSrc.CreateCompatibleDC(pDC);
		CBitmap* pbmOld = dcMemSrc.SelectObject(pBitmap);
		int nmmOld = dcMemSrc.SetMapMode(MM_TEXT);  //! shall use pixels 
		// do the palette selection
		CClientApp* theapp =(CClientApp*)AfxGetApp();
		CPalette* pPal = theapp->GetCPalette();
		CPalette* pOldPal;
		if (pPal) 
		{
			pOldPal = dcMemSrc.SelectPalette (pPal, TRUE);
		}   
		//-----

        status = dcMemMask.CreateCompatibleDC(pDC);
        CBitmap* pbmOldMask = dcMemMask.SelectObject(pBitmapMask);
        int nmmOldMask = dcMemMask.SetMapMode(MM_TEXT); //! shall use pixels 

        COLORREF oldBk = dcMemSrc.SetBkColor(RGB(255,255,255));     // set WHITE to be transparent color
        COLORREF oldTC = dcMemSrc.SetTextColor(RGB(0,0,0));     // set BLACK to be fg color

        // The Black Source Method of bitmap transparency
        //ASSERT (ptOffsetSrc.y == 0);
        
        int saved2 = pDC->SaveDC();
    
        CPoint pt;
        pt.x = rect.left;
        pt.y = rect.top;         
        
        if (nScale == 100) {
            // if scale is 100%, we will BLT directly using pixel (DP) sizes
            pDC->LPtoDP(&pt);

            pDC->SetMapMode(MM_TEXT);   
            pDC->SetViewportOrg(0,0);
            pDC->SetWindowOrg(0,0);
			sizeBitmapDP.cy = abs(sizeBitmapDP.cy);

            pDC->BitBlt(pt.x, pt.y, sizeBitmapDP.cx, sizeBitmapDP.cy, 
                        &dcMemMask, bmOffset.x, bmOffset.y, SRCAND);
            pDC->BitBlt(pt.x, pt.y, sizeBitmapDP.cx, sizeBitmapDP.cy, 
                        &dcMemSrc, bmOffset.x, bmOffset.y, SRCPAINT);
        }
        else {
            // use LP coordinates and StretchBlt for scaling.     
            status = pDC->StretchBlt(pt.x, pt.y, sizeLP.cx, sizeLP.cy, &dcMemMask, 
                 bmOffset.x, bmOffset.y, sizeBitmapDP.cx, sizeBitmapDP.cy, SRCAND);   
            status = pDC->StretchBlt(pt.x, pt.y, sizeLP.cx, sizeLP.cy, &dcMemSrc, 
                 bmOffset.x, bmOffset.y, sizeBitmapDP.cx, sizeBitmapDP.cy, SRCPAINT); 
        }
        pDC->RestoreDC(saved2);    // reset DC
        // end of Black Source Method
        dcMemSrc.SetBkColor(oldBk);
        dcMemSrc.SetTextColor(oldTC); 
        
        dcMemMask.SetMapMode(nmmOldMask);
        dcMemMask.SelectObject(pbmOldMask);
    }
    else if (pBitmap != NULL)
    {
        CDC dcMem;
        BOOL status;
        if (!dcMem.CreateCompatibleDC(pDC)) {
            TRACE0("Error Creating CompatibleDC in Port->DrawObject()\n");
            return FALSE;
        }
        if (!dcMem.SelectObject(pBitmap)) {
            TRACE0("Error in SelectObject in Port->DrawObject()\n");
            return FALSE;
        }
        dcMem.SetMapMode(MM_TEXT);  //! shall use pixels
//      CPoint size(m_nWidth, m_nHeight); 

        CPoint size(GetWidth(), -GetHeight());

        //CPoint size(m_nWidth, m_nHeight); //try     - NOPE - PROBLEM WITH SCROLLING STILL
//      pDC->DPtoLP(&size);
//      size.y = -size.y    // make it negative                  //try
        
        CPoint bmOffset(GetPortOffset(), 0);
        CPoint offset(m_rectBounding.left, m_rectBounding.top);
        status = pDC->StretchBlt(           /*m_rectBounding.left, m_rectBounding.top, */
                     offset.x, offset.y,
                     size.x, size.y, 
                     &dcMem, bmOffset.x, bmOffset.y, m_nWidth, m_nHeight, SRCCOPY);
        if (!status) TRACE0("Error BLTing Port\n");
    }
    else {
		// no bitmap, generate warning if port is non-zero size
		if (GetWidth() != 0 && GetHeight() != 0)
			TRACE0("Error Loading Bitmap in CGoPort::DrawObject()\n");
	}
    return TRUE;
}


/////////////////////////////////////////////////////////////////////////////
void CGoPort::PortChanged()
{

    // a utility routine that is called to notify the Link of a change to
    // one of its ports.
    
    for (POSITION pos = m_oblistLinks.GetHeadPosition(); pos != NULL; ) 
    {
        CGoLink* pLink =(CGoLink*) m_oblistLinks.GetNext(pos);
        ASSERT(pLink->IsKindOf(RUNTIME_CLASS(CGoLink)));
        pLink->PortChange();    // ripple the change onto the link.
    }  
}

/////////////////////////////////////////////////////////////////////////////
void CGoPort::GeometryChange(CRect* pRectPrevious)
{
    PortChanged();
}

/////////////////////////////////////////////////////////////////////////////
void CGoPort::AddLink(CGoObject* pLink)
{
    m_oblistLinks.AddTail(pLink);   
}
    
/////////////////////////////////////////////////////////////////////////////
void CGoPort::RemoveLink(CGoObject* pLink)
{
    POSITION pos;  
    if( ( pos = m_oblistLinks.Find( pLink ) ) != NULL ) // Find Object in list
    {                                        
        m_oblistLinks.RemoveAt(pos);
    }
    else
        TRACE0("Error removing link from port\n");
}

///////////////////////////////////////////////////////////////////////////// 
CPoint CGoPort::GetLinkPoint(int nSide)
{
// all this code is temporary until LinkPoints really exist as real objects

    int nWidth = abs(m_rectBounding.Width());
    int nHeight = abs(m_rectBounding.Height());
    
    int x1 = m_rectBounding.left;
    int x3 = m_rectBounding.left + (nWidth/2);
    int x6 = m_rectBounding.right;
    
    int y1 = m_rectBounding.top;
    int y3 = m_rectBounding.top - (nHeight/2) - portFudge;    // fudge factor derived from experiment
    int y6 = m_rectBounding.bottom;

    if (nSide == PSNone)   return CPoint (x3,y3);    // middle
    if (nSide == PSTop)    return CPoint (x3,y1);    // top
    if (nSide == PSRight)  return CPoint (x6,y3);    // right
    if (nSide == PSBottom) return CPoint (x3,y6);    // bottom
    if (nSide == PSLeft)   return CPoint (x1,y3);    // left
    
    // error
    TRACE0("Error in CGoPort::GetLinkPoint();\n");
    return CPoint (0,0);
}

CPoint CGoPort::GetFromLinkPoint()
{
    return GetLinkPoint(m_nFromSide);
}

CPoint CGoPort::GetToLinkPoint()
{
    return GetLinkPoint(m_nToSide);
}
 
/////////////////////////////////////////////////////////////////////////////
int CGoPort::GetLinkDir(int nSide)
{
    if (nSide == PSNone)   return -1;   // None means "no offset in any direction"
    if (nSide == PSTop)    return 90;   // top
    if (nSide == PSRight)  return 0;        // right
    if (nSide == PSBottom) return 270;  // bottom
    if (nSide == PSLeft)   return 180;  // left
    
    // error
    TRACE0("Error in CGoPort::GetLinkDir()\n");
    return 0;
}

int CGoPort::GetFromLinkDir()
{
    return GetLinkDir(m_nFromSide);
}

int CGoPort::GetToLinkDir()
{
    return GetLinkDir(m_nToSide);
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoPort::IsValidLink()
{
    return m_bValidLink;
}

/////////////////////////////////////////////////////////////////////////////
void CGoPort::SetValidLink(BOOL bValid)
{
    // ValidLink is used to cache state about whether this port is a valid end point
    // for one other port in the document.  It is used by the view to cache this
    // value on a mouse-down that starts a link creation.
    m_bValidLink = bValid;
}

/////////////////////////////////////////////////////////////////////////////
int CGoPort::SetFromSide(int nNewSide)
{
    int tmp = m_nFromSide;
    m_nFromSide = nNewSide; 
    if (tmp != nNewSide) PortChanged();     // don't call if no change
    return tmp;
}

int CGoPort::SetToSide(int nNewSide)
{
    int tmp = m_nToSide;
    m_nToSide = nNewSide;
    if (tmp != nNewSide) PortChanged();     // don't call if no change
    return tmp;
}



/////////////////////////////////////////////////////////////////////////////
// Almost any use of CGoPort will override the following Port Bitmap Functions...


/////////////////////////////////////////////////////////////////////////////
int CGoPort::PortMax()                          // Must be overriden
{
    TRACE0("CGoPort::PortMax, function must be overriden in derived class\n");
    return 0;   
}

/////////////////////////////////////////////////////////////////////////////
int CGoPort::GetPortWidth()        // default is 16
{
    return 16;
}

/////////////////////////////////////////////////////////////////////////////
int CGoPort::GetPortHeight()       // default is 16
{
    return 16;
}

/////////////////////////////////////////////////////////////////////////////
int CGoPort::GetPortOffset()       // default is 16*m_nBitmapId
{
    return 16*GetBitmapId();
}

/////////////////////////////////////////////////////////////////////////////
CBitmap* CGoPort::GetPortBitmap()
{
    return m_pPortBitmap;
}

/////////////////////////////////////////////////////////////////////////////
CBitmap* CGoPort::GetPortBitmapMask()
{
    return m_pPortBitmapMask;
}

/////////////////////////////////////////////////////////////////////////////
void CGoPort::Serialize(CArchive& ar)
{
    if (ar.IsStoring())
    {
        CGoObject::Serialize(ar);
        ar << (WORD) m_nBitmapId; 
        ar << (WORD) m_nFromSide; 
        ar << (WORD) m_nToSide; 
        ar << (WORD) m_nWidth;
        ar << (WORD) m_nHeight;
    }
    else
    {
        CGoObject::Serialize(ar);
        WORD w;
        ar >> w;
        m_nBitmapId = (int) w; 
        ar >> w;
        m_nFromSide = (int) w; 
        ar >> w;
        m_nToSide = (int) w; 
        ar >> w;
        m_nWidth = (int) w;
        ar >> w;
        m_nHeight = (int) w;                
    }
    // can't do this here...CGoLink will do this... m_oblistLinks.Serialize(ar);
}                          

