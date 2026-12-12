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

// goitem.cpp : implementation of the CGoItem class 

#include "gostdafx.h"
#include "goimpl.h"
#include "goitem.h"  
#include "golist.h"  
#include "gometa.h"  
#include "gotext.h"  
#include "goiconvw.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

//------------------------------------------------------------------------------
// CGoItem
//------------------------------------------------------------------------------

IMPLEMENT_DYNCREATE(CGoItem, CGoArea)

//------------------------------------------------------------------------------
// CGoItem construction/destruction
//------------------------------------------------------------------------------

CGoItem::CGoItem() : CGoArea()
{
    Init();
}

CGoItem::CGoItem(CGoObject* pIcon, CGoText* pLabel) : CGoArea()
{
    if (pIcon) ASSERT_VALID(pIcon);
    if (pLabel) ASSERT_VALID(pLabel);

    Init();

    m_pIcon = pIcon;
    m_pLabel = pLabel;
}

void CGoItem::Init()
{
    // Override superclass defaults.
    
    SetSelectable(FALSE);
    SetResizable(FALSE);
    
    // Set CGoItem defaults.

    m_pParentList = NULL;
    m_pIcon = NULL;
    m_pLabel = NULL;
    m_bViewable = FALSE;
    m_bIsPositioned = FALSE;
}

CGoItem::~CGoItem()
{
    // Remove viewable portion of this Item.
    
    DeleteViewableItem();
    
    // Delete the Icon and Label objects.
    
    delete m_pIcon;
    m_pIcon = NULL;

    delete m_pLabel;
    m_pLabel = NULL;

    // Remove the Item from its parent ItemList, if any.
    //
    // Note:  The Area destructor will remove an Item at Document level.
    
    if (m_pParentList) m_pParentList->RemoveItem(this);
}

//------------------------------------------------------------------------------
// CGoItem Attribute functions
//------------------------------------------------------------------------------

CGoIconView* CGoItem::GetItemView()
{
    CGoItemList* pParentList = GetParentList();
    
    // If this Item is part of an ItemList, return the ItemList's view.

    if (pParentList != NULL)
    {
        return pParentList->GetListView();
    }
    
    // Otherwise, search the Document's list of Views for one that
    // does not point at an ItemList.

    else
    {
        CGoDocument* pDocument = GetDocument();

        for (POSITION pos = pDocument->GetFirstViewPosition(); pos != NULL; )
        {
            CGoIconView* pIconView = (CGoIconView*) pDocument->GetNextView( pos );
            
            ASSERT(pIconView->IsKindOf(RUNTIME_CLASS(CGoIconView)));
            
            if (pIconView->GetCurrentList() == NULL) return pIconView;
        }
        
        // Return NULL if all Views have an ItemList pointer.
        
        return NULL;
    }
}

//----------------------------------------

void CGoItem::SetIcon(CGoObject* pIcon)
{
    ASSERT_VALID(pIcon);
    
    delete m_pIcon;

    m_pIcon = pIcon;
    
    if (pIcon != NULL) pIcon->SetDocument(GetDocument());
    
    m_bViewable = FALSE;
    
    CGoIconView* pIconView = GetItemView();
    
    if (pIconView) CreateViewableItem(pIconView);
}

//----------------------------------------

void CGoItem::SetLabel(CGoText* pLabel)
{
    ASSERT_VALID(pLabel);
    
    delete m_pLabel;

    m_pLabel = pLabel;
    
    if (pLabel != NULL) pLabel->SetDocument(GetDocument());
    
    m_bViewable = FALSE;
    
    CGoIconView* pIconView = GetItemView();
    
    if (pIconView) CreateViewableItem(pIconView);
    
    OnLabelChange();
}

//----------------------------------------

// Note:  The following four dummy functions cannot be declared pure virtual
// because that precludes IMPLEMENT_* which is required for RUNTIME_CLASS
// access to the CGoItem class.

void CGoItem::SavePosition(int nRow, int nColumn, CSize sizeOffset)
{
    TRACE0("CGoItem::SavePosition must be overridden by a derived class.");
    return;
}

int CGoItem::GetRow() const
{
    TRACE0("CGoItem::GetRow must be overridden by a derived class.");
    return -1;
}

int CGoItem::GetColumn() const
{
    TRACE0("CGoItem::GetColumn must be overridden by a derived class.");
    return -1;
}

CSize CGoItem::GetOffset() const
{
    TRACE0("CGoItem::GetOffset must be overridden by a derived class.");
    return CSize(0,0);
}

//------------------------------------------------------------------------------
// CGoItem Operations
//------------------------------------------------------------------------------

void CGoItem::CreateViewableItem(CGoIconView* pIconView)
{
    ASSERT(pIconView->IsKindOf(RUNTIME_CLASS(CGoIconView)));
    
    // Create a Viewable form of the Item.

    CreateViewableItem(pIconView->GetViewIcon(), pIconView->GetIconSize(), pIconView->GetIconSpot(),
                        pIconView->GetViewLabel(), pIconView->GetLabelSize(), pIconView->GetLabelSpot(),
                        pIconView->GetLabelOffset());

    // Position the Item within its IconView.
    
    if (IsPositioned())
        pIconView->PositionItem(this);
    else
        pIconView->LayoutItem(this);
}

//----------------------------------------
 
void CGoItem::CreateViewableItem(BOOL bViewIcon, CSize sizeIcon, SpotNumber nIconSpot,
                                 BOOL bViewLabel, CSize sizeLabel, SpotNumber nLabelSpot,
                                 CSize sizeLabelOffset)
{
    // Discard an existing Viewable Item (i.e., the Area portion of the Item).
    
    DeleteViewableItem();
    
    // Create a Viewable Item from its Icon and Label.
    
    if (bViewIcon) 
    {
        ASSERT(m_pIcon);

        // Maintain the Icon's aspect ratio.
    
        CSize sizeCurrent = m_pIcon->GetSize();
        CSize sizeNew = sizeIcon;
        float fWidthToHeight = (float) sizeCurrent.cx / (float) sizeCurrent.cy;
            
        if (fWidthToHeight < 1.0)
            sizeNew.cx = (int) ((float) sizeNew.cx * fWidthToHeight);
        else
            sizeNew.cy = (int) ((float) sizeNew.cy / fWidthToHeight);

        m_pIcon->SetSize(sizeNew);

        AddChildAtHead(m_pIcon);
    }

    if (bViewLabel)
    {
        ASSERT(m_pLabel);

        m_pLabel->SetLineWidth(sizeLabel.cx);
        m_pLabel->SetLineHeight(sizeLabel.cy);
        
        switch (nLabelSpot)
        {
            case spotTopLeft:
            case spotLeftCenter:
            case spotBottomLeft:
                m_pLabel->SetAlignment(TextTopLeft);
                break;

            case spotTopCenter:
            case spotCenter:
            case spotBottomCenter:
                m_pLabel->SetAlignment(TextTopMiddle);
                break;

            default:
                m_pLabel->SetAlignment(TextTopRight);
        }

        AddChildAtHead((CGoObject*) m_pLabel);
    }

    if (bViewIcon && bViewLabel)
        m_pLabel->SetSpotLocationOffset(nLabelSpot, m_pIcon, nIconSpot,
                                       sizeLabelOffset.cx, sizeLabelOffset.cy);

    // Indicate that the viewable form of the Item is now valid.

    m_bViewable = TRUE;
}

//----------------------------------------
 
void CGoItem::DeleteViewableItem()
{
    // Discard the Viewable Item, retaining the component objects.
    
    m_oblistObjects.RemoveAll();
    
    // Indicate that the viewable form of the Item is no longer valid.

    m_bViewable = FALSE;

    SetBoundingRectForce(m_rectBounding.left, m_rectBounding.top, 
                         m_rectBounding.left + 1, m_rectBounding.top - 1);
}

//----------------------------------------

BOOL CGoItem::OpenItem()
{
    return DoOpenItem();
}

//------------------------------------------------------------------------------
// CGoItem Overridables
//------------------------------------------------------------------------------

void CGoItem::OnLabelChange()
{
    return;
}

//----------------------------------------

BOOL CGoItem::DoOpenItem()
{
    // Beep to indicate that the double-click has been ignored.

    MessageBeep(MB_ICONEXCLAMATION);
    
    return TRUE;
}

//------------------------------------------------------------------------------
// CGoItem Implementation
//------------------------------------------------------------------------------

BOOL CGoItem::ViewableIsValid() const
{
    return m_bViewable;
}

//----------------------------------------

void CGoItem::SetPositioned(BOOL bFlag)
{
    m_bIsPositioned = bFlag;
}

BOOL CGoItem::IsPositioned() const
{
    return m_bIsPositioned;
}

//----------------------------------------

void CGoItem::SetTrialPosition(int nRow, int nColumn)
{
    m_iTrialRow = nRow;
    m_iTrialColumn = nColumn;
}

int CGoItem::GetTrialRow() const
{
    return m_iTrialRow;
}

int CGoItem::GetTrialColumn() const
{
    return m_iTrialColumn;
}

//----------------------------------------

void CGoItem::SetDocument(CGoDocument* pDocument)
{
    // Objects may be added to an Item before the Item is added to the Document.
    // This override ensures that the document pointers in these objects are
    // valid.
    
    CGoArea::SetDocument(pDocument);    // Fill in the Item's document
    
    if (m_pIcon) m_pIcon->SetDocument(pDocument);
    if (m_pLabel) m_pLabel->SetDocument(pDocument);
}

//----------------------------------------

BOOL CGoItem::DoLButtonDblClk(UINT nFlags, CPoint pointDP, CPoint pointLP,
                                CClientDC* pDC, CGoView* pView)
{
    return DoOpenItem();
}

//----------------------------------------

void CGoItem::Serialize(CArchive& ar)
{
    // Serialize just the parent class (Area) attributes and
    // not its object list because this list is a volatile combination
    // of the Item's Label and Icon objects (which are serialized as
    // members of the Item class - see below).

    CGoArea::SerializeAttributes(ar);

    if (ar.IsStoring())
    {
        ar << m_pParentList;
        ar << m_pLabel;
        m_pLabel->Serialize(ar);
        ar << m_pIcon;
        m_pIcon->Serialize(ar);
    }
    else
    {
        ar >> m_pParentList;
        ar >> m_pLabel;
        m_pLabel->Serialize(ar);
        ar >> m_pIcon;
        m_pIcon->Serialize(ar);
    }                             
}
