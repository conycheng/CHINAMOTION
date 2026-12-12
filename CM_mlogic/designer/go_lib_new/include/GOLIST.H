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

// golist.h : interface of the CGoItemList class

#ifndef _GOLIST_H_
#define _GOLIST_H_

#include "godll.h"
#include "goitem.h" 

// CGoItemList defaults

const BOOL GoItemListExpanded = FALSE;

//------------------------------------------------------------------------------

class CLASS_DECL_GODLL CGoItemList : public CGoItem
{
    DECLARE_SERIAL_EXTDLL(CGoItemList)

// Constructors

public:
    CGoItemList();
    CGoItemList(CGoObject* pIcon, CGoText* pName);
    virtual ~CGoItemList();

// Attributes

public:
    void SetListView(CGoIconView* pView);
    CGoIconView* GetListView() const;

// Operations

public:
    // PickInItemList - Check for click within an Item in an ItemList.

    CGoObject* PickInItemList(CClientDC* pDC, CPoint ptToCheckLP, BOOL bSelectableOnly);
    
    // AddItemAt* - Add an Item to the ItemList.

    virtual POSITION AddItemAtHead(CGoItem* pItem); 
    virtual POSITION AddItemAtTail(CGoItem* pItem);
    
    // InsertItem* - Insert an Item into the ItemList.

    virtual POSITION InsertItemBefore(POSITION posCurrentItem, CGoItem* pNewItem);
    virtual POSITION InsertItemAfter(POSITION posCurrentItem, CGoItem* pNewItem);

    // RemoveItem - Remove an Item from the ItemList.
    
    virtual void RemoveItem(CGoItem* pItem);
    
    // Get*Item* - Iterate thru all Items in the ItemList.

    POSITION GetFirstItemPos() const {return m_oblistItems.GetHeadPosition();}
    CGoItem* GetNextItem(POSITION& pos) const {return (CGoItem*) m_oblistItems.GetNext(pos);}
    
    // Count - Number of items in the ItemList.
    
    virtual int Count() {return m_oblistItems.GetCount();}
    
// Overridables

protected:
    virtual BOOL DoOpenItem();      // Open an ItemList in a new IconView.

// Implementation

private:
    CGoIconView*    m_pListView;    // View displaying this ItemList
    
    CObList         m_oblistItems;  // list of child Items

    BOOL            m_bExpanded;    // TRUE = display child Items in a Tree View

    // Override parent class behavior

public:
    virtual void OnLabelChange();
    virtual BOOL DrawObject(CDC* pDC);
    virtual void SetDocument(CGoDocument* pDocument); 
    virtual BOOL DoLButtonDblClk(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView);

    // Helper functions

private:
    void Init();
    void AddItem(CGoItem* pNewItem);    // Common AddItem* processing.

public:
    virtual void Serialize(CArchive& ar);
};
   
#endif // _GOLIST_H_
