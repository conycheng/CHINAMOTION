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

// gopoly.h : interface of the CGoPolygon class

#ifndef _GOPOLY_H_
#define _GOPOLY_H_

#include "godll.h"
#include "goobject.h" 
#include "gostroke.h"

/////////////////////////////////////////////////////////////////////////////
// class CGoPolygon
//

//:draws and fills a Polygon
//The end points of a stroke are closed with a straight line, and the enclosed 
//area is filled with the specified brush.  
//This class is derived from CGoStroke and CGoDrawable, so it supports 
//the Stroke's management of points and Drawable's Pen and Brushes.


class CLASS_DECL_GODLL CGoPolygon : public CGoStroke
{
    DECLARE_SERIAL_EXTDLL(CGoPolygon)
public:
    CGoPolygon();
    //:Constructor
    CGoPolygon(UINT nPenWidth, int nStockBrush);
    //:Constructor
    //!param: nPenWidth - Pen Width of stroke
    //!param: nStockBrush - stock brush (see CGoDrawable)
    virtual ~CGoPolygon();
    //:Destructor
    virtual CGoObject* Copy() const;
    //: create a copy of this
    
private:

/* Attributes */

    int m_nPolyFillMode;

public:

/* Implementation  */

    int GetPolyFillMode() {return m_nPolyFillMode;}
    //:returns the current fill mode (WINDING or ALTERNATE) 
    int SetPolyFillMode(int nMode);
    //:sets the current fill mode 
    //!param: nMode - WINDING or ALTERNATE
    //WINDING or ALTERNATE are defined by Windows 32.  The default mode  is ALTERNATE. See the Windows documentation for SetPolyFillMode for more information.


/* Operations  */

public:
    virtual BOOL DrawObject(CDC* pDC);
    //:Draws the Polygon
    //!param: pDC - the device context to draw to

    virtual BOOL PtInObject(CClientDC* pDC, CPoint ptToCheckLP, CPoint ptToCheckDP);
    //:Hit test function
    //!param:pDC - device context
    //!param:ptToCheckLP - x,y location of point to test in logical units
    //!param:ptToCheckLP - x,y location of point to test in pixel units
    //Performs the hit test by calling CreatePolygonRgn and doing a PtInRegion call.
        
public:
    virtual void Serialize(CArchive& ar);
    //:Serialization support
};

/////////////////////////////////////////////////////////////////////////// 

#endif //  _GOPOLY_H_
