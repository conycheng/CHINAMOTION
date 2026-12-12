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

// goellips.h : interface of the CGoEllipse class

#ifndef _GOELLIPS_H_
#define _GOELLIPS_H_

#include "godll.h"
#include "goobject.h" 
#include "godraw.h"

/////////////////////////////////////////////////////////////////////////////
// class CGoEllipse
//

//:draws and fills an ellipse shape


class CLASS_DECL_GODLL CGoEllipse : public CGoDrawable
{
    DECLARE_SERIAL_EXTDLL(CGoEllipse)
public:
    CGoEllipse();
    //:Constructor
    CGoEllipse(CPoint location, CSize size);
    //:Constructor
    //!param: location - a Point that defines the top left
    //!param: size - a CSize that defines the size
    //Example: new CGoEllipse(CPoint(10,-10), CSize(90,90));
    virtual ~CGoEllipse();
    //:Destructor
    
protected:

/* Attributes */

public:

/* Implementation */

protected:
    
/* Operations */
public:
    virtual BOOL DrawObject(CDC* pDC);
    //: Draws the ellipse with the current Pen and Brush settings
    //!param: pDC - pointer to a CDC device context 
    //this method is called by the View to update the screen when needed.

    virtual BOOL PtInObject(CClientDC* pDC, CPoint ptToCheckLP, CPoint ptToCheckDP);
    //:Called from Pick code to determine if point is inside shape.
    //!param: pDC - pointer to a CDC device context 
    //!param: ptToCheckLP - CPoint to check (logical)
    //!param: ptToCheckDP - CPoint to check (pixels)

/* Helper functions */
protected:

public:
    virtual void Serialize(CArchive& ar);
    //:Serialization support
};

///////////////////////////////////////////////////////////////////////////
 
#endif //  _GOELLIPS_H_
