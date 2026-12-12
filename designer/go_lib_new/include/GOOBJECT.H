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

// goobject.h : interface of the CGoObject class

#ifndef _GOOBJECT_H_
#define _GOOBJECT_H_

#include "godll.h"
#include "go.h"

// forward declarations

class CGoArea;
class CGoDocument;
class CGoSelection;
class CGoView;
class CGoGridView;
class CGoAnchor;
          
/////////////////////////////////////////////////////////////////////////////
// class CGoObject
//

//:abstract base class defines the base for all graphical objects
//The Bounding Rectangle is the most fundamental things that CGoObject 
//defines. It defines the area in the document and the views that the object can 
//affect. It is used in the screen update logic and in picking logic. The 
//SetBoundingRect calls are the lowest level call to affect the bounding rectangle. 
//The SetSize and SetLocationXXX functions documented below are really just convenience 
//functions for setting the bounding rectangle.
//CGoObject also has hooks for handling input events like resize and selection.  Most of these
// operations have a default implemented by CGoObject, but can be overriden to give specific 
// object behavior when necessary.

class CLASS_DECL_GODLL CGoObject : public CObject
{
public:
    DECLARE_SERIAL_EXTDLL(CGoObject)

friend class CGoDocument;   //: give access to m_pParentArea
friend class CGoView;       //: give access to Copy
friend class CGoArea;       //: avoid VC++ compiler bug - CGoArea is derived from CGoObject

public:
    CGoObject();
    //:Constructor
    CGoObject(CRect* pRect);	// Create a CGoObject with a bounding rectangle.
    //:Constructor
    //!param: pRect - a CRect that defines the outline.  
    CGoObject(CPoint point);
    //:constructor
    //!param: point - a Point that defines the location
    CGoObject(CPoint location, CSize size);
    //:Constructor
    //!param: location - a Point that defines the top left
    //!param: size - a CSize that defines the size
    virtual ~CGoObject();
    //:Destructor
    //The destructor is coded to remove itself from the document if it is included in one.
    virtual CGoObject* Copy() const;
    //: create a copy of this

protected:
        
/* Attributes */

    static CRect        m_rectPrevBounding; 
    //: previous size, position (Used in OnUpdate)
    CRect               m_rectBounding; 
    //: smallest rect that surrounds all of the points

    enum flags
    {
        flagPrevRectValid       = 0x01,         // Previous rectangle valid
        flagVisible             = 0x02,         // object is visible on screen
        flagSelectable          = 0x04,         // can be selected in view 
        flagDraggable           = 0x08,         // can be dragged in view
        flagResizable           = 0x10,         // can be resized
        flagSuspendChildUpdates = 0x20,         // update not needed (not archived)
        flagClearOnUpdate       = 0x40,         // do ERASE on InvalidateRect()
        flag4ResizeHandles      = 0x80,         // only 4 handles on corners when selected
        flagSuspendUpdates      = 0x100,        // don't call UpdateAllViews in SetUpdateNeeded.
        flagNonStandardMove     = 0x200,        // a move doesn't update topleft by offset
        flagNoLayout            = 0x400,        // don't move this object during auto-layout
        flagUserDef1            = 0x800,        // user defined bit, reserved to customers
        flagUnused4             = 0x1000,       // Unused, reserved for future use         
        flagUnused3             = 0x2000,       // Unused, reserved for future use         
        flagUnused2             = 0x4000,       // Unused, reserved for future use         
        flagUnused1             = 0x8000        // Unused, reserved for future use         
    };
    //:flags used in state WORD

    CGoObject*          m_pParentArea;  //:parent of object when in CGoArea Heirarchy
    CGoDocument*        m_pDocument;    //:owner document
    CGoView*            m_pView;        //:owner View (if added to View instead of Document)
private:    
    WORD                m_wFlags;       //:Boolean flags (see flags below)

protected:
    virtual void GeometryChange(CRect* pRectPrevious);      
    //: called as object moved/resized
    virtual void GeometryChangeChild(CGoObject* pChildObject);
    //:called for an CGoArea when a child changes
    virtual void GeometryUpdated() {return;}
    //:detect the end of a drag or resize without trapping GeometryChange;

public:
    void SetBoundingRectForce(int nLeft, int nTop, int nRight, int nBottom);
    //:Internal method, update bounding rectangle without updating screen
    // this form of SetBoundingRect is not for normal use.  it does none of the
    // work necessary to keep the screen up to date.
    //!param:nLeft - left side
    //!param:nTop - top side 
    //!param:nRight - right side
    //!param:nBottom - bottom side
    void SetBoundingRect(CRect* pRect);
    //:Sets the size and location of the object.
    //!param: pRect - a CRect that defines the outline.  
    void SetBoundingRect(int nLeft, int nTop, int nRight, int nBottom);
    //:Sets the size and location of the object.
    //!param:nLeft - left side
    //!param:nTop - top side 
    //!param:nRight - right side
    //!param:nBottom - bottom side
    void SetBoundingRect(CPoint loc, CSize size);
    //:Sets the size and location of the object.
    //!param: loc - a CPoint indicating top,left corner
    //!param: size - a CSize indicating width and height
    CRect& GetBoundingRect() { return m_rectBounding; }
    //:Returns the bounding rectangle.
    CSize GetSize() const { return CSize(abs(m_rectBounding.right - m_rectBounding.left),
                                     abs(m_rectBounding.bottom - m_rectBounding.top)); }
    //:Returns the size of an object
    virtual void SetSize(CSize size);
    //:Sets size of object.
    //!param: size - a CSize indicating width and height
    virtual void SetSize(int cx, int cy);       // width, height in "int" form
    //:Sets size of object.
    //!param: cx - width
    //!param: cy - height
    int GetWidth() { return  abs(m_rectBounding.right - m_rectBounding.left); }
    //:Returns the absolute value of the width of an object.
    int GetHeight() { return abs(m_rectBounding.bottom - m_rectBounding.top); }
    //:Returns the absolute value of the height of an object. 
    CPoint& GetTopLeft() { return m_rectBounding.TopLeft(); }
    //:Returns the top,left corner of the object.
    virtual CPoint GetLocation() const { return m_rectBounding.TopLeft(); }
    //:Returns the top,left corner of the object
    //Note that CGoText overrides this and returns a poistion based on alignment
    
    enum SpotNumber {       
        spotCenter = 0,     
        spotTopLeft,        
        spotTopCenter,      
        spotTopRight,
        spotRightCenter,    
        spotBottomRight,
        spotBottomCenter,
        spotBottomLeft,
        spotLeftCenter };
    //: Alignment spots
    //    center of an object (common to all classes)
    //    Start at top left and number corners
    //       and midpoints in clockwise order.
    // Note: Derived classes may redefine all spot
    //    numbers other than zero (0)

    virtual CPoint GetSpotLocation(SpotNumber nSpot);
    //:Returns well defined spots on the object.

    void SetLocation(CPoint point);
    //:Sets the location of an object.
    //!param: point - a Point that defines the top left

    virtual void SetLocation(int x, int y);
    //:Sets the location of an object.
    //!param: x - x location 
    //!param: y - y location 
    void SetLocationOffset(CPoint point, CSize offset);
    //:Sets the location of an object.
    //!param: point - a CPoint that defines the top left
    //!param: offset - a CSize that defines the x and y offset from location
    void SetLocationOffset(CPoint pPoint, int cx, int cy);
    //:Sets the location of an object.
    //!param: point - a CPoint that defines the top left
    //!param: cx - x offset from location
    //!param: cy - y offset from location
    void SetLocationOffset(int x, int y, int cx, int cy);
    //:Sets the location of an object.
    //!param:x - left side
    //!param:y - top side 
    //!param: cx - x offset from location
    //!param: cy - y offset from location

    void SetSpotLocation(SpotNumber nThisSpot, CPoint point);
    //:sets the indicated Spot to the x,y point
    //!param:nThisSpot - see SpotNumber enumeration (can be object specific)
    //!param: point - a CPoint that defines the top left
    void SetSpotLocation(SpotNumber nThisSpot, CGoObject* pOtherObject, 
                         SpotNumber nOtherSpot);
    //:sets the indicated Spot to the same location as the indicated Spot of the pObjectObject
    //!param:nThisSpot - see SpotNumber enumeration (can be object specific)
    //!param:pOtherObject - pointer to object to position this object relative to
    //!param:nOtherSpot - see SpotNumber enumeration (can be object specific)
    //Easy way to align ports with specifc spots on a metafile icon, for example.
    void SetSpotLocation(SpotNumber nThisSpot, int x, int y);
    //:sets the indicated Spot to the x,y point
    //!param: x - x location 
    //!param: y - y location 
    //!param:nThisSpot - see SpotNumber enumeration (can be object specific)
    void SetSpotLocationOffset(SpotNumber nThisSpot, CPoint point, int cx, int cy);
    //:sets the indicated Spot offset relative to the x,y point
    //!param:nThisSpot - see SpotNumber enumeration (can be object specific)
    //!param: point - a CPoint that defines the top left
    //!param: cx - x offset from point
    //!param: cy - y offset from point
    void SetSpotLocationOffset(SpotNumber nThisSpot, CGoObject* pOtherObject, 
                               SpotNumber nOtherSpot, int cx, int cy);
    //:sets the indicated Spot to the same location as the indicated Spot of the pObjectObject
    //!param:nThisSpot - see SpotNumber enumeration (can be object specific)
    //!param:pOtherObject - pointer to object to position this object relative to
    //!param:nOtherSpot - see SpotNumber enumeration (can be object specific)
    //!param: cx - x offset from point
    //!param: cy - y offset from point
    void SetSpotLocationOffset(SpotNumber nThisSpot, int x, int y, int cx, int cy);
    //:sets the indicated Spot offset relative to the x,y point
    //!param:nThisSpot - see SpotNumber enumeration (can be object specific)
    //!param: x - x location
    //!param: y - y location
    //!param: cx - x offset from x
    //!param: cy - y offset from y
    
    CRect& GetPrevBoundingRect() { return CGoObject::m_rectPrevBounding; }
    //:Internal method - used in updating the screen

    /* commented out before V2.1 unused internal methods.
    //CPoint& GetPrevLocation() { return CGoObject::m_rectPrevBounding.TopLeft(); }
    //:Internal method - used in updating the screen
    //int GetPrevWidth() { return  abs(CGoObject::m_rectPrevBounding.right -
    //                                 CGoObject::m_rectPrevBounding.left); }
    //int GetPrevHeight() { return abs(CGoObject::m_rectPrevBounding.bottom - 
    //                                 CGoObject::m_rectPrevBounding.top); } 
    */

    virtual BOOL PtInObject(CClientDC* pDC, CPoint ptToCheckLP, CPoint ptToCheckDP);
    //:tests whether a given point "hits" the object.
    //!param:pDC - device context to use for drawing to the view.
    //!param:ptToCheckLP - x,y location of point to test in logical units
    //!param:ptToCheckLP - x,y location of point to test in pixel units
    //PtInObject returns TRUE if the object intersects the point passed in. This function 
    //can be overridden to make selection "smarter" for your derived object. For example, 
    //CGoStroke overrides this and only returns TRUE for points on or very near the stroke.

    virtual void SetUpdateNeeded(BOOL bFlag);   
    //:tells GO++ to repaint the view for this object
    //!param:bFlag - clear area before repainting

    virtual void OnUpdateHook(CClientDC* pDC) {return;} 
    //: called from view before update
             
    void SetVisible(BOOL bFlag);
    //:Sets the visible state.
    //!param:bFlag - TRUE for visible
    virtual BOOL IsVisible();
    //:Gets the visible state.
    
    void SetSelectable(BOOL bFlag);
    //:Sets the selectable state.
    //!param:bFlag - TRUE for selectable
    //An object with Selectable = FALSE can not be selected. If an object is not selectable, then GO++ 
    //will look up through the parent Areas for this object looking for one that has 
    //GrabChildSelection = TRUE. If such an Area is found, then that area will be selected.
    const BOOL IsSelectable() const {return ((m_wFlags & flagSelectable) != 0);}
    //:Gets the selectable state.

    void SetDraggable(BOOL bFlag);
    //:Sets the draggable state.
    //!param:bFlag - TRUE for Draggable
    const BOOL IsDraggable() const {return ((m_wFlags & flagDraggable) != 0);}
    //:Gets the Draggable state.

    void SetResizable(BOOL bFlag);
    //:Sets the resizable state.
    //!param:bFlag - TRUE for Resizable
    const BOOL IsResizable() const {return ((m_wFlags & flagResizable) != 0);}
    //:Gets the Resizable state.

    void SetPrevRectValid(BOOL bFlag);
    //:Internal flag
    const BOOL IsPrevRectValid() const {return ((m_wFlags & flagPrevRectValid) != 0);}
    //:Internal flag
    //indicates GetPrevBoundingRect will return valid value
    
    void SetSuspendChildUpdates(BOOL bFlag);
    //:Internal flag
    const BOOL IsSuspendChildUpdates() const {return ((m_wFlags & flagSuspendChildUpdates) != 0);}
    //:Internal flag

    void SetClearOnUpdate(BOOL bFlag);
    //:Internal flag
    const BOOL IsClearOnUpdate() const {return ((m_wFlags & flagClearOnUpdate) != 0);}
    //:Internal flag

    void Set4ResizeHandles(BOOL bFlag);
    //:Sets the number of resize handles
    //!param:bFlag - TRUE for handles on corners, FALSE for handles on corners and sides
    const BOOL Is4ResizeHandles() const {return ((m_wFlags & flag4ResizeHandles) != 0);}
    //:Gets the state of the 4ResizeHandles flag.

    void SetSuspendUpdates(BOOL bFlag);
    //:Stop updating screen in response to changes to objects
    //!param:bFlag - TRUE to suspend updates
    //Suspending updates prevents SetUpdateNeeded from invalidating the views, so no updates
    //happen to the screen.  Should be used with caution, and followed with a refresh screen (pDoc->UpdateAllViews(NULL, Refresh_Display, NULL);)
    const BOOL SuspendUpdates() const {return ((m_wFlags & flagSuspendUpdates) != 0);}
    //:Gets the state of the SuspendUpdates

	void SetNonStandardMove(BOOL bFlag);
    //:for objects that don't move in standard way
    //!param:bFlag - TRUE to non-standard move
    //GO++ assumes that the top-left corner of an object will change by x,y when the object is moved x,y units.
    //If this is not true, the set this flag to True to enable special handling in the View's Move code.
	const BOOL IsNonStandardMove() const {return ((m_wFlags & flagNonStandardMove) != 0);}
    //:Gets the state of the NonStandardMove flag.

	void SetNoLayout(BOOL bFlag);
    //:ignore this object during a layout.
    //!param:bFlag - TRUE for an object you want ignored during layout
	const BOOL IsNoLayout() const {return ((m_wFlags & flagNoLayout) != 0);}
    //:Gets the state of the NonStandardMove flag.

    virtual void SetDocument(CGoDocument* pDocument) {m_pDocument = pDocument;} 
    //:called when object added/removed to/from document or area
    //Can be overridden to find out when object is added to document
    CGoDocument* GetDocument() {return m_pDocument;}    
    //:owner document, NULL before object added to a document   
    CGoView* GetView() {return m_pView;}    
    //:owner view, NULL before object added to a view 
    //Selection handles are added to the view, but we don't recommend this for other objects.
    
    CGoObject* GetParent() { return m_pParentArea;}     
    //: parent of object when in CGoArea Heirarchy
    //NULL for a top-level object

    /* Hooks for CGoAnchor */
    
    virtual void AnchorDeleted(CGoAnchor* pAnchor) {return;}            
    //: an anchor for this object deleted
    virtual void AnchorChange(CGoAnchor* pAnchor)  {return;}            
    //: an anchor for this object moved
   
/* Operations */
public:
    virtual BOOL DrawObject(CDC* pDC);
    //:Draws the object 
    //!param:pDC - device context to use for drawing to the view.
    //Called by the framework when an object needs to be drawn. Every class derived from CGoObject should override this class to define the appearance of the object.
    virtual BOOL HandleResizing(CClientDC* pDC, CGoView* pView, CRect* pRect, CPoint pPoint, 
        int nHandleHit, int nEvent, 
        int nMinWidth = MIN_OBJECT_ON_RESIZE, int nMinHeight = MIN_OBJECT_ON_RESIZE);
    //:called by CGoView during a user-driven resize operation
    //!param:pDC - device context to use for drawing to the view.
    //!param:pView - the view the resize is happening in
    //!param:pRect - current resize rectangle
    //!param:pPoint -  current mouse position
    //!param:nHandleHit - handle number that started the resize
    //!param:nEvent - WM_LBUTTONDOWN,  WM_MOUSEMOVE or WM_LBUTTONUP
    //!param:nMinWidth - [default = MIN_OBJECT_ON_RESIZE]
    //!param:nMinHeight - [default = MIN_OBJECT_ON_RESIZE]

    //HandleResizing is called by CGoView during a user-driven resize operation. This call is made once 
    //on Mouse Down, one time for each Mouse Move and once for Mouse Up. The nEvent parameter is set to 
    //WM_LBUTTONDOWN,  WM_MOUSEMOVE or WM_LBUTTONUP. It is up to the object to determine what resize "looks" 
    //and "behaves" like to the user. CGoObject and CGoView provide a default that does not need to be overridden.
    //The pRect rectangle is initialized 
    //to the object's bounding rectangle on the WM_LBUTTONDOWN event, and then kept as context during the 
    //subsequent calls to HandleResizing. The default resizing appearance provided by CGoView uses this 
    //rectangle to keep track of where it has written a rectangle in the view using XOR drawing mode.
    //If HandleResizing returns TRUE to the caller (CGoView), then the CGoView will draw the XOR rectangle. 
    //It is up to the HandleResizing function to set the size of the pRect parameter before returning. If 
    //HandleResizing returns FALSE, CGoView does no output.
    //<p>HandleResizing is responsible for setting the bounding rectangle to really change the object's size. 
    //The default implementation does this only on WM_LBUTTONUP.
    //<p>The nHandleHit parameter is the value returned from GetHandleType on the handle that saw the 
    //WM_LBUTTONDOWN. The values of this are parameter are object specific, but the values for CGoObject 
    //are: TopLeft, TopMiddle, TopRight, SideRight, BottomRight, BottomMiddle, BottomLeft, SideLeft.

    virtual CGoObject* RedirectSelection() {return this;};
    //:override that allows redirecting selection to another object
    virtual void GainedSelection(CGoSelection* pSelection);
    //:called when an object has gained selection
    //GainedSelection and LostSelection are called by CGoSelection whenever an object has been added to or 
    //removed from a Selection. It is the job of these functions to provide the "selected" and "normal" 
    //appearances of the object. A default is provided by CGoObject which puts 8 handles on the sides 
    //and corners. CGoStroke overrides these functions to put handles on each point in the stroke. 
    //If the object is not resizable, a border is placed around the object.
    //<p>The CGoSelection class provides easy-to-use handles.
    //Note that an object may be shown in multiple views, but that selections are maintained for each view. 

    virtual void LostSelection(CGoSelection* pSelection);
    //:called when an object has lost selection
    virtual void HideSelectionHandles(CGoSelection* pSelection);
    //:called to tell an object to hide its selection handles
    virtual void ShowSelectionHandles(CGoSelection* pSelection);
    //:called to tell an object to show its selection handles

    virtual BOOL DoUncapturedMouseMove(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView);
    //:called when the mouse moves over an object, and a resize or drag is not in progress
    virtual BOOL DoLButtonClick(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView);
    //:called when the object has been clicked on
    virtual BOOL DoLButtonDblClk(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView);
    //:called when the object has been double clicked on

    /* support for doing buttons */
    virtual BOOL DoRButtonDown(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView); //+ curber add

    virtual BOOL DoLButtonDown(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView);
    //:called when the left mouse button goes down over an object
    //if you override this function and return TRUE, you enable the "Button Mode" in the view, and you will also
    // get DoButtonDownLeave, DoButtonDownEnter and DoLButtonUp events
    virtual BOOL DoButtonDownLeave(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView);
    //:called when in Button Mode (see DoLButtonDown) when the mouse leaves the object
    virtual BOOL DoButtonDownEnter(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView);
    //:called when in Button Mode (see DoLButtonDown) when the mouse reenters the object
    virtual BOOL DoLButtonUp(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView);
    //:called when in Button Mode (see DoLButtonDown) when the mouse button goes up, if the mouse is over the object.
    
	/* Timer support */

   	virtual BOOL DoTimer(CGoView* pView) {return FALSE;}
    //:called when a timer event fires for this object 
    //See CGoView for information on enabling timers.

    /* Grid Snapping support */
    virtual BOOL CalcSnapPoint(CGoGridView* v, CPoint& returnPoint, CPoint pointSpot) {return FALSE;}    
    //: gives object a chance to override default snapping behavior from CGoGridView

protected:
    void SuspendChildUpdates() {SetSuspendChildUpdates(TRUE);}
    //:same as SetSuspendChildUpdates(TRUE)
    void ResumeChildUpdates() {SetSuspendChildUpdates(FALSE);}
    //:same as SetSuspendChildUpdates(FALSE)

#ifdef _DEBUG
public:
    virtual void AssertValid() const;
    //:Debug method
    virtual void Dump(CDumpContext& dc) const;
    //:Debug method
#endif
    
/* Helper functions */
protected:
    void DrawXorRect(CDC* pDC);     
    //: draws bounding rect in XOR mode

private:
    void Init(CRect* pRect);
    //:Internal method
    
public:
    virtual void Serialize(CArchive& ar);
    //:Serialization support
};

////////////////////////////////////////////////////////////////////// 

#endif // _GOOBJECT_H_ 
