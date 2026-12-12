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

// goarea.cpp : implementation of the CGoArea class
//   
  
#include "gostdafx.h"
#include "go.h"
#include "goimpl.h"
#include "goarea.h"
#include "godoc.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif 

static BOOL bGrowArea = TRUE;


/////////////////////////////////////////////////////////////////////////////
// CGoArea

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoArea, CGoObject, 2)

/////////////////////////////////////////////////////////////////////////////
CGoArea::CGoArea() : CGoObject(CPoint(0,0))
{
    Init();
}

/////////////////////////////////////////////////////////////////////////////
void CGoArea::Init()
{
    m_bGrabChildSelection = TRUE;
	m_bShrinkToFitPending = TRUE;
}

/////////////////////////////////////////////////////////////////////////////
CGoArea::~CGoArea()
{
    // Delete all of the Area's children.
    // Note that delete will be recursive if there is an inner Area.

    while (!m_oblistObjects.IsEmpty())
    {
        // Remove each Object from the Area's ObList.

        CGoObject* pObject = (CGoObject*) m_oblistObjects.RemoveHead();
        
        // Tell the views that the object is going away so that they
        // can clean up any existing selection. ** should this be in a
        // more general place?  The SetDocument(NULL) below is what is
        // causing the more general ~CGoObject from doing the right thing.
		// 8/9/98 - added Update_Delete code to SetDocument(NULL)
        
        CGoDocument* pDoc = pObject->GetDocument();
        if (pDoc) pDoc->UpdateAllViews(NULL, Update_Delete, pObject);

        // Clear the Object's document pointer so that the Object's
        // destructor doesn't try to remove the Object from the Document.

        pObject->SetDocument(NULL);
        
        // Finally, delete the Object.

        delete pObject;
    }   
}
                                                 
/////////////////////////////////////////////////////////////////////////////
CGoObject* CGoArea::Copy() const
{   
    CGoObject* pObject = CGoObject::Copy();     // call the base class to create the object
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGoArea)));                  
    CGoArea* pArea =(CGoArea*) pObject;
    pArea->m_bGrabChildSelection = m_bGrabChildSelection;
    
    for (POSITION pos = GetFirstChildPos(); pos != NULL; )
    {
        CGoObject* pObject = GetNextChild(pos);
        CGoObject* pNewObj = pObject->Copy();       // make copy of the related object
        pArea->AddChildAtTail(pNewObj);
    }

    return pObject;
}

/////////////////////////////////////////////////////////////////////////////
POSITION CGoArea::GetFirstChildPos() const
{
    return m_oblistObjects.GetHeadPosition();
}

/////////////////////////////////////////////////////////////////////////////

CGoObject* CGoArea::GetNextChild(POSITION& pos) const
{
    return(CGoObject*)m_oblistObjects.GetNext(pos);  
}

/////////////////////////////////////////////////////////////////////////////

POSITION CGoArea::AddChildAtHead(CGoObject* pObject, BOOL bForceFirstDraw) 
{
    pObject->m_pParentArea = this;        
    POSITION pos = m_oblistObjects.AddHead(pObject);
    pObject->SetDocument(GetDocument());    // set child document to same as Area document
    GeometryChangeChild(pObject);           // snap the area to the children
    if (bForceFirstDraw) pObject->SetUpdateNeeded(TRUE);
    return pos;
}

/////////////////////////////////////////////////////////////////////////////

POSITION CGoArea::AddChildAtTail(CGoObject* pObject, BOOL bForceFirstDraw) 
{
    pObject->m_pParentArea = this;
    POSITION pos = m_oblistObjects.AddTail(pObject);
    pObject->SetDocument(GetDocument());    // set child document to same as Area document
    GeometryChangeChild(pObject);           // snap the area to the children
    if (bForceFirstDraw) pObject->SetUpdateNeeded(TRUE);
    return pos;                                                  
}

/////////////////////////////////////////////////////////////////////////////
void CGoArea::SetDocument(CGoDocument* pDocument)
{
    // Objects may be added to an Area before the Area is added to the Document.
    // This override ensures that the document pointers in child objects are
    // valid.
    
	
	CGoObject::SetDocument(pDocument);    // Fill in Area's document
    
    for (POSITION pos = GetFirstChildPos(); pos != NULL; )
    {
        CGoObject* pObject = GetNextChild(pos);
		// If we are setting document to NULL, then let the views know this is happening
		if (pDocument == NULL) {
			CGoDocument* pDoc = pObject->GetDocument();
			if (pDoc) pDoc->UpdateAllViews(NULL, Update_Delete, pObject);
		}
        pObject->SetDocument(pDocument);
    }
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoArea::ValidateChildRect(CGoObject* pChildObject)
{
    if (!bGrowArea) return TRUE;    // if not growing, then this test won't be valid
                                    // (not a good thing, but we know that...)

    CRect rectArea = GetBoundingRect();
    CRect rectChild = pChildObject->GetBoundingRect();
    
    if (rectChild.left < rectArea.left)     return FALSE;
    if (rectChild.right > rectArea.right)   return FALSE;
    if (rectChild.top > rectArea.top)       return FALSE;
    if (rectChild.bottom < rectArea.bottom) return FALSE;
    return TRUE;
}                 

/////////////////////////////////////////////////////////////////////////////

CGoObject* CGoArea::PickInArea(CClientDC* pDC, CPoint ptToCheckLP, BOOL bSelectableOnly)
{
    // Return the topmost selectable object in the Area at "ptToCheckLP".
    // Return NULL if there is no object at ptToCheckLP.
    
    // ptToCheckLP is in Logical Units.

    CPoint ptToCheckDP;
    ptToCheckDP.x = ptToCheckLP.x;
    ptToCheckDP.y = ptToCheckLP.y;
    
    pDC->LPtoDP(&ptToCheckDP);  // PtInObject needs both LP and DP.

    // Iterate thru the Objects at the top level of the Area.

    for (POSITION pos = m_oblistObjects.GetTailPosition(); pos != NULL; )
    {
        CGoObject* pObject =(CGoObject*) m_oblistObjects.GetPrev(pos);

        // Ignore an invisible Object.
        
        if (!pObject->IsVisible()) continue;
        
        // Test if the point is within the Object.

        if (!pObject->PtInObject(pDC, ptToCheckLP, ptToCheckDP)) continue;
            
        // Look for the inner-most object of a Sub-Area (visual recursion).
            
        if (pObject->IsKindOf(RUNTIME_CLASS(CGoArea)))
        {
            CGoArea* pArea = (CGoArea*) pObject;
            CGoObject* pObjectInArea = pArea->PickInArea(pDC, ptToCheckLP, bSelectableOnly);
    
            if (pObjectInArea != NULL) return pObjectInArea;
        }

        // Return the identified Object if the caller doesn't care about selectability.
        
        if (!bSelectableOnly) return pObject;
        
        // If the identified Object is selectable, return it to the caller.
        
        if (pObject->IsSelectable())
            return pObject;
        
        // Otherwise, look for a parent that is willing to grab child selection.
        
        else
        {
            while (pObject->m_pParentArea)
            {
                pObject = pObject->m_pParentArea;
                ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGoArea)));

                if (((CGoArea*) pObject)->m_bGrabChildSelection) return pObject;
            }
        }           
    }
    
    // Return NULL if no Object is found.

    return NULL;
}

/////////////////////////////////////////////////////////////////////////////
// Object has been moved/resized event
/////////////////////////////////////////////////////////////////////////////

void CGoArea::GeometryChange(CRect* pRectPrevious)
{
    if (m_oblistObjects.IsEmpty()) return;

    // 'this' area has been modified, it is time to modify the children

    // Suspend Child Updates, since the area has already done this for the whole region
    
#ifdef DEBUG
    if (IsSuspendChildUpdates()) 
    {
        TRACE0("recursion in CGoArea::GeometryChange...\n");
    }       
#endif  
    SuspendChildUpdates();

    // determine if this was just a move, since that is much easier to handle
    // than a resize...
    
    int pw = abs(pRectPrevious->Width());
    int ph = abs(pRectPrevious->Height());
    CPoint oldxy, newxy;
    CSize deltaxy;
    oldxy = pRectPrevious->TopLeft();
    newxy = GetTopLeft();
    deltaxy = newxy - oldxy;  
    
    if (pw == GetWidth() && ph == GetHeight())
    {
        // yes, just a move...translate the location of the children without worrying
        // about size.
        
        POSITION pos;
        CPoint ptLoc;
        for (pos = GetFirstChildPos(); pos != NULL;) 
        {
            CGoObject* pObject =(CGoObject*) GetNextChild(pos);
            // can't use SetBoundingRectForce here since some objects like to know they've
            // been moved...
            CRect rect = pObject->GetBoundingRect();
            pObject->SetBoundingRect (rect.left + deltaxy.cx, rect.top + deltaxy.cy,
                                           rect.right + deltaxy.cx, rect.bottom + deltaxy.cy);
            //ASSERT (ValidateChildRect(pObject));
        }
        ResumeChildUpdates();
        return;
    }
    
    // get the offset from the old upper left corner to the new upper left corner.
    
    float xGrow, yGrow, xOffset, yOffset;
    xGrow = yGrow = 1.0F;
    xOffset = yOffset = 0.0F;    // depends on child position
    
    // calculate the growth in X and Y as a percentage
    
    if (pw != 0) xGrow = (float)GetWidth() / (float)pw;
    if (ph != 0) yGrow = (float)GetHeight() / (float)ph;

    // now, loop through each child of the area and apply the translation to
    // each one.  Note that the SetBoundingRect call will result in a callback
    // at CGoArea::GeometryChangeChild() for each of these objects.  If the
    // object cannot be "fit" into the Area size that started this, the
    // Area will be bumped up to surround the children
    
    POSITION pos;
    for (pos = GetFirstChildPos(); pos != NULL;) 
    {
        CGoObject* pObject =(CGoObject*) GetNextChild(pos);
        CPoint loc = pObject->GetTopLeft();
        int w = pObject->GetWidth();
        int h = pObject->GetHeight();
        loc.x = newxy.x + int(float(abs(loc.x - oldxy.x)) * xGrow );
        loc.y = newxy.y - int(float(abs(loc.y - oldxy.y)) * yGrow );
        
        if (pObject->IsResizable()) 
        {
            //float tmpX;
            //tmpX = xGrow * w;
            w = int(xGrow * w);
            h = int(yGrow * h);
        }
        pObject->SetBoundingRect (loc.x, loc.y, loc.x + w, loc.y - h);
    }
    ResumeChildUpdates();
	ShrinkToFit();			// Force Area to correct size
    
}   

/////////////////////////////////////////////////////////////////////////////
BOOL CGoArea::ShrinkToFit()
{
	m_bShrinkToFitPending = FALSE;

    BOOL sizeHasChanged = FALSE;
    //  Shrink the area to enclose its children
    // create a rectangle that will be the actual smallest bounding rectangle
    // for all of the children    
    CRect currentRectArea = GetBoundingRect();
    CRect rectArea;
    POSITION pos;
    pos = GetFirstChildPos();
    if (!pos) return FALSE;  // do nothing if no children
    CGoObject* pObject =(CGoObject*) GetNextChild(pos);
    rectArea = pObject->GetBoundingRect();   // initialize the rectangle to the first object
 	//+ curber add. 
	g_Debug.Output("Children::GetBoundingRect():%d,%d,%d,%d\n", rectArea.left, rectArea.top, rectArea.right, rectArea.bottom);	    
	//+ end.   
    while (pos) 
    {  
        CGoObject* pObject =(CGoObject*) GetNextChild(pos);
        CRect rectChild = pObject->GetBoundingRect();
		//+ curber add. 
		g_Debug.Output("Children::GetBoundingRect():%d,%d,%d,%d\n", rectChild.left, rectChild.top, rectChild.right, rectChild.bottom);	    
		//+ end.     
        if (rectChild.left < rectArea.left)
            rectArea.left = rectChild.left;
        if (rectChild.right > rectArea.right)
            rectArea.right = rectChild.right;
        if (rectChild.top > rectArea.top)
            rectArea.top = rectChild.top;
        if (rectChild.bottom < rectArea.bottom)
            rectArea.bottom = rectChild.bottom;
    }
	//+ curber add. 
	g_Debug.Output("CGoArea::SetBoundingRectForce():%d,%d,%d,%d\n", rectArea.left, rectArea.top, rectArea.right, rectArea.bottom);	    
	//+ end.
    SetBoundingRectForce(rectArea.left, rectArea.top, rectArea.right, rectArea.bottom);
    if (currentRectArea != rectArea)
        sizeHasChanged = TRUE;

	// auto-grow the document if this new area is outsize the document

	CGoDocument* pDoc = GetDocument();	// get the area's document 
	if (pDoc) {
		pDoc->GrowDocument(rectArea.right, -rectArea.bottom);		
	}

    return sizeHasChanged;
}

/////////////////////////////////////////////////////////////////////////////
void CGoArea::GeometryChangeChild(CGoObject* pChildObject)
{

	// routine changed 4/29/96 to optimize dozens of shrinks happening in
	// layoutedports in FVP.

    m_bShrinkToFitPending = TRUE;	

    // A child of this area has changed size and/or location.
    // Make sure the bounding rectangle of the Area encloses the
    // bounding rectangle of the child
    if (ValidateChildRect(pChildObject)) return;  // if child fits, simply exit.

	// the above call made sure that the Area was big enough, but didn't catch
	// that it was too big, so the Shrink below wasn't being called at the righ time.

    // now, we could probably just grow the area to fit the pChildObject, but for now,
    // take the more costly choice of going through all the children... 
    ShrinkToFit();

}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoArea::DrawObject(CDC* pDC)
{
	if (m_bShrinkToFitPending) ShrinkToFit();

    if (!IsVisible()) return TRUE;

    // Draw each of child of the Area.  Note that this can be recursive.             
                   
    for (POSITION pos = GetFirstChildPos(); pos != NULL; )
    {
        CGoObject* pObject = GetNextChild(pos);
        
        pObject->DrawObject(pDC);
    }

	//curber+ ÐÞ¸ÄÑ¡ÖÐ¿òÎ»ÖÃ²»Æ¥ÅäµÄBug. 2002.11.03
	ShrinkToFit();

    return TRUE;
}


/////////////////////////////////////////////////////////////////////////////

void CGoArea::BringObjectToFront(CGoObject* pObject)
{
        
// list is drawn first to last, so objects at head are on bottom and so on.
// note this assumes how the View works, this technically isn't good.
        
    POSITION pos;  
    if( ( pos = m_oblistObjects.Find(pObject) ) != NULL ) // Find Object in list
    {                                        
        m_oblistObjects.RemoveAt(pos);
        m_oblistObjects.AddTail(pObject);
        pObject->SetUpdateNeeded(TRUE);
    }
}

/////////////////////////////////////////////////////////////////////////////

void CGoArea::SendObjectToBack(CGoObject* pObject)
{
        
// list is drawn first to last, so objects at head are on bottom and so on.
// note this assumes how the View works, this technically isn't good.
        
    POSITION pos;  
    if( ( pos = m_oblistObjects.Find(pObject) ) != NULL ) // Find Object in list
    {                                        
        m_oblistObjects.RemoveAt(pos);
        m_oblistObjects.AddHead(pObject);
        pObject->SetUpdateNeeded(TRUE);
    }
}

/////////////////////////////////////////////////////////////////////////////
void CGoArea::Serialize(CArchive& ar)
{
    SerializeAttributes(ar);

    m_oblistObjects.Serialize(ar);
}

void CGoArea::SerializeAttributes(CArchive& ar)
{
    // Serialize all members except the list of child objects.
    
    if (ar.IsStoring())
    {
        CGoObject::Serialize(ar);
    
        ARC_BOOL(m_bGrabChildSelection);
    }
    else
    {
        CGoObject::Serialize(ar);
    
        DEARC_BOOL(m_bGrabChildSelection); 
    }                             
}
                             
