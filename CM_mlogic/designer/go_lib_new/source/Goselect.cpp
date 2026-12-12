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

// goselect.cpp : implements the CGoSelection class

//++
// FACILITY:    GO++
//
// MODULE:      GOSELECT
//
// DESCRIPTION:
//
//  This file implements the CGoSelection class.
//
// DESIGN ISSUES:
//
//  - This class currently returns information in CObLists, although it should
//    be the case that only CObjects of type CGoObject (or derived classes) 
//    are in these collections.  If there were a more typesafe collection
//    (i.e. a CGoOblist) that would be preferable.
//
// PORTABILITY ISSUES:
//
//  This code depends on the Microsoft Foundation Classes 2.0.
//
//--
// goselect.h : GO++ selections object declaration
//

#include "gostdafx.h"
#include "goapp.h"
#include "gocliapp.h"
#include "goselect.h"
#include "godoc.h"
#include "goview.h"
#include "gohandle.h"
#include "goarea.h"
#include "gocalout.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

IMPLEMENT_DYNCREATE(CGoSelection, CObject)

CGoSelection::CGoSelection()
{ 
    m_pView = NULL; 
    CClientApp* pApp = (CClientApp*)AfxGetApp(); 
	m_nHandleSize = pApp->GetResizeHandleSize();
} 

CGoSelection::~CGoSelection()
{
}

void CGoSelection::SetView(CGoView* pView)
{
    m_pView = pView;    
}   

//++
// FUNCTION:    CGoSelection::SelectObject
// PURPOSE:     Sets a new selected object, making it primary
//
// RETURNS:     Previously selected object(s), in a CObList
// PARAMETERS:  CGoObject* pObject -- pointer to object to select
// BEHAVIOR:    
//              m_oblistSelectedObjects = NULL + pObject
// NOTES:
//
//   In addition to selecting a new object, this function
//   clears the old selection first.
//
//--

CGoObject* CGoSelection::SelectObject(CGoObject* pObject)
{
    // First clear old selection
    ClearSelection();
    
    // tell object it has been selected, and allow that object to "redirect" the
    // selection by returning a different object 
    
    pObject = pObject->RedirectSelection();

    // Make this object the first item in the list
    m_oblistSelectedObjects.AddHead(pObject);

	// tell the object it has gained selection
	pObject->GainedSelection(this);     // new selection
    // if the user deleted the select object, return NULL
    if (m_oblistSelectedObjects.GetCount() == 0)
        pObject = NULL;
   
    return pObject;
}

//++
// FUNCTION:    CGoSelection::ExtendSelection
// PURPOSE:     Adds a new selected object to the list, making the new
//              selection the primary selection.
//
// RETURNS:     Previously selected object(s), in a CObList
// PARAMETERS:  CGoObject* pObject -- pointer to object to select
// BEHAVIOR:    m_oblistSelectedObjects = m_oblistSelectedObjects + pObject OR
//              m_oblistSelectedObjects(X,pObject,Y) = m_oblistSelectedObjects(pObject,X,Y)
// NOTES:
//
//  If the object is already in the list it is moved to the head, i.e.
//  made the primary selection.
//
//--

CGoObject* CGoSelection::ExtendSelection(CGoObject* pObject)
{
    //if object is already in selection, no-op
    if (IsInSelection (pObject)) return pObject;
    
    // tell object it has been selected, and allow that object to "redirect" the
    // selection by returning a different object 
    
    pObject = pObject->RedirectSelection();
   
    // do not change the primary selection
    m_oblistSelectedObjects.AddTail(pObject);

	// tell the object it has gained selection
    pObject->GainedSelection(this);     // new selection
    // if the user deleted the selected object, return NULL
    if (m_oblistSelectedObjects.GetCount() == 0) 
        pObject = NULL;
    return pObject;
}

void CGoSelection::ToggleSelection(CGoObject* pObject)
{
    
    CGoObject* pPrimary = PrimarySelection();  
    
    pObject = pObject->RedirectSelection();

// If object is already in selection remove it
    POSITION pos;
    if (pos = m_oblistSelectedObjects.Find(pObject))
    {
        m_oblistSelectedObjects.RemoveAt(pos);   
        pObject->LostSelection(this);
        
        // it's possible we just removed the primary selection.  if so,
        // we need to notify the new primary to change its handles   
        
        if (pObject == pPrimary)
        {
            pPrimary = PrimarySelection();          // get the new one
            if (pPrimary == NULL) return;           // selection went empty
            pPrimary->LostSelection(this);          // tell it to lose old handles
            pPrimary->GainedSelection(this);        // and grab new ones.
        }
        return; 
    }
    
    // otherwise, add it, but do not change the primary selection
     m_oblistSelectedObjects.AddTail(pObject);
    
    pObject->GainedSelection(this);     // new selection
//    if (pOldPrimary) pOldPrimary->GainedSelection(this);   // old primary switching to secondary  
}


//++
// FUNCTION:    CGoSelection::PrimarySelection
// PURPOSE:     Fetch the primary selection
//
// RETURNS:     The primary selection or NULL, if there is None
// PARAMETERS:  None
// BEHAVIOR:    
// NOTES:
//
//--

CGoObject* CGoSelection::PrimarySelection() const
{
    if (m_oblistSelectedObjects.IsEmpty())
        return NULL;
    else
        return(CGoObject*) m_oblistSelectedObjects.GetHead();
}

//++
// FUNCTION:    
// PURPOSE:     Fetch the selections
//
// RETURNS:     
// PARAMETERS:  None
// BEHAVIOR:    
// NOTES:
//
//
//--
/////////////////////////////////////////////////////////////////////////////

POSITION CGoSelection::GetFirstSelectedPos()
{
    return m_oblistSelectedObjects.GetHeadPosition();
}

/////////////////////////////////////////////////////////////////////////////

CGoObject* CGoSelection::GetNextSelected(POSITION& pos)
{
    return(CGoObject*)m_oblistSelectedObjects.GetNext(pos);
}

//++
// FUNCTION:    CGoSelection::ClearSelection
// PURPOSE:     Clear current selections
//
// RETURNS:     The list of previously selected objects, in a CObList
// PARAMETERS:  None
// BEHAVIOR:    
//              m_oblistSelectedObjects = NULL
// NOTES:
//
//   The caller of this routine gets a pointer to the CGoSelection object's
//   internal list of previous selections.  The caller may not modify this 
//   list. 
//
//   !!!: It might be better if we had a CVpObList, guaranteeing to the
//   caller that they are accessing a list composed only of CGoObjects.
//
//   !!!: We maybe should return a COPY, instead of the real list.
//
//   The previous selections are updated with the selections current at the
//   time of the call.
//
//--

void CGoSelection::ClearSelection(CGoObject* pObject)
{
    if (m_oblistSelectedObjects.IsEmpty()) return;

    // if pObject is NULL, remove the entire selection.
    
    if (pObject == NULL)  
    {
        while (!m_oblistSelectedObjects.IsEmpty()) {
            CGoObject* pObj =(CGoObject*) m_oblistSelectedObjects.RemoveHead(); 
            pObj->LostSelection(this);
        }
    }
    else
    {
        POSITION pos;
        if (pos = m_oblistSelectedObjects.Find(pObject))    // is the object in the selection list?
        {
            m_oblistSelectedObjects.RemoveAt(pos);
            pObject->LostSelection(this);       
        }    
    }
}

void CGoSelection::ClearSelectionHandles(CGoObject* pObj)
{
    // hide the handles, but keep the selection for restoring after drag

	if (pObj) {
		pObj->HideSelectionHandles(this);
	}
	else {
    
		for (POSITION pos = GetFirstSelectedPos(); pos != NULL;)
		{
			CGoObject* pObject = GetNextSelected(pos);
			pObject->HideSelectionHandles(this);
		}
	}
}
void CGoSelection::RestoreSelectionHandles(CGoObject* pObj)
{
	// Tell the objects to restore their handles

	if (pObj) {
        // don't randomly restore handles to object without verifying it is in the selection
        if (IsInSelection (pObj)) {
		    pObj->ShowSelectionHandles(this);
        }
	}
	else {

		for (POSITION pos = GetFirstSelectedPos(); pos != NULL;)
		{
			CGoObject* pObject = GetNextSelected(pos);
			pObject->ShowSelectionHandles(this);
		}
	}
}

//////////////////////////////////////////////////////////////////
void CGoSelection::DeleteObjects()
{
    // Simply run through the Selection list and delete the objects.  The
    // objects will get removed from the selection itself as they 
    // are deleting their handles
/*  ÆÁ±ÎµôÔ­À´µÄ´úÂë
    while (!m_oblistSelectedObjects.IsEmpty())
    {
		g_Debug.Output("File:%s Line:%d  Counts Objects=%d\n", __FILE__, __LINE__, m_oblistSelectedObjects.GetCount());	    
		//delete (CGoObject*)m_oblistSelectedObjects.GetHead();        
		CGoObject *pObj = (CGoObject*)m_oblistSelectedObjects.GetHead();  
		g_Debug.Output("File:%s Line:%d  Counts Objects=%d\n", __FILE__, __LINE__, m_oblistSelectedObjects.GetCount());	    
		delete pObj;
		g_Debug.Output("File:%s Line:%d  Counts Objects=%d\n", __FILE__, __LINE__, m_oblistSelectedObjects.GetCount());	    
    }
*/



//+ curber add. Èç¹ûÑ¡ÖÐµÄÆäÖÐÒ»¸öCGoObjectÊ±CGoCallout(CGoArea)µÄÒ»¸öChildren£¬¾Í²»É¾³ýÕâ¸öChildren
	g_Debug.Output("File:%s Line:%d  Deleting Objects=%d\n", __FILE__, __LINE__, m_oblistSelectedObjects.GetCount());	    

    for (POSITION pos = m_oblistSelectedObjects.GetHeadPosition(); pos != NULL; ) 
    {
        CGoObject* pCurrentObj = (CGoObject*) m_oblistSelectedObjects.GetNext(pos);
		if(pCurrentObj->IsKindOf(RUNTIME_CLASS(CGoArea))){
			delete pCurrentObj;
			continue;
		}	
		
		CGoObject *pParentObj = (CGoObject*)pCurrentObj->GetParent();
		if(pParentObj != NULL && pCurrentObj != pParentObj){
			if(pParentObj->IsKindOf(RUNTIME_CLASS(CGoCallout/*CGoArea*/))){
					continue;
			}			
		}		
		delete pCurrentObj;
    }  
	
	g_Debug.Output("File:%s Line:%d  left Objects=%d\n", __FILE__, __LINE__, m_oblistSelectedObjects.GetCount());	    
//+ end.    

}
    
/////////////////////////////////////////////////////////////////////////////

BOOL CGoSelection::IsDraggable()
{
    if (m_oblistSelectedObjects.IsEmpty())
        return FALSE;
        
    //** ought to run down the whole list of selected nodes...
    
    CGoObject* pObject =(CGoObject*)m_oblistSelectedObjects.GetHead();  //** just use list head for now
    return pObject->IsDraggable();      
}


/////////////////////////////////////////////////////////////////////////////
BOOL CGoSelection::IsInSelection (CGoObject* pObject)
{   
    //if object is in selection, return TRUE
    if (pObject == NULL)
        return FALSE;
    if (m_oblistSelectedObjects.Find(pObject))
        return TRUE;

    // This object may really redirect the selection to someone else.  If that is the
    // case, the this object isn't really selected, but should appear that way...
        
    CGoObject* pObjectR = pObject->RedirectSelection();
    
    if ((pObjectR != pObject) && m_oblistSelectedObjects.Find(pObjectR)) {
            return TRUE;    
    }    

    return FALSE;
}

/////////////////////////////////////////////////////////////////////////////
/////////////////////////////////////////////////////////////////////////////

POSITION CGoSelection::GetFirstHandlePos()
{
    return m_oblistHandleObjects.GetHeadPosition();
}

/////////////////////////////////////////////////////////////////////////////

CGoHandle* CGoSelection::GetNextHandle(POSITION& pos)
{
    return(CGoHandle*)m_oblistHandleObjects.GetNext(pos);
}

/////////////////////////////////////////////////////////////////////////////
void CGoSelection::CreateBoundingHandle (CGoObject* pObject)
{
    CClientApp* pApp = (CClientApp*)AfxGetApp(); 

    CRect rect = pObject->GetBoundingRect();
    rect.InflateRect(5, -5);
    CGoHandle* pHandle = pApp->AllocHandle();   // attempt alloc from free list
    if (pHandle)
    {
        pHandle->SetBoundingRect(&rect);                // set the rectangle
		pHandle->SetVisible(TRUE);
        pHandle->SetCursor(CGoAppMixIn::CURSOR_ARROW);  // set the cursor
    }    
    else 
        pHandle = new CGoHandle(&rect);         // alloc failed, create new
    
    pHandle->SetSelectable(FALSE);      // avoid anyone grabbing this highlight rectangle
    pHandle->SetHandleType (NoHandle);  
    pHandle->SetHandleFor (pObject);
    
    pHandle->SetStockPen(GoNoStock);    // force non-stock Pen
    COLORREF color;
    if (PrimarySelection() == pObject)
        color = GetView()->GetPrimarySelectionColor();
    else        
        color = GetView()->GetSecondarySelectionColor();
        
    pHandle->SetPenColor(color);
    pHandle->SetPenWidth(4);
    pHandle->SetStockBrush (HOLLOW_BRUSH);  // let the object show through
   
    AddHandle (pHandle);    
}

CGoHandle* CGoSelection::CreateResizeHandle (CGoObject* pObject, int x, int y, int nHandleType, BOOL bFilled)
{
    // pObject is the object that this handle is a handle for
    // x,y are the center of where the handle should be
    // hHandleType is an index that affects resizing constraints
    // bFilled says whether to fill the handle or not
    
    // the color of the handle is determined by whether or not it is a primary selection

    CPoint loc; 
    CSize size;

    // To avoid round off errors that cause handles to be slightly different sizes,
    // do all of the bounding rect calculations in Pixels (DP), then convert to Logical (LP)

    CClientDC dc(m_pView);
	m_pView->OnPrepareDC(&dc);
    CPoint point(x,y);
    dc.LPtoDP(&point);
	int nHandleSize = HandleSize();
    CRect rect (point.x-nHandleSize, point.y-nHandleSize, point.x+nHandleSize+1, point.y+nHandleSize+1);  // use "+1" in second point because of the way rectangles draw
    dc.DPtoLP(&rect);   // convert pixels to logical
    loc.x = rect.left;
    loc.y = rect.top;
    size.cx = rect.right-rect.left;
    size.cy = abs(rect.bottom-rect.top);

    int cursor = CGoAppMixIn::CURSOR_ARROW;
    int cursors[GO_Handles_Last] = {
    CGoAppMixIn::CURSOR_SIZE,
    CGoAppMixIn::CURSOR_SIZENWSE,
    CGoAppMixIn::CURSOR_SIZENS,
    CGoAppMixIn::CURSOR_SIZENESW,
    CGoAppMixIn::CURSOR_SIZEWE,
    CGoAppMixIn::CURSOR_SIZENWSE,
    CGoAppMixIn::CURSOR_SIZENS,
    CGoAppMixIn::CURSOR_SIZENESW,
    CGoAppMixIn::CURSOR_SIZEWE
    };

    if (nHandleType >= 0 && nHandleType < GO_Handles_Last) cursor = cursors[nHandleType];

    CClientApp* pApp = (CClientApp*)AfxGetApp(); 
    CGoHandle* pHandle = pApp->AllocHandle();   // attempt alloc from free list
    if (pHandle)
    {
        pHandle->SetBoundingRect(loc, size);   // set the rectangle
		pHandle->SetVisible(TRUE);
        pHandle->SetCursor(cursor);            // set the cursor
    }    
    else 
        pHandle = new CGoHandle(loc, size, cursor);
    
    pHandle->SetHandleFor (pObject);
    pHandle->SetHandleType (nHandleType);

    if (nHandleType == NoHandle)
        pHandle->SetSelectable(FALSE);      // avoid anyone grabbing this non-resize handle
    else
        pHandle->SetSelectable(TRUE);       // allow grabbing this resize handle    
    
    pHandle->SetPenColor(pApp->GetPaletteIndexBlack()); // make sure it is black pen (free list might be anything)
    pHandle->SetPenWidth(1);

    if (bFilled)
    {
        pHandle->SetStockBrush(GoNoStock);  // force non-stock brush
        COLORREF color;
        CClientApp* pApp = (CClientApp*)AfxGetApp(); 
        if (PrimarySelection() == pObject)
            color = GetView()->GetPrimarySelectionColor();
        else        
            color = GetView()->GetSecondarySelectionColor();
            
        pHandle->SetBrushColor(color);
    }       
    else
        pHandle->SetStockBrush (HOLLOW_BRUSH);  // let the object show through

    AddHandle (pHandle);
    
    return pHandle;
}

/////////////////////////////////////////////////////////////////////////////
void CGoSelection::AddHandle (CGoHandle* pHandle)
{
    m_oblistHandleObjects.AddHead(pHandle);
    m_pView->AddObjectAtTail(pHandle);
}


/////////////////////////////////////////////////////////////////////////////
void CGoSelection::DeleteHandles (CGoObject* pObject)
{    
    POSITION oldpos;
    for (POSITION pos = GetFirstHandlePos(); pos != NULL; )
    {
        oldpos = pos;
        CGoHandle* pHandle = GetNextHandle(pos);
        if (pHandle->GetHandleFor() == pObject) 
        {
             m_oblistHandleObjects.RemoveAt(oldpos);    // pull it out of list
             CClientApp* pApp = (CClientApp*)AfxGetApp(); 
             m_pView->RemoveObject(pHandle);          // and delete it
			 pHandle->SetBoundingRectForce(0,0,0,0);  // and cause a resize when reallocated.
             pApp->DeallocHandle(pHandle);
        }
    }
}

/////////////////////////////////////////////////////////////////////////////
void CGoSelection::HideHandles (CGoObject* pObject)
{    
    POSITION oldpos;
    for (POSITION pos = GetFirstHandlePos(); pos != NULL; )
    {
        oldpos = pos;
        CGoHandle* pHandle = GetNextHandle(pos);
        if (pHandle->GetHandleFor() == pObject) pHandle->SetVisible(FALSE);
    }
}

/////////////////////////////////////////////////////////////////////////////
void CGoSelection::ShowHandles (CGoObject* pObject)
{    
    POSITION oldpos;
    for (POSITION pos = GetFirstHandlePos(); pos != NULL; )
    {
        oldpos = pos;
        CGoHandle* pHandle = GetNextHandle(pos);
        if (pHandle->GetHandleFor() == pObject) pHandle->SetVisible(TRUE);
    }
}


/////////////////////////////////////////////////////////////////////////////
void CGoSelection::DeactivateHandles (CGoObject* pObject)
{    
    HideHandles(pObject);
}

/////////////////////////////////////////////////////////////////////////////
void CGoSelection::ActivateHandles (CGoObject* pObject)
{    
    ShowHandles(pObject);
}

