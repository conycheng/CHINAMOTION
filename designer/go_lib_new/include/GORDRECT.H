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

// gordrect.h : interface of the CGoRoundRectangle class

#ifndef _GORDRECT_H_
#define _GORDRECT_H_

#include "godll.h"
#include "godraw.h"

/////////////////////////////////////////////////////////////////////////////
// class CGoRoundRectangle
//

//:draws and fills a rectangle shape with rounded corners

class CLASS_DECL_GODLL CGoRoundRectangle : public CGoDrawable
{
    DECLARE_SERIAL_EXTDLL(CGoRoundRectangle)
public:
    CGoRoundRectangle();
    //:Constructor
    CGoRoundRectangle(CRect* pRect);
    //:Constructor
    //!param: pRect - a CRect that defines the outline.  
    //Example: new CGoRoundRectangle(CRect(10,-10,100,-100));
    CGoRoundRectangle(CPoint location, CSize size, CPoint corner);
    //:Constructor
    //!param: location - a Point that defines the top left
    //!param: size - a CSize that defines the size
    //Example: new CGoRoundRectangle(CPoint(10,-10), CSize(90,90));
    virtual ~CGoRoundRectangle();
    //:Destructor
    virtual CGoObject* Copy() const;
    //: create a copy of this

/* Attributes */

public:
    CPoint  GetCorner() {return m_ptCorner;}
    //:returns the current corner size
    CPoint  SetCorner(CPoint corner);
    //:Set a new corner size

/* Operations */

private:

    CPoint  m_ptCorner;              
 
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

#endif //  _GORDRECT_H_
