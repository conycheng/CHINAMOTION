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

// goarea.h : interface of the CGoArea class

#ifndef _GOAREA_H_
#define _GOAREA_H_

#include "godll.h"
#include "goobject.h"

/////////////////////////////////////////////////////////////////////////////
// class CGoArea

//:for grouping objects. The base object for "Nodes".
//Area in many ways acts like a Document, because objects can added or removed from it, and stacking order within the area can be changed. CGoArea can contain any object that is derived from CGoObject. Since CGoArea is itself derived from CGoObject, Areas can contain other Areas, to any depth of hierarchy.
//<p>See the User Guide for more.

class CLASS_DECL_GODLL CGoArea : public CGoObject
{
    DECLARE_SERIAL_EXTDLL(CGoArea)

friend class CGoDocument;       // So the document can walk the tree
friend class CGoItem;           // For Sanscript catalog
friend class CGoView;           // For View-based objects, like handles

public:
    CGoArea();
    //:Constructor
    virtual ~CGoArea();
    //:Destructor
    //When an Area is deleted, it deletes all of its children.
    virtual CGoObject* Copy() const;    
    //:create a copy of this

protected:
    virtual void GeometryChange(CRect* pRectPrevious);      
    //: Called when the object has been moved or resized.
    virtual void GeometryChangeChild(CGoObject* pChildObject); 
    //:Called when the bounding rectangle of one of the Area's children has changed.
    //!param: pChildObject - a pointer to the CGoObject that has changed.
    virtual void SetDocument(CGoDocument* pDocument); 
    //:Internal method, you shouldn't have to call this.

/* Attributes */

public:

/* Implementation  */

private:                  

    CObList m_oblistObjects;            // Public: So the document can walk the tree
    BOOL    m_bGrabChildSelection;  // Grab a selection passed on from Child if true
	BOOL	m_bShrinkToFitPending;

/* Operations */

public:
    virtual BOOL DrawObject(CDC* pDC); //:Internal method
    //Areas are responsible for calling DrawObject on all of their children.  If the area is set Invisible, none of its children are drawn.
    virtual CGoObject* PickInArea(CClientDC* pDC, CPoint ptToCheckLP, BOOL bSelectableOnly);
    //:Internal method. Called from the document and view's PickIn methods

    virtual void SetGrabChildSelection(BOOL bFlag) {m_bGrabChildSelection = bFlag;}
    //:Sets the GrabChildSelection attribute.
    //!param: bFlag - TRUE if the Area should be selected when a non-selectable child object is clicked on.
    //See the User Guide for more details.
    virtual BOOL GetGrabChildSelection() const {return m_bGrabChildSelection;}
    //:Returns the current setting of the GrabChildSelection attribute.
    
    POSITION AddChildAtHead(CGoObject* pObject, BOOL bForceFirstDraw = TRUE); 
    //:Add a child object to the Area.
    //!param: pObject - the object to add
    //!param: bForceFirstDraw - (defaults to TRUE) force an Invalidate on this objects bounding rectangle.
    //Objects at the "Head" are drawn first, thereby making them the object visually in the back.

    POSITION AddChildAtTail(CGoObject* pObject, BOOL bForceFirstDraw = TRUE);
    //:Add a child object to the Area.
    //!param: pObject - the object to add
    //!param: bForceFirstDraw - (defaults to TRUE) force an Invalidate on this objects bounding rectangle.
    //Objects at the "Tail" are drawn last, thereby making them the object visually in the front.

    POSITION GetFirstChildPos() const;
    //:Get the child object at the head of the Area's list.
    //Returns pos = NULL if there are no objects.
    //<p>
    //Example: 
    //<br>POSITION pos = GetFirstChildPos();
    //<br>while (pos) {
    //<br>CGoObject* pObj = GetNextChild(pos);
    //<br>   ... pObj ...
    //<br>}

    CGoObject* GetNextChild(POSITION& pos) const;
    //:Get the next object.
    //!param: pos - the POSITION of the object in the list
    //Returns pos = NULL if there are no more objects.

    void SendObjectToBack(CGoObject* pObject);
    //:Sends object visually to the back.
    //!param: pObject - the object to push
    void BringObjectToFront(CGoObject* pObject);
    //:Brings the object visually to the front.
    //!param: pObject - the object to pop
/*  Helper functions */

protected:
    virtual BOOL ShrinkToFit();
    //:Internal method.  Keeps Area at its smallest possible bounding rectanle.

private:
    BOOL ValidateChildRect(CGoObject* pChildObject);
    //:Internal method.  

    void Init();
    //: Internal method

public:
    virtual void Serialize(CArchive& ar);
    //:Serialization support
protected:
    void SerializeAttributes(CArchive& ar);
};

#endif //  _GOAREA_H_
