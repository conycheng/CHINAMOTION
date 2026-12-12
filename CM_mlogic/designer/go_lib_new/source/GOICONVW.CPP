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

// goiconvw.cpp : implementation of the CGoIconView class 

#include "gostdafx.h"
#include "goiconvw.h"
#include "goitem.h"  
#include "golist.h"  
#include "gotext.h" 

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

//------------------------------------------------------------------------------
// CGoIconView

IMPLEMENT_DYNCREATE(CGoIconView, CGoGridView)

BEGIN_MESSAGE_MAP(CGoIconView, CGoGridView)
    //{{AFX_MSG_MAP(CGoIconView)
    ON_WM_SIZE()
    //}}AFX_MSG_MAP
END_MESSAGE_MAP()

//------------------------------------------------------------------------------
// CGoIconView construction/destruction

CGoIconView::CGoIconView()
{
    m_nSuspendUpdates = 0;

    m_pCurrentList = NULL;

    m_bViewIcon = GoViewIcon;
    m_bViewLabel = GoViewLabel;
    
    m_sizeIcon = GoIconSize;
    m_sizeLabel = GoLabelSize;

    m_nIconSpot = GoIconSpot;
    m_nLabelSpot = GoLabelSpot;
    m_sizeLabelOffset = GoLabelOffset;

    m_AutoLayout = NoLayout;
    m_nSuspendLayout = 0;
    m_SuspendedLayout = NoLayout;
    m_bSuspendedItemChange = FALSE;
    m_LayoutOrder = LayoutRows;
    
    m_rectView = CRect(0,0,0,0);
    ResetVirtualDocSize();

    m_bSettingScrollBars = FALSE;
}

CGoIconView::~CGoIconView()
{
    // Stop updating the IconView because it is going away.
    
    m_nSuspendUpdates = 1;

    // Delete the viewable form of all Items in this IconView.
    
    ClearIconView();

    // Clear the IconView pointer in the corresponding ItemList.
    
    if (m_pCurrentList) m_pCurrentList->SetListView(NULL);
}    

//------------------------------------------------------------------------------
// CGoIconView Attribute Functions
//------------------------------------------------------------------------------

void CGoIconView::SetCurrentList(CGoItemList* pList)
{
    // Setup the IconView and ItemList to point to each other.
    
    m_pCurrentList = pList;

    if (pList != NULL) pList->SetListView(this);
    
    // Use the name of this ItemList as the title of the IconView.
    
    SetWindowTitle(pList->GetLabel());
    
    // Populate this IconView with the Items in the new ItemList.
    
    if (IsWindowVisible())
        PopulateIconView();
}

void CGoIconView::ReplaceCurrentList(CGoItemList* pList)
{
    // Delete the viewable form of all Items in the current IconView.
    
    ClearIconView();

    // Setup a new current ItemList.
    
    SetCurrentList(pList);
}

CGoItemList* CGoIconView::GetCurrentList() const
{
    return m_pCurrentList;
}

//----------------------------------------

void CGoIconView::SetViewIcon(BOOL bFlag)
{
    if (m_bViewIcon != bFlag)
    {
        m_bViewIcon = bFlag; 
        OnItemChange();
    }
}

BOOL CGoIconView::GetViewIcon() const
{
    return m_bViewIcon;
}

//----------------------------------------
    
void CGoIconView::SetIconSize(CSize size)
{
    if (m_sizeIcon != size)
    {
        m_sizeIcon = size; 
        OnItemChange();
    }
}

CSize CGoIconView::GetIconSize() const
{
    return m_sizeIcon;
}

//----------------------------------------

void CGoIconView::SetIconSpot(CGoObject::SpotNumber nSpot)
{
    if (m_nIconSpot != nSpot)
    {
        m_nIconSpot = nSpot; 
        OnItemChange();
    }
}

CGoObject::SpotNumber CGoIconView::GetIconSpot() const
{
    return m_nIconSpot;
}

//----------------------------------------

void CGoIconView::SetViewLabel(BOOL bFlag)
{
    if (m_bViewLabel != bFlag)
    {
        m_bViewLabel = bFlag; 
        OnItemChange();
    }
}

BOOL CGoIconView::GetViewLabel() const
{
    return m_bViewLabel;
}

//----------------------------------------
    
void CGoIconView::SetLabelSize(CSize size)
{
    if (m_sizeLabel != size)
    {
        m_sizeLabel = size; 
        OnItemChange();
    }
}

CSize CGoIconView::GetLabelSize() const
{
    return m_sizeLabel;
}

//----------------------------------------

void CGoIconView::SetLabelSpot(CGoObject::SpotNumber nSpot)
{
    if (m_nLabelSpot != nSpot)
    {
        m_nLabelSpot = nSpot; 
        OnItemChange();
    }
}

CGoObject::SpotNumber CGoIconView::GetLabelSpot() const
{
    return m_nLabelSpot;
}

//----------------------------------------

void CGoIconView::SetLabelOffset(CSize sizeOffset)
{
    if (m_sizeLabelOffset != sizeOffset)
    {
        m_sizeLabelOffset = sizeOffset; 
        OnItemChange();
    }
}

CSize CGoIconView::GetLabelOffset() const
{
    return m_sizeLabelOffset;
}

//----------------------------------------

void CGoIconView::SetAutoLayout(AutoLayout layoutCode)
{
    if (m_AutoLayout != layoutCode) 
    {
        switch (layoutCode)
        {
            case NoLayout:
                m_AutoLayout = layoutCode;
                m_SuspendedLayout = layoutCode;
                break;

            case LayoutAfter:
                m_AutoLayout = layoutCode;
                m_SuspendedLayout = layoutCode;
                OnLayoutChange();
                break;

            case SuspendLayout:
                ASSERT(m_nSuspendLayout >= 0);
                if (++m_nSuspendLayout == 1)
                {
                    ASSERT(m_AutoLayout != SuspendLayout);
                    m_SuspendedLayout = m_AutoLayout;
                    m_AutoLayout = SuspendLayout;
                }
                else
                    ASSERT(m_AutoLayout == SuspendLayout);
                break;

            case ResumeLayout:
                ASSERT(m_nSuspendLayout > 0);
                if (!--m_nSuspendLayout)
                {
                    m_AutoLayout = m_SuspendedLayout;
    
                    if (m_AutoLayout == LayoutAfter)
                        LayoutAllItems();
    
                    if (m_bSuspendedItemChange)
                    {
                        m_bSuspendedItemChange = FALSE;
                        OnItemChange();
                    }
                }
                break;
        }
    }
}

CGoIconView::AutoLayout CGoIconView::GetAutoLayout() const
{
    return m_AutoLayout;
}

int CGoIconView::GetSuspendLayout() const
{
    return m_nSuspendLayout;
}

//----------------------------------------

void CGoIconView::SetLayoutOrder(LayoutOrder layoutCode)
{
    if (m_LayoutOrder != layoutCode) 
    {
        m_LayoutOrder = layoutCode;
        OnLayoutChange();
    }
}

CGoIconView::LayoutOrder CGoIconView::GetLayoutOrder() const
{
    return m_LayoutOrder;
}

//------------------------------------------------------------------------------
// CGoIconView Operations
//------------------------------------------------------------------------------

void CGoIconView::SetWindowTitle(CGoText* pTitle)
{
    SetWindowTitle(pTitle->GetString());
}

void CGoIconView::SetWindowTitle(const CString& sTitle)
{
    // Set the title of this IconView window.

    GetParentFrame()->SetWindowText(sTitle);

    // Stop the MFC MDI classes from changing the title this window.

    long mask = FWS_ADDTOTITLE;
    ::SetWindowLong(GetParentFrame()->m_hWnd, GWL_STYLE,
                    GetParentFrame()->GetStyle() & ~mask);
}

//----------------------------------------

void CGoIconView::SuspendIconView()
{
    // Disable IconView updating.

    ASSERT(m_nSuspendUpdates >= 0);
    m_nSuspendUpdates++;
    
    // Reset to an empty virtual document.
    
    ResetVirtualDocSize();
}

//----------------------------------------

void CGoIconView::RefreshIconView()
{
    // Decrement the suspend count and return if updates are still suspended.
    
    ASSERT(m_nSuspendUpdates > 0);
    if (--m_nSuspendUpdates) return;

    // Maximize the size of the actual document.
    
    MaximizeActualDocSize();
    
    // Set the scroll bar sizes and state.
    
    SetScrollBars(AsNeeded);

    // Refresh the window.
            
    ASSERT(m_hWnd);     // Assert that the window exists.
    Invalidate(TRUE);   // TRUE = erase background
}

//----------------------------------------

int CGoIconView::GetSuspendIconView() const
{
    return m_nSuspendUpdates;
}

//----------------------------------------

POSITION CGoIconView::AddItemAtHead(CGoItem* pItem)
{
    CGoItemList* pCurrentList = GetCurrentList();
    
    if (pCurrentList != NULL) return pCurrentList->AddItemAtHead(pItem);
    
    CGoDocument* pDocument = GetDocument();
    
    if (pDocument != NULL) return pDocument->AddObjectAtHead(pItem);
    
    return NULL;
}

POSITION CGoIconView::AddItemAtTail(CGoItem* pItem)
{
    CGoItemList* pCurrentList = GetCurrentList();
    
    if (pCurrentList != NULL) return pCurrentList->AddItemAtTail(pItem);
    
    CGoDocument* pDocument = GetDocument();
    
    if (pDocument != NULL) return pDocument->AddObjectAtTail(pItem);
    
    return NULL;
}

//----------------------------------------

POSITION CGoIconView::InsertItemByPosition(CGoItem* pNewItem)
{
    POSITION posTest, posNew;
    BOOL     bInsert = FALSE;
    
    // Loop thru all items to find the first one that is visually "after"
    // the new item.  This algorithm relies on existing Items being in
    // visual order.

    for (POSITION posNext = GetFirstItemPos(); posNext != NULL; )
    {
        posTest = posNext;
        CGoItem* pTestItem = GetNextItem(posNext);
            
        if (GetLayoutOrder() == LayoutRows)
        {
            if (pNewItem->GetRow() < pTestItem->GetRow()) {bInsert = TRUE; break;}
            if (pNewItem->GetRow() > pTestItem->GetRow()) continue;
            if (pNewItem->GetColumn() < pTestItem->GetColumn()) {bInsert = TRUE; break;}
            if (pNewItem->GetColumn() > pTestItem->GetColumn()) continue;
            if (pNewItem->GetOffset().cx < pTestItem->GetOffset().cx) {bInsert = TRUE; break;}
            if (pNewItem->GetOffset().cx > pTestItem->GetOffset().cx) continue;
            if (pNewItem->GetOffset().cy > pTestItem->GetOffset().cy) {bInsert = TRUE; break;}
//          if (pNewItem->GetOffset().cy < pTestItem->GetOffset().cy) continue;
        }
        else
        {
            if (pNewItem->GetColumn() < pTestItem->GetColumn()) {bInsert = TRUE; break;}
            if (pNewItem->GetColumn() > pTestItem->GetColumn()) continue;
            if (pNewItem->GetRow() < pTestItem->GetRow()) {bInsert = TRUE; break;}
            if (pNewItem->GetRow() > pTestItem->GetRow()) continue;
            if (pNewItem->GetOffset().cy > pTestItem->GetOffset().cy) {bInsert = TRUE; break;}
            if (pNewItem->GetOffset().cy < pTestItem->GetOffset().cy) continue;
            if (pNewItem->GetOffset().cx < pTestItem->GetOffset().cx) {bInsert = TRUE; break;}
//          if (pNewItem->GetOffset().cx > pTestItem->GetOffset().cx) continue;
        }
    }
    
    // Insert the new Item at its proper place in the Document list or ItemList.

    if (bInsert)
        posNew = InsertItemBefore(posTest, pNewItem);
    else
        posNew = AddItemAtTail(pNewItem);        

    // Return the ObjList pointer to the new Item.
    
    return posNew;
}

//----------------------------------------

POSITION CGoIconView::InsertItemBefore(POSITION posCurrentItem, CGoItem* pNewItem)
{
    CGoItemList* pCurrentList = GetCurrentList();
    
    if (pCurrentList != NULL) return pCurrentList->InsertItemBefore(posCurrentItem, pNewItem);
    
    CGoDocument* pDocument = GetDocument();
    
    if (pDocument != NULL) return pDocument->InsertObjectBefore(posCurrentItem, pNewItem);
    
    return NULL;
}

POSITION CGoIconView::InsertItemAfter(POSITION posCurrentItem, CGoItem* pNewItem)
{
    CGoItemList* pCurrentList = GetCurrentList();
    
    if (pCurrentList != NULL) return pCurrentList->InsertItemAfter(posCurrentItem, pNewItem);
    
    CGoDocument* pDocument = GetDocument();
    
    if (pDocument != NULL) return pDocument->InsertObjectAfter(posCurrentItem, pNewItem);
    
    return NULL;
}

//----------------------------------------

void CGoIconView::RemoveItem(CGoItem* pItem)
{
    CGoItemList* pCurrentList = GetCurrentList();
    
    if (pCurrentList)
        pCurrentList->RemoveItem(pItem);
    else
    {
        CGoDocument* pDocument = GetDocument();
        
        if (pDocument) pDocument->RemoveObject(pItem);
    }
    
    return;
}

//----------------------------------------

POSITION CGoIconView::GetFirstItemPos()
{
    CGoItemList* pCurrentList = GetCurrentList();
    
    if (pCurrentList != NULL) return pCurrentList->GetFirstItemPos();
    
    CGoDocument* pDocument = GetDocument();
    
    if (pDocument != NULL) return pDocument->GetFirstObjectPos();
    
    return NULL;
}

CGoItem* CGoIconView::GetNextItem(POSITION& pos)
{
    CGoItemList* pCurrentList = GetCurrentList();
    
    if (pCurrentList != NULL) return pCurrentList->GetNextItem(pos);
    
    CGoDocument* pDocument = GetDocument();
    
    CGoItem* pItem = (CGoItem*) pDocument->GetNextObjectAtTop(pos);
    
    ASSERT(pItem->IsKindOf(RUNTIME_CLASS(CGoItem)));

    return pItem;
}

//----------------------------------------

void CGoIconView::PositionItem(CGoItem* pItem)
{
    ASSERT(pItem->GetRow() >= 0);
    ASSERT(pItem->GetColumn() >= 0);
    
    // Place an Item at a specific Row and Column position.

    CPoint pointGrid = GetGridLocation(pItem->GetRow(), pItem->GetColumn());
        
    pItem->SetSpotLocationOffset(GetObjectSpot(), pointGrid,
                                 pItem->GetOffset().cx, pItem->GetOffset().cy);
            
    pItem->SetPositioned(TRUE);
    
    // Maximize the size of this IconView's virtual document.
    
    BOOL bGrow = MaximizeVirtualDocSize(pItem->GetBoundingRect());
    
    // If the virtual document has grown, adjust the scroll bars
    // and maximize the size of the actual (multi-view) document.
    //
    // Note:  If view updating is suspended, these actions are deferred
    // until RefreshIconView is called. 
    
    if (bGrow && !m_nSuspendUpdates)
    {
        SetScrollBars(AsNeeded);
        MaximizeActualDocSize();
    }
}

//----------------------------------------

void CGoIconView::PositionAllItems()
{
    // Disable IconView updating and reset the virtual document.

    SuspendIconView();
    
    // Reestablish the previous position of each Item.

    for (POSITION pos = GetFirstItemPos(); pos != NULL; )
    {
        CGoItem* pItem = GetNextItem(pos);
        
        PositionItem(pItem);
    }

    // Refresh the window.
    
    RefreshIconView();
}

//----------------------------------------
    
void CGoIconView::LayoutItem(CGoItem* pItem)   
{
    if (m_AutoLayout == SuspendLayout) return;

    // Get the minimum and maximum rows and columns for the current View.

    UINT nLeftColumn, nRightColumn, nTopRow, nBottomRow;

    GetViewLimits(pItem, GetObjectSpot(), nLeftColumn, nRightColumn, nTopRow, nBottomRow);
    
    UINT nRow, nColumn;
    
    if (GetLayoutOrder() == LayoutRows)
    {
        // Layout in rows.
        
        for (nRow = nTopRow; TRUE; nRow++)
            for (nColumn = nLeftColumn; nColumn <= nRightColumn; nColumn++)
            {
                if (!FitInRowView(pItem, GetObjectSpot(), nRow, nColumn)) continue;
                if (OverlapAnyItem(pItem, GetObjectSpot(), nRow, nColumn, TRUE)) continue;
                
                CRect rectBeforeView = m_rectView;

                pItem->SavePosition(nRow, nColumn, CSize(0,0));
                PositionItem(pItem);
                
                if ((m_AutoLayout == LayoutAfter) && (rectBeforeView != m_rectView))
                    LayoutAllItems();
                return;
            }
    }
    else
    {
        // Layout in columns.
        
        for (nColumn = nLeftColumn; TRUE; nColumn++)
            for (nRow = nTopRow; nRow <= nBottomRow; nRow++)
            {
                if (!FitInColumnView(pItem, GetObjectSpot(), nRow, nColumn)) continue;
                if (OverlapAnyItem(pItem, GetObjectSpot(), nRow, nColumn, TRUE)) continue;
                
                CRect rectBeforeView = m_rectView;

                pItem->SavePosition(nRow, nColumn, CSize(0,0));
                PositionItem(pItem);
                
                if ((m_AutoLayout == LayoutAfter) && (rectBeforeView != m_rectView))
                    LayoutAllItems();
                return;
            }
    }
}

//----------------------------------------
    
void CGoIconView::LayoutAllItems()   
{
    // Reposition all Items within the current View window in the order
    // in which they appear in the document.
    
    // Disable IconView updating and reset the virtual document.

    SuspendIconView();
    
    // Recreate viewable items if necessary.
    
    if (m_bSuspendedItemChange)
    {
        m_bSuspendedItemChange = FALSE;

        for (POSITION pos = GetFirstItemPos(); pos != NULL; )
        {        
            CGoItem* pItem = GetNextItem(pos);
            
            pItem->CreateViewableItem(this);
        }
    }
    
    // Start with no scroll bars.
    
    SetScrollBars(None);
    
    // Attempt a layout with no scroll bars.
    
    if (TrialLayoutAllItems(GetObjectSpot(), FALSE))
    {
        // If all items fit in the window, move all items to
        // their trial positions.
                             
        for (POSITION pos = GetFirstItemPos(); pos != NULL; )
        {
            CGoItem* pItem = (CGoItem*) GetNextItem(pos);

            pItem->SavePosition(pItem->GetTrialRow(), pItem->GetTrialColumn(), CSize(0,0));

            PositionItem(pItem);
        }   
    }
    else
    {    
        // Otherwise, one scroll bar must be added and
        // another (final) layout must be performed.

        if (GetLayoutOrder() == LayoutRows)
            SetScrollBars(Vertical);
        else
            SetScrollBars(Horizontal);

        ResetVirtualDocSize();

        TrialLayoutAllItems(GetObjectSpot(), TRUE);
    }

    // Refresh the window.
    
    RefreshIconView();
}

//------------------------------------------------------------------------------
// CGoIconView Overridables
//------------------------------------------------------------------------------

void CGoIconView::OnItemChange()
{
    // Ignore a change during view construction.
    
    if (!m_hWnd) return;
    
    // If layout changes are suspended, also delay item changes.
    
    if (m_AutoLayout == SuspendLayout)
    {
        m_bSuspendedItemChange = TRUE;
        return;
    }
    
    // Disable IconView updating and reset the virtual document.

    SuspendIconView();
    
    // Recreate the viewable form of each Item in this IconView
    // and reestablish the previous position of each Item.

    for (POSITION pos = GetFirstItemPos(); pos != NULL; )
    {        
        CGoItem* pItem = GetNextItem(pos);
        
        pItem->CreateViewableItem(this);
        PositionItem(pItem);
    }

    // Refresh the window.
    
    RefreshIconView();
}

//----------------------------------------

void CGoIconView::OnLayoutChange()
{
    // Ignore a change during view construction.
    
    if (!m_hWnd) return;
        
    // Perform automatic layout if appropriate.
    
    if (m_AutoLayout == LayoutAfter)
        LayoutAllItems();
}

//------------------------------------------------------------------------------
// CGoIconView Implementation
//------------------------------------------------------------------------------

//----------------------------------------
// Override parent class
//----------------------------------------

void CGoIconView::OnInitialUpdate()
{
    // Initialize the IconView.
    
    // Start by initializing the GridView.
    
    CGoGridView::OnInitialUpdate();
    
    // Initialize the IconView dimensions.

    ResetVirtualDocSize();
    SetScrollBars(None);
    
    // Populate only the first IconView on a specific document.
    //
    // Note: SetCurrentItemList must be called to populate subsequent IconViews.
    
    CGoDocument* pDoc = GetDocument();
    
    POSITION pos = pDoc->GetFirstViewPosition();
    ASSERT(pos != NULL);
    
    CGoView* pView = (CGoView*) pDoc->GetNextView(pos);
    ASSERT(pView->IsKindOf(RUNTIME_CLASS(CGoView)));
    
    if (pos == NULL)
    {
        // Start with a mimimum-sized document.
        
        GetDocument()->SetDocumentSize(CSize(0,0));
        
        // Populate the view (which will grow the document size).
        
        PopulateIconView();
    
        // Set the scroll bar sizes and state.
        
        SetScrollBars(AsNeeded);
    }
}

//----------------------------------------

void CGoIconView::OnUpdate(CView* pSender, LPARAM lHint, CObject* pHint)
{
    // Return immediately if Item updates are to be ignored.
    
    if (m_nSuspendUpdates) return;
    
    // Ignore any Item that is not in this IconView.
    
    switch (lHint) 
    {
        case Update_Delete:
            if (pHint->IsKindOf(RUNTIME_CLASS(CGoItem)))
            {
                CGoItem* pItem = (CGoItem*) pHint;
                if ((CGoIconView*) this != pItem->GetItemView()) return;
            }
            break;

        case Update_Object:
            if (pHint->IsKindOf(RUNTIME_CLASS(CGoItem)))
            {
                CGoItem* pItem = (CGoItem*) pHint;
                if ((CGoIconView*) this != pItem->GetItemView()) return;
                
                // Create a viewable form of a new/modified Item.
                
                if (!pItem->ViewableIsValid())
                {
                    pItem->CreateViewableItem(this);    // Will trigger a 2nd OnUpdate.
                    return;
                }
            }
            else if (pHint->IsKindOf(RUNTIME_CLASS(CGoObject)))
            {                                   
                CGoObject* pObj = (CGoObject*)pHint;
                CGoObject* pParent = pObj->GetParent();
                if (pParent && pParent->IsKindOf(RUNTIME_CLASS(CGoItem)))
                {
                    CGoItem* pItem = (CGoItem*) pParent;
                    if ((CGoIconView*) this != pItem->GetItemView()) return;
                }
            }
            break;
    }
    
    // Let parent class handle Item updating.
    
    CGoGridView::OnUpdate(pSender, lHint, pHint);
}

//----------------------------------------

void CGoIconView::OnSize(UINT nType, int cx, int cy)
{
    // Once the View has been fully initialized, give derived classes access
    // to changes in the View dimensions (except during scroll bar manipulation).

    if (m_bInitialized)
    {
        if (!m_bSettingScrollBars)
            DoSize(nType, cx, cy);
    }
    else
        CScrollView::OnSize(nType, cx, cy);
}

void CGoIconView::DoSize(UINT nType, int cx, int cy)
{
    // Bypass CGoView::SetScale (which doesn't understand IconView
    // virtual documents) and CScrollView::OnSize (which mucks with
    // scroll bars).
    
//    CGoGridView::DoSize(nType, cx, cy);

    // Either relayout all Items, or just update the scroll bars.
    ClearSelectionHandles();
    
    if (m_AutoLayout == LayoutAfter)
        LayoutAllItems();
    else
        SetScrollBars(AsNeeded);

    RestoreSelectionHandles();
}

//----------------------------------------

void CGoIconView::DoDrawDocumentObjects(CGoDocument* pDocument, CRect rectClip, CDC* pDrawDC)
{
    CGoItemList* pCurrentList = GetCurrentList();
    
    if (pCurrentList == NULL)
    {
        // Draw Objects at Document level.
        
        CGoGridView::DoDrawDocumentObjects(pDocument, rectClip, pDrawDC);
    }
    else
    {
        // Draw the Items in the current ItemList.
        
        for (POSITION pos = pCurrentList->GetFirstItemPos(); pos != NULL; )
        {
            CGoItem* pItem = (CGoItem*) pCurrentList->GetNextItem(pos);
            CRect rectNode = pItem->GetBoundingRect();
    
            // Skip an Item that does not intersect the View clipping rectangle.
            
            if (rectNode.top < rectClip.bottom) continue;
            if (rectNode.bottom > rectClip.top) continue;
            if (rectNode.left > rectClip.right) continue;
            if (rectNode.right < rectClip.left) continue;
            
            // Have the Item draw itself.
    
            pItem->DrawObject(pDrawDC);
        }
    }
}

//----------------------------------------

CGoObject* CGoIconView::DoPickInDocument(CClientDC* pDC, CPoint ptToCheckLP, BOOL bSelectableOnly)
{
    CGoItemList* pCurrentList = GetCurrentList();

    if (pCurrentList == NULL)
        return GetDocument()->PickInDocument(pDC, ptToCheckLP, TRUE);
    else
        return pCurrentList->PickInItemList(pDC, ptToCheckLP, TRUE);
}

/////////////////////////////////////////////////////////////////////////////
void CGoIconView::DoSelectionInBox (CRect* rect)                                              
{    
    // The default DoSelectionInBox only selects Objects at the Document level
    // (not those within Areas) and only if the are contained completely within 
    // the box. 

    for (POSITION pos = GetFirstItemPos(); pos != NULL; )
    {
        CGoObject* pObject = GetNextItem(pos);
        CRect rectNode = pObject->GetBoundingRect();
        // if rectangles do not touch, continue with next object
        
        if ((rectNode.top < rect->top) &&
            (rectNode.bottom > rect->bottom) &&
            (rectNode.left > rect->left) &&
            (rectNode.right < rect->right)) GetSelection()->ExtendSelection(pObject);
    }
       
}

//----------------------------------------

void CGoIconView::MoveSelection(CSize sizeOffset, CPoint pointLP, int nEvent)
{
    // Start with standard GridView object moving.

    CGoGridView::MoveSelection(sizeOffset, pointLP, nEvent);
    
    // Ignore all events except LeftButtonUp.
    
    if (nEvent != WM_LBUTTONUP) return;
    
    // Iterate over all Items that have been moved.
    
    for (POSITION posSelect = m_pSelection->GetFirstSelectedPos(); posSelect != NULL; )
    {
        CGoItem* pItem = (CGoItem*) m_pSelection->GetNextSelected(posSelect);
        
        // Ignore any GoObject that is not a GoItem.
        
        if (!pItem->IsKindOf(RUNTIME_CLASS(CGoItem))) continue;
        
        // Calculate the nearest grid position and the offset from that position.
        
        UINT    nRow, nColumn;
        CPoint  pointItemSpot = pItem->GetSpotLocation(GetObjectSpot());
        CPoint  pointGrid = CalcNearestGridPosition(pointItemSpot, nRow, nColumn);
        
        pItem->SavePosition(nRow, nColumn, CSize(pointItemSpot.x - pointGrid.x,
                                                 pointItemSpot.y - pointGrid.y));
        
        // Move the Item to its new position in the Document.
        
        RemoveItem(pItem);
        InsertItemByPosition(pItem);
    }
    
    // In automatic layout mode, relayout all Items to make room
    // for the Items that have just been moved.
    
    if (m_AutoLayout == LayoutAfter)
        LayoutAllItems();
}

//----------------------------------------

void CGoIconView::HandleResizing(CClientDC* pDC, CPoint pPoint, int nEvent)
{
    // Arguments:
    //
    //      nEvent: WM_LBUTTONDOWN, WM_LBUTTONUP or WM_MOUSEMOVE
    
    // Start with standard GridView resizing.
     
    CGoGridView::HandleResizing(pDC, pPoint, nEvent);
    
    // If automatic layout mode is active, relayout all Items because
    // resizing one or more Items may impact an optimal layout.
    
    if (m_AutoLayout == LayoutAfter)
        LayoutAllItems();
}

//----------------------------------------

void CGoIconView::OnGridChange(GridChange nHint)
{
    // Ignore a change during view construction.
    
    if (!m_hWnd) return;
    
    // Dispatch on the type of grid change.

    switch (nHint)
    {
        case ChangeDimensions:
        case ChangeSpot:

            // Layout all Items if requested.
            
            OnLayoutChange();

            break;

        case ChangeStyle:
        case ChangeSnap:
        
            // Let CGoGridView handle other changes.
            
            CGoGridView::OnGridChange(nHint);
            break;
    }
}

//----------------------------------------
// Helper functions
//----------------------------------------

void CGoIconView::SaveIconViewSize()
{
    // Save the current IconView dimensions.
    
    GetClientRectLPZero(&m_rectView);
}

//----------------------------------------

void CGoIconView::ResetVirtualDocSize()
{
    m_sizeVirtualDoc = CSize(0,0);
}

//----------------------------------------

BOOL CGoIconView::MaximizeVirtualDocSize(CRect rectNewItem)
{
    // Record the maximum size of this IconView's virtual "document".
    
    BOOL bGrow = FALSE;

    if (rectNewItem.right > m_sizeVirtualDoc.cx)
    {
        m_sizeVirtualDoc.cx = rectNewItem.right;
        bGrow = TRUE;
    }
    if (-rectNewItem.bottom > m_sizeVirtualDoc.cy)
    {
        m_sizeVirtualDoc.cy = -rectNewItem.bottom;
        bGrow = TRUE;
    }
    
    // Indicate whether the virtual document has grown.

    return bGrow;
}

//----------------------------------------

BOOL CGoIconView::MaximizeActualDocSize()
{
    // Ensure that the real document is large enough for this virtual document.

    CSize sizeDoc = GetDocument()->GetDocumentSize();
        
    GetDocument()->SetDocumentSize(CSize(__max(sizeDoc.cx,m_sizeVirtualDoc.cx),
                                         __max(sizeDoc.cy,m_sizeVirtualDoc.cy)));

    return (sizeDoc == GetDocument()->GetDocumentSize());
}

//----------------------------------------

void CGoIconView::SetScrollBars(ScrollBars bars)
{

    // Indicate that scroll bars are being set.
        
    ASSERT(!m_bSettingScrollBars);
    m_bSettingScrollBars = TRUE;
        
    switch (bars)
    {
        case None:
            EnableScrollBarCtrl(SB_HORZ, FALSE);
            EnableScrollBarCtrl(SB_VERT, FALSE);
            SaveIconViewSize();
            break;

        case Horizontal:
            EnableScrollBarCtrl(SB_HORZ, TRUE);
            SaveIconViewSize();
            break;

        case Vertical:
            EnableScrollBarCtrl(SB_VERT, TRUE);
            SaveIconViewSize();
            break;

        case Both:
            EnableScrollBarCtrl(SB_HORZ, TRUE);
            EnableScrollBarCtrl(SB_VERT, TRUE);
            SaveIconViewSize();
            break;

        case AsNeeded:

            // Return immediately if Item updates are to be ignored.
    
            if (!m_nSuspendUpdates)
            {
                // Temporarily turn off both scroll bars
                // to determine the maximum size of the view.
            
                EnableScrollBarCtrl(SB_HORZ, FALSE);
                EnableScrollBarCtrl(SB_VERT, FALSE);
                SaveIconViewSize();
            
                // Compare the sizes of the view and virtual document to determine which
                // scroll bars are needed.
                //
                // Note:  The size of the view must be recalculated each time a scroll bar
                // is enabled because the scroll bar takes away view space.
        
                if (m_sizeVirtualDoc.cx > m_rectView.right)
                {
                    EnableScrollBarCtrl(SB_HORZ, TRUE);
                    SaveIconViewSize();
                    
                    if (m_sizeVirtualDoc.cy > -m_rectView.bottom)
                    {
                        EnableScrollBarCtrl(SB_VERT, TRUE);
                        SaveIconViewSize();
                    }
                }
                else
                {
                    if (m_sizeVirtualDoc.cy > -m_rectView.bottom)
                    {
                        EnableScrollBarCtrl(SB_VERT, TRUE);
                        SaveIconViewSize();
                    
                        if (m_sizeVirtualDoc.cx > m_rectView.right)
                        {
                            EnableScrollBarCtrl(SB_HORZ, TRUE);
                            SaveIconViewSize();
                        }
                    }
                    else                         
                    {
                        // If no scroll bars, then ensure that the view
                        // is properly positioned
                        ScrollToPosition(CPoint(0,0));
                    }
                }
        
                // Set the "line" (arrow) size to the grid size and
                // set the "page" (slider) size to an integral number of "lines".
            
                int nGridWidth = GetGridWidth();
                int nGridHeight = GetGridHeight();
                int nPageWidth = (m_rectView.right / nGridWidth) * nGridWidth;
                int nPageHeight = (-m_rectView.bottom / nGridHeight) * nGridHeight;
                
                if (!nPageWidth) nPageWidth = m_rectView.right;
                if (!nPageHeight) nPageHeight = -m_rectView.bottom;
            
                // Ensure that the scroll size is at least as big as the view size
                // so that OLE drag-n-drop can drop in "white" space.
                
                CSize sizeScroll = m_sizeVirtualDoc;
            
                if (sizeScroll.cx < m_rectView.right)
                    sizeScroll.cx = m_rectView.right;
                if (sizeScroll.cy < -m_rectView.bottom)
                    sizeScroll.cy = -m_rectView.bottom;
                
                // Now set the scroll sizes.
                {
                    CSize scrollext = sizeScroll;
	                CSize pageunit(nPageWidth, nPageHeight);
                    CSize gridunit(nGridWidth, nGridHeight);
                    CClientDC dc(this);
                    OnPrepareDC(&dc);
                    dc.LPtoDP(&scrollext);  // convert logical point to device point
                    dc.LPtoDP(&pageunit);
                    dc.LPtoDP(&gridunit);
                    SetScrollSizes(MM_TEXT, scrollext, pageunit, gridunit);
                }
        
                // SetScrollSizes has the side effect of turning on both scroll bars.
                // So we must work around this "feature".
            
                if (m_sizeVirtualDoc.cx <= m_rectView.right)
                    EnableScrollBarCtrl(SB_HORZ, FALSE);
        
                if (m_sizeVirtualDoc.cy <= -m_rectView.bottom)
                    EnableScrollBarCtrl(SB_VERT, FALSE);
            }
            break;
    }

    // Scroll bars have been set.
    
    m_bSettingScrollBars = FALSE;
}

//----------------------------------------

void CGoIconView::ClearIconView()
{
    for (POSITION pos = GetFirstItemPos(); pos != NULL; )
    {        
        CGoItem* pItem = GetNextItem(pos);
        
        // Remove the viewable form of each Item from this IconView.
    
        pItem->DeleteViewableItem();
    }
}

//----------------------------------------

void CGoIconView::PopulateIconView()
{
    // Disable IconView updating and reset the virtual document.

    SuspendIconView();
    
    // Loop thru all Items in this IconView.

    BOOL bLayoutNeeded = TRUE;
    int nItems = 0;

    for (POSITION pos = GetFirstItemPos(); pos != NULL; nItems++)
    {        
        CGoItem* pItem = GetNextItem(pos);
        
        // Create the viewable form of each Item in this IconView.
    
        pItem->CreateViewableItem(this);
        
        // Position the Item to its previous location within the IconView.
        
        if (pItem->GetRow() >= 0)
        {
            ASSERT(pItem->GetColumn() >= 0);
            
            PositionItem(pItem);
            
            bLayoutNeeded = FALSE;
        }
        else
        {
            ASSERT(pItem->GetColumn() < 0);

            // Verify that there is not a mixture of positioned
            // and unpositioned items.
            
            ASSERT(bLayoutNeeded == TRUE);
            
            bLayoutNeeded = TRUE;
            
            pItem->SetPositioned(FALSE);
        }    
    }
    
    // Layout the Items if they have not been previously positioned.
    
    if (bLayoutNeeded && nItems)
        LayoutAllItems();
    
    // Refresh the IconView.
    
    RefreshIconView();    
}

//----------------------------------------

BOOL CGoIconView::TrialLayoutAllItems(CGoObject::SpotNumber nItemSpot, BOOL bFinalLayout)
{
    // Reset all Items to an "unpositioned" state.
    
    POSITION pos;
    
    for (pos = GetFirstItemPos(); pos != NULL; )
    {
        CGoItem* pItem = GetNextItem(pos);
        
        pItem->SetPositioned(FALSE);
    }
    
    // Start at the origin of the grid.
    
    UINT nRow = 0;
    UINT nColumn = 0;
    
    for (pos = GetFirstItemPos(); pos != NULL; )
    {
        // Position one Item at a time.
        
        CGoItem* pItem = GetNextItem(pos);
        
        // Get the minimum and maximum rows and columns for the current View.
    
        UINT nLeftColumn, nRightColumn, nTopRow, nBottomRow;

        GetViewLimits(pItem, nItemSpot, nLeftColumn, nRightColumn, nTopRow, nBottomRow);

        nRow = __max(nRow, nTopRow);
        nColumn = __max(nColumn, nLeftColumn);
    
        if (GetLayoutOrder() == LayoutRows)
        {
            // Layout in rows.
            
            for (; TRUE; nColumn++)
            {
                if (nColumn > nRightColumn)
                {
                    nRow++;
                    nColumn = nLeftColumn;
                }

                if ((FitInRowView(pItem, nItemSpot, nRow, nColumn)) &&
                    (!OverlapAnyItem(pItem, nItemSpot, nRow, nColumn, bFinalLayout)))
                    break;
            }
            
            if (!TrialPositionItem(pItem, nRow, nColumn, bFinalLayout))
                return FALSE;    

            nColumn++;
        }
        else
        {
            // Layout in columns.
            
            for (; TRUE; nRow++)
            {
                if (nRow > nBottomRow)
                {
                    nRow = nTopRow;
                    nColumn++;
                }

                if ((FitInColumnView(pItem, nItemSpot, nRow, nColumn)) &&
                    (!OverlapAnyItem(pItem, nItemSpot, nRow, nColumn, bFinalLayout)))
                    break;
            }
                
            if (!TrialPositionItem(pItem, nRow, nColumn, bFinalLayout))
                return FALSE;    

            nRow++;
        }
    }
    
    // Indicate that a complete layout has been performed.
    
    return TRUE;
}

//----------------------------------------

BOOL CGoIconView::TrialPositionItem(CGoItem* pItem, int nRow, int nColumn, BOOL bFinalLayout)
{
    if (bFinalLayout)
    {
        pItem->SavePosition(nRow, nColumn, CSize(0,0));
        PositionItem(pItem);
        return TRUE;
    }
    else
    {
        CRect rectNewItem;
        
        GetItemNewRect(pItem, GetObjectSpot(), nRow, nColumn, &rectNewItem);

        pItem->SetTrialPosition(nRow, nColumn);
        pItem->SetPositioned(TRUE);
        
        MaximizeVirtualDocSize(rectNewItem);
        
        if ((m_sizeVirtualDoc.cx > m_rectView.right) ||
            (m_sizeVirtualDoc.cy > -m_rectView.bottom))
            return FALSE;
        else
            return TRUE;
    }
}

//----------------------------------------

void CGoIconView::GetItemNewRect(CGoItem* pItem, CGoObject::SpotNumber nItemSpot,
                                 UINT nRow, UINT nColumn, CRect* pNewRect)
{
    // Determine the bounding rectangle of an Item being moved to a new grid position.

    CRect   rectCurrent = pItem->GetBoundingRect();
    CPoint  pointItem = pItem->GetSpotLocation(nItemSpot);
    CPoint  pointGrid = GetGridLocation(nRow, nColumn);
    
    pNewRect->left = rectCurrent.left + (pointGrid.x - pointItem.x);
    pNewRect->right = rectCurrent.right + (pointGrid.x - pointItem.x);
    pNewRect->top = rectCurrent.top + (pointGrid.y - pointItem.y);
    pNewRect->bottom = rectCurrent.bottom + (pointGrid.y - pointItem.y);
}

//----------------------------------------

void CGoIconView::GetViewLimits(CGoItem* pItem, CGoObject::SpotNumber nItemSpot,
                                UINT& rLeftColumn, UINT& rRightColumn, 
                                UINT& rTopRow, UINT& rBottomRow)
{
    UINT    nRow = 0;
    UINT    nColumn = 0;
    CRect   rectItem;
    
    // Find the first column that is not clipped on the left.
    
    UINT nPrevClip = 0xffff;
    
    for (nColumn = 0; TRUE; nColumn++)
    {
        GetItemNewRect(pItem, nItemSpot, 0, nColumn, &rectItem);
        
        // Calculate the total width clipped on the right and left.
        
        UINT nThisClip = 0;
        
        if (rectItem.left < 0) nThisClip = -rectItem.left;
        if (rectItem.right > m_rectView.right) nThisClip += rectItem.right - m_rectView.right;
        
        // Pick the column with the smallest clipped width.
        
        if (nThisClip < nPrevClip)
        {
            rLeftColumn = nColumn;
            rRightColumn = nColumn;
            nPrevClip = nThisClip;
        }
        
        // Exit the loop when the left edge of the Item
        // is not clipped by the left edge of the View.
        
        if (rectItem.left >= 0) break;
        
        // Allow for a very narrow View (i.e., clipped on both the left and right).
        
        //~~if ((rectItem.left < 0) && (rectItem.right >= m_rectView.right)) break;
    }
    
    // Find the rightmost column that is not clipped.
    
    for (; TRUE; nColumn++)
    {
        GetItemNewRect(pItem, nItemSpot, 0, nColumn, &rectItem);
        
        if (rectItem.right >= m_rectView.right) break;
        
        rRightColumn = nColumn;
    }
    
    CRect rectItemEven, rectItemOdd;    // Odd columns may be skewed.
    
    // Find the topmost row that is not clipped.
    
    for (nRow = 0; TRUE; nRow++)
    {
        GetItemNewRect(pItem, nItemSpot, nRow, 0, &rectItemEven);
        GetItemNewRect(pItem, nItemSpot, nRow, 1, &rectItemOdd);
        
        rTopRow = nRow;
        rBottomRow = nRow;
        
        if (rectItemEven.top <= 0) break;
        if (rectItemOdd.top <= 0) break;
        
        // Allow for a very short View (i.e., clipped on both the top and bottom).

        if ((rectItemEven.top > 0) && (rectItemOdd.bottom <= m_rectView.bottom)) break;
        if ((rectItemOdd.top > 0) && (rectItemEven.bottom <= m_rectView.bottom)) break;
    }
    
    // Find the bottommost Row that is not clipped.
    
    for (; TRUE; nRow++)
    {
        GetItemNewRect(pItem, nItemSpot, nRow, 0, &rectItemEven);
        GetItemNewRect(pItem, nItemSpot, nRow, 1, &rectItemOdd);
        
        if ((rectItemEven.bottom <= m_rectView.bottom) &&
                (rectItemOdd.bottom <= m_rectView.bottom)) break;
        
        rBottomRow = nRow;
    }
}

//----------------------------------------

BOOL CGoIconView::FitInRowView(CGoItem* pItem, CGoObject::SpotNumber nItemSpot,
                               UINT nRow, UINT nColumn)
{
    // Determines whether the Item will fit in a column View.

    CRect rectItem;
    
    GetItemNewRect(pItem, nItemSpot, nRow, nColumn, &rectItem);
    
    // Return TRUE if the top of the Item is below the top of the View,
    // including off the bottom of the View.
    
    if (rectItem.top <= 0) return TRUE;
    
    // Return TRUE if an Item is clipped on both the top and bottom
    // (i.e., the View is shorter than the height of the Item).
    
    if ((rectItem.top > 0) && (rectItem.bottom < m_rectView.bottom)) return TRUE;
    
    // Otherwise, return FALSE.
    
    return FALSE;
}

BOOL CGoIconView::FitInColumnView(CGoItem* pItem, CGoObject::SpotNumber nItemSpot,
                                  UINT nRow, UINT nColumn)
{
    // Determines whether the Item will fit in a column View.

    CRect rectItem;
    
    GetItemNewRect(pItem, nItemSpot, nRow, nColumn, &rectItem);
    
    // Return TRUE if neither the top nor bottom is clipped.
    
    if ((rectItem.top <= 0) && (rectItem.bottom >= m_rectView.bottom)) return TRUE;
    
    // Return TRUE if an Item is clipped on both the top and bottom
    // (i.e., the View is shorter than the height of the Item).
    
    if ((rectItem.top > 0) && (rectItem.bottom < m_rectView.bottom)) return TRUE;
    
    // Return TRUE if an Item in the topmost row is clipped on the bottom.
    
    if ((rectItem.top <= 0) && ((rectItem.top + GetGridHeight()) > 0) 
            && (rectItem.bottom < m_rectView.bottom)) return TRUE;
    
    // Otherwise, return FALSE.
    
    return FALSE;
}

//----------------------------------------

BOOL CGoIconView::OverlapAnyItem(CGoItem* pNewItem, CGoObject::SpotNumber nItemSpot,
                                 UINT nRow, UINT nColumn, BOOL bFinalLayout)
{
    // Get the bounding rectangle of the Item at a specific grid location.

    CRect rectNewItem;
    
    GetItemNewRect(pNewItem, nItemSpot, nRow, nColumn, &rectNewItem);
    
    // Calculate the corresponding Icon and Label bounding rectangles.
    
    CSize offset;

    offset.cx = rectNewItem.left - pNewItem->GetBoundingRect().left;
    offset.cy = rectNewItem.top - pNewItem->GetBoundingRect().top;
        
    CRect rectNewIcon = pNewItem->GetIcon()->GetBoundingRect();
        
    rectNewIcon.left += offset.cx;
    rectNewIcon.right += offset.cx;
    rectNewIcon.top += offset.cy;
    rectNewIcon.bottom += offset.cy;
        
    CRect rectNewLabel = pNewItem->GetLabel()->GetBoundingRect();
        
    rectNewLabel.left += offset.cx;
    rectNewLabel.right += offset.cx;
    rectNewLabel.top += offset.cy;
    rectNewLabel.bottom += offset.cy;
    
    // See if the new Item would overlap any existing Item.

    for (POSITION pos = GetFirstItemPos(); pos != NULL; )
    {
        CGoItem* pExistingItem = GetNextItem(pos);
        
        // Skip comparing an Item to itself.
        
        if (pNewItem == pExistingItem) continue;
        
        // Skip remaining Items upon reaching an Item that has not been positioned.
        
        if (!pExistingItem->IsPositioned()) break;
        
        // Determine the bounding rectangles of the existing Item.

        CRect rectExistingItem;

        if (bFinalLayout)
            rectExistingItem = pExistingItem->GetBoundingRect();
        else
            GetItemNewRect(pExistingItem, nItemSpot,
                           pExistingItem->GetTrialRow(),
                           pExistingItem->GetTrialColumn(),
                           &rectExistingItem);
        
        // Skip an existing Item whose bounding rectangle does not overlap the new Item.

        if (!OverlapRect(rectNewItem, rectExistingItem)) continue;
        
        // If the Items do not include both an Icon and a Label,
        // the Item bounding rectangle test is sufficient.
            
        if (!(GetViewIcon() && GetViewLabel())) return TRUE;
            
        // Test for any Icon or Label overlap.
            
        CRect rectExistingIcon = pExistingItem->GetIcon()->GetBoundingRect();
        CRect rectExistingLabel = pExistingItem->GetLabel()->GetBoundingRect();
        
        if (!bFinalLayout)
        {    
            CSize offset;
        
            offset.cx = rectExistingItem.left - pExistingItem->GetBoundingRect().left;
            offset.cy = rectExistingItem.top - pExistingItem->GetBoundingRect().top;
                
            rectExistingIcon.left += offset.cx;
            rectExistingIcon.right += offset.cx;
            rectExistingIcon.top += offset.cy;
            rectExistingIcon.bottom += offset.cy;
                
            rectExistingLabel.left += offset.cx;
            rectExistingLabel.right += offset.cx;
            rectExistingLabel.top += offset.cy;
            rectExistingLabel.bottom += offset.cy;
        }

        if (OverlapRect(rectNewIcon, rectExistingIcon)) return TRUE;
        if (OverlapRect(rectNewIcon, rectExistingLabel)) return TRUE;
        if (OverlapRect(rectNewLabel, rectExistingLabel)) return TRUE;
        if (OverlapRect(rectNewLabel, rectExistingIcon)) return TRUE;
    }
    
    return FALSE;
}

BOOL CGoIconView::OverlapRect(CRect rect1, CRect rect2)
{
    if (rect1.right < rect2.left) return FALSE;
    if (rect1.left > rect2.right) return FALSE;
    if (rect1.top < rect2.bottom) return FALSE;
    if (rect1.bottom > rect2.top) return FALSE;
    
    return TRUE;
}

//------------------------------------------------------------------------------
// CGoIconView message handlers
//------------------------------------------------------------------------------
