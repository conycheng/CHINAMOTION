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

// goitem.h : interface of the CGoItem class

#ifndef _GOITEM_H_
#define _GOITEM_H_

#include "godll.h"
#include "goarea.h"

// Forward Declarations

class CGoIconView;
class CGoObject;
class CGoItemList;
class CGoText;

//------------------------------------------------------------------------------

class CLASS_DECL_GODLL CGoItem : public CGoArea
{
    DECLARE_DYNCREATE(CGoItem)

friend class CGoItemList;    // avoid VC++ compiler bug - CGoItemList is derived from CGoItem
friend class CGoIconView;

// Constructors

public:
    CGoItem();
    CGoItem(CGoObject* pIcon, CGoText* pLabel);
    virtual ~CGoItem();

// Attributes

public:
    CGoItemList* GetParentList() const {return m_pParentList;}

    CGoIconView* GetItemView();

    void        SetIcon(CGoObject* pIcon);
    CGoObject*  GetIcon() const {return m_pIcon;}

    void        SetLabel(CGoText* pLabel);
    CGoText*    GetLabel() const {return m_pLabel;}
    
    virtual void    SavePosition(int nRow, int nColumn, CSize sizeOffset);
    virtual int     GetRow() const;    
    virtual int     GetColumn() const;
    virtual CSize   GetOffset() const;

// Operations

public:
    // CreateViewableItem - Combine Icon and Label into a viewable Item.

    virtual void    CreateViewableItem(CGoIconView* pIconView); 
    virtual void    CreateViewableItem(BOOL bViewIcon, CSize sizeIcon,
                        SpotNumber nIconSpot, BOOL bViewLabel, CSize sizeLabel,
                        SpotNumber nLabelSpot, CSize sizeLabelOffset);

    // DeleteViewableItem - Empty the Item's Area.

    virtual void    DeleteViewableItem();
    
    // OpenItem - Open an Item.

    BOOL    OpenItem();

// Overridables

protected:
    virtual void    OnLabelChange();    // Called after Label changed by the user.
    virtual BOOL    DoOpenItem();       // Item open routine simply beeps.

// Implementation

private:
    CGoItemList* m_pParentList;     // ItemList that contains this Item

    CGoObject*  m_pIcon;            // large Icon (e.g., metafile, area)

    CGoText*    m_pLabel;           // Label of the Item
    
    BOOL        m_bViewable;        // TRUE = viewable Area is valid
    BOOL        m_bIsPositioned;    // TRUE = item has been positioned
    
    int         m_iTrialRow;        // Trail row position
    int         m_iTrialColumn;     // Trial column position

protected:    
    BOOL    ViewableIsValid() const;
    void    SetPositioned(BOOL bFlag);
    BOOL    IsPositioned() const;

    void    SetTrialPosition(int nRow, int nColumn);
    int     GetTrialRow() const;    
    int     GetTrialColumn() const;

    // Override parent class behavior

public:
    virtual void SetDocument(CGoDocument* pDocument); 
    virtual BOOL DoLButtonDblClk(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView);

    // Helper functions

private:
    void Init();

public:
    virtual void Serialize(CArchive& ar);
};

#endif // _GOITEM_H_
