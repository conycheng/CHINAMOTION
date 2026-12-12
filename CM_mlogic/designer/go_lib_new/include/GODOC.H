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

// godoc.h : interface of the CGoDocument class

#ifndef _GODOC_H_
#define _GODOC_H_

#include "godll.h"
#include "goobject.h"
#include <afxole.h>     // for COleServerDoc class
#include "golayout.h"

// Forward declarations

class CGoView;
//class CGoSrvrItem;

#ifdef AVOID_OLE
#define COleServerDoc CDocument
#endif

//:for storing CGoObjects
//After creating a CGoObject-derived object, you add it to a CGoDocument to make it visable to the user in a View.
//CGoDocument can also be derived from CDocument, but you must recompile GO++ with the AVOID_OLE symbol defined.
//Simply derive the document in your application from CGoDocument instead of CDocument.


class CLASS_DECL_GODLL CGoDocument : public COleServerDoc
{

protected: 
    CGoDocument();
    DECLARE_DYNCREATE(CGoDocument)
    //:Null Constructor

/* Attributes */

public:
	void LayoutDiagram(int nDirection = LAYOUT_HORIZ,
        int nNodeHeight = 300,
        int nNodeWidth = 300,
        int nSpacePrcnt = 30,
        BOOL bBalanceLayout = TRUE,
        BOOL bResizeNodes = FALSE,
        int nHorizOffset = 0,
        int nVertOffset = 0
        );
    //:A simple tree layout algorithm
    //param! nDirection - LAYOUT_HORIZ or LAYOUT_VERT
    //param! nNodeHeight - Size to use for node height
    //param! nNodeWidth - Size to use for node width
    //param! nSpacePrcnt - Percentage of Height and Width to use as space between nodes
    //param! bBalanceLayout - Changes style of layout
    //param! bResizeNodes - TRUE will force a resize of nodes to width and height provided
    //param! nHorizOffset - additional space between nodes
    //param! nVertOffset  - additional space between nodes
    //

    CSize GetDocumentSize() const { return m_sizeDocument; }
    //:returns the size of the document in logical units
    //You can override CGoDocument::InitDocument to change the initialization of the document 
    //size. The default is in MM_LOMETRIC units, although this can be changed by setting the 
    //PixelsPerUnit in CGoAppMixIn.
    void SetDocumentSize (CSize size) {m_sizeDocument = size;}
    //:sets the size of the document in logical units
    //param! size - width and height of document in logical (1/10 MM) units.
	void GrowDocument(int cx, int cy);	
    //:grows the document by the width and height provided
    //param! width - logical units to increase width
    //param! height - logical units to increase height
    
    CSize GetDocumentLineSize() const { return m_sizeDocumentLine; }
    //:gets "line size", or the amount to scroll per line
    void SetDocumentLineSize (CSize size) {m_sizeDocumentLine = size;}
    //:sets "line size", or the amount to scroll per line
    //param! size - width and height of line in logical (1/10 MM) units.

    int GetViewCount() const {return m_viewList.GetCount();}
    //:returns the number of views on this document

    int GetUnitSize() {return m_nUnit ;}
    //:returns the number of logical units per CM
    //GO++ defaults this to 100 units per CM (or 1/10 MM per unit)
    const int MaxDoc() {return m_nMaxDoc;}
    //:Maximum size of document allowed.
    //Because Windows GDI is 16 bits on Windows 95 and 98, MaxDoc is set to 32000 on these systems.  
    //Windows NT has a 32 bit GDI, so MaxDoc is 0x7FFFFFFF.
    const int MinScale() {return m_nMinScale;}
    //:The smallest allowable scale factor allowed by GO++
    //Defaults to 5 on on Windoes 95 and 98, and 2 on Windows NT.
    const int MaxScale() {return m_nMaxScale;}
    //:The largest allowable scale factor allowed by GO++
    //Defaults to 1000 on on Windoes 95 and 98, and 5000 on Windows NT.

    CSize GetMinLayoutSize();
    //:the minimum size needed for the objects currently in the document
    //returns the maximum of 
    //(1) the minimum document size OR
    //(2) the size occupied by objects within the document

    CSize GetMinSize() {return m_sizeMinimum;}
    //:the minimum size allowed in GetMinLayoutSize
    void SetMinSize(CSize sizeMin) {m_sizeMinimum = sizeMin;}
    //:sets the minimum size allowed in GetMinLayoutSize
    //you can set this in your InitDocument()

    /* document paper color */
    
    COLORREF GetPaperColor() const { return m_paperColor; }
    //:the current background color
    void SetPaperColor(COLORREF color);    
    //:sets the background color
    //!param: color - e.g. RGB(255,255,255)
    void OnSysColorChange();
    //:internal message handler
    // called from View when system colors change
    
/* Operations */

    /* Modify Document contents */
    
public:
    void AddObjectToDocument(CGoObject* pObject, BOOL bForceFirstDraw = TRUE) 
            {AddObjectAtTail(pObject, bForceFirstDraw);}    
    //: obsolete, same as AddObjectAtTail
    POSITION AddObjectAtHead(CGoObject* pObject, BOOL bForceFirstDraw = TRUE); 
    //:Add a CGoObject to the document at the Head of the list
    //!param: pObject - pointer to a CGoObject
    //!param: bForceFirstDraw - (defaults to TRUE) force an Invalidate on this objects bounding rectangle.
    //Objects at the Head of the document are drawn first, so they appear at the back of the stacking order.

    POSITION AddObjectAtTail(CGoObject* pObject, BOOL bForceFirstDraw = TRUE);
    //:Add a CGoObject to the document at the Tail of the list
    //!param: pObject - pointer to a CGoObject
    //!param: bForceFirstDraw - (defaults to TRUE) force an Invalidate on this objects bounding rectangle.
    //Objects at the Tail of the document are drawn last, so they appear at the front of the stacking order.

    POSITION Find(CGoObject* pObject);
    //:Look through top level objects in document for object
    POSITION InsertObjectBefore(POSITION posCurrentObject, CGoObject* pNewObject);
    //:Insert new object in document before POSITION of another
    //!param:posCurrentObject - a position in the document (See Find)
    //!param:pNewObject - the object to insert in the document
    //Inserting an object before will place it visually behind another object.
    POSITION InsertObjectAfter(POSITION posCurrentObject, CGoObject* pNewObject);
    //:Insert new object in document after POSITION of another
    //!param:posCurrentObject - a position in the document (See Find)
    //!param:pNewObject - the object to insert in the document
    //Inserting an object after will place it visually in front of another object.

	virtual void RemoveObjNotify(CGoObject* pObject); //+ curber add.
    void RemoveObject(CGoObject* pObject);  
    //:RemoveObject simply detaches the object from the document.  Call this method to remove an object from a CGoArea as well.    
    void DeleteObject(CGoObject* pObject);
    //:removes an object from a document and then deletes the object.
    void DeleteContents();
    //:delete all the objects in the document

    BOOL IsEmpty() {return m_oblistObjects.IsEmpty();}
    //:returns TRUE if the document has no objects
    int GetObjectCount() {return m_oblistObjects.GetCount();}
    //:returns number of objects in the document

    void BringObjectToFront(CGoObject* pObject);
    //:pop an object to the front of the stacking order
    //!param: pObject - pointer to a CGoObject
    void SendObjectToBack(CGoObject* pObject);
    //:push  an object to the front of the stacking order
    //!param: pObject - pointer to a CGoObject

    /* Document iterators */
    
    POSITION GetFirstObjectPos() const;
    //:returns the POSITION pointer of the first object in the document.  Use in conjunction with GetNextObject and GetNextObjectAtTop.
    CGoObject* GetNextObject(POSITION& pos) const;
    //:for iterating all the objects in the document
    //!param: pos - POSITION context for iteration
    //Called until function returns pos == NULL, will return all objects in document, traversing all of the children objects of all of the CGoArea objects.   (NOTE:  It is considered better style to use recursion in CGoArea than to use this function.)
    CGoObject* GetNextObjectAtTop(POSITION& pos) const; 
    //:returns in order all of the top level objects in the document, skipping all of the CGoArea child objects.
    //!param: pos - POSITION context for iteration

    CGoObject* PickInDocument(CClientDC* pDC, CPoint ptToCheckLP, BOOL bSelectableOnly = FALSE);
    //:looks for object at given location
    //!param: pDC - pointer to a CDC device context
    //!param: point - x,y location for Pick
    //!param: bSelectableOnly (defaults to FALSE) controls whether all objects or only selectable objects will be "picked"
    //PickInDocument is typically called from the View to see what object is currently under 
    //the mouse click that just occurred. The parameter bSelectableOnly defaults to FALSE 
    //and will result in the topmost object at location pPoint to be returned, whether the 
    //object is selectable or not. Since the drawing of the objects in the documents list 
    //are drawn first to last, it is really the last object in the list which is visually 
    //"on top". Therefore, the PickInDocument function traverses the Document's list of 
    //objects backwards so that it picks the object directly under the mouse click.
     
    void SetCurrentDrawView(CGoView* pView) {m_pCurrentDrawView = pView;}
    //: Internal method: sets CurrentDrawView so an objects' OnDraw can ask "which view is this?"
    CGoView* GetCurrentDrawView() {return m_pCurrentDrawView;}
    //: allows an objects' OnDraw to ask "which view is this?"

	/* Begin/End flags for automation - essentially to turn on/off selection handles */

	void StartAutomation(CGoObject* pObj = NULL);
    //:Begin flags for animation.  
    //Essentially to turn on/off selection handles.  (Has nothing to do with OLE automation.)
    //GO++, in order to be high performance, needs to be told when you are about to change the bounding rectangles of objects by calling a SetLocation or SetBoundingRect method.  These methods tell all the views (via UpdateAllViews) to hide the selection and show handles.

	void EndAutomation(CGoObject* pObj = NULL);
    //:Begin flags for animation.  
    void UpdateAutomation();
    //:causes all views to call UpdateWindow.

    /* Suspend updates - dangerous stuff...  */

    void SuspendUpdates() {m_bSuspendUpdates = TRUE;}
    //:stops automatic updating of screen to reflect changes
    // See Demo1 for a sample of the use of this flag.  Use with caution!
    void ResumeUpdates()  {m_bSuspendUpdates = FALSE;}
    //:stops automatic updating of screen to reflect changes
    BOOL UpdatesSuspended() {return m_bSuspendUpdates; }
    //:returns the state of automatic updating of screen to reflect changes

    CGoPort* FromPort(CGoPort* pPort1, CGoPort* pPort2);
    //:Determine "from" port
    //!param: pPort1 - a CGoPort 
    //!param: pPort2 - a CGoPort
    // Given two ports connected by a link, return the port which is to be
    // considered the "from" node in a "to-from" relationship.
    // User may wish to override this method
    // Used by auto-layout code when laying out directed graph.

    CGoPort* ToPort(CGoPort* pPort1, CGoPort* pPort2);
    //:Determine "to" port
    //!param: pPort1 - a CGoPort 
    //!param: pPort2 - a CGoPort
    // Given two ports connected by a link, return the port which is to be
    // considered the "to" node in a "to-from" relationship.
    // User may wish to override this method
    // Used by auto-layout code when laying out directed graph.


/* Implementation */

public:
    virtual ~CGoDocument();
    //:Destructor
    virtual void Serialize(CArchive& ar);   
    //:Serialization support
#ifdef _DEBUG
    virtual void AssertValid() const;
    //:Debug support
    virtual void Dump(CDumpContext& dc) const;
    //:Debug support - dumps all of the GO++ Objects

#endif

protected:

#ifndef AVOID_OLE
    virtual COleServerItem* OnGetEmbeddedItem();
/*
    -- work on embeddedItems not done yet.
	CGoSrvrItem* GetEmbeddedItem()
		{ return (CGoSrvrItem*)COleServerDoc::GetEmbeddedItem(); }
*/
#endif
    void InitDocument(); 

private:    

    CObList m_oblistObjects;    // the objects the document can contain.
    CSize m_sizeDocument;
    CSize m_sizeDocumentLine;
    CSize m_sizeMinimum;
    int   m_nMaxDoc;
    int   m_nMinScale;
    int   m_nMaxScale;
    int   m_nUnit;

    CGoView* m_pCurrentDrawView;
    
    COLORREF    m_paperColor;
    BOOL        m_bUseSystemPaperColor;    
    BOOL        m_bSuspendUpdates; 

    /* Message map functions */

protected:
    //{{AFX_MSG(CGoDocument)
    afx_msg void OnEditClearAll();
    afx_msg void OnUpdateEditClearAll(CCmdUI* pCmdUI);
    //}}AFX_MSG
public:

    DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////

#endif // _GODOC_H_
