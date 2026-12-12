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

// goanchor.h : interface of the CGoAnchor class

#ifndef _GOANCHOR_H_
#define _GOANCHOR_H_

#include "godll.h"
#include "goobject.h"

/////////////////////////////////////////////////////////////////////////////
// class CGoAnchor
//

//:provides an object a way to find out if a CGoArea object (a node) has moved.
//CGoAnchor calls CGoObject::AnchorChange from its own GeometryChange method. 
//If an object wanted to know if a node moved (for example), placing an CGoAnchor 
//object in that node and then calling AddToAnchor(pOtherObj) would allow pOtherObj
//to know when the node had moved.
//<p>This is very similar (although more general) than how a CGoLink knows a CGoPort has moved.
//<P>CGoLabeledLink does this sort of thing coding the relationship between the Link
//and the Text objects, but doesn't use CGoAnchor.

class CLASS_DECL_GODLL CGoAnchor : public CGoObject
{
public:
    CGoAnchor();
    DECLARE_SERIAL_EXTDLL(CGoAnchor)
    //:Constructor
    CGoAnchor(CPoint point);
    //:Constructor
    //!param: point - x,y location (in Logical Points) of the Anchor
    virtual ~CGoAnchor();
    //:Destructor
    virtual CGoObject* Copy() const;
    //:called on a copy operation.  Does not copy anchored objects.

protected:

/* Attributes */

public:

/* Implementation */

private:
    
    CObList     m_oblist;      //:list of associated objects
    
/* Operations */

public:
    virtual BOOL DrawObject(CDC* pDC) {return TRUE;}
    //:a no-op.  Anchors are not visible objects
    virtual void GeometryChange(CRect* pRectPrevious);
    //:called when object moved/resized

    virtual void AddToAnchor(CGoObject* pObject);           
    //:called from class that desires an anchor
    virtual void RemoveFromAnchor(CGoObject* pObject);      
    //:called when class that is done with anchor

/*  Helper functions */
protected:  
    
public:
    virtual void Serialize(CArchive& ar);
    //:Serialization support
};
 
//////////////////////////////////////////////////////////////////////////////////////

#endif //  _GOANCHOR_H_
