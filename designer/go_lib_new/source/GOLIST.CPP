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

// golist.cpp : implementation of the CGoItemList class 

#include "gostdafx.h"
#include "goimpl.h"
#include "golist.h"  
#include "godoc.h"  
#include "goiconvw.h"  

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

//------------------------------------------------------------------------------
// CGoItemList
//------------------------------------------------------------------------------

IMPLEMENT_SERIAL(CGoItemList, CGoItem, 2)

//------------------------------------------------------------------------------
// CGoItemList construction/destruction
//------------------------------------------------------------------------------

CGoItemList::CGoItemList() : CGoItem()
{
    Init();
}

CGoItemList::CGoItemList(CGoObject* pIcon, CGoText* pName) : CGoItem(pIcon, pName)
{
    Init();
}

void CGoItemList::Init()
{
    m_pListView = NULL;
    m_bExpanded = GoItemListExpanded;
}    

CGoItemList::~CGoItemList()
{
    // Close the corresponding IconView, if any.

#if _MFC_VER < 0x0400    
    if (m_pListView && m_pListView->IsKindOf(RUNTIME_CLASS(CGoIconView)))
        m_pListView->CloseView();       
#endif

    // Delete all of the ItemList's children.
    // Note that delete will be recursive if there is an inner ItemList.

    for (POSITION pos = GetFirstItemPos(); pos != NULL; )
    {
        // Delete each Item, which in turn removes itself from its parent ItemList.

        delete GetNextItem(pos);
    }   
}    

//------------------------------------------------------------------------------
// CGoItemList Attribute functions
//------------------------------------------------------------------------------

void CGoItemList::SetListView(CGoIconView* pView)
{
    if (pView) ASSERT(pView->IsKindOf(RUNTIME_CLASS(CGoIconView)));

    m_pListView = pView;
}

//----------------------------------------

CGoIconView* CGoItemList::GetListView() const
{
    if (m_pListView) ASSERT(m_pListView->IsKindOf(RUNTIME_CLASS(CGoIconView)));

    return m_pListView;
}

//------------------------------------------------------------------------------
// CGoItemList Operations
//------------------------------------------------------------------------------

CGoObject* CGoItemList::PickInItemList(CClientDC* pDC, CPoint ptToCheckLP, BOOL bSelectableOnly)
{
    // Return the topmost selectable object in the ItemList at "ptToCheckLP".
    // Return NULL if there is no object at ptToCheckLP.
    
    // ptToCheckLP is in Logical Units.

    CPoint ptToCheckDP;
    ptToCheckDP.x = ptToCheckLP.x;
    ptToCheckDP.y = ptToCheckLP.y;
    
    pDC->LPtoDP(&ptToCheckDP);  // PtInObject needs both LP and DP.

    // Iterate thru the Objects in the ItemList.

    for (POSITION pos = m_oblistItems.GetTailPosition(); pos != NULL; )
    {
        CGoObject* pObject = (CGoObject*) m_oblistItems.GetPrev(pos);
        
        // Ignore an invisible Object.
        
        if (!pObject->IsVisible()) continue;
        
        // Test if the point is within the Object.

        if (!pObject->PtInObject(pDC, ptToCheckLP, ptToCheckDP)) continue;

        // Look for the inner-most object of an Area (visual recursion).
            
        if (pObject->IsKindOf(RUNTIME_CLASS(CGoArea)))
        {
            CGoArea* pArea = (CGoArea*) pObject;
            CGoObject* pObjectInArea = pArea->PickInArea(pDC, ptToCheckLP, bSelectableOnly);
    
            if (pObjectInArea != NULL) return pObjectInArea;
        }
        
        // Return the identified Object if it is selectable or
        // if the caller doesn't care about selectability.
        
        if (!bSelectableOnly) return pObject;
        if (pObject->IsSelectable()) return pObject;
    }
    
    // Return NULL if no Object is found.

    return NULL;
}

//----------------------------------------

POSITION CGoItemList::AddItemAtHead(CGoItem* pItem)
{
    // Add the new Item to this ItemList and its Document.

    POSITION pos = m_oblistItems.AddHead(pItem);
    
    AddItem(pItem);
    
    // Return the position of the new object.
    
    return pos;
}

POSITION CGoItemList::AddItemAtTail(CGoItem* pItem)
{
    POSITION pos = m_oblistItems.AddTail(pItem);
    
    AddItem(pItem);

    return pos;
}

void CGoItemList::AddItem(CGoItem* pItem)
{
    // The new Item can't already be in a document.

    ASSERT(pItem->m_pParentList == NULL);
    ASSERT(pItem->GetDocument() == NULL);
    
    CGoDocument* pDocument = GetDocument();
    
    // Save pointers to the Item's parent ItemList and Document.

    pItem->m_pParentList = this;        
    pItem->SetDocument(pDocument);

    // Mark the Document as having been modified,
    // for purposes of confirming File Close.
    
    pDocument->SetModifiedFlag();
    
    // Have the Item update all views.

    pItem->SetUpdateNeeded(FALSE);
}

//----------------------------------------

POSITION CGoItemList::InsertItemBefore(POSITION posCurrentItem, CGoItem* pNewItem)
{
    POSITION posNewItem = m_oblistItems.InsertBefore(posCurrentItem, pNewItem);

    ASSERT(pNewItem->m_pParentList == NULL);

    pNewItem->m_pParentList = this;
    pNewItem->SetDocument(GetDocument()); 
    
    return posNewItem;
}

POSITION CGoItemList::InsertItemAfter(POSITION posCurrentItem, CGoItem* pNewItem)
{
    POSITION posNewItem = m_oblistItems.InsertAfter(posCurrentItem, pNewItem);

    ASSERT(pNewItem->m_pParentList == NULL);

    pNewItem->m_pParentList = this;
    pNewItem->SetDocument(GetDocument()); 
    
    return posNewItem;
}

//----------------------------------------

void CGoItemList::RemoveItem(CGoItem* pItem)
{
    // Remove the Item from all Views.

    pItem->SetClearOnUpdate(TRUE);
    GetDocument()->UpdateAllViews(NULL, Update_Delete, pItem);
    
    // Remove the Item from this ItemList.
    
    POSITION pos = m_oblistItems.Find(pItem);
    ASSERT(pos);
    m_oblistItems.RemoveAt(pos);
    
    // Clear the Item's list and document pointers.
    
    pItem->m_pParentList = NULL;
    pItem->SetDocument(NULL);
}

//------------------------------------------------------------------------------
// CGoItemList Overridables
//------------------------------------------------------------------------------

BOOL CGoItemList::DoOpenItem()
{
    // If there is already an IconView for this ItemList, simply pop it to the top.
    
    if (m_pListView)
    {
        m_pListView->GetParentFrame()->BringWindowToTop();
        return TRUE;
    }

    // Create a new IconView window.

    CGoDocument*    pDocument = GetDocument();
    CDocTemplate*   pTemplate = pDocument->GetDocTemplate();

    ASSERT_VALID(pTemplate);

    CFrameWnd* pFrame = pTemplate->CreateNewFrame(pDocument, NULL);

    if (pFrame == NULL)
    {
        TRACE0("Warning: failed to create new frame\n");
        return FALSE;
    }
    
    // Initialize the new IconView.
    
    pTemplate->InitialUpdateFrame(pFrame, pDocument, TRUE);
    
    // Display this ItemList in the new IconView.
    
    CGoIconView* pIconView = (CGoIconView*) pFrame->GetActiveView();
    
    pIconView->SetCurrentList(this);

    return TRUE;
}

//------------------------------------------------------------------------------
// CGoItemList Implementation
//------------------------------------------------------------------------------

void CGoItemList::OnLabelChange()
{
    // If there is an IconView open for this ItemList, update the window title.
    
    if (m_pListView) m_pListView->SetWindowTitle(GetLabel());
}

//----------------------------------------

BOOL CGoItemList::DrawObject(CDC* pDC)
{
    if (!IsVisible()) return TRUE;

    // Draw this ItemList.
    
    BOOL bThisDraw = CGoItem::DrawObject(pDC);

    // Return the status of drawing this ItemList.
        
    return bThisDraw;
}

//----------------------------------------

void CGoItemList::SetDocument(CGoDocument* pDocument)
{
    // Items may be added to an ItemList before the ItemList is added to 
    // the Document.  This override ensures that the document pointers in 
    // child Items are valid.
    
    CGoItem::SetDocument(pDocument);    // Fill in the ItemList's document
    
    for (POSITION pos = GetFirstItemPos(); pos != NULL; )
    {
        CGoItem* pItem = GetNextItem(pos);
        pItem->SetDocument(pDocument);
    }
}

//----------------------------------------

BOOL CGoItemList::DoLButtonDblClk(UINT nFlags, CPoint pointDP, CPoint pointLP,
                                    CClientDC* pDC, CGoView* pView)
{
    return DoOpenItem();
}

//----------------------------------------

void CGoItemList::Serialize(CArchive& ar)
{
    CGoItem::Serialize(ar);

    if (ar.IsStoring())
    {
        ARC_BOOL(m_bExpanded);
    }
    else
    {
        DEARC_BOOL(m_bExpanded);
    }                             

    m_oblistItems.Serialize(ar);
}
