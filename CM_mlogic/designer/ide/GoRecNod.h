/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*
#ifndef _GORECNOD_H_
#define _GORECNOD_H_

//GO++ header
#include "go.h"
#include "goobject.h"
#include "gorect.h"
#include "goarea.h"
#include "gotext.h"
#include "godoc.h"
#include "goview.h"
#include "goport.h"
#include "golink.h"

#include "Base.h"

#define   CELL_START	       0
#define   CELL_MID          1
#define   CELL_END          2
/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordNode -- CRecordNode类实现                  //
//														   //
/////////////////////////////////////////////////////////////
class CRecordNodeRect;
class CRecordField;
class CRecordLabel;
class CRecordPort;
class CGoScrollBar;

class CCellObject;

class CRecordNode : public CGoArea
{
    DECLARE_SERIAL_CELL(CRecordNode)
public:
	CRecordNode();
    virtual ~CRecordNode();
    virtual CGoObject* Copy() const;
    void Initialize(CPoint location,int nRecWith,long nMaxFields, const CString& sLabel,UINT nNodePos = CELL_MID,BOOL bSelected = TRUE);

    // GO overrides
    void GeometryChange(CRect* pRectPrevious);
    CGoObject* RedirectSelection();

    // other functions
    void UpdatePositions(CGoObject* pChildNotToMove, CPoint offset);
    void Update();  
    //: Force a refresh, use new color parameters
    void LayoutChildren();

    void SetLabel(const CString& sLabel);

    void SetRecordNodeRect(CRecordNodeRect* pRNR) {m_pRecNodeRect = pRNR;}
    CRecordNodeRect*  RecNodeRect() {return  m_pRecNodeRect;}

    void SetRecLabel(CRecordLabel* pLabel) {m_pRecLabel = pLabel;}
    CRecordLabel* RecLabel() {return m_pRecLabel;}

    void SetScrollBar(CGoScrollBar* pBar) {m_pScrollBar = pBar;}
    CGoScrollBar* ScrollBar() {return m_pScrollBar;}
    BOOL ScrollBarVisible();
    int  ScrollBarWidth();

    void    SetScrolled(long n);
    long    Scrolled();
    void    ScrollDown();
    void    ScrollUp();

    long    FieldsVisible() {return m_nFieldsVisible;}

  
    virtual int  FieldPadLeft();
    virtual void SetFieldPadLeft(int nOffset);
    virtual int  FieldPadRight();
    virtual void SetFieldPadRight(int nPad);

    virtual int  EdgeStyle();
    virtual void SetEdgeStyle(int nEdge);
   
    virtual COLORREF Record_BG_RGB();
    virtual void SetRecord_BG_RGB(COLORREF rgb);
    virtual COLORREF Record_HDR_RGB();
    virtual void SetRecord_HDR_RGB(COLORREF rgb);
    virtual COLORREF Record_HDR_Selected_RGB();
    virtual void SetRecord_HDR_Selected_RGB(COLORREF rgb);
    virtual COLORREF Header_Text_RGB();
    virtual void SetHeader_Text_RGB(COLORREF rgb);
    virtual COLORREF Header_Text_Selected_RGB();
    virtual void SetHeader_Text_Selected_RGB(COLORREF rgb);
    virtual COLORREF Field_Text_RGB();
    virtual void SetField_Text_RGB(COLORREF rgb);
    virtual COLORREF Field_Text_Selected_RGB();
    virtual void SetField_Text_Selected_RGB(COLORREF rgb);
    virtual COLORREF Field_Selected_RGB();
    virtual void SetField_Selected_RGB(COLORREF rgb);

    virtual BOOL LabelsEditable();

    virtual int HeaderHeight();
    virtual int FieldHeight();

	long    GetFieldCounts() { return m_nFields; }
	void    SetMaxFields(long nMaxFields) { m_nMaxFields = nMaxFields; }
	long    GetMaxFields(long nMaxFields) { return m_nMaxFields; }

protected:

// Attributes
	long                m_nMaxFields;
    long                m_nFields;
    CRecordNodeRect*    m_pRecNodeRect;
    CRecordLabel*       m_pRecLabel;
    CGoScrollBar*       m_pScrollBar;
    long                m_nMinWidth;
    long                m_nMinLayoutWidth;  // computed min with left and right Pad added in.
    long                m_nScrolled;        // number of fields that are scrolled/hidden.
    long                m_nFieldsVisible;   // # of fields visible

    //: TRUE if node has a header bar.

    static COLORREF RECORD_BG_RGB;
    static COLORREF RECORD_HDR_RGB;
    static COLORREF RECORD_HDR_SELECTED_RGB;
    static COLORREF HEADER_TEXT_RGB;
    static COLORREF HEADER_TEXT_SELECTED_RGB;
    static COLORREF FIELD_TEXT_RGB;
    static COLORREF FIELD_TEXT_SELECTED_RGB;
    static COLORREF FIELD_SELECTED_RGB;

public:
    static int EDGE_STYLE;
    
    static int FIELD_HEIGHT;
    static int HEADER_HEIGHT;

    static int FIELD_PAD_LEFT;
    static int FIELD_PAD_RIGHT;
    static int FIELD_MINWIDTH;

    static BOOL LABELS_EDITABLE;

public:

// Implementation
    CRecordField*   AddField(const CString& sFieldName, DWORD lParam);
    CRecordField*   FindFieldWithlParam(DWORD lParam) const;
    CRecordField*   FindFieldWithIndex(int nIndex) const;
    CGoLink*        NewLink(CRecordField* from, CRecordField* to);

    long     Fields() {return m_nFields;}
    int      GetFieldOffset(int index);

    int      MinWidth() {return m_nMinWidth;}
    void     SetMinWidth(int nMin) {m_nMinWidth = nMin;}
    long     MinLayoutWidth() {return m_nMinLayoutWidth;}

public:
    virtual void Serialize(CArchive& ar);

/////////////////////////////////////////
//对Cell支持的属性和方法
public:	
	BOOL      haveChildPort(CRecordPort *pPort, UINT &nTagIndex);
	void	  bindCellObj(CCellObject *pCellObj) { m_pCellObj = pCellObj; }
	CCellObject* getCellObj() { return m_pCellObj; }
	void      refCellData();
	UINT      getNodePos() { return m_nNodePos; }	
	UINT      getFields() { return m_nFields; }
private:
	CCellObject *m_pCellObj;
	UINT         m_nNodePos;
};









/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordNodeRect -- CRecordNodeRect类实现                  //
//														   //
/////////////////////////////////////////////////////////////

class CRecordNodeRect : public CGoRectangle
{
    DECLARE_SERIAL_CELL(CRecordNodeRect)
public:
    //CRecordNodeRect(CRecordNode* pRecNode, CRect* pRect);
    CRecordNodeRect();  // for serialization
    CRecordNodeRect(CRecordNode* pRecNode, CPoint location, CSize size);
    virtual ~CRecordNodeRect();
    virtual CGoObject* Copy() const;

    // GO overrides

    virtual void GeometryChange(CRect* pRectPrevious);
    virtual BOOL HandleResizing(CClientDC* pDC, CGoView* pView, CRect* pRect, 
                    CPoint Point, int nHandleHit, int nEvent, 
                    int nMinWidth = MIN_OBJECT_ON_RESIZE, int nMinHeight = MIN_OBJECT_ON_RESIZE);  
    virtual BOOL DoLButtonClick(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView);

	virtual void ShowSelectionHandles(CGoSelection* pSelection);
	virtual void LostSelection(CGoSelection* pSelection);

protected:

// Attributes

    CRecordNode*    m_pRecordNode;
    long            m_nSelectedField;
public:

// Implementation
   CRecordNode*    RecNode();

protected:                  
 
// Operations

public:
    virtual BOOL    DrawObject(CDC* pDC);
    void            Update();
    
// Helper functions

protected:
    void Initialize();
    
public:
    virtual void Serialize(CArchive& ar);
};







/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordField -- CRecordField类实现                  //
//														   //
/////////////////////////////////////////////////////////////

class CRecordField : public CGoText
{
    DECLARE_SERIAL_CELL(CRecordField)

public:
    CRecordField(CRecordNode* pRecNode, const CString& sLabel, DWORD lParam, int nIndex,UINT nNodePos); 
    CRecordField();
    virtual ~CRecordField();
    virtual CGoObject* Copy() const;
    virtual void DoStartEdit(CGoView* pView, CPoint ptCursorSP);
    virtual void DoEndEdit(CGoView* pView);
    virtual void GeometryChange(CRect* pRectPrevious);

    void        SetPort(CRecordPort* pPort) { m_pPort = (CGoPort *)pPort; }
	CGoPort*    GetPort() { return m_pPort; }

    void Initialize();

    BOOL UpdateLayout();
    void UpdateLayoutPorts();
    void Update(); 
    void ForceLabelWidth(int nWidth);

    DWORD   GetlParam() {return m_lParam;}
    int     GetIndex() {return m_nIndex;}

protected:

// Attributes 
	CGoPort*        m_pPort;

    CRecordNode*    m_pRecordNode;
    long            m_nIndex;
    DWORD           m_lParam;
    CString         m_sFullLabel;       // the full, non-truncated label
	CString         m_sFullLabelBak;
	UINT            m_nNodePos;

protected:                  
   CRecordNode*    RecNode();

protected:
    BOOL IsScrolledOffTop();

public:
    virtual void Serialize(CArchive& ar);

};









/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordLabel -- CRecordLabel类实现                  //
//														   //
/////////////////////////////////////////////////////////////

class CRecordLabel : public CGoText
{
    DECLARE_SERIAL_CELL(CRecordLabel)

public:
    CRecordLabel(CRecordNode* pNode, CPoint point, CSize size, const CString sLabel);
    CRecordLabel();
    virtual ~CRecordLabel();
    virtual CGoObject* Copy() const;

    void Initialize();
    virtual void UpdateLayout();
	virtual void DoEndEdit(CGoView* pView );

protected:

// Attributes
    CRecordNode*    m_pRecordNode;
	CString         m_strLab;
public:

// Implementation

protected:                  
 
// Operations
   CRecordNode*    RecNode();

public:
    
// Helper functions

protected:
public:
    virtual void Serialize(CArchive& ar);

};










/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordNode -- CRecordNode类实现                  //
//														   //
/////////////////////////////////////////////////////////////
#define PORT_ENTER  0
#define PORT_OUT    1

static SIZE record_port_sizes[] = 
{
    {5,5},  
    {5,5}   
};

class CRecordPort : public CGoPort
{
    DECLARE_SERIAL_CELL(CRecordPort)
public:
    CRecordPort();
    CRecordPort(CRecordNode* pRecNode, CPoint pPoint, 
 int nToSide, int nFromSide, int nFieldIndex, int nPortFlag);
    virtual CGoObject* Copy() const;     

    int GetFieldIndex() {return m_nFieldIndex;}
	CGoLink * GetToLink();

    static CBitmap*  m_pPortBitmapRecord;        // the bitmap "strip" with all the port bitmaps
    static CBitmap*  m_pPortBitmapRecordMask;    // corresponding mask bitmap for transparent blits

	int           m_nPortFlag;
	CRecordNode* RecNode() { return m_pRecordNode; }

protected:
// Port Bitmap handlers
    virtual CBitmap* GetPortBitmap() {return m_pPortBitmapRecord;}
    virtual CBitmap* GetPortBitmapMask() {return m_pPortBitmapRecordMask;}
    virtual int GetPortWidth();
    virtual int GetPortHeight();
    virtual int GetPortOffset();
    virtual int PortMax();

protected:    
    int     m_nFieldIndex;
    CRecordNode*    m_pRecordNode;

private:
    void    InitBitmaps();
    
public:
    virtual void Serialize(CArchive& ar);
};










/////////////////////////////////////////////////////////////
//                                                         //
// class CGoScrollBar -- CGoScrollBar类实现                  //
//														   //
/////////////////////////////////////////////////////////////
class CGoScrollBar : public CGoRectangle
{
    DECLARE_SERIAL_CELL(CGoScrollBar)
public:
    CGoScrollBar();  // for serialization
    CGoScrollBar(CRecordNode* pRecNode, CPoint location, CSize size);
    virtual ~CGoScrollBar();
    virtual CGoObject* Copy() const;
    void UpdateLayout();

    // GO overrides
    // support for doing buttons (for Scrolling)

    virtual BOOL DoLButtonDown(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView);
    virtual BOOL DoButtonDownLeave(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView);
    virtual BOOL DoButtonDownEnter(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView);
    virtual BOOL DoLButtonUp(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView);
    virtual BOOL DoLButtonDblClk(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView);

    enum GoButtonStates {
        GoButtonStateUp=1, 
        GoButtonStateDown,
        GoButtonStateDisabled,
        GoButtonStateToggled
        };

    enum GoButtonIds {
        GoButtonIdUpArrow=1, 
        GoButtonIdDownArrow,
        GoButtonIdPageUp,
        GoButtonIdPageDown,
        GoButtonIdThumb,
        GoButtonIdNone
        };

    void    EnableButton(BOOL bEnable);
    virtual void SetButtonState(int nState);
    virtual int GetButtonState();
    //virtual BOOL DoUncapturedMouseMove(UINT nFlags, CPoint pointDP, 
    //                                   CPoint pointLP, CClientDC* pDC, CGoView* pView);

    BOOL DoTimer(CGoView* pView);

protected:
    void DoScroll();


// Attributes

    CRecordNode*    m_pRecordNode;
    CRect           m_rectUpButton;
    CRect           m_rectDownButton;
    CRect           m_rectThumbButton;
    CGoView*        m_pTimerView;
    int             m_nState;
    int             m_nClickOn;

public:

// Implementation

   CRecordNode*    RecNode();

protected:                  
 
// Operations

public:
    virtual BOOL    DrawObject(CDC* pDC);
    void            Update();
    
// Helper functions

protected:
    void Initialize();
    
public:
    virtual void Serialize(CArchive& ar);
};







/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordArrowLink -- CRecordArrowLink类实现                  //
//														   //
/////////////////////////////////////////////////////////////
class CStroke;
class CGoPort;
class CRecordArrowLink : public CGoLink 
{
    enum Direction {right, left, up, down, horizontal, vertical};
    DECLARE_SERIAL_CELL(CRecordArrowLink)
public:
    CRecordArrowLink();
    CRecordArrowLink(CGoPort* pFrom, CGoPort* pTo);
    virtual ~CRecordArrowLink();

protected:

// Attributes

public:

// Implementation
    virtual CPoint Path(CPoint ptCur, CPoint ptTo, Direction butNot);
    //	virtual void LayoutLabel(int x, int y);

protected:
    
// Operations
public:
	virtual void AutoStroke();

// Helper functions
protected:

public:
    virtual void Serialize(CArchive& ar);


};

/////////////////////////////////////////////////////////////////////////// 

#endif //  _GORECNOD_H_
*/

#ifndef _GORECNOD_H_
#define _GORECNOD_H_

//GO++ header
#include "go.h"
#include "goobject.h"
#include "gorect.h"
#include "goarea.h"
#include "gotext.h"
#include "godoc.h"
#include "goview.h"
#include "goport.h"
#include "golink.h"

#include "Base.h"

#define   CELL_START	       0
#define   CELL_MID          1
#define   CELL_END          2
/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordNode -- CRecordNode类实现                  //
//														   //
/////////////////////////////////////////////////////////////
class CRecordNodeRect;
class CRecordField;
class CRecordLabel;
class CRecordPort;
class CGoScrollBar;

class CCellObject;
class CRecordNode : public CGoArea
{
    DECLARE_SERIAL_CELL(CRecordNode)
public:
	CRecordNode();
    virtual ~CRecordNode();
    virtual CGoObject* Copy() const;
    void Initialize(CPoint location,int nRecWith,long nMaxFields, const CString& sLabel,UINT nNodePos = CELL_MID,BOOL bSelected = TRUE);

    // GO overrides
    void GeometryChange(CRect* pRectPrevious);
    CGoObject* RedirectSelection();

    // other functions
    void UpdatePositions(CGoObject* pChildNotToMove, CPoint offset);
    void Update();  
    //: Force a refresh, use new color parameters
    void LayoutChildren();

    void SetLabel(const CString& sLabel);

    void SetRecordNodeRect(CRecordNodeRect* pRNR) {m_pRecNodeRect = pRNR;}
    CRecordNodeRect*  RecNodeRect() {return  m_pRecNodeRect;}

    void SetRecLabel(CRecordLabel* pLabel) {m_pRecLabel = pLabel;}
    CRecordLabel* RecLabel() {return m_pRecLabel;}

    void SetScrollBar(CGoScrollBar* pBar) {m_pScrollBar = pBar;}
    CGoScrollBar* ScrollBar() {return m_pScrollBar;}
    BOOL ScrollBarVisible();
    int  ScrollBarWidth();

    void    SetScrolled(long n);
    long    Scrolled();
    void    ScrollDown();
    void    ScrollUp();

    long    FieldsVisible() {return m_nFieldsVisible;}

    /* virtual overridables to affect appearance */

    virtual int  FieldPadLeft();
    virtual void SetFieldPadLeft(int nOffset);
    virtual int  FieldPadRight();
    virtual void SetFieldPadRight(int nPad);

    virtual int  EdgeStyle();
    virtual void SetEdgeStyle(int nEdge);
   
    virtual COLORREF Record_BG_RGB();
    virtual void SetRecord_BG_RGB(COLORREF rgb);
    virtual COLORREF Record_HDR_RGB();
    virtual void SetRecord_HDR_RGB(COLORREF rgb);
    virtual COLORREF Record_HDR_Selected_RGB();
    virtual void SetRecord_HDR_Selected_RGB(COLORREF rgb);
    virtual COLORREF Header_Text_RGB();
    virtual void SetHeader_Text_RGB(COLORREF rgb);
    virtual COLORREF Header_Text_Selected_RGB();
    virtual void SetHeader_Text_Selected_RGB(COLORREF rgb);
    virtual COLORREF Field_Text_RGB();
    virtual void SetField_Text_RGB(COLORREF rgb);
    virtual COLORREF Field_Text_Selected_RGB();
    virtual void SetField_Text_Selected_RGB(COLORREF rgb);
    virtual COLORREF Field_Selected_RGB();
    virtual void SetField_Selected_RGB(COLORREF rgb);

    virtual BOOL LabelsEditable();

    virtual int HeaderHeight();
    virtual int FieldHeight();

	long    GetFieldCounts() { return m_nFields; }
	void    SetMaxFields(long nMaxFields) { m_nMaxFields = nMaxFields; }
	long    GetMaxFields(long nMaxFields) { return m_nMaxFields; }

protected:

// Attributes
	long                m_nMaxFields;
    long                m_nFields;
    CRecordNodeRect*    m_pRecNodeRect;
    CRecordLabel*       m_pRecLabel;
    CGoScrollBar*       m_pScrollBar;
    long                m_nMinWidth;
    long                m_nMinLayoutWidth;  // computed min with left and right Pad added in.
    long                m_nScrolled;        // number of fields that are scrolled/hidden.
    long                m_nFieldsVisible;   // # of fields visible

    //: TRUE if node has a header bar.

    static COLORREF RECORD_BG_RGB;
    static COLORREF RECORD_HDR_RGB;
    static COLORREF RECORD_HDR_SELECTED_RGB;
    static COLORREF HEADER_TEXT_RGB;
    static COLORREF HEADER_TEXT_SELECTED_RGB;
    static COLORREF FIELD_TEXT_RGB;
    static COLORREF FIELD_TEXT_SELECTED_RGB;
    static COLORREF FIELD_SELECTED_RGB;

public:
    static int EDGE_STYLE;
    
    static int FIELD_HEIGHT;
    static int HEADER_HEIGHT;

    static int FIELD_PAD_LEFT;
    static int FIELD_PAD_RIGHT;
    static int FIELD_MINWIDTH;

    static BOOL LABELS_EDITABLE;

public:

// Implementation
    CRecordField*   AddField(const CString& sFieldName, DWORD lParam);
    CRecordField*   FindFieldWithlParam(DWORD lParam) const;
    CRecordField*   FindFieldWithIndex(int nIndex) const;
    CGoLink*        NewLink(CRecordField* from, CRecordField* to);

    long     Fields() {return m_nFields;}
    int      GetFieldOffset(int index);

    int      MinWidth() {return m_nMinWidth;}
    void     SetMinWidth(int nMin) {m_nMinWidth = nMin;}
    long     MinLayoutWidth() {return m_nMinLayoutWidth;}

public:
    virtual void Serialize(CArchive& ar);

/////////////////////////////////////////
//对Cell支持的属性和方法
public:	
	BOOL      haveChildPort(CRecordPort *pPort, UINT &nTagIndex);
	void	  bindCellObj(CCellObject *pCellObj) { m_pCellObj = pCellObj; }
	CCellObject* getCellObj() { return m_pCellObj; }
	void      refCellData();
	UINT      getNodePos() { return m_nNodePos; }	
	UINT      getFields() { return m_nFields; }
private:
	CCellObject *m_pCellObj;
	UINT         m_nNodePos;
};








/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordNodeRect -- CRecordNodeRect类实现                  //
//														   //
/////////////////////////////////////////////////////////////

class CRecordNodeRect : public CGoRectangle
{
    DECLARE_SERIAL_CELL(CRecordNodeRect)
public:
    //CRecordNodeRect(CRecordNode* pRecNode, CRect* pRect);
    CRecordNodeRect();  // for serialization
    CRecordNodeRect(CRecordNode* pRecNode, CPoint location, CSize size);
    virtual ~CRecordNodeRect();
    virtual CGoObject* Copy() const;

    // GO overrides

    virtual void GeometryChange(CRect* pRectPrevious);
    virtual BOOL HandleResizing(CClientDC* pDC, CGoView* pView, CRect* pRect, 
                    CPoint Point, int nHandleHit, int nEvent, 
                    int nMinWidth = MIN_OBJECT_ON_RESIZE, int nMinHeight = MIN_OBJECT_ON_RESIZE);  
    virtual BOOL DoLButtonClick(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView);

	virtual void ShowSelectionHandles(CGoSelection* pSelection);
	virtual void LostSelection(CGoSelection* pSelection);

protected:

// Attributes

    CRecordNode*    m_pRecordNode;
    long            m_nSelectedField;
public:

// Implementation
   CRecordNode*    RecNode();

protected:                  
 
// Operations

public:
    virtual BOOL    DrawObject(CDC* pDC);
    void            Update();
    
// Helper functions

protected:
    void Initialize();
    
public:
    virtual void Serialize(CArchive& ar);
};







/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordField -- CRecordField类实现                  //
//														   //
/////////////////////////////////////////////////////////////

class CRecordField : public CGoText
{
    DECLARE_SERIAL_CELL(CRecordField)

public:
    CRecordField(CRecordNode* pRecNode, const CString& sLabel, DWORD lParam, int nIndex,UINT nNodePos); 
    CRecordField();
    virtual ~CRecordField();
    virtual CGoObject* Copy() const;
    virtual void DoStartEdit(CGoView* pView, CPoint ptCursorSP);
    virtual void DoEndEdit(CGoView* pView);
    virtual void GeometryChange(CRect* pRectPrevious);

    void        SetPort(CRecordPort* pPort) { m_pPort = (CGoPort *)pPort; }
	CGoPort*    GetPort() { return m_pPort; }

    void Initialize();

    BOOL UpdateLayout();
    void UpdateLayoutPorts();
    void Update(); 
    void ForceLabelWidth(int nWidth);

    DWORD   GetlParam() {return m_lParam;}
    int     GetIndex() {return m_nIndex;}

protected:

// Attributes 
	CGoPort*        m_pPort;

    CRecordNode*    m_pRecordNode;
    long            m_nIndex;
    DWORD           m_lParam;
    CString         m_sFullLabel;       // the full, non-truncated label
	CString         m_sFullLabelBak;
	UINT            m_nNodePos;

protected:                  
   CRecordNode*    RecNode();

protected:
    BOOL IsScrolledOffTop();

public:
    virtual void Serialize(CArchive& ar);

};









/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordLabel -- CRecordLabel类实现                  //
//														   //
/////////////////////////////////////////////////////////////

class CRecordLabel : public CGoText
{
    DECLARE_SERIAL_CELL(CRecordLabel)

public:
    CRecordLabel(CRecordNode* pNode, CPoint point, CSize size, const CString sLabel);
    CRecordLabel();
    virtual ~CRecordLabel();
    virtual CGoObject* Copy() const;

    void Initialize();
    virtual void UpdateLayout();
    virtual void DoStartEdit(CGoView* pView, CPoint ptCursorSP);
	virtual void DoEndEdit(CGoView* pView /* == NULL */);

protected:

// Attributes
    CRecordNode*    m_pRecordNode;
	CString         m_strLab;
public:

// Implementation

protected:                  
 
// Operations
   CRecordNode*    RecNode();

public:
    
// Helper functions

protected:
public:
    virtual void Serialize(CArchive& ar);

};










/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordNode -- CRecordNode类实现                  //
//														   //
/////////////////////////////////////////////////////////////
#define PORT_ENTER  0
#define PORT_OUT    1

static SIZE record_port_sizes[] = 
{
    {5,5},      /* dot */
    {5,5}       /* dot */
};

class CRecordPort : public CGoPort
{
    DECLARE_SERIAL_CELL(CRecordPort)
public:
    CRecordPort();
    CRecordPort(CRecordNode* pRecNode, CPoint pPoint, /*int nBitMapId,*/ int nToSide, int nFromSide, int nFieldIndex, int nPortFlag);
    virtual CGoObject* Copy() const;     

    int GetFieldIndex() {return m_nFieldIndex;}
	CGoLink * GetToLink();

    static CBitmap*  m_pPortBitmapRecord;        // the bitmap "strip" with all the port bitmaps
    static CBitmap*  m_pPortBitmapRecordMask;    // corresponding mask bitmap for transparent blits

	int           m_nPortFlag;
	CRecordNode* RecNode() { return m_pRecordNode; }

protected:
// Port Bitmap handlers
    virtual CBitmap* GetPortBitmap() {return m_pPortBitmapRecord;}
    virtual CBitmap* GetPortBitmapMask() {return m_pPortBitmapRecordMask;}
    virtual int GetPortWidth();
    virtual int GetPortHeight();
    virtual int GetPortOffset();
    virtual int PortMax();

protected:    
    int     m_nFieldIndex;
    CRecordNode*    m_pRecordNode;

private:
    void    InitBitmaps();
    
public:
    virtual void Serialize(CArchive& ar);
};










/////////////////////////////////////////////////////////////
//                                                         //
// class CGoScrollBar -- CGoScrollBar类实现                  //
//														   //
/////////////////////////////////////////////////////////////
class CGoScrollBar : public CGoRectangle
{
    DECLARE_SERIAL_CELL(CGoScrollBar)
public:
    CGoScrollBar();  // for serialization
    CGoScrollBar(CRecordNode* pRecNode, CPoint location, CSize size);
    virtual ~CGoScrollBar();
    virtual CGoObject* Copy() const;
    void UpdateLayout();

    // GO overrides
    // support for doing buttons (for Scrolling)

    virtual BOOL DoLButtonDown(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView);
    virtual BOOL DoButtonDownLeave(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView);
    virtual BOOL DoButtonDownEnter(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView);
    virtual BOOL DoLButtonUp(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView);
    virtual BOOL DoLButtonDblClk(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView);

    enum GoButtonStates {
        GoButtonStateUp=1, 
        GoButtonStateDown,
        GoButtonStateDisabled,
        GoButtonStateToggled
        };

    enum GoButtonIds {
        GoButtonIdUpArrow=1, 
        GoButtonIdDownArrow,
        GoButtonIdPageUp,
        GoButtonIdPageDown,
        GoButtonIdThumb,
        GoButtonIdNone
        };

    void    EnableButton(BOOL bEnable);
    virtual void SetButtonState(int nState);
    virtual int GetButtonState();
    //virtual BOOL DoUncapturedMouseMove(UINT nFlags, CPoint pointDP, 
    //                                   CPoint pointLP, CClientDC* pDC, CGoView* pView);

    BOOL DoTimer(CGoView* pView);

protected:
    void DoScroll();


// Attributes

    CRecordNode*    m_pRecordNode;
    CRect           m_rectUpButton;
    CRect           m_rectDownButton;
    CRect           m_rectThumbButton;
    CGoView*        m_pTimerView;
    int             m_nState;
    int             m_nClickOn;

public:

// Implementation

   CRecordNode*    RecNode();

protected:                  
 
// Operations

public:
    virtual BOOL    DrawObject(CDC* pDC);
    void            Update();
    
// Helper functions

protected:
    void Initialize();
    
public:
    virtual void Serialize(CArchive& ar);
};







/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordArrowLink -- CRecordArrowLink类实现                  //
//														   //
/////////////////////////////////////////////////////////////

class CStroke;
class CGoPort;
class CRecordArrowLink : public CGoLink 
{
    enum Direction {right, left, up, down, horizontal, vertical};
    DECLARE_SERIAL_CELL(CRecordArrowLink)
public:
    CRecordArrowLink();
    CRecordArrowLink(CGoPort* pFrom, CGoPort* pTo);
    virtual ~CRecordArrowLink();

protected:

// Attributes

public:

// Implementation
	virtual void GainedSelection(CGoSelection* pSelection);
	virtual void LostSelection(CGoSelection* pSelection);

    virtual CPoint Path(CPoint ptCur, CPoint ptTo, Direction butNot);
    //	virtual void LayoutLabel(int x, int y);

protected:
    
// Operations
public:
	virtual void AutoStroke();

// Helper functions
protected:

public:
    virtual void Serialize(CArchive& ar);


};

/////////////////////////////////////////////////////////////////////////// 

#endif //  _GORECNOD_H_
