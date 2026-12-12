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

// gocalout.h : interface of the CGoCalloutBalloon class

#ifndef _GOCALOUT_H_
#define _GOCALOUT_H_

#include "godll.h"
#include "goobject.h"
#include "goarea.h"
#include "gotext.h" 
#include "gopoly.h"
#include "goanchor.h"

// The CGoCallout class is a subclass of CGoArea that has a CGoCalloutText and 
// CGoCalloutBalloon pair of children that it manages.

// An optional CGoAnchor can be used to snap the anchor point of the Balloon
// to another object.


/////////////////////////////////////////////////////////////////////////////
// class CGoCallout
//

class CGoCalloutText;
class CGoCalloutBalloon;

enum GoCalloutStyle {GoCalloutRect, GoCalloutFold, GoCalloutEnumMax};

class CLASS_DECL_GODLL CGoCallout : public CGoArea
{
    DECLARE_SERIAL_EXTDLL(CGoCallout)
public:
    CGoCallout();
    CGoCallout(CGoCalloutText* pText, CGoAnchor* pAnchor, GoCalloutStyle nStyle);
    virtual ~CGoCallout();
    
    virtual void GeometryChange(CRect* pRectPrevious);      // Object has been moved/resized event
    void DeleteChildren(CGoObject* pObjectButNot);
    void HideBalloons();
    void ShowBalloons();
    
    // Hooks for CGoAnchor
    
    virtual void AnchorDeleted(CGoAnchor* pAnchor);            // an anchor for this object deleted
    virtual void AnchorChange(CGoAnchor* pAnchor);            // an anchor for this object moved
    
protected:

// Attributes

    CGoCalloutText*     m_pText;
    CGoCalloutBalloon*  m_pBalloon;
    CGoCalloutBalloon*  m_pShadow;
    CGoAnchor*            m_pAnchor;
    BOOL                m_bDeleting;    
    
public:

// Implementation

    CGoCalloutBalloon*  GetBalloon() {return m_pBalloon;}
    CGoCalloutText*     GetText() {return m_pText;}  
    CGoCalloutBalloon*  GetShadow() {return m_pShadow;}
    CGoAnchor*            GetAnchor() {return m_pAnchor;}          
    void				LayoutBalloons();

protected:
    
// Operations
public:
        
// Helper functions
protected:
    
public:
    virtual void Serialize(CArchive& ar);
};

/////////////////////////////////////////////////////////////////////////////
// class CGoText
//

// This class is created so that we can have a hook to GeometryChange and update
// the size of the Balloon.  Perhaps we could have done this by hooking the
// Area's GeometryChangeChild, but this seems to be "safer" since the Area's
// Geometry management is already such a beast.

class CLASS_DECL_GODLL CGoCalloutText : public CGoText
{

    DECLARE_SERIAL_EXTDLL(CGoCalloutText)
public:
    CGoCalloutText();
    CGoCalloutText(CPoint location, CSize size, LPCTSTR pString, 
            LPCTSTR pFaceName = CGoText::DefaultFaceName,
            int nWeight = FW_NORMAL, BOOL bUnderline = FALSE, 
            BOOL bItalic = FALSE, int nAlignment = TextTopLeft, 
            BOOL bMultiLine = FALSE, BOOL bEditable = FALSE);
    virtual ~CGoCalloutText();
    
// Operations
public:

// overrides of CGoObject members

    virtual void GeometryChange(CRect* pRectPrevious);      // Object has been moved/resized event

// overrides of CGoText members

    virtual void DoStartEdit(CGoView* pView, CPoint ptCursorSP);
    virtual void DoEndEdit(CGoView* pView);
       
public:
    virtual void Serialize(CArchive& ar);
};

/////////////////////////////////////////////////////////////////////////////
// class CGoCalloutBalloon
//

class CLASS_DECL_GODLL CGoCalloutBalloon : public CGoPolygon
{
    DECLARE_SERIAL_EXTDLL(CGoCalloutBalloon)
public:
    CGoCalloutBalloon();
    CGoCalloutBalloon(CPoint location, CSize size, CPoint anchor, BOOL bShadow, GoCalloutStyle nStyle);
    virtual ~CGoCalloutBalloon();
    
protected:

// Attributes

    CPoint          m_ptLocation;
    CSize           m_size;
    GoCalloutStyle  m_nStyle;
    BOOL            m_bDoingGeometryChange;
    BOOL            m_bShadow;
    
public:

// Implementation

protected:
    
// Operations
public:
    virtual void GainedSelection(CGoSelection* pSelection);                                                          
    virtual BOOL HandleResizing(CClientDC* pDC, CGoView* pView, CRect* pRect, CPoint pPoint, 
        int nHandleHit, int nEvent, 
        int nMinWidth = MIN_OBJECT_ON_RESIZE, int nMinHeight = MIN_OBJECT_ON_RESIZE);  
    virtual void GeometryChange(CRect* pRectPrevious);      // called when object moved/resized

    void SetLocationAndSize (CPoint location, CSize size);
    void Layout();
        
// Helper functions
protected:
    int GetQuadrant();
    void MoveShadow ();
    
public:
    virtual void Serialize(CArchive& ar);
};

/////////////////////////////////////////////////////////////////////////// 

#endif //  _GOCALOUT_H_
