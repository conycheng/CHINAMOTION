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

// gocalout.cpp : implementation of the CGoCalloutBalloon class
//   

// This class creates a "callout" rectangle with a pointer to a place
// of interest extending from the rectangle.  It can be used in
// conjuntion with text for annotations or callouts.
 
#include "gostdafx.h"
#include "go.h"
#include "gocalout.h"  
#include "goselect.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

const int GoShadowXOffset = 13;
const int GoShadowYOffset = 11;

/////////////////////////////////////////////////////////////////////////////
// CGoCallout

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoCallout, CGoArea, 2)

CGoCallout::CGoCallout()
{
    // this empty constructor should be used by serialization only
    m_bDeleting = FALSE;
}
    
CGoCallout::CGoCallout(CGoCalloutText* pText, CGoAnchor* pAnchor, GoCalloutStyle nStyle) : CGoArea()
{
    ASSERT_VALID(pText);
    ASSERT_VALID(pAnchor);
    
    // pAnchor is assumed to be already in the document.

    m_pAnchor = pAnchor;
    ASSERT (pAnchor->GetDocument());

	//±íÊ¾pAnchorÕâ¸ö¡®Ãª¡¯Ì××¡ÁËCGoCalloutÕâ¸ö¶ÔÏó.
    pAnchor->AddToAnchor(this);     // this will allow the anchor to call us back when it changes

    
    m_pText = pText;

//+curber modify follow 2 line
    SetSelectable(TRUE);  //SetSelectable(FALSE);
    SetGrabChildSelection(TRUE); //SetGrabChildSelection(FALSE);                                                               
        
    // Create the new CGoCalloutBalloon (for now, just use size and location of text,
    // the right size will be chosen later by the CGoCalloutText object.
    
    m_pShadow = new CGoCalloutBalloon (pText->GetTopLeft(), pText->GetSize(), pAnchor->GetLocation(), TRUE, nStyle);
    m_pShadow->SetSelectable(FALSE);
    AddChildAtTail(m_pShadow);
    
    // the Shadow is created first because the Balloon depends on it being there.
    m_pBalloon = new CGoCalloutBalloon (pText->GetTopLeft(), pText->GetSize(), pAnchor->GetLocation(), FALSE, nStyle);
    //m_pBalloon->SetSelectable(FALSE);
	AddChildAtTail(m_pBalloon);

    AddChildAtTail(pText);
    
    m_bDeleting = FALSE; 

	LayoutBalloons();
	SetUpdateNeeded(TRUE);
}

CGoCallout::~CGoCallout()
{
    // If a CGoCallout was created with the optional Anchor, the anchor is
    // deleted for the caller when the CGoCallout is deleted.
  
    //** Need to delete the Anchor IFF the anchor hasn't been destroyed by the document
    //** being closed down already.    
  
    m_bDeleting = TRUE;   // signal that the area has been deleted, avoid double deletes

    delete m_pAnchor;
    m_pAnchor = NULL;
    
    // The Text and Balloon will be cleared up by the Area's destructor
}

void CGoCallout::DeleteChildren(CGoObject* pObjectButNot)
{
    // This routine is here to avoid the problems of the children deleting their parent
    // and then the parent deleting its children and all heck breaking loose.
    
    // skip the "ButNot" object, since that is the one that has already had a 'delete'

    if (m_bDeleting) return;    // called back by either Text or Balloon
    m_bDeleting = TRUE;
                                                                                      
    delete m_pShadow;
    if (pObjectButNot != m_pText) delete m_pText;
    if (pObjectButNot != m_pBalloon) delete m_pBalloon;
    
    // now, when the destructor for the Callout Area is called, there will be no work to do
    
    delete this;                                                                                      
    
}

/////////////////////////////////////////////////////////////////////////////
// Hooks for CGoAnchor
    
void CGoCallout::AnchorDeleted(CGoAnchor* pAnchor) 
{
    pAnchor->RemoveFromAnchor(this);
    
    // the anchor for this object deleted
    m_pAnchor = NULL;
    
    if (!m_bDeleting) delete this;
}

void CGoCallout::AnchorChange(CGoAnchor* pAnchor)  
{
    // an anchor for this object moved
    
	LayoutBalloons();
}            


/////////////////////////////////////////////////////////////////////////////
void CGoCallout::GeometryChange(CRect* pRectPrevious)      // Object has been moved/resized event
{
    // The children of CGoCallout are smart enough to deal with changes to themselves.
    // This override no-ops the behavior of GeometryChange on an Area.
} 

/////////////////////////////////////////////////////////////////////////////
void CGoCallout::HideBalloons()
{
    // called to hide the yellow balloon and the shadow
    m_pBalloon->SetVisible(FALSE);
    m_pShadow->SetVisible(FALSE);
}

/////////////////////////////////////////////////////////////////////////////
void CGoCallout::ShowBalloons()
{
    // called to show the yellow balloon and the shadow
    m_pBalloon->SetVisible(TRUE);
    m_pShadow->SetVisible(TRUE);
}

/////////////////////////////////////////////////////////////////////////////
void CGoCallout::LayoutBalloons()
{
    // called to show the yellow balloon and the shadow
    if (m_pBalloon) m_pBalloon->Layout();
    if (m_pShadow) m_pShadow->Layout();
}

/////////////////////////////////////////////////////////////////////////////
void CGoCallout::Serialize(CArchive& ar)
{
    CGoArea::Serialize(ar);
    if (ar.IsStoring())
    {
        ar << m_pAnchor;
        ar << m_pText;
        ar << m_pBalloon;
        ar << m_pShadow;       
    }
    else
    {
        ar >> m_pAnchor;
        ar >> m_pText;
        ar >> m_pBalloon;       
        ar >> m_pShadow;       
    }
}
                               

/////////////////////////////////////////////////////////////////////////////
/////////////////////////////////////////////////////////////////////////////
/////////////////////////////////////////////////////////////////////////////
//
// CGoCalloutText

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoCalloutText, CGoText, 2)

/////////////////////////////////////////////////////////////////////////////
CGoCalloutText::CGoCalloutText()
{

}

/////////////////////////////////////////////////////////////////////////////
CGoCalloutText::CGoCalloutText(CPoint location, CSize size, LPCTSTR pString, 
        LPCTSTR pFaceName, int nWeight, BOOL bUnderline, 
        BOOL bItalic, int nAlignment, BOOL bMultiLine, BOOL bEditable) : 
        CGoText(location, size, pString, pFaceName, nWeight, bUnderline, bItalic, 
                nAlignment, bMultiLine, bEditable)
{       
    SetBkMode(TRANSPARENT); // let the yellow background show through
}                                        

/////////////////////////////////////////////////////////////////////////////
CGoCalloutText::~CGoCalloutText() 
{
    // The set of classes here each assume a full set of objects exist.  If
    // the text object is deleted here, we need to blow away the Callout Area and
    // the Balloons.  We only need to act if the Area isn't deleting us...
    
    ((CGoCallout*)GetParent())->DeleteChildren(this);        
} 

/////////////////////////////////////////////////////////////////////////////
void CGoCalloutText::GeometryChange(CRect* pRectPrevious)      // Object has been moved/resized event
{

    // First, do the normal GeometryChange for this object
    
    CGoText::GeometryChange (pRectPrevious);
    
    // Now, update the size and location of the Balloon

    CGoCallout* pParent = (CGoCallout*) GetParent();
    pParent->LayoutBalloons();
              
//    pBalloon->SetLocationAndSize (location, size);
}

/////////////////////////////////////////////////////////////////////////////
void CGoCalloutText::DoStartEdit(CGoView* pView, CPoint ptCursorSP)
{

    // Hide the Balloon and the shadow during text editing.  The problem is that
    // the balloons pop up on top of the edit field at the start of edit mode, so
    // this hack keeps them out of the way.

    CGoCallout* pParent;
    pParent = (CGoCallout*) GetParent();
    pParent->HideBalloons();
    
    CGoText::DoStartEdit(pView, ptCursorSP);        
}

/////////////////////////////////////////////////////////////////////////////
void CGoCalloutText::DoEndEdit(CGoView* pView)
{
    CGoCallout* pParent;
    pParent = (CGoCallout*) GetParent();
    pParent->ShowBalloons();
    
    CGoText::DoEndEdit(pView);        
    
}

/////////////////////////////////////////////////////////////////////////////
void CGoCalloutText::Serialize(CArchive& ar)
{
    CGoText::Serialize(ar);
    if (ar.IsStoring())
    {
    }
    else
    {
    }
}


/////////////////////////////////////////////////////////////////////////////
// CGoCalloutBalloon

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoCalloutBalloon, CGoPolygon, VERSIONABLE_SCHEMA|4)

/////////////////////////////////////////////////////////////////////////////
CGoCalloutBalloon::CGoCalloutBalloon()
{
    // this empty constructor should be used by serialization only
}

/////////////////////////////////////////////////////////////////////////////
CGoCalloutBalloon::CGoCalloutBalloon(CPoint location, CSize size, CPoint anchor, 
                BOOL bShadow, GoCalloutStyle nStyle) : CGoPolygon (0, GoNoStock)
{
    // "location" gives the upper left of the rectangle,
    // "size" gives its size
    // "anchor" is the point of interest where the pointy part ends
    
    m_ptLocation = location;
    m_size = size;
    m_bShadow = bShadow;
    m_nStyle = nStyle;
    
    if (!m_bShadow)                                         
    {
        SetBrushColor (RGB(255,255,128));   // »ÆÉ« notepad yellow is the default color 
        //SetStockPen (NULL_PEN);           // stock Pen
        SetPenColor(RGB(160,160,164));      // stock windows grey
        SetStockPen(GoNoStock);             // force the non-stock pen to be used
		SetSelectable(TRUE);                //+ curber modify   
    }
    else
    {
        SetBrushColor (RGB(192,192,192));       // stock windows Grey    
        SetStockPen (NULL_PEN);                 // stock Pen
        SetSelectable(FALSE);                   //+ curber modify  SetSelectable(FALSE); 
    }    

	SetNonStandardMove(TRUE);	// will force view to reset offset.  Needed cause the tail can 
								// cause the topleft corner to not move by drag offset.
        
}

/////////////////////////////////////////////////////////////////////////////
CGoCalloutBalloon::~CGoCalloutBalloon()
{
    if (!m_bShadow) // let the shadow deletion be a no-op
    {
        ((CGoCallout*)GetParent())->DeleteChildren(this);         
    }
}

/////////////////////////////////////////////////////////////////////////////
void CGoCalloutBalloon::Layout()
{
    CPoint location;
    CSize  size;
              
    CGoCallout* pParent = (CGoCallout*) GetParent();
    ASSERT(pParent);

    CGoCalloutText* pText = pParent->GetText();
	location = pText->GetTopLeft();
    size = pText->GetSize();        
    
    const int GoBalloonMargin = 30;    

    location.x = location.x - GoBalloonMargin;
    location.y = location.y + GoBalloonMargin;
    size.cx = size.cx + GoBalloonMargin*2;
    size.cy = size.cy + GoBalloonMargin*2;

	// offset the shadow
	if (m_bShadow) {
		location.x = location.x + GoShadowXOffset;  // 13
        location.y = location.y - GoShadowYOffset;  // 11
	}

    m_ptLocation = location;
    m_size = size;                

	//ÅÐ¶ÏAnchorµãÔÚÄÄ¸öÏóÏÞÖÐ
    int nQuad = GetQuadrant();   // get the quadrant of the anchor point

    CPoint ptTL (m_ptLocation);       // top right
    CPoint ptTR (m_ptLocation);       // top right
    ptTR.x = ptTR.x + m_size.cx;
    CPoint ptBR (ptTR);               // bottom right
    ptBR.y = ptBR.y - m_size.cy;
    CPoint ptBL (m_ptLocation);       // bottom left
    ptBL.y = ptBL.y - m_size.cy;
    
    CGoAnchor* pAnchor = pParent->GetAnchor();
    ASSERT(pAnchor);
    CPoint ptAnchor = pAnchor->GetLocation();

    
    int anchor_base = 40;
    int anchor_base_x = (m_size.cx / 5);
    if (anchor_base_x > anchor_base) anchor_base_x = anchor_base;
    int x1 = (m_size.cx - anchor_base_x) / 2;
   
    int anchor_base_y = (m_size.cy / 5);
    if (anchor_base_y > anchor_base) anchor_base_y = anchor_base;
    int y1 = (m_size.cy - anchor_base_y) / 2;

    // define the region using the CGoStroke functions
    StartStroke();
    
    CPoint pt;
    
    switch (m_nStyle)
    {             
        case GoCalloutRect: // default
        AddPoint(ptTL);         // Top Left ×óÉÏ½Ç
        break;
        
        case GoCalloutFold: // folded top left angle
        SetPolyFillMode(WINDING);
        pt = ptTL;
        pt.x += 30;
        AddPoint(pt);
        pt.y -= 30;
        AddPoint(pt);
        pt.x -= 30;
        AddPoint(pt);
        pt.x += 30;
        pt.y += 30;
        AddPoint(pt);
        break;
        
    }
    
    if (nQuad == 1)
    {
        pt = ptTL;
        pt.x = pt.x + x1;
        AddPoint(pt);
        AddPoint(ptAnchor);
        pt.x = pt.x + anchor_base_x;
        AddPoint(pt);
    }
    AddPoint(ptTR);               // Top Right
    if (nQuad == 2)
    {
        pt = ptTR;
        pt.y = pt.y - y1;
        AddPoint(pt);
        AddPoint(ptAnchor);
        pt.y = pt.y - anchor_base_y;
        AddPoint(pt);
    }
    AddPoint(ptBR);               // Bottom Right 
    if (nQuad == 3)
    {
        pt = ptBR;
        pt.x = pt.x - x1;
        AddPoint(pt);
        AddPoint(ptAnchor);
        pt.x = pt.x - anchor_base_x;
        AddPoint(pt);
    }
    AddPoint(ptBL);               // Bottom Left 
    if (nQuad == 4)
    {
        pt = ptBL;
        pt.y = pt.y + y1;
        AddPoint(pt);
        AddPoint(ptAnchor);
        pt.y = pt.y + anchor_base_y;
        AddPoint(pt);
    }

    switch (m_nStyle)
    {             
        case GoCalloutRect: // default
        break;
        
        case GoCalloutFold: // folded top left angle
        pt = ptTL;
        pt.y -= 30;
        AddPoint(pt);
        break;
    }
    FinishStroke();
}

///////////////////////////////////////////////////////////////////////////// 
int CGoCalloutBalloon::GetQuadrant()
{
    // quadrant is 0 if point within rectangle (box)
    // 1 if point above box
    // 2 if point to right of box
    // 3 if point below box
    // 4 if point to left of box                    
       
    CPoint m_ptTR (m_ptLocation);       // top right
    m_ptTR.x = m_ptTR.x + m_size.cx;
    CPoint m_ptBR (m_ptTR);             // bottom right
    m_ptBR.y = m_ptBR.y - m_size.cy;
    CPoint m_ptBL (m_ptLocation);       // bottom left
    m_ptBL.y = m_ptBL.y - m_size.cy;

    CGoCallout* pParent = (CGoCallout*) GetParent();
    ASSERT(pParent);
    CGoAnchor* pAnchor = pParent->GetAnchor();
    ASSERT(pAnchor);
    CPoint ptAnchor = pAnchor->GetLocation();
    
    if (m_bShadow)
    {
        // we need to kludge the point of the anchor so that the quadrant
        // algorithm flips to a different quadrant at the same time for
        // both the Balloon and the Shadow
        
        ptAnchor.x += GoShadowXOffset;
        ptAnchor.y -= GoShadowYOffset;
    }

    // if anchor is directly above box...
    if (ptAnchor.y > m_ptLocation.y)   // over box
    { 
        if ((ptAnchor.x > m_ptLocation.x) && (ptAnchor.x < m_ptTR.x)) return 1; // directly over
        if (ptAnchor.x < m_ptLocation.x)  // above box, but to left
        {
            if (abs(ptAnchor.x - m_ptLocation.x) < abs(ptAnchor.y - m_ptLocation.y)) return 1;
        }
        // that leaves above box, but to the right...
        if (abs(ptAnchor.x - m_ptTR.x) < abs(ptAnchor.y - m_ptTR.y)) return 1;    
    }
    // if anchor is directly below box...
    if (ptAnchor.y < m_ptBL.y) 
    {
        if ((ptAnchor.x > m_ptBL.x) && (ptAnchor.x < m_ptBR.x)) return 3;  // directly under
        if (ptAnchor.x < m_ptBL.x)  // below box, but to left
        {
            if (abs(ptAnchor.x - m_ptBL.x) < abs(ptAnchor.y - m_ptBL.y)) return 3;
        }
        // that leaves above box, but to the right...
        if (abs(ptAnchor.x - m_ptBR.x) < abs(ptAnchor.y - m_ptBR.y)) return 3;    
    }
    
    // now, since we have completely checked the quadrants 1 and 3, the checks for 2 and 4 are easy.
    
    // if anchor is to right of box...
    if (ptAnchor.x > m_ptTR.x) return 2;
    // if anchor is to left of box...
    if (ptAnchor.x < m_ptLocation.x) return 4;
    
    // check for anchor inside box
    if ((ptAnchor.x > m_ptLocation.x) &&
        (ptAnchor.x < m_ptTR.x) &&    
        (ptAnchor.y < m_ptLocation.y) &&
        (ptAnchor.y > m_ptBR.y)) return 0;
        
    ASSERT(TRUE);   // shouldn't get here. 
    return 0;     
}

/////////////////////////////////////////////////////////////////////////////
void CGoCalloutBalloon::GainedSelection(CGoSelection* pSelection)
{
       
// Create a Handle for each point on the line...
    
    CGoCallout* pParent = (CGoCallout*) GetParent();
    ASSERT(pParent);
    CGoAnchor* pAnchor = pParent->GetAnchor();
    ASSERT(pAnchor);
    CPoint pt = pAnchor->GetLocation();

    pSelection->CreateResizeHandle (this, pt.x, pt.y, GO_Handles_Last, TRUE);

        // Note that Stroke use the index+1 of the point for the nHandleType Parameter...
        // We use GO_Handles_Last because 0-8 are in the valid Handle Id range
        
    return;    

}                                                          

/////////////////////////////////////////////////////////////////////////////
BOOL CGoCalloutBalloon::HandleResizing(CClientDC* pDC, CGoView* pView, CRect* pRect, CPoint pPoint, 
                                       int nHandleHit, int nEvent, int, int) 
{
    // The only "Resize" behavior of the balloon is to move the anchor point.

    // The Anchor can be dragged from place to place.  If it is parented by an
    // Area at the start of a Resize (logically a drag of the anchor point of the
    // the balloon), the Anchor object is removed from the Area and re-inserted into the
    // Document.  At the end of the drag, the Anchor will be re-inserted into whatever Area
    // is under pPoint.
    
    // Set the location of the invisible anchor to the new point, and then re-layout the callout
    CGoCallout* pParent = (CGoCallout*) GetParent();
    ASSERT(pParent);
    CGoAnchor* pAnchor = pParent->GetAnchor();
    ASSERT(pAnchor);
    CGoDocument* pDoc = pAnchor->GetDocument();
    ASSERT(pDoc);    
    
    if (nEvent == WM_LBUTTONDOWN)
    {   
        // First time through, be sure to pull anchor out of any Area that might be its parent
                
        CGoArea* pAnchorParent = (CGoArea*)pAnchor->GetParent();
        
        if (pAnchorParent) // parent is NULL if owned directly by Document
        {
            pDoc->RemoveObject(pAnchor);        // pulls Anchor out of the Area it is in now
            pDoc->AddObjectToDocument(pAnchor); // and inserts it back in at top level
        }
    }
    else
    if (nEvent == WM_LBUTTONUP)
    {
        // This is the last time we'll be called for this drag sequence.  It is time to
        // attach the Anchor object back to an Area if one exists under pPoint.
        pParent->GetBalloon()->SetSelectable(FALSE);   // Don't pick me!!
        CGoObject* pDropObj = pDoc->PickInDocument(pDC, pPoint, TRUE);
        pParent->GetBalloon()->SetSelectable(TRUE);
        // now, find the parent area (if there is one)
        while (pDropObj && !pDropObj->IsKindOf(RUNTIME_CLASS(CGoArea))) pDropObj = pDropObj->GetParent();
        if (pDropObj)
        {
            pDoc->RemoveObject(pAnchor);                    // pulls Anchor out of the Document where it is in now
            ((CGoArea*)pDropObj)->AddChildAtTail(pAnchor);  // and inserts it back in the Area
        }
        
    }
    
    pAnchor->SetLocation(pPoint);
   	pParent->LayoutBalloons();

    return FALSE;   // signals we took appropriate action, nothing else needed
}
    
/////////////////////////////////////////////////////////////////////////////
void CGoCalloutBalloon::GeometryChange(CRect* pRectPrevious)      // called when object moved/resized   
{                                 
//    if (m_bDoingGeometryChange) return; // don't allow recursion **obsolete now that CGoCallout::GeometryChange is no-op'd
    if (m_bShadow) return;  // shadow trails along, it doesn't control anything
    
    CSize offset;
    offset = GetBoundingRect().TopLeft() - pRectPrevious->TopLeft();
    
    CGoCallout* pParent = (CGoCallout*) GetParent();
    if (pParent)
    {
        // Move the text component
        CGoCalloutText* pText = pParent->GetText();
    
        CPoint pt = pText->GetLocation();
        pt = pt + offset;
        pText->SetLocation(pt.x, pt.y);
    }
}

/////////////////////////////////////////////////////////////////////////////
void CGoCalloutBalloon::Serialize(CArchive& ar)
{

    CGoPolygon::Serialize(ar);
    if (ar.IsStoring())
    {
        ar << m_ptLocation;
        ar << m_size;
        ar << (WORD) m_nStyle;
        ar << (WORD) m_bShadow;       
    }
    else
    {
        ar >> m_ptLocation;
        ar >> m_size;
        WORD w;
        ar >> w;
        m_nStyle = (GoCalloutStyle)w;
        ar >> w;
        m_bShadow = w;       
    }
}
                               
