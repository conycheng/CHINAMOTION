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

// goiconvw.h : interface of the CGoIconView class

#ifndef _GOICONVW_H_
#define _GOICONVW_H_

#include "godll.h"
#include "gogridvw.h"

// Forward Declarations

class CGoItem;
class CGoItemList;
class CGoText;

// CGoIconView defaults

const BOOL      GoViewIcon = TRUE;
const BOOL      GoViewLabel = TRUE;
const CSize     GoIconSize = CSize(100,100);
const CSize     GoLabelSize = CSize(0,45);
const CGoObject::SpotNumber GoIconSpot = CGoObject::spotBottomCenter;
const CGoObject::SpotNumber GoLabelSpot = CGoObject::spotTopCenter;
const CSize     GoLabelOffset = CSize(0,-10);

//------------------------------------------------------------------------------

class CLASS_DECL_GODLL CGoIconView : public CGoGridView
{
    DECLARE_DYNCREATE(CGoIconView)

// Constructors

protected:
    CGoIconView();
    virtual ~CGoIconView();

// Attributes

public:

    // Item display attributes
    
    virtual void    SetCurrentList(CGoItemList* pList);
    virtual void    ReplaceCurrentList(CGoItemList* pList);
    virtual CGoItemList* GetCurrentList() const;

    void    SetViewIcon(BOOL bFlag);
    BOOL    GetViewIcon() const;
    
    void    SetIconSize(CSize size);
    CSize   GetIconSize() const;

    void    SetIconSpot(CGoObject::SpotNumber nSpot);
    CGoObject::SpotNumber GetIconSpot() const;

    void    SetViewLabel(BOOL bFlag);
    BOOL    GetViewLabel() const;
    
    void    SetLabelSize(CSize size);
    CSize   GetLabelSize() const;

    void    SetLabelSpot(CGoObject::SpotNumber nSpot);
    CGoObject::SpotNumber GetLabelSpot() const;

    void    SetLabelOffset(CSize sizeOffset);
    CSize   GetLabelOffset() const;

    // layout attributes

    enum AutoLayout {       // automatic item layout:
            NoLayout,       //    no automatic layout (default)
            LayoutAfter,    //    automatic layout after move (MB-up), delete or window resize
                            //       (a la Windows 3.1 Program Manager)
            SuspendLayout,  //    suspend automatic layout
            ResumeLayout }; //    resume layout mode (NoLayout or LayoutAfter)

    void        SetAutoLayout(AutoLayout layoutCode);
    AutoLayout  GetAutoLayout() const;
    int         GetSuspendLayout() const;

    enum LayoutOrder {      // layout order:
            LayoutRows,     //    fill rows & preserve window width (default)
            LayoutColumns };//    fill columns & preserve window height

    void        SetLayoutOrder(LayoutOrder layoutCode);
    LayoutOrder GetLayoutOrder() const;

// Operations

public:
    // Window operations

    // SetWindowTitle - Set the title of the IconView window.

    void SetWindowTitle(CGoText* pTitle);
    void SetWindowTitle(const CString& sTitle);
    
    // Suspend/RefreshIconView - Disable and enable IconView updating.

    void SuspendIconView();
    void RefreshIconView();
    int  GetSuspendIconView() const;

    // Item operations
    
    // AddItemAt* - Add an Item to the current ItemList or at Document level.

    POSITION AddItemAtHead(CGoItem* pItem); 
    POSITION AddItemAtTail(CGoItem* pItem);
    
    // InsertItem* - Insert an Item into the current ItemList or at Document level.

    POSITION InsertItemByPosition(CGoItem* pNewItem);
    POSITION InsertItemBefore(POSITION posCurrentItem, CGoItem* pNewItem);
    POSITION InsertItemAfter(POSITION posCurrentItem, CGoItem* pNewItem);

    // RemoveItem - Remove an Item from the current ItemList or at Document level.
    
    void RemoveItem(CGoItem* pItem);
    
    // Get*Item* - Iterate thru all Items in the IconView.

    POSITION GetFirstItemPos();
    CGoItem* GetNextItem(POSITION& pos);
    
    // layout operations

    void PositionItem(CGoItem* pItem);  // Place an Item at a specific grid location.
    void PositionAllItems();            // Place all Items at their defined grid locations.
    void LayoutItem(CGoItem* pItem);    // Place an item in an open grid location.    
    void LayoutAllItems();              // Place all items on the grid in document order.    

// Overridables
    
protected:
    virtual void OnItemChange();    // After a Item display attribute is changed, recreate the viewable form.
    virtual void OnLayoutChange();  // After a Layout attribute is changed, do auto layout.

// Implementation

private:

    // IconView attributes

    int         m_nSuspendUpdates;      // Non-zero means suspend all Item updates.

    // Item attributes
    
    CGoItemList* m_pCurrentList;        // ItemList being viewed (NULL = top-level Items)

    BOOL        m_bViewIcon;            // display Item Icons
    BOOL        m_bViewLabel;           // display Item Labels

    CSize       m_sizeIcon;             // Icon size
    CSize       m_sizeLabel;            // Label size

    CGoObject::SpotNumber m_nIconSpot;  // Icon positioning spot
    CGoObject::SpotNumber m_nLabelSpot; // Label positioning spot
    CSize       m_sizeLabelOffset;      // Icon to Label offset 

    // layout attributes

    AutoLayout  m_AutoLayout;           // automatic layout mode
    int         m_nSuspendLayout;       // Non-zero means suspend layout.
    AutoLayout  m_SuspendedLayout;      // suspended automatic layout mode
    BOOL        m_bSuspendedItemChange; // OnItemChange has been suspended
    LayoutOrder m_LayoutOrder;          // layout order
    
    CRect       m_rectView;             // IconView window size (logical units)
    CSize       m_sizeVirtualDoc;       // IconView virtual document size (logical units)

    BOOL        m_bSettingScrollBars;   // TRUE = scroll bars being set

    // Override parent class to ...

protected:
    virtual void OnInitialUpdate();     // initialize IconView
    virtual void OnUpdate(CView* pSender, LPARAM lHint = 0L, CObject* pHint = NULL);    // ignore some updates
    virtual void DoSize(UINT nType, int cx, int cy);    // auto layout
    virtual void DoDrawDocumentObjects(CGoDocument* pDocument, CRect rectClip, CDC* pDrawDC);
    virtual CGoObject* DoPickInDocument(CClientDC* pDC, CPoint ptToCheckLP, BOOL bSelectableOnly);
    virtual void DoSelectionInBox (CRect* rect);   
    virtual void MoveSelection(CSize sizeOffset, CPoint pointLP, int nEvent);   // save new position & auto layout
    virtual void HandleResizing(CClientDC*, CPoint pPoint, int nEvent);    // auto layout
    virtual void OnGridChange(GridChange nHint);    // auto layout or reposition all Items
    
    // Helper functions

    enum ScrollBars {       // Scroll bar indicator:
            None,           //    none
            Horizontal,     //    horizontal
            Vertical,       //    vertical
            Both,           //    both horizontal & vertical
            AsNeeded };     //    as needed by virtual document
    virtual void SetScrollBars(ScrollBars bars);

private:
    void SaveIconViewSize();

    void ResetVirtualDocSize();
    BOOL MaximizeVirtualDocSize(CRect rectNewItem);
    BOOL MaximizeActualDocSize();

    void ClearIconView();

    void PopulateIconView();

    BOOL TrialLayoutAllItems(CGoObject::SpotNumber nItemSpot, BOOL bFinalLayout);
    BOOL TrialPositionItem(CGoItem* pItem, int nRow, int nColumn, BOOL bFinalLayout);

    void GetItemNewRect(CGoItem* pItem, CGoObject::SpotNumber nItemSpot,
                        UINT nRow, UINT nColumn, CRect* pNewRect);    
    void GetViewLimits(CGoItem* pItem, CGoObject::SpotNumber nItemSpot,
                        UINT& rLeftColumn, UINT& rRightColumn, 
                        UINT& rTopRow, UINT& rBottomRow);
    BOOL FitInRowView(CGoItem* pItem, CGoObject::SpotNumber nItemSpot,
                        UINT nRow, UINT nColumn);
    BOOL FitInColumnView(CGoItem* pItem, CGoObject::SpotNumber nItemSpot,
                        UINT nRow, UINT nColumn);
    BOOL OverlapAnyItem(CGoItem* pItem, CGoObject::SpotNumber nItemSpot,
                        UINT nRow, UINT nColumn, BOOL bFinalLayout);
    BOOL OverlapRect(CRect rect1, CRect rect2);

// Message map functions

protected:
    afx_msg void OnSize(UINT nType, int cx, int cy);
    DECLARE_MESSAGE_MAP()
};

#endif // _GOICONVW_H_   
