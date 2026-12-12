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

// gorect.h : interface of the CGoRectangle class

#ifndef _GORECT_H_
#define _GORECT_H_

#include "godll.h"
#include "godraw.h"

/////////////////////////////////////////////////////////////////////////////
// class CGoRectangle
//

//:draws and fills a rectangle shape

class CLASS_DECL_GODLL CGoRectangle : public CGoDrawable
{
    DECLARE_SERIAL_EXTDLL(CGoRectangle)
public:
    CGoRectangle();
    //:Constructor
    CGoRectangle(CRect* pRect);
    //:Constructor
    //!param: pRect - a CRect that defines the outline.  
    //Example: new CGoRectangle(CRect(10,-10,100,-100));
    CGoRectangle(CPoint location, CSize size);
    //:Constructor
    //!param: location - a Point that defines the top left
    //!param: size - a CSize that defines the size
    //Example: new CGoRectangle(CPoint(10,-10), CSize(90,90));
    virtual ~CGoRectangle();
    //:Destructor
    virtual CGoObject* Copy() const;    
    //: create a copy of this

/* Attributes */

public:

/* Operations */

public:
    virtual BOOL DrawObject(CDC* pDC);
    //: Draws the rectangle with the current Pen and Brush settings
    //!param: pDC - pointer to a CDC device context 
    //this method is called by the View to update the screen when needed.

        
/* Helper functions */

protected:
    
public:
    virtual void Serialize(CArchive& ar);
    //:Serialization support

};

#endif //  _GORECT_H_
