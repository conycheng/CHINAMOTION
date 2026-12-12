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

// godoc.cpp : implementation of the CGoDocument class
//

#include "gostdafx.h"
#include "goapp.h"
#include "gocliapp.h"   // for palette colors
#include "godoc.h"
#include "goobject.h"
#include "goarea.h"
#include "golayout.h"
#include "goport.h" 

#ifndef AVOID_OLE
//#include "GoSrvrItem.h"
#endif

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

#ifdef AVOID_OLE
#pragma message( "Building GO++ with AVOID_OLE defined" )
#endif

// Change History
//
// 1-Jan-96	JLV		In InitDocument, remove explicit white background, and
//					allow background color to track control panel setup.
//					Also force repaint on system color change message and
//					call to set page color
//
// 2-Feb-96	JLV		Added GrowDocument logic
//
// 5-Feb-96	JLV		Moved InitDocument to constructor.  Changes to MFC V4 need this?
//

/////////////////////////////////////////////////////////////////////////////
// CGoDocument

IMPLEMENT_DYNCREATE(CGoDocument, COleServerDoc)

BEGIN_MESSAGE_MAP(CGoDocument, COleServerDoc)
    //{{AFX_MSG_MAP(CGoDocument)
    ON_COMMAND(ID_EDIT_CLEAR_ALL, OnEditClearAll)
    ON_UPDATE_COMMAND_UI(ID_EDIT_CLEAR_ALL, OnUpdateEditClearAll)
    //}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CGoDocument construction/destruction

CGoDocument::CGoDocument()
{
    InitDocument();
}

CGoDocument::~CGoDocument()
{
}

#ifndef AVOID_OLE
/////////////////////////////////////////////////////////////////////////////
// COleDoc server implementation


COleServerItem* CGoDocument::OnGetEmbeddedItem()
{
	// OnGetEmbeddedItem is called by the framework to get the COleServerItem
	//  that is associated with the document.  It is only called when necessary.

    //* work on embedded items not complete
//	CGoSrvrItem* pItem = new CGoSrvrItem(this);
//	ASSERT_VALID(pItem);
//	return pItem;

    return NULL;

}
#endif
/*

void CGoDocument::OnEditCopy() 
{
#ifndef AVOID_OLE
    CGoSrvrItem* pItem = GetEmbeddedItem();
    pItem->CopyToClipboard();  // don't include Link.
#endif
}

*/

/////////////////////////////////////////////////////////////////////////////
void CGoDocument::InitDocument()
{
    CClientApp* theapp = (CClientApp*)AfxGetApp();                                  
    m_nUnit = theapp->GetPixelsPerUnit(); 

    // default document size is 8.5 x 11 inches, measures in MM_LOMETRIC
    // (0.1 MM)
    SetDocumentSize     (CSize(21*m_nUnit,28*m_nUnit));       // 21 cm X 27 cm (sort of 8.5 x 11)
    SetMinSize          (CSize(21*m_nUnit/2,28*m_nUnit/2));   // half of the default size in default minimum
    SetDocumentLineSize (CSize (3*m_nUnit, 3*m_nUnit));       // 3 cm default scroll by line
                         
    m_paperColor = theapp->GetPaletteIndex (::GetSysColor (COLOR_WINDOW));
    m_bUseSystemPaperColor = TRUE;  // as long as this is true, window color should track Control Panel setting.

    m_pCurrentDrawView = NULL;
    m_bSuspendUpdates = FALSE;
    // GDI limits coordinates to 32K on Windows 95, but 2Gig on Windows NT.    
    
    OSVERSIONINFO info;
    info.dwOSVersionInfoSize = sizeof(info);
	GetVersionEx(&info);

    BOOL nt = (info.dwPlatformId == VER_PLATFORM_WIN32_NT);
    m_nMaxDoc = 32000;
    m_nMinScale = 5;
    m_nMaxScale = 1000;

    if (nt) {
        m_nMaxDoc = (DWORD)0x7FFFFFFF;
        m_nMinScale = 2;
        m_nMaxScale = 5000;
    }

}                         

/////////////////////////////////////////////////////////////////////////////
void CGoDocument::GrowDocument(int cx, int cy)
{
	// generally called automatically by CGoArea to grow document when area has
	// changed, but may be called manually too.

	BOOL bGrow = FALSE;
	CSize szDoc = GetDocumentSize();

	if (szDoc.cx < cx) {
		szDoc.cx = cx + m_nUnit;
		bGrow = TRUE;
	}
	if (szDoc.cy < cy) {
		szDoc.cy = cy + m_nUnit;
		bGrow = TRUE;
	}

	if (bGrow) {
		SetDocumentSize(szDoc);
		UpdateAllViews(NULL, Update_New_Document_Size, NULL);
	}
}

/////////////////////////////////////////////////////////////////////////////
void CGoDocument::SetPaperColor(COLORREF color)
{
    CClientApp* theapp = (CClientApp*)AfxGetApp();                                  
    m_paperColor = theapp->GetPaletteIndex (color);
    m_bUseSystemPaperColor = FALSE;  // as long as this is true, window color should track Control Panel setting.    
    UpdateAllViews(NULL, Refresh_Display, NULL);    
}

void CGoDocument::OnSysColorChange()
{
    // called from each view when a system color change is seen
    if (m_bUseSystemPaperColor)
    {
        CClientApp* theapp = (CClientApp*)AfxGetApp();                                  
        m_paperColor = theapp->GetPaletteIndex (::GetSysColor (COLOR_WINDOW));
	    UpdateAllViews(NULL, Refresh_Display, NULL);    
    }
}    

/////////////////////////////////////////////////////////////////////////////
// CGoDocument serialization

void CGoDocument::Serialize(CArchive& ar)
{
    SuspendUpdates();

    if (ar.IsStoring())
    {
        //COleServerDoc::UpdateAllViews(NULL, Update_Serialize_Hook, NULL);   // tell views about to serialize
        ar << m_sizeDocument; 
        
        //** paper color is not saved (yet).  Need to map index back to RGB
    }
    else
    {
        ar >> m_sizeDocument;
    }
    m_oblistObjects.Serialize(ar);
    
    ResumeUpdates();
    UpdateAllViews(NULL, Refresh_Display, NULL);    
}


/////////////////////////////////////////////////////////////////////////////
// CGoDocument diagnostics

#ifdef _DEBUG
void CGoDocument::AssertValid() const
{
    COleServerDoc::AssertValid();
}

void CGoDocument::Dump(CDumpContext& dc) const
{
    dc << _T("\n-----------Dump of Document------------");
    COleServerDoc::Dump(dc);
    dc << _T("\n-----------Objects in Document------------");
    for (POSITION pos = GetFirstObjectPos(); pos != NULL; ) 
    {
        CGoObject* pObject =(CGoObject*) GetNextObject(pos);
        pObject->Dump(dc);  
    }
}

#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CGoDocument commands

void CGoDocument::OnEditClearAll()
{
    DeleteContents();
    SetModifiedFlag();
    UpdateAllViews(NULL, Refresh_Display, NULL);    
}                                   

void CGoDocument::OnUpdateEditClearAll(CCmdUI* pCmdUI)
{
    // Enable the command user interface object (menu item or tool bar
    // button) if the document is non-empty, i.e., has at least one stroke.
    pCmdUI->Enable(!m_oblistObjects.IsEmpty()); 
}

/////////////////////////////////////////////////////////////////////////////

POSITION CGoDocument::AddObjectAtHead(CGoObject* pObject, BOOL bForceFirstDraw)
{
    // The new object can't already be in a document.

    ASSERT(pObject->GetDocument() == NULL);

    // An object being added to a document should not have a Parent Area. 
    // However, the ParentArea pointer is retained on a Remove so that
    // a Delete can get its parent (in case the delete of the child implies the
    // delete of the parent, like a CGoCallout).  So, it is necessary to
    // clear out the parent field here.  This is safe, because any object
    // with a valid parent pointer should also have a valid document pointer,
    // and we've already tested that above.
    
    pObject->m_pParentArea = NULL;
    
    // Add the new object to the document.
                                        
    POSITION pos = m_oblistObjects.AddHead(pObject);

    pObject->SetDocument(this); 

    // Mark the document as having been modified,
    // for purposes of confirming File Close.
    
    SetModifiedFlag();
    
    // Have the object update all views.

    if (bForceFirstDraw) pObject->SetUpdateNeeded(FALSE);
    
    // Return the position of the new object.
    
    return pos;
}

POSITION CGoDocument::AddObjectAtTail(CGoObject* pObject, BOOL bForceFirstDraw)
{
    ASSERT(pObject->GetDocument() == NULL);

    pObject->m_pParentArea = NULL;
                                        
    POSITION pos = m_oblistObjects.AddTail(pObject);

    pObject->SetDocument(this); 
    
    SetModifiedFlag();

    if (bForceFirstDraw) pObject->SetUpdateNeeded(FALSE);
    
    return pos;
}

/////////////////////////////////////////////////////////////////////////////
POSITION CGoDocument::Find(CGoObject* pObject)
{
    ASSERT(pObject->GetDocument());
    return m_oblistObjects.Find(pObject);
}

/////////////////////////////////////////////////////////////////////////////
POSITION CGoDocument::InsertObjectBefore(POSITION posCurrentObject, CGoObject* pNewObject)
{
    ASSERT(pNewObject->GetDocument() == NULL);

    pNewObject->m_pParentArea = NULL;
                                        
    POSITION posNewObject = m_oblistObjects.InsertBefore(posCurrentObject, pNewObject);

    pNewObject->SetDocument(this); 
    SetModifiedFlag();

    pNewObject->SetUpdateNeeded(FALSE);   // Tell object to update views.
    
    return posNewObject;
}

POSITION CGoDocument::InsertObjectAfter(POSITION posCurrentObject, CGoObject* pNewObject)
{
    ASSERT(pNewObject->GetDocument() == NULL);

    pNewObject->m_pParentArea = NULL;
                                        
    POSITION posNewObject = m_oblistObjects.InsertAfter(posCurrentObject, pNewObject);

    pNewObject->SetDocument(this); 
    SetModifiedFlag();

    pNewObject->SetUpdateNeeded(FALSE);   // Tell object to update views.
    
    return posNewObject;
}

/////////////////////////////////////////////////////////////////////////////
POSITION CGoDocument::GetFirstObjectPos() const
{
    return m_oblistObjects.GetHeadPosition();
}


/////////////////////////////////////////////////////////////////////////////
CGoObject* CGoDocument::GetNextObjectAtTop(POSITION& pos) const
{
    return(CGoObject*)m_oblistObjects.GetNext(pos); 
}                                    

CGoObject* CGoDocument::GetNextObject(POSITION& pos) const
{
//  This routine is still used in CGoView by the code that finds valid links
//  between ports.  The use of this routine isn't recommended, using the GetNextObjectAtTop
//  and using recursion with CGoAreas is the preferred method.

    CGoObject *pObject, *pParent;
                                
    // Note that the GetAt returns "data" from the CNode structure in CObList.
    // Since this is walking a tree, the document's m_oblistObjects isn't the right
    // list to use, but it works...
    
    pObject =(CGoObject*) m_oblistObjects.GetAt(pos);       // Fetch object pointer from pos
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGoObject)));
    
    // There are 4 cases to consider here for return value of 'pos'
    // 1: 'pos' points to a CGoArea with children              
    //      - return the head of the the Area's object list
    // 2: 'pos' points to an object in a list, and is not at the end of the list
    //      - simply return the next one in the list
    // 3: same as 2, except pos is at end of list   
    //      - return the next in the parent's list
    // 4: same as 3, except no parent.
    //      - return NULL, done with traversal
    
    
    if (pObject->IsKindOf(RUNTIME_CLASS(CGoArea))) {
        CGoArea* pArea =(CGoArea*) pObject; // cast pointer
        if (!pArea->m_oblistObjects.IsEmpty()) {
            pos = pArea->m_oblistObjects.GetHeadPosition();
            return pObject;                       
        } // end of case 1 above
    }
    
    pParent = pObject->m_pParentArea;       // Fetch the parent
    CGoObject* pObject2;                // pObject2 only for debug ASSERT below
    if (pParent != NULL) {
        ASSERT(pParent->IsKindOf(RUNTIME_CLASS(CGoArea)));
        CGoArea* pArea =(CGoArea*) pObject;
        pObject2 =(CGoObject*) pArea->m_oblistObjects.GetNext(pos);
    }
    else
        pObject2 =(CGoObject*) m_oblistObjects.GetNext(pos);    // use documents list

    ASSERT(pObject == pObject2);
    
    // if pos != NULL now, we're all done.  Otherwise, we must look for valid
    // place to leave 'pos', up the tree somewhere.
    
    CGoObject* pObjectX = pObject;
    while (pos == NULL) {
        pParent = pObjectX->m_pParentArea;      // Fetch the parent
        if (pParent != NULL) {      
            ASSERT(pParent->IsKindOf(RUNTIME_CLASS(CGoArea)));
            CGoArea* pArea =(CGoArea*) pParent;
            pos = pArea->m_oblistObjects.Find(pObjectX);
            ASSERT(pos != NULL);        // better not be null...
            pArea->m_oblistObjects.GetNext(pos);        // update pos
            pObjectX = pParent;         // walk up a level        
        }
        else {
            pos = m_oblistObjects.Find(pObjectX);   // back to Document's list
            ASSERT(pos != NULL);            // better not be null...
            m_oblistObjects.GetNext(pos);       // update pos
            return pObject;                 // no can't go up the tree more.  pos=NULL is valid here
        }               
    }
    
    return pObject; // return current object
}
 
 /////////////////////////////////////////////////////////////////////////////
void CGoDocument::DeleteContents()
{
    while (!m_oblistObjects.IsEmpty())
    {
        CGoObject* pObject =(CGoObject*)m_oblistObjects.RemoveHead();
        delete pObject;     // Area destructor handles areas correctly...
    }
}

/////////////////////////////////////////////////////////////////////////////
void CGoDocument::DeleteObject(CGoObject* pObject)
{
    RemoveObject(pObject);          // detach object from Document
    delete pObject;                 // and delete the object
}

void CGoDocument::RemoveObjNotify(CGoObject* pObject)
{
	return;
}

/////////////////////////////////////////////////////////////////////////////
void CGoDocument::RemoveObject(CGoObject* pObject)
{
    // Remove the Object from all Views.

    pObject->SetClearOnUpdate(TRUE);
    UpdateAllViews(NULL, Update_Delete, pObject);

    POSITION pos;

    if (pObject->m_pParentArea)
    {
        CGoArea* pParentArea = (CGoArea*) pObject->m_pParentArea;
        if (pos = pParentArea->m_oblistObjects.Find(pObject)){
			RemoveObjNotify(pObject); //+ curber add for notify derived class.
            pParentArea->m_oblistObjects.RemoveAt(pos);
		}
        // m_pParentArea can't be cleared here because a DeleteObject may need this.
    }
    else
    {
        if (pos = m_oblistObjects.Find(pObject)){
			RemoveObjNotify(pObject); //+ curber add for notify derived class.
            m_oblistObjects.RemoveAt(pos);
		}
    }
    
    // Clear the Object's document pointer.

    pObject->SetDocument(NULL);
}


/////////////////////////////////////////////////////////////////////////////
CGoObject* CGoDocument::PickInDocument(CClientDC* pDC, CPoint ptToCheckLP, BOOL bSelectableOnly)
{
    // Return the topmost selectable object in the Document at "ptToCheckLP".
    // Return NULL if there is no object at ptToCheckLP.
    
    // ptToCheckLP is in Logical Units.

    CPoint ptToCheckDP;
    ptToCheckDP.x = ptToCheckLP.x;
    ptToCheckDP.y = ptToCheckLP.y;
    
    pDC->LPtoDP(&ptToCheckDP);  // PtInObject needs both LP and DP.

    // Iterate thru the Objects at the top level of the Document.

    for (POSITION pos = m_oblistObjects.GetTailPosition(); pos != NULL; )
    {
        CGoObject* pObject = (CGoObject*) m_oblistObjects.GetPrev(pos);
        
        // Ignore an invisible Object.
        
        if (!pObject->IsVisible()) continue;
        
        // Test if the point is within the Object.

        if (!pObject->PtInObject(pDC, ptToCheckLP, ptToCheckDP)) continue;

        // Look for the inner-most object of an Area (visual recursion).
        
        BOOL bArea = pObject->IsKindOf(RUNTIME_CLASS(CGoArea));
        if (bArea) {
            CGoArea* pArea = (CGoArea*) pObject;
            CGoObject* pObjectInArea = pArea->PickInArea(pDC, ptToCheckLP, bSelectableOnly);
    
            if (pObjectInArea != NULL) return pObjectInArea;
        }
        // Return the identified Object if it is selectable or
        // if the caller doesn't care about selectability.
        // (changed just prior to V2 8/10/98 to allow selectable CGoAreas.)
        
        if (!bSelectableOnly && !bArea) return pObject;
        if (pObject->IsSelectable()) return pObject;
    }
    
    // Return NULL if no Object is found.

    return NULL;
}

/////////////////////////////////////////////////////////////////////////////

void CGoDocument::BringObjectToFront(CGoObject* pObject)
{
        
// list is drawn first to last, so objects at head are on bottom and so on.
// note this assumes how the View works, this technically isn't good.
        
    CGoObject* pParent = pObject->m_pParentArea;        // Fetch the parent                 
    if (pParent != NULL) {
        ASSERT(pParent->IsKindOf(RUNTIME_CLASS(CGoArea)));
        CGoArea* pArea =(CGoArea*) pParent;
        pArea->BringObjectToFront(pObject);
    }
    else // use the document's list
    {
        POSITION pos;  
        if( ( pos = m_oblistObjects.Find(pObject) ) != NULL ) // Find Object in list
        {                                        
            m_oblistObjects.RemoveAt(pos);
            m_oblistObjects.AddTail(pObject);
            pObject->SetUpdateNeeded(TRUE);
        }
    }
}

/////////////////////////////////////////////////////////////////////////////

void CGoDocument::SendObjectToBack(CGoObject* pObject)
{
        
// list is drawn first to last, so objects at head are on bottom and so on.
        
    CGoObject* pParent = pObject->m_pParentArea;        // Fetch the parent                 
    if (pParent != NULL) {
        ASSERT(pParent->IsKindOf(RUNTIME_CLASS(CGoArea)));
        CGoArea* pArea =(CGoArea*) pParent;
        pArea->SendObjectToBack(pObject);
    }
    else // use the document's list
    {
        POSITION pos;  
        if( ( pos = m_oblistObjects.Find(pObject) ) != NULL ) // Find Object in list
        {                                        
            m_oblistObjects.RemoveAt(pos);
            m_oblistObjects.AddHead(pObject);
            pObject->SetUpdateNeeded(TRUE);
        }
    }
}

 
/////////////////////////////////////////////////////////////////////////////

CSize CGoDocument::GetMinLayoutSize()
{

    // returns the maximum of 
    //    1) the minimum document size -- or --
    //    2) the size occupied by objects within the document

    // returns the "y" part as positive value

    CSize size(0,0);
    CRect rect;
    for (POSITION pos = GetFirstObjectPos(); pos != NULL; )
    {
        CGoObject* pObject = GetNextObjectAtTop(pos);
        rect = pObject->GetBoundingRect();
        if (rect.bottom < size.cy) size.cy = rect.bottom;
        if (rect.right  > size.cx) size.cx = rect.right;   
    }

    // flip the sign of the Y part

    size.cy = abs(size.cy);

    // maximize with minimum document size.

    CSize szMin = GetMinSize();

    if (size.cx < szMin.cx) size.cx = szMin.cx;
    if (size.cy < szMin.cy) size.cy = szMin.cy;

    return size;
}

///////////////////////////////////////////////////////////////////////////////////
// call to hide selection handles

void CGoDocument::StartAutomation(CGoObject* pObj)
{
	UpdateAllViews(NULL, Update_ClearSelectionHandles, pObj);
}

void CGoDocument::EndAutomation(CGoObject* pObj)
{
	UpdateAllViews(NULL, Update_RestoreSelectionHandles, pObj);
}

void CGoDocument::UpdateAutomation()
{
	UpdateAllViews(NULL, Update_Window, NULL);
}

void CGoDocument::LayoutDiagram(int nDirection,
        int nNodeHeight,
        int nNodeWidth,
        int nSpacePrcnt,
        BOOL bBalanceLayout,
        BOOL bResizeNodes,
        int nHorizOffset,
        int nVertOffset
        )
{
    StartAutomation();
	CGoLayout GoLayout;
    GoLayout.LayoutDiagram(this, nDirection, nNodeHeight, nNodeWidth, nSpacePrcnt,
        bBalanceLayout, bResizeNodes, nHorizOffset, nVertOffset);
	EndAutomation();
}

// Given two ports connected by a link, return the port which is to be
// considered the "from" node in a "to-from" relationship.
// User may wish to override this method
// Used by auto-layout code when laying out directed graph.
CGoPort* CGoDocument::FromPort(CGoPort* pPort1, CGoPort* pPort2)
{
    return pPort1;
}

// Given two ports connected by a link, return the port which is to be
// considered the "to" node in a "to-from" relationship.
// User may wish to override this method
// Used by auto-layout code when laying out directed graph.
CGoPort* CGoDocument::ToPort(CGoPort* pPort1, CGoPort* pPort2)
{
    return pPort2;
}
