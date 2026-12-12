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

// gogridvw.h : interface of the CGoGridView class

#ifndef _GOGRIDVW_H_
#define _GOGRIDVW_H_

#include "godll.h"
#include "goobject.h"
#include "goview.h"

// CGoGridView defaults

const CPoint    GoGridOrigin = CPoint(100,-100);
const int       GoGridWidth = 200;
const int       GoGridHeight = 200;
const int       GoGridSkew = 0;
const CGoObject::SpotNumber GoGridObjectSpot = CGoObject::spotTopLeft;

//------------------------------------------------------------------------------
                                      
//:adds grid support to CGoView
//See Demo1 for an example of an application with Grid Support.

class CLASS_DECL_GODLL CGoGridView : public CGoView
{
    DECLARE_DYNCREATE(CGoGridView)
    //:Dynamic creation supported

public:
    CGoGridView();
    //:Constructor
    virtual ~CGoGridView();
    //:Destructor

    /* grid attributes */

public:
    virtual void    SetGridOrigin(CPoint pointOrigin);
    //:Set the origin of the grid relative to the (0,0) upper left hand corner of the coordinate space.
    virtual CPoint  GetGridOrigin() const;
    //:returns current grid Origin

    virtual void    SetGridWidth(int nWidth);
    //:Sets the space between the grid points horizontally.
    virtual int     GetGridWidth() const;
    //:returns current space between the grid points horizontally.

    virtual void    SetGridHeight(int nHeight);
    //:Sets the space between the grid points vertically.
    virtual int     GetGridHeight() const;
    //:returns current space between the grid points vertically.

    virtual void    SetGridSkew(int nHeight);
    //:Sets a skew factor for every other column
    //defaults to zero
    virtual int     GetGridSkew() const;
    //:returns skew factor for every other column
    
    virtual CPoint  GetGridLocation(int nRow, int nCol);
    //:Gets back in document units the location of grid point (nRow, nCol).

    enum    GridStyle {             
                    GridInvisible,  //    invisible (default)
                    GridDot,        //    small dots at grid points
                    GridCross,      //    small "+" at grid points
                    GridLine };     //    dotted grid lines
    //: grid visual style:


    virtual void    SetGridStyle(GridStyle styleCode);
    //:Sets the visual style of the grid. 
    //!param: styleCode - one of GridInvisible, GridDot, GridCross or GridLine
    virtual GridStyle GetGridStyle() const;
    //:the visual style of the grid

    virtual void    SetObjectSpot(CGoObject::SpotNumber nSpot);
    //:Sets the spot on all objects that will respond to the grid snapping.
    //!param: nSpot - one of CGoObject::SpotNumber

    virtual CGoObject::SpotNumber GetObjectSpot() const;
    //:returns spot on all objects that will respond to the grid snapping.

    enum    AutoSnap {              
                    NoSnap,         //    no automatic snap (default)
                    SnapJump,       //    jump from point to point
                    SnapAfter };    //    snap after move (MB-up)
    //:automatic snap-to-grid modes:

    virtual void    SetSnapMove(AutoSnap snapCode);
    //:sets automatic snap-to-grid mode
    //!param:snapCode - one of NoSnap, SnapJump or SnapAfter
    virtual AutoSnap GetSnapMove() const;
    //:returns the automatic snap-to-grid mode
 
    virtual void    SetSnapResize(AutoSnap snapCode);
    //:sets automatic resize-to-grid mode
    //!param:snapCode - one of NoSnap, SnapJump or SnapAfter
    virtual AutoSnap GetSnapResize() const;
    //:returns automatic resize-to-grid mode

/* Operations */

public:
    virtual void    SnapObject(CGoObject* pObject);
    //:snap one object to the nearest grid point.
    virtual void    SnapObject(CGoObject* pObject, CGoObject::SpotNumber nSpot);
    //:snap one object to the nearest grid point using object spot

    virtual void    SnapAllObjects();
    //:Snap all objects to the nearest grid point
    virtual void    SnapAllObjects(CGoObject::SpotNumber nSpot);
    //:Snap all objects to the nearest grid point using object spot

    void    SetSnapTopLeft(BOOL bSnap) {m_bSnapTopLeft = bSnap;}
    BOOL    GetSnapTopLeft() {return m_bSnapTopLeft;}

protected:
    enum    GridChange {                //:Grid change hints:
                    ChangeDimensions,   // origin, width, height, skew
                    ChangeStyle,        // visual style
                    ChangeSpot,         // snap-to-grid spot
                    ChangeSnap };       // automatic snap-to-grid

    virtual void OnGridChange(GridChange nHint);    
    //:Called after a Grid attribute is changed
    //!param: nHint - See the GridChange enum

/* Implementation

     grid attributes */

private:
    CPoint      m_pointGridOrigin;  // location of "upper left" grid point
    int         m_nGridWidthLoMM;   // grid width
    int         m_nGridHeightLoMM;  // grid height
    int         m_nGridSkewLoMM;    // grid skew -- height delta on even columns
    
    GridStyle   m_GridStyle;        // grid visual style 

    CGoObject::SpotNumber  m_nObjectSpot;   // object spot to be snapped to the grid

    AutoSnap    m_snapMove;         // Object moving snap-to-grid state
    AutoSnap    m_snapResize;       // Object resizing snap-to-grid state
    
    LPPOINT     m_pStartPoints;     // Object starting locations for SnapJump movement
    BOOL        m_bSnapTopLeft;     // Force snap to topleft, not nearest point

    // Override parent class to ...
    
protected:
    virtual void DoDrawBackgroundDecoration(CDC* pDC);  
    //:draw grids override
    virtual void MoveSelection(CSize sizeOffset, CPoint pointLP, int nEvent);   
    //:snap moving override
    virtual void CancelMoveSelection();   
    //:snap moving override
    virtual void HandleResizing(CClientDC*, CPoint pPoint, int nEvent);    
    //:snap resizing override
    virtual CPoint CalcSnapToForObject(CGoObject* pObj, CPoint pointSpot);    
    //:snap point calculation override

    /* Helper functions */

protected:
    CPoint CalcNearestGridPosition(CPoint pointSpot);
    //:Internal method
    CPoint CalcNearestGridPosition(CPoint pointSpot, UINT& rnRow, UINT& rnColumn);
    //:Internal method
    void CalcNearestColumns(CPoint pointSpot, UINT& rnLeftColumn, UINT& rnRightColumn);
    //:Internal method
    void CalcNearestRows(CPoint pointSpot, UINT nColumn, UINT& rnUpperRow, UINT& rnLowerRow);
    //:Internal method

private:    
    BOOL DrawGridPoints(int nRadius, CDC* pDC);
    BOOL DrawGridLines(CDC* pDC);

    void SnapPointHorizontal(CPoint& pPoint);
    void SnapPointVertical(CPoint& pPoint);

/* Generated message map functions */

protected:
    //{{AFX_MSG(CGoGridView)
    //}}AFX_MSG
    DECLARE_MESSAGE_MAP()
};
   
#endif // _GOGRIDVW_H_

