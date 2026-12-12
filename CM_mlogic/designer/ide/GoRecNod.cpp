/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */

#include "stdafx.h"
#include "resource.h"

//CELL header
#include "Base.h"
#include "CellObject.h"
#include "SCEDoc.h"
#include "GInfo.h"

//SCE header
#include "GoRecNod.h"

//added by zhst
#include "mainfrm.h"
#include "golib.h"  //GO++ header
#include "goapp.h"  //GO++ header
#include "SCE.h"
#include "CellSmp.h"
//

/*
#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif 

/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordNode -- CRecordNode类实现                  //
//														   //
/////////////////////////////////////////////////////////////

// Define the colors used by background and header
//(light yellow) #define RECORD_BG_RGB   RGB(252,247,176)
//(light green) #define RECORD_HDR_RGB  RGB(189,255,189)

COLORREF CRecordNode::RECORD_BG_RGB           = RGB(220,220,220); //2-n字段背景颜色

COLORREF CRecordNode::RECORD_HDR_RGB          = RGB(160,160,160); //0头字段背景颜色
COLORREF CRecordNode::RECORD_HDR_SELECTED_RGB = RGB(90,90,180);   //头字段选中后背景颜色
COLORREF CRecordNode::FIELD_SELECTED_RGB      = RGB(190,190,255); //2-n字段背景颜色

COLORREF CRecordNode::HEADER_TEXT_RGB          = RGB(255,255,255);  //白色
COLORREF CRecordNode::HEADER_TEXT_SELECTED_RGB = RGB(255,255,255);   //** NOT USED YET

COLORREF CRecordNode::FIELD_TEXT_RGB          = RGB(0,0,0);         //黑色 ** also used for "label"
COLORREF CRecordNode::FIELD_TEXT_SELECTED_RGB = RGB(0,0,0);         //** NOT USED YET


int CRecordNode::FIELD_HEIGHT = 60; //70;  //55;  curber modi.
int CRecordNode::HEADER_HEIGHT = 80; //70;  curber modi.

int CRecordNode::EDGE_STYLE = EDGE_RAISED;

int CRecordNode::FIELD_PAD_LEFT = 15;
int CRecordNode::FIELD_PAD_RIGHT= 10;
int CRecordNode::FIELD_MINWIDTH = 150; //    -1 makes minimum be the whole label;

BOOL CRecordNode::LABELS_EDITABLE = TRUE;

IMPLEMENT_SERIAL(CRecordNode, CGoArea, 1)
CRecordNode::CRecordNode()
{
	m_nMaxFields = 5;
    m_nFields = 0;
    SetRecLabel(NULL);
    SetScrollBar(NULL);
    m_nScrolled = 0;

	m_pCellObj = 0;
}

void CRecordNode::Initialize(CPoint location,int nRecWith,long nMaxFields,const CString& sLabel,UINT nNodePos,BOOL bSelected)
{
	m_nMaxFields = nMaxFields;
    m_nFields = 0;
	m_nNodePos = nNodePos;

    SetRecLabel(NULL);
	
    // create the parts needed
	CSize size = CSize(nRecWith, CRecordNode::FIELD_HEIGHT*((nMaxFields>5)?5:nMaxFields-1) + CRecordNode::HEADER_HEIGHT);

    m_pRecNodeRect = new CRecordNodeRect(this, location, size);
	m_pRecNodeRect->SetResizable(TRUE); //curber add.
	if(!bSelected){
		m_pRecNodeRect->SetResizable(FALSE); //curber add.
		m_pRecNodeRect->SetSelectable(FALSE); //curber add.
	}
    AddChildAtHead(m_pRecNodeRect); 

    // optional label
    if (sLabel.GetLength() > 0) SetLabel(sLabel);    
    
    m_nMinWidth = FIELD_MINWIDTH;

    int min = 150;   //** MinLayoutWidth not set here..., no fields yet

    if (MinWidth() >= 0) {
        min = FieldPadLeft() +  FieldPadRight() + MinWidth();
    }
    if (RecNodeRect()->GetWidth() < min) {
        RecNodeRect()->SetSize(min, RecNodeRect()->GetHeight());
    }

    CGoScrollBar* pBar = new CGoScrollBar(this, location, size);
    AddChildAtTail(pBar); 
}

CRecordNode::~CRecordNode()
{
    delete  m_pCellObj;
}


/////////////////////////////////////////////////////////////////////////////
CGoObject* CRecordNode::Copy() const
{   
    CRecordNode* pRec = (CRecordNode*)CGoArea::Copy();     // call the base class to create the object
    ASSERT(pRec->IsKindOf(RUNTIME_CLASS(CRecordNode)));                  
    pRec->m_nFields = m_nFields;
    pRec->m_nMinWidth = m_nMinWidth;

//    CRecordNodeRect*    m_pRecNodeRect;
//    CGoText*            m_pTitleLabel;

    POSITION pos = pRec->GetFirstChildPos();
    while (pos) {
        CGoObject* pObj = pRec->GetNextChild(pos);
        // Is this layout needed?
        if (pObj->IsKindOf(RUNTIME_CLASS(CRecordField))) {
            CRecordField* f = (CRecordField*) pObj;
            f->UpdateLayout();
            if (f->GetWidth() > m_nMinWidth) pRec->m_nMinWidth = f->GetWidth();
        }  
        if (pObj->IsKindOf(RUNTIME_CLASS(CRecordNodeRect))) {
            pRec->SetRecordNodeRect((CRecordNodeRect*)pObj);
        }
        if (pObj->IsKindOf(RUNTIME_CLASS(CRecordLabel))) {
            pRec->SetRecLabel((CRecordLabel*)pObj);
        }

        if (pObj->IsKindOf(RUNTIME_CLASS(CRecordPort))) {
            CRecordPort* pPort = (CRecordPort*)pObj;
            CRecordField* pField = pRec->FindFieldWithIndex(pPort->GetFieldIndex());
            pField->SetPort(pPort);
        }
    }
    pRec->LayoutChildren();

    return pRec;
}

/////////////////////////////////////////////////////////////////////////////
void CRecordNode::GeometryChange(CRect* pRectPrevious)
{
    // No-op, because we don't want changes to the geometry of
    // the EdNode itself to modify the geometry of any of its kids, which
    // is what the CGoArea implementation would do.  All of the real
    // geometry work is done above in UpdatePositions and UpdateLayout.
    // (See the Notes at the beginning of this section.)

    
    //** This code added to handle auto-layout, note the danger of
    //** inappropriate recursion here with Layout calling this routine back.

    CRect rect = GetBoundingRect();
    m_pRecNodeRect->SetBoundingRectForce(rect.left, rect.top,
                                           rect.right, rect.bottom);

    LayoutChildren();

}

/////////////////////////////////////////////////////////////////////////////
CGoObject* CRecordNode::RedirectSelection()
{
    // selection has come to the CRecordNode (the CGoArea) via a GrabChildSelection,
    // so we must re-direct it to the RecNodeRect that really wants to be the selectable Unit.
    return RecNodeRect();
} 

/////////////////////////////////////////////////////////////////////////////
void CRecordNode::SetScrolled(long n)
{
    if (m_nScrolled == n) return;   // no-op?
    m_nScrolled = n;
    LayoutChildren();
}

long CRecordNode::Scrolled()
{
    return m_nScrolled;
}

/////////////////////////////////////////////////////////////////////////////
void CRecordNode::ScrollDown()
{
    int n = Scrolled();
    if (n < Fields()) SetScrolled(n+1); 
}

/////////////////////////////////////////////////////////////////////////////
void CRecordNode::ScrollUp()
{
    int n = Scrolled();
    if (n >= 1) SetScrolled(n-1); 
}

/////////////////////////////////////////////////////////////////////////////
BOOL CRecordNode::ScrollBarVisible()
{
    return (ScrollBar() && ScrollBar()->IsVisible());
}

int CRecordNode::ScrollBarWidth()
{
    if (ScrollBar()) return ScrollBar()->GetWidth();
    return 0;
}

/////////////////////////////////////////////////////////////////////////////
void CRecordNode::LayoutChildren()
{
    CPoint location = m_pRecNodeRect->GetTopLeft();
    
    // if MinWidth() == -1, then compute the minimum width from the widest field label
    // if >= 0, force the labels to fit into that width.

    int nMinWidth = 0;    // compute the max label

    // layout all of the field labels...
    m_nFieldsVisible = 0;
    BOOL bSBneeded = FALSE;
    POSITION pos = GetFirstChildPos();
    while (pos) {
        CGoObject* pObj = GetNextChild(pos);
        if (pObj->IsKindOf(RUNTIME_CLASS(CRecordField))) {
            CRecordField* f = (CRecordField*) pObj;
            BOOL bHidden = f->UpdateLayout();
            bSBneeded |= bHidden;
            if (!bHidden) m_nFieldsVisible++;
            if (f->GetWidth() > nMinWidth) nMinWidth = f->GetWidth();
        }  
    }

    if (RecLabel()) RecLabel()->UpdateLayout();

    if (ScrollBar()) {
        ScrollBar()->UpdateLayout();
        ScrollBar()->SetVisible(bSBneeded);
    }

    // if MinWidth = -1, then use min calculated above.  otherwise, use setting as is.
    if (MinWidth() >= 0) nMinWidth = MinWidth();

    // remember the minimum layout width
    m_nMinLayoutWidth = FieldPadLeft() + nMinWidth + FieldPadRight(); // pad the min

    // repaint the whole node
    Update();

}

/////////////////////////////////////////////////////////////////////////////
void CRecordNode::UpdatePositions(CGoObject* pChildNotToMove, CPoint offset)
{                         
    // Tell CGoObject not to Invalidate the region of the child, as the code here
    // takes responsibility for the whole CGoArea 
    
    SuspendChildUpdates();
    SetUpdateNeeded(TRUE);      // force a refresh of the current area
    
    // Move all of the kids, except the specified one, by offset
    // (This is a modified copy of the logic in CGoArea::GeometryChange for
    // handling the move case.)
    POSITION pos;
    for (pos = GetFirstChildPos(); pos != NULL;) 
    {
        CGoObject* pObject = (CGoObject*) GetNextChild(pos);
        if (pObject != pChildNotToMove) {
            CRect rect = pObject->GetBoundingRect();
            pObject->SetBoundingRect (rect.left + offset.x, rect.top + offset.y,
                                           rect.right + offset.x, rect.bottom + offset.y);
        }
    }                    
    
    // Now, turn on updates and force a repaint of the Area.
    ResumeChildUpdates();                                   
    SetUpdateNeeded(TRUE);      // force a refresh of the new area
}

/////////////////////////////////////////////////////////////////////////////
void CRecordNode::Update()
{
    SetUpdateNeeded(FALSE);
}

/////////////////////////////////////////////////////////////////////////////
int CRecordNode::GetFieldOffset(int index)
{
    if (index == 0) return 0;

    // index starts at zero
    // return the top of the record field

    if (Scrolled() > index) return 0;

    return (HeaderHeight() + ((index- Scrolled() -1) * FieldHeight()));

    //NB: note that implementation in draw logic will call this routine with an
    // index == # of fields, (i.e. not 0 to n-1, but 0-n)
}

/////////////////////////////////////////////////////////////////////////////
int CRecordNode::FieldHeight()
{
    // return the height of an individual field
    return FIELD_HEIGHT; // 55
}

/////////////////////////////////////////////////////////////////////////////
int CRecordNode::HeaderHeight()
{
   // return the height of the Header bar
   return HEADER_HEIGHT;   // 70
}

/////////////////////////////////////////////////////////////////////////////
int CRecordNode::FieldPadLeft()
{
    // return the distance from left hand side of record node to start of label.
    return FIELD_PAD_LEFT;
}
void CRecordNode::SetFieldPadLeft(int nOffset)
{
    // Set the distance from left hand side of record node to start of label.
    FIELD_PAD_LEFT = nOffset;
}

/////////////////////////////////////////////////////////////////////////////
int CRecordNode::FieldPadRight()
{
    // return the distance from right hand side of record node to end of label
    int nSB = 0;
    //if (ScrollBar() && ScrollBar()->IsVisible()) nSB = ScrollBar()->GetWidth();
    return FIELD_PAD_RIGHT + nSB;
}
void CRecordNode::SetFieldPadRight(int nOffset)
{
    // Set the distance from right hand side of record node to end of label.
    FIELD_PAD_RIGHT = nOffset;
}

/////////////////////////////////////////////////////////////////////////////
int CRecordNode::EdgeStyle()
{
    //: return the Edge Style as draw by Win32 DrawEdge
    return EDGE_STYLE;
}
void CRecordNode::SetEdgeStyle(int nEdge)
{
    //: sets the Edge Style as draw by Win32 DrawEdge
    EDGE_STYLE = nEdge;
    Update();
}


/////////////////////////////////////////////////////////////////////////////
COLORREF CRecordNode::Record_BG_RGB()
{
    // return the node's BG Color
    return RECORD_BG_RGB;
}
void CRecordNode::SetRecord_BG_RGB(COLORREF rgb)
{                           
    // set the node's background Color
    RECORD_BG_RGB = rgb;
    Update();
}

/////////////////////////////////////////////////////////////////////////////
COLORREF CRecordNode::Record_HDR_RGB()
{
    // return the Header Color
    return RECORD_HDR_RGB;
}
void CRecordNode::SetRecord_HDR_RGB(COLORREF rgb)
{
    //: set the Header Color
    RECORD_HDR_RGB = rgb;
    Update();
}

/////////////////////////////////////////////////////////////////////////////
COLORREF CRecordNode::Record_HDR_Selected_RGB()
{
    // return the Header Selected Color
    return RECORD_HDR_SELECTED_RGB;
}

void CRecordNode::SetRecord_HDR_Selected_RGB(COLORREF rgb)
{
    //: set the Header Selected Color 
    RECORD_HDR_SELECTED_RGB = rgb;
    Update();
}

/////////////////////////////////////////////////////////////////////////////
COLORREF CRecordNode::Field_Selected_RGB()
{
    // return the field background Selected Color
    return FIELD_SELECTED_RGB;
}
void CRecordNode::SetField_Selected_RGB(COLORREF rgb)
{
    //: set the Field background Color for selected field
    FIELD_SELECTED_RGB = rgb;
    Update();
}

/////////////////////////////////////////////////////////////////////////////
COLORREF CRecordNode::Header_Text_RGB()
{
    // return the HEADER text Color
    return HEADER_TEXT_RGB;
}

/////////////////////////////////////////////////////////////////////////////
COLORREF CRecordNode::Header_Text_Selected_RGB()
{
    // return the HEADER text Color
    return HEADER_TEXT_SELECTED_RGB;
}

/////////////////////////////////////////////////////////////////////////////
COLORREF CRecordNode::Field_Text_RGB()
{
    // return the field text Color
    return FIELD_TEXT_RGB;
}

/////////////////////////////////////////////////////////////////////////////
COLORREF CRecordNode::Field_Text_Selected_RGB()
{
    // return the Field Text Color for selected field
    return FIELD_TEXT_SELECTED_RGB;
}

void CRecordNode::SetHeader_Text_RGB(COLORREF rgb)
{
    //: set the HEADER text Color
    Update();
}

void CRecordNode::SetHeader_Text_Selected_RGB(COLORREF rgb)
{
    //: set the HEADER text Color
    Update();
}

void CRecordNode::SetField_Text_RGB(COLORREF rgb)
{
    //: set the field text Color
    Update();
}

void CRecordNode::SetField_Text_Selected_RGB(COLORREF rgb)
{
    //: set the Field Text Color for selected field
    Update();
}

/////////////////////////////////////////////////////////////////////////////
BOOL CRecordNode::LabelsEditable()
{
//: returns if labels are editable.  Used at Node Initialization
    return LABELS_EDITABLE;
}

/////////////////////////////////////////////////////////////////////////////
void CRecordNode::SetLabel(const CString& sLabel)
{
    // create the label if this is the first time set

    if (!RecLabel()) {
        CPoint location = RecNodeRect()->GetTopLeft();
        CRecordLabel* pRecLabel = new CRecordLabel(this, location, 
                                CSize(0,45), sLabel); //** label height parameter
        AddChildAtTail(pRecLabel);
        SetRecLabel(pRecLabel);
    }

    // Set a new Title
    RecLabel()->SetString(sLabel);
    RecLabel()->UpdateLayout();
}
/////////////////////////////////////////////////////////////////////////////
CRecordField* CRecordNode::AddField(const CString& sFieldName, DWORD lParam)
{
    // index for fields is zero based.
	if(m_nFields > m_nMaxFields)
		AfxMessageBox("超出Tag数目");

    CRecordField* f = new CRecordField(this, sFieldName, lParam, m_nFields, m_nNodePos);
    m_nFields++;
    AddChildAtTail(f);     // Let the CGoArea Manage these guys
    //f->UpdateLayout();
    LayoutChildren();
    return f;
}

CRecordField* CRecordNode::FindFieldWithlParam(DWORD lParam) const
{
    // Run through all of the objects owned by this area, looking for
    // record fields.  Return the CRecordField that matchs lParam (or
    // return NULL if none exists)
    

    POSITION pos = GetFirstChildPos();
    while (pos) {
        CGoObject* pObj = GetNextChild(pos);
        if (pObj->IsKindOf(RUNTIME_CLASS(CRecordField))) {
            CRecordField* f = (CRecordField*) pObj;
            if (f->GetlParam() == lParam) return f;
        }  
    }

    return NULL;    

}

CRecordField*  CRecordNode::FindFieldWithIndex(int nIndex) const
{
    // Run through all of the objects owned by this area, looking for
    // record fields.  Return the CRecordField that matchs lParam (or
  
		// return NULL if none exists)
    

    POSITION pos = GetFirstChildPos();
    while (pos) {
        CGoObject* pObj = GetNextChild(pos);
        if (pObj->IsKindOf(RUNTIME_CLASS(CRecordField))) {
            CRecordField* f = (CRecordField*) pObj;
            if (f->GetIndex() == nIndex) return f;
        }  
    }
    return NULL;    
}

/////////////////////////////////////////////////////////////////////////////
CGoLink* CRecordNode::NewLink(CRecordField* from, CRecordField* to)
{
    CGoLink* l = new CGoLink(from->GetPort(), to->GetPort());
    GetDocument()->AddObjectAtTail(l);     // Let the CGoArea Manage these guys
    return l;
}

BOOL CRecordNode::haveChildPort(CRecordPort *pPort, UINT &nTagIndex)
{

	return FALSE;
}

void  CRecordNode::refCellData()
{
	CString strCellName = m_pRecLabel->GetString();
	m_pCellObj->setCellName(strCellName);
}

/////////////////////////////////////////////////////////////////////////////
void CRecordNode::Serialize(CArchive& ar)
{
    CGoArea::Serialize(ar);
    if (ar.IsStoring())
    {       
        ar << m_nFields;
        ar << m_nMinWidth;
        ar << m_pRecNodeRect;
        ar << m_pRecLabel;
		ar << m_nNodePos;

		ar << m_nMaxFields;
		ar << m_pCellObj;
    }

    else
    {
        ar >> m_nFields;
        ar >> m_nMinWidth;
        ar >> m_pRecNodeRect;
        ar >> m_pRecLabel;
		ar >> m_nNodePos;

		ar >> m_nMaxFields;
		ar >> m_pCellObj;
    }

}
                     

/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordNodeRect -- CRecordNodeRect实现类                //
//														   //
/////////////////////////////////////////////////////////////

IMPLEMENT_SERIAL(CRecordNodeRect, CGoRectangle, 1)

CRecordNodeRect::CRecordNodeRect(CRecordNode* pRecNode, CPoint location,
		CSize size) : CGoRectangle(location, size)
{
    m_pRecordNode = pRecNode;
    Initialize();
    pRecNode->SetRecordNodeRect(this);
}

CRecordNodeRect::CRecordNodeRect() : CGoRectangle(CPoint(0,0), CSize(0,0))
{
    // for serialization only
    m_pRecordNode = NULL;
    m_nSelectedField = -2;  //  no selection
}

void CRecordNodeRect::Initialize()
{
    // GoDrawable attributes for background of "Record"
    SetStockPen(NULL_PEN);  // don't worry about border, that gets handled
    //SetStockBrush(LTGRAY_BRUSH);
    SetStockBrush(GoNoStock);
    SetBrushColor(RecNode()->Record_BG_RGB());
    
    m_nSelectedField = -2;  //  no selection
}

CRecordNodeRect::~CRecordNodeRect()
{
    // first, remove this object from the area
    
    CGoDocument* pDoc = GetDocument();
    
    
    // if doc is non-null, this object has been deleted, as opposed to
    // being dragged out by the parent area.

    if (pDoc) {
        pDoc->RemoveObject(this);

        // now, delete the parent

        delete m_pParentArea;
    }
}

void CRecordNodeRect::ShowSelectionHandles(CGoSelection* pSelection)
{
	m_nSelectedField = 0; //高度显示Header
	SetUpdateNeeded(TRUE);
	CGoRectangle::ShowSelectionHandles(pSelection);
}

void CRecordNodeRect::LostSelection(CGoSelection* pSelection)
{
	m_nSelectedField = -2; //全部不选中颜色
	SetUpdateNeeded(TRUE);
	CGoRectangle::LostSelection(pSelection);
}

/////////////////////////////////////////////////////////////////////////////
CGoObject* CRecordNodeRect::Copy() const
{   
    CRecordNodeRect* pObject = (CRecordNodeRect*)CGoRectangle::Copy();     // call the base class to create the object
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CRecordNodeRect)));                  
    return pObject;
}

/////////////////////////////////////////////////////////////////////////////
CRecordNode* CRecordNodeRect::RecNode()
{
    if (m_pRecordNode) return m_pRecordNode;
    // use GetParent in case of serialization
    CRecordNode* pNode = (CRecordNode*)GetParent();
    ASSERT(pNode->IsKindOf(RUNTIME_CLASS(CRecordNode)));
    m_pRecordNode = pNode;
    return pNode;
}

/////////////////////////////////////////////////////////////////////////////
void CRecordNodeRect::GeometryChange(CRect* pRectPrevious)
{
    // taken from FVP's EDNODE
    if (RecNode()) {
        int newWidth = abs(pRectPrevious->Size().cx);
        int newHeight = abs(pRectPrevious->Size().cy);
        if ((newWidth == GetWidth()) &&
            (newHeight == GetHeight())) {
            // Only handle case of moving.  Resizing is done with a
            // ghost rectangle and GeometryUpdated (below) will get
            // called on the end of a resize.
            CPoint offset;
            offset.x = GetTopLeft().x - pRectPrevious->TopLeft().x;
            offset.y = GetTopLeft().y - pRectPrevious->TopLeft().y;
            RecNode()->UpdatePositions(this, offset);
        }
    }
}          

/////////////////////////////////////////////////////////////////////////////
BOOL CRecordNodeRect::HandleResizing(CClientDC* pDC, CGoView* pView, CRect* pRect, 
                    CPoint Point, int nHandleHit, int nEvent, int , int )
{

    int min = RecNode()->MinLayoutWidth();

    if (RecNode()->MinWidth() >= 0) {
        min = RecNode()->FieldPadLeft() +  RecNode()->FieldPadRight() + RecNode()->MinWidth();
    }

    // execute the default resize logic, and apply object defaults for minimums
    CGoObject::HandleResizing(pDC, pView, pRect, Point, nHandleHit, nEvent, 
            min, RecNode()->HeaderHeight());

    // BUT ALWAYS DO THE SET/REDRAW
    
    //if (nEvent == WM_LBUTTONUP)
    SetBoundingRect(pRect); // the new size

    if (RecNode()) {
        RecNode()->LayoutChildren();
    }

    return FALSE;    // don't let the view draw the XOR'd rectangle    
}

/////////////////////////////////////////////////////////////////////////////
BOOL CRecordNodeRect::DoLButtonClick(UINT nFlags, CPoint pointDP, CPoint pointLP, 
                                     CClientDC* pDC, CGoView* pView)
{
	m_nSelectedField = 0;
    Update();

    return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
void CRecordNodeRect::Update()
{
    // called when ports change to force redraw of entire record 
    SetUpdateNeeded(FALSE);
}


BOOL CRecordNodeRect::DrawObject(CDC* pDC)
{
    //CGoRectangle::DrawObject(pDC);  // draw the background
    //** we're not use CGoRectangle or drawable here at all anymore.
    // Fill in the banner on the top.
    CRect rect = GetBoundingRect();
    CPoint tl = rect.TopLeft();
    int bottomLP = rect.bottom;

    // fill in the background rectangle
    pDC->FillSolidRect(rect, RecNode()->Record_BG_RGB());

    COLORREF rgbHeader;
    
    rgbHeader = RecNode()->Record_HDR_RGB();
    if (m_nSelectedField == 0) rgbHeader = RecNode()->Record_HDR_Selected_RGB();
  

    // check for at least one port
    int nPorts = RecNode()->Fields() + 1;   // NB: +1 is so that we get a hash mark under last item...
    if (nPorts == 0 || (tl.y - bottomLP < RecNode()->HeaderHeight())){
        // really short node.
        pDC->FillSolidRect(rect, rgbHeader);
        pDC->DrawEdge(rect, RecNode()->EdgeStyle(), BF_RECT);
        return TRUE;
    }

    // do the drawing in MM_TEXT, using Pixels coordinates...
    pDC->LPtoDP(rect); // convert logical point to device point
    int bottomDP = rect.bottom; // save for later

    // Now, before we switch to TEXT mode, remember all of the positions of
    // ports for the hash lines.
    
    CPoint headerBottom (0, tl.y - RecNode()->HeaderHeight());
    pDC->LPtoDP(&headerBottom);

    int* nHashMarks = new int[nPorts];
    
    for (int i = RecNode()->Scrolled()+1; i<nPorts; i++) {
        int y = tl.y - RecNode()->GetFieldOffset(i);
        if (y < bottomLP) {
            nPorts = i;
            break;  // don't fall off bottom of node
        }
        CPoint pt (0,y);
        pDC->LPtoDP(&pt);
        nHashMarks[i] = pt.y + 1;    // Save as DP  (plus one looks better)
    }

    if ((m_nSelectedField > 0) && m_nSelectedField < nPorts-1) { 
        CRect rectSel = GetBoundingRect();

        // select field
        //rectSel.top = rectSel.top - RecNode()->HeaderHeight() 
        //            - (m_nSelectedField * RecNode()->FieldHeight());
        rectSel.top = rectSel.top - RecNode()->GetFieldOffset(m_nSelectedField);
        int bottom = rectSel.top - RecNode()->FieldHeight();

        if (rectSel.bottom < bottom) rectSel.bottom = bottom;
        pDC->FillSolidRect(rectSel, RecNode()->Field_Selected_RGB());
    }

    int nOldDC = pDC->SaveDC();
    pDC->SetMapMode(MM_TEXT);
    pDC->SetViewportOrg(0,0);
    pDC->SetWindowOrg(0,0);

    // fill in the header color
    rect.bottom = headerBottom.y;
    pDC->FillSolidRect(rect, rgbHeader);

    // now, move down the rectangle drawing the horizontal lines 
    // for each field in the record.

    for (i = RecNode()->Scrolled()+1; i<nPorts; i++) {
        rect.bottom = nHashMarks[i];
        //if (m_nSelected 
        pDC->DrawEdge(rect, EDGE_ETCHED, BF_BOTTOM);
        GdiFlush();
        //rect.top = rect.bottom;
    }
    delete [] nHashMarks;

    // draw the border last so that the horizontal lines get written over on edges

    rect.bottom = bottomDP; // Restore rect

    pDC->DrawEdge(rect, RecNode()->EdgeStyle(), BF_RECT);

    pDC->RestoreDC(nOldDC);

    return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
void CRecordNodeRect::Serialize(CArchive& ar)
{
    CGoRectangle::Serialize(ar);
    if (ar.IsStoring())
    {       
        ar << m_pRecordNode;
        ar << m_nSelectedField;
    }
    else
    {
        ar >> m_pRecordNode;
        ar >> m_nSelectedField;
    }
}



/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordLabel -- CRecordLabel实现				   //
//														   //
/////////////////////////////////////////////////////////////

IMPLEMENT_SERIAL(CRecordLabel, CGoText, 1)

CRecordLabel::CRecordLabel(CRecordNode* pNode, CPoint point, CSize size, const CString sLabel) 
    : CGoText(point, size, sLabel)
{
    // actual location set after creation
	m_strLab = sLabel;
    m_pRecordNode = pNode;
    Initialize();
}

CRecordLabel::CRecordLabel() : CGoText(CPoint(0,0), CSize(0,0), _T(""))
{
    // for serialization only
	m_strLab = "";
}

/////////////////////////////////////////////////////////////////////////////
void CRecordLabel::Initialize()
{
    //SetTextColor(RecNode()->Field_Text_RGB());
    SetBkMode(TRANSPARENT);     //** is this correct for a label?
    SetSelectable(FALSE);
    SetEditable(RecNode()->LabelsEditable());
    SetAlignment(TextTopMiddle);
}

/////////////////////////////////////////////////////////////////////////////
CRecordLabel::~CRecordLabel()
{
}

/////////////////////////////////////////////////////////////////////////////
CGoObject* CRecordLabel::Copy() const
{   
    CRecordLabel* pLabel = (CRecordLabel*)CGoText::Copy();     // call the base class to create the object
    ASSERT(pLabel->IsKindOf(RUNTIME_CLASS(CRecordLabel)));                  
//    pField->    m_nFields = m_nFields;
    return pLabel;

}

/////////////////////////////////////////////////////////////////////////////
CRecordNode* CRecordLabel::RecNode()
{
    if (m_pRecordNode) return m_pRecordNode;
    CRecordNode* pNode = (CRecordNode*)GetParent();
    ASSERT(pNode->IsKindOf(RUNTIME_CLASS(CRecordNode)));                  
    m_pRecordNode = pNode;
    return pNode;
}

void CRecordLabel::UpdateLayout()
{
    // position label under node.
    SetSpotLocationOffset(spotTopCenter, RecNode()->RecNodeRect(),
                                      spotBottomCenter, 0, -10);
}

void CRecordLabel::DoEndEdit(CGoView* pView )
{
	CGoText::DoEndEdit(pView);
	
		//modified by zhst
//zhst
	if(pView == m_pPal)
	{
		CString strOldName;

		CGInfo* pGInfo = CSCEDoc::getGInfo(FALSE);
		CPaletteDoc *pDoc = m_nPalDoc;
		CCellObject* pCellObj =	m_pRecordNode->getCellObj();
		CString cellname = pCellObj->getCellName();
		strOldName = cellname;
		CCellSMP *pSMP = (CCellSMP*)pCellObj;					
		long ids = pSMP->GetCellID();
			
		CString tt = GetString();
		mapSMPNames::iterator it;
		CString name;
		
		BOOL bFound = FALSE;

		for(it = m_nSMPNames.begin();it != m_nSMPNames.end();it++)
		{
				long id = (*it).first;
				name = (*it).second;
				if(id != ids && name == tt)
				{
					bFound = TRUE;
					break;
				}
		}
		if(bFound)
		{
			CString t;
			t.LoadString(AFX_IDS_APP_TITLE);
			MessageBox(NULL,"SMP名字已经存在", t, 
      MB_ICONERROR | MB_OK);
			SetString(m_strLab);
			m_pRecordNode->refCellData();
			return;
		}
		else
		{
		
			for(it = m_nSMPNames.begin();it != m_nSMPNames.end();it++)
			{
				long id = (*it).first;
				name = (*it).second;
				if(id == ids)
				{
					m_nSMPNames.erase(it);
					name = 	GetString();
					m_nSMPNames.insert(std::make_pair(id,name));
					break;
				}
			}

			pDoc->SetTitle(name);
			pSMP->SetName(name);
			CString oldTitle = strOldName;
			CString newTitle = GetString();
			GetApp()->SetSCEDocTitle(oldTitle,newTitle,ids);

			//update all related smp
		
	CGoObject* pObj ;
	POSITION pos = pDoc->GetFirstObjectPos();
	while(pos != NULL)
	{
			pObj = pDoc->GetNextObject(pos);
			
			CGoObject* pParent = pObj->GetParent();
			if (pParent && pParent->IsKindOf(RUNTIME_CLASS(CRecordNode))) 
			{
        CRecordNode* pRecNode = (CRecordNode*)pParent;
				CCellObject* pCellObj = pRecNode->getCellObj();
				if(pCellObj == 0)		return;
			
			SMETYPE type = SME_NULL;
			type = pCellObj->getSMEType();

			CCellSMP* pSmp = (CCellSMP*)pCellObj;
			FollowList fList = pSmp->GetList();
			FollowList::iterator it1;
			for(it1 = fList.begin();it1 != fList.end();it1++)
			{
				FOLLOW follow =(*it1).second;
				CString Name ;
				CString RecvMsg;
				long id = (*it1).first;
				if(follow.Name == strOldName)
				{
					fList.erase(it1);
					follow.Name = GetString();
					fList.insert(std::make_pair(id,follow));					
					pSmp->SetList(fList);
					break;
				}
			}
		}
	}

			//
		}
	}
	else//zhst
	{
    CGInfo *pGInfo = CSCEDoc::getGInfo();
		if(pGInfo->haveCellName(GetString()))
		{
			CString t;
			t.LoadString(AFX_IDS_APP_TITLE);
			MessageBox(NULL,"元素名字已经存在", t, 
      MB_ICONERROR | MB_OK);
	
			SetString(m_strLab);
			return;
		}
	}


	//反馈名字
	m_pRecordNode->refCellData();
}

/////////////////////////////////////////////////////////////////////////////
void CRecordLabel::Serialize(CArchive& ar)
{
    CGoText::Serialize(ar);
    if (ar.IsStoring())
    {       
        ar << m_pRecordNode;
    }
    else
    {
        ar >> m_pRecordNode;
    }
}


/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordField -- CRecordField实现				   //
//														   //
/////////////////////////////////////////////////////////////
IMPLEMENT_SERIAL(CRecordField, CGoText, 1)

CRecordField::CRecordField(CRecordNode* pRecNode, const CString& sLabel, DWORD lParam, int nIndex, UINT nNodePos) 
    : CGoText(pRecNode->GetTopLeft(), CSize(0,pRecNode->FieldHeight()/4*3), sLabel)
{
    // actual location set after creation
    m_pRecordNode = pRecNode;
	m_pPort = NULL;
    m_nIndex = nIndex; 
    m_lParam = lParam;
    m_sFullLabel = sLabel;
	m_nNodePos = nNodePos;
    Initialize();
}

CRecordField::CRecordField() : CGoText(CPoint(0,0), CSize(0,0), _T(""))
{
    m_pRecordNode = NULL; //pRecNode;
    // for serialization only
	m_pPort = NULL;

}

/////////////////////////////////////////////////////////////////////////////
void CRecordField::Initialize()
{
    SetTextColor(RecNode()->Field_Text_RGB());
    SetBkMode(TRANSPARENT);
    SetSelectable(FALSE);
    SetEditable(FALSE);//TRUE);

    if (GetIndex() == 0) {
        SetTextColor(RecNode()->Header_Text_RGB());
        SetLineHeight(RecNode()->HeaderHeight()/4*3);
        UpdateLayout();
    }
	//curber add follow lines
	if(m_nIndex == 0){
		if(m_nNodePos != CELL_START){			
			m_pPort = new CRecordPort(m_pRecordNode,GetTopLeft(), PSLeft, PSNone, m_nIndex, PORT_ENTER);
			m_pPort->Initialize(); 
			RecNode()->AddChildAtHead(m_pPort);     // Let the CGoArea Manage these guys
			UpdateLayoutPorts();
		}
	}else{
		if(m_nNodePos != CELL_END){			
			m_pPort = new CRecordPort(m_pRecordNode,GetTopLeft(), PSNone, PSRight, m_nIndex, PORT_OUT);
			m_pPort->Initialize(); 
			RecNode()->AddChildAtHead(m_pPort);     // Let the CGoArea Manage these guys
			UpdateLayoutPorts();
		}
	}
	//end.
}

/////////////////////////////////////////////////////////////////////////////
CRecordField::~CRecordField()
{
}

/////////////////////////////////////////////////////////////////////////////
CGoObject* CRecordField::Copy() const
{   
    CRecordField* pField = (CRecordField*)CGoText::Copy();     // call the base class to create the object
    ASSERT(pField->IsKindOf(RUNTIME_CLASS(CRecordField)));                  

    pField->m_nIndex = m_nIndex;
    pField->m_lParam = m_lParam;
    pField->m_nNodePos = m_nNodePos;

    return pField;
}
/////////////////////////////////////////////////////////////////////////////
CRecordNode* CRecordField::RecNode()
{
    if (m_pRecordNode) return m_pRecordNode;
    CRecordNode* pNode = (CRecordNode*)GetParent();
    ASSERT(pNode->IsKindOf(RUNTIME_CLASS(CRecordNode)));                  
    m_pRecordNode = pNode;
    return pNode;
}

/////////////////////////////////////////////////////////////////////////////
void CRecordField::GeometryChange(CRect* pRectPrevious)      // Object has been moved/resized event
{
    CGoText::GeometryChange(pRectPrevious);
    //UpdateLayout();
}


/////////////////////////////////////////////////////////////////////////////
BOOL CRecordField::IsScrolledOffTop()
{
    if (RecNode()->Scrolled() == 0) return FALSE;
    
    if (m_nIndex == 0) return FALSE;
    
    return (RecNode()->Scrolled() >= m_nIndex);    
}


/////////////////////////////////////////////////////////////////////////////
BOOL CRecordField::UpdateLayout()
{
    // returns TRUE if Scrollbar needed.
    BOOL bSBneeded = FALSE;

    SuspendChildUpdates();
    SetUpdateNeeded(TRUE);      // force a refresh of the current area

    // Index doesn't change when this node moves, but might change when a
    // record field is inserted...   this code attempts to anticipate that.

    CRect rect = RecNode()->RecNodeRect()->GetBoundingRect();
    int y = rect.top - RecNode()->GetFieldOffset(m_nIndex);
    int yPad = (RecNode()->FieldHeight() - GetHeight()) / 2;
    if (m_nIndex == 0) {
        yPad = (RecNode()->HeaderHeight() - GetHeight()) / 2;
    }

    if (IsScrolledOffTop())
    {
        // a hidden, scrolled off the top field
        SetLocation(rect.left + RecNode()->FieldPadLeft(), rect.top - RecNode()->HeaderHeight() + (GetHeight() / 2)); 
        SetVisible(FALSE);
        bSBneeded = TRUE;
    }
    else if (y - GetHeight() > rect.bottom) 
    {
        // set the location of the field label
        
        // a visible field
        SetLocation(rect.left + RecNode()->FieldPadLeft(), y - yPad);

        if (RecNode()->MinWidth() > 0) {
            // make the minimum label width based on node width
            int newMin = RecNode()->RecNodeRect()->GetWidth() 
                    - RecNode()->FieldPadLeft() -  RecNode()->FieldPadRight();
            int nSB = 0;
            if (RecNode()->ScrollBarVisible()) nSB = RecNode()->ScrollBarWidth();
            if (m_nIndex == 0) nSB = 0; // no SB on header line
            newMin = newMin - nSB;
            if (newMin <= 0) newMin = 1;
            ForceLabelWidth(newMin);
        }
        else {
            // min width isn't specified, so grow node to fit new field if needed.
            int newMin = GetWidth() + RecNode()->FieldPadLeft() + RecNode()->FieldPadRight(); // pad the min
            int nSB = 0;
            if (RecNode()->ScrollBarVisible()) nSB = RecNode()->ScrollBarWidth();
            if (m_nIndex == 0) nSB = 0; // no SB on header line
            newMin = newMin + nSB;
            if (newMin > RecNode()->RecNodeRect()->GetWidth()) {
                // remember the minimum layout width
                //SetMinLayoutWidth(newMin);
                if (GetDocument()) GetDocument()->StartAutomation();
                RecNode()->RecNodeRect()->SetSize(newMin, RecNode()->RecNodeRect()->GetHeight());//** recursive?
                if (GetDocument()) GetDocument()->EndAutomation();
            }

        }

        SetVisible(TRUE);
    }
    else {
        // oops, fell off bottom of node
        // set y pos up by 1/2 so that the ports look reasonable.
        SetLocation(rect.left + RecNode()->FieldPadLeft(), rect.bottom + (GetHeight()/2)); 
        SetVisible(FALSE);
        bSBneeded = TRUE;
    }

    // make the port follow along

    UpdateLayoutPorts();

    // Now, turn on updates and force a repaint of the Area.
    ResumeChildUpdates();                                   
    SetUpdateNeeded(TRUE);      // force a refresh of the new area

    return bSBneeded;
}

/////////////////////////////////////////////////////////////////////////////
void CRecordField::ForceLabelWidth(int nWidth)
{
    // Force the string to fit in the nWidth space, by truncating with "..." if needed.
    // a width of -1 means no width, don't truncate.

    CString s;
    SetString(m_sFullLabel);  // GetWidth() below relies on SetString.

    if (nWidth == -1) {
        return;   // don't truncate
    }

    int len = m_sFullLabel.GetLength();

    LPCTSTR start = LPCTSTR (m_sFullLabel); 
    LPCTSTR end = start + len;

    while (GetWidth() > nWidth && end > start) {
        // CString's .Left doesn't understand MBCS, so we must use tcsdec here
        end = _tcsdec(start, end);
        s = m_sFullLabel.Left(end-start);
        s = s + _T("...");
        SetString(s);
    }

}

/////////////////////////////////////////////////////////////////////////////
void CRecordField::DoStartEdit(CGoView* pView, CPoint ptCursorSP)
{
    //use the full label, not the truncated one
    SetString(m_sFullLabel);
	m_sFullLabelBak = m_sFullLabel;
    CGoText::DoStartEdit(pView, ptCursorSP);
}

void CRecordField::DoEndEdit(CGoView* pView )
{
    CGoText::DoEndEdit(pView);
    m_sFullLabel = GetString();
	if(m_sFullLabel == ""){
		AfxMessageBox("必须输入名字");
		m_sFullLabel = m_sFullLabelBak;
		m_sFullLabelBak = "";
	}
    UpdateLayout(); // this will do the appropriate ForceLabelWidth
}

/////////////////////////////////////////////////////////////////////////////
void CRecordField::UpdateLayoutPorts()
{
    CPoint  labelPt = GetSpotLocation(spotLeftCenter);  // get the middle point
    CRect   rect = RecNode()->RecNodeRect()->GetBoundingRect();

	if(m_pPort){
		CRecordPort *pTmpPort = (CRecordPort *)m_pPort;
		if (pTmpPort->m_nPortFlag == PORT_ENTER) {
			pTmpPort->SetSpotLocation(spotCenter, CPoint(rect.left, labelPt.y));
		}

		if (pTmpPort->m_nPortFlag == PORT_OUT) {
		    m_pPort->SetSpotLocation(spotCenter, CPoint(rect.right, labelPt.y));
		}
	}
}

/////////////////////////////////////////////////////////////////////////////
void CRecordField::Update()
{
    // called when ports change to force redraw of entire record 
    SetUpdateNeeded(FALSE);
}

void CRecordField::Serialize(CArchive& ar)
{
    CGoText::Serialize(ar);
    if (ar.IsStoring())
    {       
        ar << m_pPort;
        ar << m_pRecordNode;
        ar << m_nIndex;
        ar << m_lParam;
        ar << m_sFullLabel;

		ar << m_sFullLabelBak;
		ar << m_nIndex;
		ar << m_nNodePos;
    }
    else
    {
        ar >> m_pPort;
        ar >> m_pRecordNode;
        ar >> m_nIndex;
        ar >> m_lParam;
        ar >> m_sFullLabel;

		ar >> m_sFullLabelBak;
		ar >> m_nIndex;
		ar >> m_nNodePos;
    }


}


/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordPort -- CRecordPort类实现                  //
//														   //
/////////////////////////////////////////////////////////////

CBitmap*     CRecordPort::m_pPortBitmapRecord = NULL;       // must be initialized by CRecordPort  
CBitmap*     CRecordPort::m_pPortBitmapRecordMask = NULL;   // ditto

IMPLEMENT_SERIAL(CRecordPort, CGoPort, 2)
CRecordPort::CRecordPort()
{
    // this empty constructor should be used by serialization only
	m_nPortFlag = PORT_OUT;
    InitBitmaps();
    m_nFieldIndex = -1;
}

CRecordPort::CRecordPort(CRecordNode* pRecNode, 
CPoint location,  int nToSide, int nFromSide, int nFieldIndex,int nPortFlag)
    : CGoPort(location, 0, nToSide, nFromSide)
{
	m_nPortFlag	= nPortFlag;
    InitBitmaps();
    m_nFieldIndex = nFieldIndex;
	m_pRecordNode = pRecNode;
}

/////////////////////////////////////////////////////////////////////////////
CGoObject* CRecordPort::Copy() const
{   
    CRecordPort* pPort = (CRecordPort*)CGoPort::Copy();     // call the base class to create the object
    ASSERT(pPort->IsKindOf(RUNTIME_CLASS(CRecordPort)));                  
    pPort->m_nFieldIndex = m_nFieldIndex;
    return pPort;

}

/////////////////////////////////////////////////////////////////////////////
void CRecordPort::InitBitmaps()
{
    if (m_pPortBitmapRecord == NULL) {
        m_pPortBitmapRecord = new CBitmap;    // CGoAppMixIn will delete on ExitGoInstance
        m_pPortBitmapRecord->LoadBitmap(IDB_RECORD_PORTS);
        m_pPortBitmapRecordMask = new CBitmap;    // CGoAppMixIn will delete on ExitGoInstance
        m_pPortBitmapRecordMask->LoadBitmap(IDB_RECORD_PORTS_MASK);
    }
	//用户可以自己建立Link
    SetUserCreatedLinks(TRUE); //curber modi： SetUserCreatedLinks(FALSE);
}


/////////////////////////////////////////////////////////////////////////////
// Almost any use of CGoPort will override the following Port Bitmap Functions...

/////////////////////////////////////////////////////////////////////////////

int CRecordPort::PortMax()                          // Must be overriden
{
    return 1;
}

void CRecordPort::Serialize(CArchive& ar)
{
    CGoPort::Serialize(ar);
    if (ar.IsStoring())
    {       
        ar << m_nFieldIndex;
		ar << m_nPortFlag;

		ar << m_pRecordNode;
    }
    else
    {
        ar >> m_nFieldIndex;
		ar >> m_nPortFlag;

		ar >> m_pRecordNode;
    }
}

/////////////////////////////////////////////////////////////////////////////
int CRecordPort::GetPortWidth()        // default is 16
{
    return record_port_sizes[GetBitmapId()].cx;
}

/////////////////////////////////////////////////////////////////////////////
int CRecordPort::GetPortHeight()       // default is 16
{
    return record_port_sizes[GetBitmapId()].cy;
}

/////////////////////////////////////////////////////////////////////////////
int CRecordPort::GetPortOffset()       // default is 16*BitmapId
{
    return 16*GetBitmapId();
}

CGoLink* CRecordPort::GetToLink()
{
	if(PSRight == GetToSide()) //这不是To Port.
		return 0;

	UINT nLinks = m_oblistLinks.GetCount();
	if(nLinks <= 0 ){//To Port只有一条Link
		return 0;		
	}

	if(nLinks > 1)
		AfxMessageBox("警告：ToPort的Linked数大于1");		

	return (CGoLink*)m_oblistLinks.GetHead(); //唯一ToLink

}

/////////////////////////////////////////////////////////////
//                                                         //
// class CGoScrollBar -- CGoScrollBar类实现                //
//														   //
/////////////////////////////////////////////////////////////

IMPLEMENT_SERIAL(CGoScrollBar, CGoRectangle, 1)

CGoScrollBar::CGoScrollBar(CRecordNode* pRecNode, CPoint location,
		CSize size) : CGoRectangle(location, size)
{
    m_pRecordNode = pRecNode;
    Initialize();
    pRecNode->SetScrollBar(this);
    m_pTimerView = NULL;
}

CGoScrollBar::CGoScrollBar() : CGoRectangle(CPoint(0,0), CSize(0,0))
{
    // for serialization only
    m_pRecordNode = NULL;
    m_pTimerView = NULL;
}

void CGoScrollBar::Initialize()
{
    SetResizable(FALSE);
    SetSelectable(TRUE);

    // GoDrawable attributes for background of "Record"
    SetStockPen(NULL_PEN);  // don't worry about border, that gets handled
    SetStockBrush(GoNoStock);
    SetBrushColor(RGB(230,230,230));             //::GetSysColor(COLOR_SCROLLBAR)
    UpdateLayout();
    m_nClickOn = GoButtonIdNone;
}

CGoScrollBar::~CGoScrollBar()
{
    // first, remove this object from the area
    
    CGoDocument* pDoc = GetDocument();
    if(m_pTimerView) m_pTimerView->GoCancelTimer(this);  // cancel no matter what - Go handles case of not enabled
    m_pTimerView = NULL;
    
    
    // if doc is non-null, this object has been deleted, as opposed to
    // being dragged out by the parent area.

    if (pDoc) {
        pDoc->RemoveObject(this);

        // now, delete the parent

        delete m_pParentArea;
    }
}

/////////////////////////////////////////////////////////////////////////////
CGoObject* CGoScrollBar::Copy() const
{   
    CGoScrollBar* pObject = (CGoScrollBar*)CGoRectangle::Copy();     // call the base class to create the object
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGoScrollBar)));                  
    return pObject;
}

/////////////////////////////////////////////////////////////////////////////
CRecordNode* CGoScrollBar::RecNode()
{
    if (m_pRecordNode) return m_pRecordNode;
    // use GetParent in case of serialization
    CRecordNode* pNode = (CRecordNode*)GetParent();
    ASSERT(pNode->IsKindOf(RUNTIME_CLASS(CRecordNode)));
    m_pRecordNode = pNode;
    return pNode;
}

void CGoScrollBar::UpdateLayout()
{
    int nOffset = 0; 

    nOffset = RecNode()->HeaderHeight();

    SetSize(50, RecNode()->RecNodeRect()->GetHeight()-nOffset);
    // position label under node.
    SetSpotLocationOffset(spotTopRight, RecNode()->RecNodeRect(),
                                      spotTopRight, 0, -nOffset);
}

/////////////////////////////////////////////////////////////////////////////
void CGoScrollBar::Update()
{
    // called when ports change to force redraw of entire record 
    SetUpdateNeeded(FALSE);
}


BOOL CGoScrollBar::DrawObject(CDC* pDC)
{
    if (!IsVisible()) return TRUE;
    
    //CGoRectangle::DrawObject(pDC);  // draw the background

    COLORREF clrBtn = ::GetSysColor(COLOR_SCROLLBAR);
    COLORREF clrBtnFace = ::GetSysColor(COLOR_BTNFACE);
    
    CRect rect = GetBoundingRect();
    CRect rectNode = RecNode()->RecNodeRect()->GetBoundingRect();

    // make the "scroll bar area" smaller than the rectnode rect
    pDC->LPtoDP(&rect);
    rect.top = rect.top + 1;
    rect.bottom = rect.bottom - 3;
    rect.right = rect.right - 2;
    pDC->DPtoLP(&rect);
    rectNode.bottom = rect.bottom;

    // draw the background
    pDC->FillSolidRect(rect, GetBrushColor());

    CRect rectDraw = rect;
    int height = rectDraw.Width();
    m_rectUpButton = CRect(0,0,0,0);
    m_rectDownButton = CRect(0,0,0,0);
    m_rectThumbButton = CRect(0,0,0,0);

    
    // draw top scroll btn
    rectDraw.bottom = rectDraw.top - height;
    if (rectDraw.bottom > rectNode.bottom) {   // don't draw if off bottom of node
        pDC->FillSolidRect(rectDraw, clrBtnFace);
        int edge = (m_nClickOn == GoButtonIdUpArrow && GetButtonState()== GoButtonStateDown) ? EDGE_SUNKEN : EDGE_RAISED;
        pDC->DrawEdge(rectDraw, edge, BF_RECT);
        m_rectUpButton = rectDraw;  // save
    }

    // draw bottom scroll btn
    rectDraw.top = rect.bottom + height;
    if (rectDraw.top > rectDraw.bottom) rectDraw.top = rectDraw.bottom; // don't let this button go above first
    rectDraw.bottom = rectDraw.top - height;
    if (rectDraw.bottom >= rectNode.bottom) {   // don't draw if off bottom of node
        pDC->FillSolidRect(rectDraw, clrBtn);
        int edge = (m_nClickOn == GoButtonIdDownArrow && GetButtonState()== GoButtonStateDown) ? EDGE_SUNKEN : EDGE_RAISED;
        pDC->DrawEdge(rectDraw, edge, BF_RECT);
        m_rectDownButton = rectDraw;  // save

    // draw thumb btn (but only if bottom btn present
    
        CRect rectThumb = rectDraw; // set left & right
        rectThumb.top = m_rectUpButton.bottom;
        rectThumb.bottom = m_rectDownButton.top;
        pDC->LPtoDP(&rectThumb);
        rectThumb.top = rectThumb.top + 2;
        rectThumb.bottom = rectThumb.bottom - 2;
        
        int nT = RecNode()->Scrolled();    // amt scrolled on top
        int nVis = RecNode()->FieldsVisible(); // # visible
        int nF = RecNode()->Fields();
        
        int hPix = rectThumb.bottom - rectThumb.top;
        double pixPerField = (double)hPix / (double)nF;

        rectThumb.top = rectThumb.top + (int)(pixPerField*nT);
        rectThumb.bottom = rectThumb.top + (int)(pixPerField*nVis);

        pDC->DPtoLP(&rectThumb);

        pDC->FillSolidRect(rectThumb, clrBtn);
        pDC->DrawEdge(rectThumb, EDGE_RAISED, BF_RECT);
        m_rectThumbButton = rectDraw;  // save
    }



    return TRUE;
}
/////////////////////////////////////////////////////////////////////////////
BOOL CGoScrollBar::DoLButtonDown(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView)
{
    if (GetButtonState() == GoButtonStateDisabled) return TRUE;
    
    SetButtonState(GoButtonStateDown);
    //int nId = GetBitmapId();
    //if (nId == bmpTopScroll) nId = bmpTopScrollPressed;
    //else if (nId == bmpBotScroll) nId = bmpBotScrollPressed;
    //SetBitmapId(nId);
    m_nClickOn = GoButtonIdNone;

    if ((pointLP.y <= m_rectUpButton.top) && (pointLP.y >= m_rectUpButton.bottom)) {
        m_nClickOn = GoButtonIdUpArrow;
    }
    else if ((pointLP.y <= m_rectDownButton.top) && (pointLP.y >= m_rectDownButton.bottom)) {
        m_nClickOn = GoButtonIdDownArrow;
    }
    //else 

    pView->GoSetTimer(500, this);  // initially half a second
    m_pTimerView = pView;
    Update();

    return TRUE;  // return TRUE to GOVIEW puts view in "Button down" state.
}

BOOL CGoScrollBar::DoTimer(CGoView* pView)
{
    pView->GoCancelTimer(this);
    if (GetButtonState() == GoButtonStateDown) {
        pView->GoSetTimer(1000/50, this);  // 50 times per second
        DoScroll();
    }
    return TRUE;    // continue timer...
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoScrollBar::DoButtonDownLeave(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView)
{
    if (GetButtonState() == GoButtonStateDisabled) return TRUE;
    SetButtonState(GoButtonStateUp);
    return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoScrollBar::DoButtonDownEnter(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView) 
{
    if (GetButtonState() == GoButtonStateDisabled) return TRUE;
    SetButtonState(GoButtonStateDown);
    return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoScrollBar::DoLButtonUp(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView)
{
    if (GetButtonState() == GoButtonStateDisabled) return TRUE;

    //int nId = GetBitmapId();
    //if (nId == bmpTopScrollPressed) nId = bmpTopScroll;
    //else if (nId == bmpBotScrollPressed) nId = bmpBotScroll;
    //SetBitmapId(nId);

    pView->GoCancelTimer(this);
    m_pTimerView = NULL;

    // The button has really been clicked on if State is GoButtonStateDown
    if (GetButtonState() == GoButtonStateDown) {
        DoScroll();
    }
    SetButtonState(GoButtonStateUp);
    m_nClickOn = GoButtonIdNone;
    return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
void CGoScrollBar::DoScroll()
{
    //CFvpEdNode* pEdNode = EdNode();
    //pEdNode->DoScrollPorts(this);

    switch (m_nClickOn) {
        case GoButtonIdUpArrow: 
            {
            RecNode()->ScrollUp();
            break;
            }
        case GoButtonIdDownArrow: 
            {
            RecNode()->ScrollDown();
            break;
            }
    }


}

BOOL CGoScrollBar::DoLButtonDblClk(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView)
{

    // a click - click has been reports as a click/dbl click.  convert the dbl click to normal click.
    DoLButtonDown(nFlags, pointDP, pointLP, pDC, pView);
    DoLButtonUp(nFlags, pointDP, pointLP, pDC, pView);
    return TRUE;    // handled dbl click
}

/////////////////////////////////////////////////////////////////////////////
void CGoScrollBar::EnableButton(BOOL bEnable)
{
    // will transition state 
    // note that if button is Down and bEnable=TRUE, 
    // that button state is still down on return

    int nState = GetButtonState();

    if (bEnable && nState == GoButtonStateDisabled) {
        SetButtonState(GoButtonStateUp);
    }
    else if (!bEnable) {
        SetButtonState(GoButtonStateDisabled);
    }

}

/////////////////////////////////////////////////////////////////////////////
void CGoScrollBar::SetButtonState(int nState)
{
    if (GetButtonState() == nState) return;
    
    m_nState = nState;
    
    switch (m_nState) {  
        case GoButtonStateDown:
        {
            break;  
        }
        
        case GoButtonStateUp:
        {
            break;  
        }   

    } // end switch    

    //** should we change bitmaps here???
    SetUpdateNeeded(TRUE);      // force a refresh of the current area

}      

/////////////////////////////////////////////////////////////////////////////
int CGoScrollBar::GetButtonState()
{ 
    return m_nState;
}


/////////////////////////////////////////////////////////////////////////////
void CGoScrollBar::Serialize(CArchive& ar)
{
    CGoRectangle::Serialize(ar);
    if (ar.IsStoring())
    {       
        ar << m_pRecordNode;
        //ar << m_nSelectedField;
    }
    else
    {
        ar >> m_pRecordNode;
        //ar >> m_nSelectedField;
    }
}



/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordArrowLink -- CRecordArrowLink类实现        //
//														   //
/////////////////////////////////////////////////////////////

#define XLABEL_OFFSET 10
#define YLABEL_OFFSET 5

#define MoveRight(pt, a) pt.x = pt.x + a
#define MoveLeft(pt, a) pt.x = pt.x - a
#define MoveUp(pt, a) pt.y = pt.y + a
#define MoveDown(pt, a) pt.y = pt.y - a

IMPLEMENT_SERIAL(CRecordArrowLink, CGoLink, VERSIONABLE_SCHEMA|4)

/////////////////////////////////////////////////////////////////////////////
CRecordArrowLink::CRecordArrowLink()
{
    // this empty constructor should be used by serialization only
}

/////////////////////////////////////////////////////////////////////////////
CRecordArrowLink::CRecordArrowLink(CGoPort* pFrom, CGoPort* pTo) 
: CGoLink(pFrom, pTo)
{   
	SetHighlightColor(RGB(55,155,135));
	SetHighlightWidth(5);

	//request an arrowhead on the To node
	SetArrowHeads (FALSE,TRUE);
	SetStockBrush(BLACK_BRUSH);
	AutoStroke();
}

/////////////////////////////////////////////////////////////////////////////
CRecordArrowLink::~CRecordArrowLink()
{
}


/////////////////////////////////////////////////////////////////////////////
void CRecordArrowLink::AutoStroke()
{
    CPoint fromPt, toPt;
    int fromDir, toDir;
    
    // fromPt is an x,y to start from.  fromDir is an angle that the first link must 
    //    obey (0,90,180,270 for now)
    //
    //   0 - right
    //  90 - up
    // 180 - left
    // 270 - down
    
    fromPt  = m_pFrom->GetFromLinkPoint();
    fromDir = m_pFrom->GetFromLinkDir();
    
    toPt    = m_pTo->GetToLinkPoint();
    toDir   = m_pTo->GetToLinkDir();
                           
    // draw a line between the two points.
    
    StartStroke();
    AddPoint(fromPt);     // point 1
	int xseg = 30; //100	   // new for rect links
	int yseg = 20; //200

    int fromMinXOffset = m_pFrom->GetMinXOffset();
    if (GetArrowHeadFrom()) xseg = 20; //200
    int xsegFrom = (xseg > fromMinXOffset) ?  xseg : fromMinXOffset;
	xseg = 30; //100	   // reset
    
    int toMinXOffset = m_pTo->GetMinXOffset(); 
    if (GetArrowHeadTo()) xseg = 20; //200
    int xsegTo = (xseg > toMinXOffset) ?  xseg : toMinXOffset;

	int ysegTo = yseg;

    //note: no getminYoffset, makes more sense for sides ports with labels. 

    // draw the initial offset in initial direction
    CPoint pt = fromPt;

    Direction butnot = left;
    if (fromDir == 0) {
        MoveRight(pt, xsegFrom);
        butnot = left;
    }
    if (fromDir == 90) {
        MoveUp(pt, yseg);
        butnot = down;
    }
    if (fromDir == 180) {
        MoveLeft(pt, xsegFrom);
        butnot = right;
    }
    if (fromDir == 270) {
        MoveDown(pt, yseg);
        butnot = up;
    }
    AddPoint(pt);    
    
// now, compute the next to the last point, since that's where we're heading to...
    
    CPoint toPts[3];    // a "stack" of up to 3 points on the "to" end of the link.
    int nToPts = 0;

    toPts[nToPts++] = toPt;

    // do the required offset from the port
    if (toDir == 0) {
        MoveRight(toPt, xsegFrom);
        toPts[nToPts++] = toPt;
        if (pt.x < toPt.x) {
            // from is to left of this right headed path.  Move up or down to give a better target
            toPt.y = pt.y;
            toPts[nToPts++] = toPt;
        }
    }
    if (toDir == 90) {
        MoveUp(toPt, yseg);
        toPts[nToPts++] = toPt;
        if (pt.y < toPt.y) {
            // from is below of this up headed path.  
            toPt.x = pt.x;
            toPts[nToPts++] = toPt;
        }
        else if (pt.y > toPt.y && pt.x < toPt.x) {
            // from is above of this up headed path.  
            toPt.y = pt.y;
            toPts[nToPts++] = toPt;
        }
    }
    if (toDir == 180) {
        MoveLeft(toPt, xsegFrom);
        toPts[nToPts++] = toPt;
        //if (pt.x > toPt.x) {
            // from is to right of this left headed path.  Move up or down to give a better target
        //    toPt.y = pt.y;
        //    toPts[nToPts++] = toPt;
        //}
    }
    if (toDir == 270) {
        MoveDown(toPt, yseg);
        toPts[nToPts++] = toPt;
        if (pt.y > toPt.y) {
            // from is to above of this down headed path.  
            toPt.x = pt.x;
            toPts[nToPts++] = toPt;
        }
    }

// now, if the path from the other node will cross the node, offset the "to" point to avoid this.    


    // now, recurse to find path
    Path(pt,toPt, butnot);

//    if (toDir == 0 || toDir == 180) {
//		pt = CPoint(fromPt.x, toPt.y);
//	}
//    else if (toDir == 90 || toDir == 270) {
//		pt = CPoint(toPt.x, fromPt.y);
//	}
//    

    for (int i=nToPts-1 ; i>=0 ; i--) {
        AddPoint(toPts[i]);
    }
    FinishStroke();
}

/////////////////////////////////////////////////////////////////////////////
CPoint CRecordArrowLink::Path(CPoint ptCur, CPoint ptTo, Direction butNot)
{
    if (ptTo == ptCur) return ptCur;

    int by2 = 2;
    if (butNot == horizontal || butNot == vertical) by2 = 1;
    if ((butNot != right && butNot != horizontal) && (ptCur.x < ptTo.x)) {
        MoveRight(ptCur, (ptTo.x - ptCur.x)/by2);
        AddPoint(ptCur);
        return Path(ptCur, ptTo, horizontal);
    }
    else if ((butNot != down && butNot != vertical) && (ptCur.y > ptTo.y)) {
        MoveDown(ptCur, abs(ptTo.y - ptCur.y)/by2);
        AddPoint(ptCur);
        return Path(ptCur, ptTo, vertical);
    }
    else if ((butNot != up && butNot != vertical) && (ptCur.y < ptTo.y)) {
        MoveUp(ptCur, abs(ptCur.y - ptTo.y)/by2);
        AddPoint(ptCur);
        return Path(ptCur, ptTo, vertical);
    }
    if ((butNot != left && butNot != horizontal) && (ptCur.x > ptTo.x)) {
        MoveLeft(ptCur, (ptCur.x - ptTo.x)/by2);
        AddPoint(ptCur);
        return Path(ptCur, ptTo, horizontal);
    }

    return ptCur;
}

/////////////////////////////////////////////////////////////////////////////
void CRecordArrowLink::Serialize(CArchive& ar)
{
    CGoLink::Serialize(ar);
    if (ar.IsStoring())
    {       
        //  ar << m_pLabel;
    }
    else
    {
        //  ar >> m_pLabel; 
    }
} 


*/

#include "stdafx.h"
#include "resource.h"

//CELL header
#include "Base.h"
#include "CellObject.h"
#include "SCEDoc.h"
#include "GInfo.h"

//SCE header
#include "GoRecNod.h"


#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif 

/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordNode -- CRecordNode类实现                  //
//														   //
/////////////////////////////////////////////////////////////

// Define the colors used by background and header
//(light yellow) #define RECORD_BG_RGB   RGB(252,247,176)
//(light green) #define RECORD_HDR_RGB  RGB(189,255,189)

COLORREF CRecordNode::RECORD_BG_RGB           = RGB(220,220,220); //2-n字段背景颜色

COLORREF CRecordNode::RECORD_HDR_RGB          = RGB(160,160,160); //0头字段背景颜色
COLORREF CRecordNode::RECORD_HDR_SELECTED_RGB = RGB(90,90,180);   //头字段选中后背景颜色
COLORREF CRecordNode::FIELD_SELECTED_RGB      = RGB(190,190,255); //2-n字段背景颜色

COLORREF CRecordNode::HEADER_TEXT_RGB          = RGB(255,255,255);  //白色
COLORREF CRecordNode::HEADER_TEXT_SELECTED_RGB = RGB(255,255,255);   //** NOT USED YET

COLORREF CRecordNode::FIELD_TEXT_RGB          = RGB(0,0,0);         //黑色 ** also used for "label"
COLORREF CRecordNode::FIELD_TEXT_SELECTED_RGB = RGB(0,0,0);         //** NOT USED YET


int CRecordNode::FIELD_HEIGHT = 70;  //55;  curber modi.
int CRecordNode::HEADER_HEIGHT = 85; //70;  curber modi.

int CRecordNode::EDGE_STYLE = EDGE_RAISED;

int CRecordNode::FIELD_PAD_LEFT = 15;
int CRecordNode::FIELD_PAD_RIGHT= 10;
int CRecordNode::FIELD_MINWIDTH = 150; //    -1 makes minimum be the whole label;

BOOL CRecordNode::LABELS_EDITABLE = TRUE;

IMPLEMENT_SERIAL(CRecordNode, CGoArea, 1)
CRecordNode::CRecordNode()
{
	m_nMaxFields = 5;
    m_nFields = 0;
    SetRecLabel(NULL);
    SetScrollBar(NULL);
    m_nScrolled = 0;

	m_pCellObj = 0;
}

void CRecordNode::Initialize(CPoint location,int nRecWith,long nMaxFields,const CString& sLabel,UINT nNodePos,BOOL bSelected)
{
	m_nMaxFields = nMaxFields;
    m_nFields = 0;
	m_nNodePos = nNodePos;

    SetRecLabel(NULL);
	
    // create the parts needed
	CSize size = CSize(nRecWith, CRecordNode::FIELD_HEIGHT*((nMaxFields>5)?5:nMaxFields-1) + CRecordNode::HEADER_HEIGHT);

    m_pRecNodeRect = new CRecordNodeRect(this, location, size);
	m_pRecNodeRect->SetResizable(TRUE); //curber add.
	if(!bSelected){
		m_pRecNodeRect->SetResizable(FALSE); //curber add.
		m_pRecNodeRect->SetSelectable(FALSE); //curber add.
	}
    AddChildAtHead(m_pRecNodeRect); 

    // optional label
    if (sLabel.GetLength() > 0) SetLabel(sLabel);    
    
    m_nMinWidth = FIELD_MINWIDTH;

    int min = 150;   //** MinLayoutWidth not set here..., no fields yet

    if (MinWidth() >= 0) {
        min = FieldPadLeft() +  FieldPadRight() + MinWidth();
    }
    if (RecNodeRect()->GetWidth() < min) {
        RecNodeRect()->SetSize(min, RecNodeRect()->GetHeight());
    }

    CGoScrollBar* pBar = new CGoScrollBar(this, location, size);
    AddChildAtTail(pBar); 
}

CRecordNode::~CRecordNode()
{
    delete  m_pCellObj;
}


/////////////////////////////////////////////////////////////////////////////
CGoObject* CRecordNode::Copy() const
{   
    CRecordNode* pRec = (CRecordNode*)CGoArea::Copy();     // call the base class to create the object
    ASSERT(pRec->IsKindOf(RUNTIME_CLASS(CRecordNode)));                  
    pRec->m_nFields = m_nFields;
    pRec->m_nMinWidth = m_nMinWidth;

//    CRecordNodeRect*    m_pRecNodeRect;
//    CGoText*            m_pTitleLabel;

    POSITION pos = pRec->GetFirstChildPos();
    while (pos) {
        CGoObject* pObj = pRec->GetNextChild(pos);
        // Is this layout needed?
        if (pObj->IsKindOf(RUNTIME_CLASS(CRecordField))) {
            CRecordField* f = (CRecordField*) pObj;
            f->UpdateLayout();
            if (f->GetWidth() > m_nMinWidth) pRec->m_nMinWidth = f->GetWidth();
        }  
        if (pObj->IsKindOf(RUNTIME_CLASS(CRecordNodeRect))) {
            pRec->SetRecordNodeRect((CRecordNodeRect*)pObj);
        }
        if (pObj->IsKindOf(RUNTIME_CLASS(CRecordLabel))) {
            pRec->SetRecLabel((CRecordLabel*)pObj);
        }

        if (pObj->IsKindOf(RUNTIME_CLASS(CRecordPort))) {
            CRecordPort* pPort = (CRecordPort*)pObj;
            CRecordField* pField = pRec->FindFieldWithIndex(pPort->GetFieldIndex());
            pField->SetPort(pPort);
        }
    }
    pRec->LayoutChildren();

    return pRec;
}

/////////////////////////////////////////////////////////////////////////////
void CRecordNode::GeometryChange(CRect* pRectPrevious)
{
    // No-op, because we don't want changes to the geometry of
    // the EdNode itself to modify the geometry of any of its kids, which
    // is what the CGoArea implementation would do.  All of the real
    // geometry work is done above in UpdatePositions and UpdateLayout.
    // (See the Notes at the beginning of this section.)

    
    //** This code added to handle auto-layout, note the danger of
    //** inappropriate recursion here with Layout calling this routine back.

    CRect rect = GetBoundingRect();
    m_pRecNodeRect->SetBoundingRectForce(rect.left, rect.top,
                                           rect.right, rect.bottom);

    LayoutChildren();

}

/////////////////////////////////////////////////////////////////////////////
CGoObject* CRecordNode::RedirectSelection()
{
    // selection has come to the CRecordNode (the CGoArea) via a GrabChildSelection,
    // so we must re-direct it to the RecNodeRect that really wants to be the selectable Unit.
    return RecNodeRect();
} 

/////////////////////////////////////////////////////////////////////////////
void CRecordNode::SetScrolled(long n)
{
    if (m_nScrolled == n) return;   // no-op?
    m_nScrolled = n;
    LayoutChildren();
}

long CRecordNode::Scrolled()
{
    return m_nScrolled;
}

/////////////////////////////////////////////////////////////////////////////
void CRecordNode::ScrollDown()
{
    int n = Scrolled();
    if (n < Fields()) SetScrolled(n+1); 
}

/////////////////////////////////////////////////////////////////////////////
void CRecordNode::ScrollUp()
{
    int n = Scrolled();
    if (n >= 1) SetScrolled(n-1); 
}

/////////////////////////////////////////////////////////////////////////////
BOOL CRecordNode::ScrollBarVisible()
{
    return (ScrollBar() && ScrollBar()->IsVisible());
}

int CRecordNode::ScrollBarWidth()
{
    if (ScrollBar()) return ScrollBar()->GetWidth();
    return 0;
}

/////////////////////////////////////////////////////////////////////////////
void CRecordNode::LayoutChildren()
{
    CPoint location = m_pRecNodeRect->GetTopLeft();
    
    // if MinWidth() == -1, then compute the minimum width from the widest field label
    // if >= 0, force the labels to fit into that width.

    int nMinWidth = 0;    // compute the max label

    // layout all of the field labels...
    m_nFieldsVisible = 0;
    BOOL bSBneeded = FALSE;
    POSITION pos = GetFirstChildPos();
    while (pos) {
        CGoObject* pObj = GetNextChild(pos);
        if (pObj->IsKindOf(RUNTIME_CLASS(CRecordField))) {
            CRecordField* f = (CRecordField*) pObj;
            BOOL bHidden = f->UpdateLayout();
            bSBneeded |= bHidden;
            if (!bHidden) m_nFieldsVisible++;
            if (f->GetWidth() > nMinWidth) nMinWidth = f->GetWidth();
        }  
    }

    if (RecLabel()) RecLabel()->UpdateLayout();

    if (ScrollBar()) {
        ScrollBar()->UpdateLayout();
        ScrollBar()->SetVisible(bSBneeded);
    }

    // if MinWidth = -1, then use min calculated above.  otherwise, use setting as is.
    if (MinWidth() >= 0) nMinWidth = MinWidth();

    // remember the minimum layout width
    m_nMinLayoutWidth = FieldPadLeft() + nMinWidth + FieldPadRight(); // pad the min

    // repaint the whole node
    Update();

}

/////////////////////////////////////////////////////////////////////////////
void CRecordNode::UpdatePositions(CGoObject* pChildNotToMove, CPoint offset)
{                         
    // Tell CGoObject not to Invalidate the region of the child, as the code here
    // takes responsibility for the whole CGoArea 
    
    SuspendChildUpdates();
    SetUpdateNeeded(TRUE);      // force a refresh of the current area
    
    // Move all of the kids, except the specified one, by offset
    // (This is a modified copy of the logic in CGoArea::GeometryChange for
    // handling the move case.)
    POSITION pos;
    for (pos = GetFirstChildPos(); pos != NULL;) 
    {
        CGoObject* pObject = (CGoObject*) GetNextChild(pos);
        if (pObject != pChildNotToMove) {
            CRect rect = pObject->GetBoundingRect();
            pObject->SetBoundingRect (rect.left + offset.x, rect.top + offset.y,
                                           rect.right + offset.x, rect.bottom + offset.y);
        }
    }                    
    
    // Now, turn on updates and force a repaint of the Area.
    ResumeChildUpdates();                                   
    SetUpdateNeeded(TRUE);      // force a refresh of the new area
}

/////////////////////////////////////////////////////////////////////////////
void CRecordNode::Update()
{
    SetUpdateNeeded(FALSE);
}

/////////////////////////////////////////////////////////////////////////////
int CRecordNode::GetFieldOffset(int index)
{
    if (index == 0) return 0;

    // index starts at zero
    // return the top of the record field

    if (Scrolled() > index) return 0;

    return (HeaderHeight() + ((index- Scrolled() -1) * FieldHeight()));

    //NB: note that implementation in draw logic will call this routine with an
    // index == # of fields, (i.e. not 0 to n-1, but 0-n)
}

/////////////////////////////////////////////////////////////////////////////
int CRecordNode::FieldHeight()
{
    // return the height of an individual field
    return FIELD_HEIGHT; // 55
}

/////////////////////////////////////////////////////////////////////////////
int CRecordNode::HeaderHeight()
{
   // return the height of the Header bar
   return HEADER_HEIGHT;   // 70
}

/////////////////////////////////////////////////////////////////////////////
int CRecordNode::FieldPadLeft()
{
    // return the distance from left hand side of record node to start of label.
    return FIELD_PAD_LEFT;
}
void CRecordNode::SetFieldPadLeft(int nOffset)
{
    // Set the distance from left hand side of record node to start of label.
    FIELD_PAD_LEFT = nOffset;
}

/////////////////////////////////////////////////////////////////////////////
int CRecordNode::FieldPadRight()
{
    // return the distance from right hand side of record node to end of label
    int nSB = 0;
    //if (ScrollBar() && ScrollBar()->IsVisible()) nSB = ScrollBar()->GetWidth();
    return FIELD_PAD_RIGHT + nSB;
}
void CRecordNode::SetFieldPadRight(int nOffset)
{
    // Set the distance from right hand side of record node to end of label.
    FIELD_PAD_RIGHT = nOffset;
}

/////////////////////////////////////////////////////////////////////////////
int CRecordNode::EdgeStyle()
{
    //: return the Edge Style as draw by Win32 DrawEdge
    return EDGE_STYLE;
}
void CRecordNode::SetEdgeStyle(int nEdge)
{
    //: sets the Edge Style as draw by Win32 DrawEdge
    EDGE_STYLE = nEdge;
    Update();
}


/////////////////////////////////////////////////////////////////////////////
COLORREF CRecordNode::Record_BG_RGB()
{
    // return the node's BG Color
    return RECORD_BG_RGB;
}
void CRecordNode::SetRecord_BG_RGB(COLORREF rgb)
{                           
    // set the node's background Color
    RECORD_BG_RGB = rgb;
    Update();
}

/////////////////////////////////////////////////////////////////////////////
COLORREF CRecordNode::Record_HDR_RGB()
{
    // return the Header Color
    return RECORD_HDR_RGB;
}
void CRecordNode::SetRecord_HDR_RGB(COLORREF rgb)
{
    //: set the Header Color
    RECORD_HDR_RGB = rgb;
    Update();
}

/////////////////////////////////////////////////////////////////////////////
COLORREF CRecordNode::Record_HDR_Selected_RGB()
{
    // return the Header Selected Color
    return RECORD_HDR_SELECTED_RGB;
}

void CRecordNode::SetRecord_HDR_Selected_RGB(COLORREF rgb)
{
    //: set the Header Selected Color 
    RECORD_HDR_SELECTED_RGB = rgb;
    Update();
}

/////////////////////////////////////////////////////////////////////////////
COLORREF CRecordNode::Field_Selected_RGB()
{
    // return the field background Selected Color
    return FIELD_SELECTED_RGB;
}
void CRecordNode::SetField_Selected_RGB(COLORREF rgb)
{
    //: set the Field background Color for selected field
    FIELD_SELECTED_RGB = rgb;
    Update();
}

/////////////////////////////////////////////////////////////////////////////
COLORREF CRecordNode::Header_Text_RGB()
{
    // return the HEADER text Color
    return HEADER_TEXT_RGB;
}

/////////////////////////////////////////////////////////////////////////////
COLORREF CRecordNode::Header_Text_Selected_RGB()
{
    // return the HEADER text Color
    return HEADER_TEXT_SELECTED_RGB;
}

/////////////////////////////////////////////////////////////////////////////
COLORREF CRecordNode::Field_Text_RGB()
{
    // return the field text Color
    return FIELD_TEXT_RGB;
}

/////////////////////////////////////////////////////////////////////////////
COLORREF CRecordNode::Field_Text_Selected_RGB()
{
    // return the Field Text Color for selected field
    return FIELD_TEXT_SELECTED_RGB;
}

void CRecordNode::SetHeader_Text_RGB(COLORREF rgb)
{
    //: set the HEADER text Color
    Update();
}

void CRecordNode::SetHeader_Text_Selected_RGB(COLORREF rgb)
{
    //: set the HEADER text Color
    Update();
}

void CRecordNode::SetField_Text_RGB(COLORREF rgb)
{
    //: set the field text Color
    Update();
}

void CRecordNode::SetField_Text_Selected_RGB(COLORREF rgb)
{
    //: set the Field Text Color for selected field
    Update();
}

/////////////////////////////////////////////////////////////////////////////
BOOL CRecordNode::LabelsEditable()
{
//: returns if labels are editable.  Used at Node Initialization
    return LABELS_EDITABLE;
}

/////////////////////////////////////////////////////////////////////////////
void CRecordNode::SetLabel(const CString& sLabel)
{
    // create the label if this is the first time set

    if (!RecLabel()) {
        CPoint location = RecNodeRect()->GetTopLeft();
        CRecordLabel* pRecLabel = new CRecordLabel(this, location, 
                                CSize(0,45), sLabel); //** label height parameter
        AddChildAtTail(pRecLabel);
        SetRecLabel(pRecLabel);
    }

    // Set a new Title
    RecLabel()->SetString(sLabel);
    RecLabel()->UpdateLayout();
}
/////////////////////////////////////////////////////////////////////////////
CRecordField* CRecordNode::AddField(const CString& sFieldName, DWORD lParam)
{
    // index for fields is zero based.
	if(m_nFields > m_nMaxFields)
		CUtils::ErrorMsg("超出Tag数目");

    CRecordField* f = new CRecordField(this, sFieldName, lParam, m_nFields, m_nNodePos);
    m_nFields++;
    AddChildAtTail(f);     // Let the CGoArea Manage these guys
    //f->UpdateLayout();
    LayoutChildren();
    return f;
}

/////////////////////////////////////////////////////////////////////////////
CRecordField* CRecordNode::FindFieldWithlParam(DWORD lParam) const
{
    // Run through all of the objects owned by this area, looking for
    // record fields.  Return the CRecordField that matchs lParam (or
    // return NULL if none exists)
    
    POSITION pos = GetFirstChildPos();
    while (pos) {
        CGoObject* pObj = GetNextChild(pos);
        if (pObj->IsKindOf(RUNTIME_CLASS(CRecordField))) {
            CRecordField* f = (CRecordField*) pObj;
            if (f->GetlParam() == lParam) return f;
        }  
    }
    return NULL;    
}

/////////////////////////////////////////////////////////////////////////////
CRecordField*  CRecordNode::FindFieldWithIndex(int nIndex) const
{
    // Run through all of the objects owned by this area, looking for
    // record fields.  Return the CRecordField that matchs lParam (or
    // return NULL if none exists)
    
    POSITION pos = GetFirstChildPos();
    while (pos) {
        CGoObject* pObj = GetNextChild(pos);
        if (pObj->IsKindOf(RUNTIME_CLASS(CRecordField))) {
            CRecordField* f = (CRecordField*) pObj;
            if (f->GetIndex() == nIndex) return f;
        }  
    }
    return NULL;    
}

/////////////////////////////////////////////////////////////////////////////
CGoLink* CRecordNode::NewLink(CRecordField* from, CRecordField* to)
{
    CGoLink* l = new CGoLink(from->GetPort(), to->GetPort());
    GetDocument()->AddObjectAtTail(l);     // Let the CGoArea Manage these guys
    return l;
}

BOOL CRecordNode::haveChildPort(CRecordPort *pPort, UINT &nTagIndex)
{

	return FALSE;
}

void  CRecordNode::refCellData()
{
	CString strCellName = m_pRecLabel->GetString();
	m_pCellObj->setCellName(strCellName);
}

/////////////////////////////////////////////////////////////////////////////
void CRecordNode::Serialize(CArchive& ar)
{
    CGoArea::Serialize(ar);
    if (ar.IsStoring())
    {       
        ar << m_nFields;
        ar << m_nMinWidth;
        ar << m_pRecNodeRect;
        ar << m_pRecLabel;
		ar << m_nNodePos;

		ar << m_nMaxFields;
		ar << m_pCellObj;
    }

    else
    {
        ar >> m_nFields;
        ar >> m_nMinWidth;
        ar >> m_pRecNodeRect;
        ar >> m_pRecLabel;
		ar >> m_nNodePos;

		ar >> m_nMaxFields;
		ar >> m_pCellObj;
    }

}
                     

/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordNodeRect -- CRecordNodeRect实现类                //
//														   //
/////////////////////////////////////////////////////////////

IMPLEMENT_SERIAL(CRecordNodeRect, CGoRectangle, 1)

CRecordNodeRect::CRecordNodeRect(CRecordNode* pRecNode, CPoint location,
		CSize size) : CGoRectangle(location, size)
{
    m_pRecordNode = pRecNode;
    Initialize();
    pRecNode->SetRecordNodeRect(this);
}

CRecordNodeRect::CRecordNodeRect() : CGoRectangle(CPoint(0,0), CSize(0,0))
{
    // for serialization only
    m_pRecordNode = NULL;
    m_nSelectedField = -2;  //  no selection
}

void CRecordNodeRect::Initialize()
{
    // GoDrawable attributes for background of "Record"
    SetStockPen(NULL_PEN);  // don't worry about border, that gets handled
    //SetStockBrush(LTGRAY_BRUSH);
    SetStockBrush(GoNoStock);
    SetBrushColor(RecNode()->Record_BG_RGB());
    
    m_nSelectedField = -2;  //  no selection
}

CRecordNodeRect::~CRecordNodeRect()
{
    // first, remove this object from the area
    
    CGoDocument* pDoc = GetDocument();
    
    
    // if doc is non-null, this object has been deleted, as opposed to
    // being dragged out by the parent area.

    if (pDoc) {
        pDoc->RemoveObject(this);

        // now, delete the parent

        delete m_pParentArea;
    }
}

void CRecordNodeRect::ShowSelectionHandles(CGoSelection* pSelection)
{
	m_nSelectedField = 0; //高度显示Header
	SetUpdateNeeded(TRUE);
	CGoRectangle::ShowSelectionHandles(pSelection);
}

void CRecordNodeRect::LostSelection(CGoSelection* pSelection)
{
	m_nSelectedField = -2; //全部不选中颜色
	SetUpdateNeeded(TRUE);
	CGoRectangle::LostSelection(pSelection);
}

/////////////////////////////////////////////////////////////////////////////
CGoObject* CRecordNodeRect::Copy() const
{   
    CRecordNodeRect* pObject = (CRecordNodeRect*)CGoRectangle::Copy();     // call the base class to create the object
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CRecordNodeRect)));                  
    return pObject;
}

/////////////////////////////////////////////////////////////////////////////
CRecordNode* CRecordNodeRect::RecNode()
{
    if (m_pRecordNode) return m_pRecordNode;
    // use GetParent in case of serialization
    CRecordNode* pNode = (CRecordNode*)GetParent();
    ASSERT(pNode->IsKindOf(RUNTIME_CLASS(CRecordNode)));
    m_pRecordNode = pNode;
    return pNode;
}

/////////////////////////////////////////////////////////////////////////////
void CRecordNodeRect::GeometryChange(CRect* pRectPrevious)
{
    // taken from FVP's EDNODE
    if (RecNode()) {
        int newWidth = abs(pRectPrevious->Size().cx);
        int newHeight = abs(pRectPrevious->Size().cy);
        if ((newWidth == GetWidth()) &&
            (newHeight == GetHeight())) {
            // Only handle case of moving.  Resizing is done with a
            // ghost rectangle and GeometryUpdated (below) will get
            // called on the end of a resize.
            CPoint offset;
            offset.x = GetTopLeft().x - pRectPrevious->TopLeft().x;
            offset.y = GetTopLeft().y - pRectPrevious->TopLeft().y;
            RecNode()->UpdatePositions(this, offset);
        }
    }
}          

/////////////////////////////////////////////////////////////////////////////
BOOL CRecordNodeRect::HandleResizing(CClientDC* pDC, CGoView* pView, CRect* pRect, 
                    CPoint Point, int nHandleHit, int nEvent, int /*unused*/, int /*unused*/)
{

    int min = RecNode()->MinLayoutWidth();

    if (RecNode()->MinWidth() >= 0) {
        min = RecNode()->FieldPadLeft() +  RecNode()->FieldPadRight() + RecNode()->MinWidth();
    }

    // execute the default resize logic, and apply object defaults for minimums
    CGoObject::HandleResizing(pDC, pView, pRect, Point, nHandleHit, nEvent, 
            min, RecNode()->HeaderHeight());

    // BUT ALWAYS DO THE SET/REDRAW
    
    //if (nEvent == WM_LBUTTONUP)
    SetBoundingRect(pRect); // the new size

    if (RecNode()) {
        RecNode()->LayoutChildren();
    }

    return FALSE;    // don't let the view draw the XOR'd rectangle    
}

/////////////////////////////////////////////////////////////////////////////
BOOL CRecordNodeRect::DoLButtonClick(UINT nFlags, CPoint pointDP, CPoint pointLP, 
                                     CClientDC* pDC, CGoView* pView)
{
	m_nSelectedField = 0;
/*  curber 删除全部代码，鼠标点击不能改变 m_nSelectedField
    // user has "clicked" over the record.  figure out which 'field' to 'select'
    CRect rect = GetBoundingRect();

    int yoffset = rect.top - pointLP.y;
    int ts = RecNode()->HeaderHeight();
    int fs = RecNode()->FieldHeight();

    if (yoffset < ts) {
        // click is in header (or topmost field)
        m_nSelectedField = 0;
    }
    else {
        yoffset = yoffset - ts;
        m_nSelectedField = (yoffset / fs) + 1;
    }
*/
    Update();

    return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
void CRecordNodeRect::Update()
{
    // called when ports change to force redraw of entire record 
    SetUpdateNeeded(FALSE);
}


BOOL CRecordNodeRect::DrawObject(CDC* pDC)
{
    //CGoRectangle::DrawObject(pDC);  // draw the background
    //** we're not use CGoRectangle or drawable here at all anymore.
    // Fill in the banner on the top.
    CRect rect = GetBoundingRect();
    CPoint tl = rect.TopLeft();
    int bottomLP = rect.bottom;

    // fill in the background rectangle
    pDC->FillSolidRect(rect, RecNode()->Record_BG_RGB());

    COLORREF rgbHeader;
    
    rgbHeader = RecNode()->Record_HDR_RGB();
    if (m_nSelectedField == 0) rgbHeader = RecNode()->Record_HDR_Selected_RGB();
  

    // check for at least one port
    int nPorts = RecNode()->Fields() + 1;   // NB: +1 is so that we get a hash mark under last item...
    if (nPorts == 0 || (tl.y - bottomLP < RecNode()->HeaderHeight())){
        // really short node.
        pDC->FillSolidRect(rect, rgbHeader);
        pDC->DrawEdge(rect, RecNode()->EdgeStyle(), BF_RECT);
        return TRUE;
    }

    // do the drawing in MM_TEXT, using Pixels coordinates...
    pDC->LPtoDP(rect); // convert logical point to device point
    int bottomDP = rect.bottom; // save for later

    // Now, before we switch to TEXT mode, remember all of the positions of
    // ports for the hash lines.
    
    CPoint headerBottom (0, tl.y - RecNode()->HeaderHeight());
    pDC->LPtoDP(&headerBottom);

    int* nHashMarks = new int[nPorts];
    
    for (int i = RecNode()->Scrolled()+1; i<nPorts; i++) {
        int y = tl.y - RecNode()->GetFieldOffset(i);
        if (y < bottomLP) {
            nPorts = i;
            break;  // don't fall off bottom of node
        }
        CPoint pt (0,y);
        pDC->LPtoDP(&pt);
        nHashMarks[i] = pt.y + 1;    // Save as DP  (plus one looks better)
    }

    if ((m_nSelectedField > 0) && m_nSelectedField < nPorts-1) { 
        CRect rectSel = GetBoundingRect();

        // select field
        //rectSel.top = rectSel.top - RecNode()->HeaderHeight() 
        //            - (m_nSelectedField * RecNode()->FieldHeight());
        rectSel.top = rectSel.top - RecNode()->GetFieldOffset(m_nSelectedField);
        int bottom = rectSel.top - RecNode()->FieldHeight();

        if (rectSel.bottom < bottom) rectSel.bottom = bottom;
        pDC->FillSolidRect(rectSel, RecNode()->Field_Selected_RGB());
    }

    int nOldDC = pDC->SaveDC();
    pDC->SetMapMode(MM_TEXT);
    pDC->SetViewportOrg(0,0);
    pDC->SetWindowOrg(0,0);

    // fill in the header color
    rect.bottom = headerBottom.y;
    pDC->FillSolidRect(rect, rgbHeader);

    // now, move down the rectangle drawing the horizontal lines 
    // for each field in the record.

    for (i = RecNode()->Scrolled()+1; i<nPorts; i++) {
        rect.bottom = nHashMarks[i];
        //if (m_nSelected 
        pDC->DrawEdge(rect, EDGE_ETCHED, BF_BOTTOM);
        GdiFlush();
        //rect.top = rect.bottom;
    }
    delete [] nHashMarks;

    // draw the border last so that the horizontal lines get written over on edges

    rect.bottom = bottomDP; // Restore rect

    pDC->DrawEdge(rect, RecNode()->EdgeStyle(), BF_RECT);

    pDC->RestoreDC(nOldDC);

    return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
void CRecordNodeRect::Serialize(CArchive& ar)
{
    CGoRectangle::Serialize(ar);
    if (ar.IsStoring())
    {       
        ar << m_pRecordNode;
        ar << m_nSelectedField;
    }
    else
    {
        ar >> m_pRecordNode;
        ar >> m_nSelectedField;
    }
}



/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordLabel -- CRecordLabel实现				   //
//														   //
/////////////////////////////////////////////////////////////

IMPLEMENT_SERIAL(CRecordLabel, CGoText, 1)

CRecordLabel::CRecordLabel(CRecordNode* pNode, CPoint point, CSize size, const CString sLabel) 
    : CGoText(point, size, sLabel)
{
    // actual location set after creation
	m_strLab = sLabel;
    m_pRecordNode = pNode;
    Initialize();
}

CRecordLabel::CRecordLabel() : CGoText(CPoint(0,0), CSize(0,0), _T(""))
{
    // for serialization only
	m_strLab = "";
}

/////////////////////////////////////////////////////////////////////////////
void CRecordLabel::Initialize()
{
    //SetTextColor(RecNode()->Field_Text_RGB());
    SetBkMode(TRANSPARENT);     //** is this correct for a label?
    SetSelectable(FALSE);
    SetEditable(RecNode()->LabelsEditable());
    SetAlignment(TextTopMiddle);
	SetTextColor(RGB(0,0,255));
}

/////////////////////////////////////////////////////////////////////////////
CRecordLabel::~CRecordLabel()
{
}

/////////////////////////////////////////////////////////////////////////////
CGoObject* CRecordLabel::Copy() const
{   
    CRecordLabel* pLabel = (CRecordLabel*)CGoText::Copy();     // call the base class to create the object
    ASSERT(pLabel->IsKindOf(RUNTIME_CLASS(CRecordLabel)));                  
//    pField->    m_nFields = m_nFields;
    return pLabel;

}

/////////////////////////////////////////////////////////////////////////////
CRecordNode* CRecordLabel::RecNode()
{
    if (m_pRecordNode) return m_pRecordNode;
    CRecordNode* pNode = (CRecordNode*)GetParent();
    ASSERT(pNode->IsKindOf(RUNTIME_CLASS(CRecordNode)));                  
    m_pRecordNode = pNode;
    return pNode;
}

void CRecordLabel::UpdateLayout()
{
    // position label under node.
    SetSpotLocationOffset(spotTopCenter, RecNode()->RecNodeRect(),
                                      spotBottomCenter, 0, -10);
}
void CRecordLabel::DoStartEdit(CGoView* pView, CPoint ptCursorSP)
{
	m_strLab = GetString();
	CGoText::DoStartEdit(pView,ptCursorSP);
}
void CRecordLabel::DoEndEdit(CGoView* pView /* == NULL */)
{
	CGoText::DoEndEdit(pView);
/*
	//检查收入的CellName是否合法
    CGInfo *pGInfo = CSCEDoc::getGInfo();
	CString newName = GetString();
	if(pGInfo->haveCellName(newName) && newName!=m_strLab){
		AfxMessageBox("CellName已经存在");
		SetString(m_strLab);
		return;
	}
	m_strLab = newName;
	//反馈名字
	m_pRecordNode->refCellData();
*/

			//modified by zhst
//zhst
	if(pView == m_pPal)
	{
		CString strOldName;

		CGInfo* pGInfo = CSCEDoc::getGInfo(FALSE);
		CPaletteDoc *pDoc = m_nPalDoc;
		CCellObject* pCellObj =	m_pRecordNode->getCellObj();
		CString cellname = pCellObj->getCellName();
		strOldName = cellname;
		CCellSMP *pSMP = (CCellSMP*)pCellObj;					
		long ids = pSMP->GetCellID();
			
		CString tt = GetString();
		mapSMPNames::iterator it;
		CString name;
		
		BOOL bFound = FALSE;

		for(it = m_nSMPNames.begin();it != m_nSMPNames.end();it++)
		{
				long id = (*it).first;
				name = (*it).second;
				if(id != ids && name == tt)
				{
					bFound = TRUE;
					break;
				}
		}
		if(bFound)
		{
			CUtils::ErrorMsg("模板名字已经存在");
      SetString(m_strLab);
			m_pRecordNode->refCellData();
			return;
		}
		else
		{
		
			for(it = m_nSMPNames.begin();it != m_nSMPNames.end();it++)
			{
				long id = (*it).first;
				name = (*it).second;
				if(id == ids)
				{
					m_nSMPNames.erase(it);
					name = 	GetString();
					m_nSMPNames.insert(std::make_pair(id,name));
					break;
				}
			}

			pDoc->SetTitle(name);
			pSMP->SetName(name);
			CString oldTitle = strOldName;
			CString newTitle = GetString();
			GetApp()->SetSCEDocTitle(oldTitle,newTitle,ids);

			//update all related smp
		
	CGoObject* pObj ;
	POSITION pos = pDoc->GetFirstObjectPos();
	while(pos != NULL)
	{
			pObj = pDoc->GetNextObject(pos);
			
			CGoObject* pParent = pObj->GetParent();
			if (pParent && pParent->IsKindOf(RUNTIME_CLASS(CRecordNode))) 
			{
        CRecordNode* pRecNode = (CRecordNode*)pParent;
				CCellObject* pCellObj = pRecNode->getCellObj();
				if(pCellObj == 0)		return;
			
			SMETYPE type = SME_NULL;
			type = pCellObj->getSMEType();

			CCellSMP* pSmp = (CCellSMP*)pCellObj;
			FollowList fList = pSmp->GetList();
			FollowList::iterator it1;
			for(it1 = fList.begin();it1 != fList.end();it1++)
			{
				FOLLOW follow =(*it1).second;
				CString Name ;
				CString RecvMsg;
				long id = (*it1).first;
				if(follow.Name == strOldName)
				{
					fList.erase(it1);
					follow.Name = GetString();
					fList.insert(std::make_pair(id,follow));					
					pSmp->SetList(fList);
					break;
				}
			}
		}
	}

			//
		}
	}
	else//zhst
	{
/*    CGInfo *pGInfo = CSCEDoc::getGInfo();
		if(pGInfo->haveCellName(GetString()))
		{
			CString t;
			t.LoadString(AFX_IDS_APP_TITLE);
			CUtils::ErrorMsg("元素名字已经存在");
	
			SetString(m_strLab);
			return;
		}
		*/

		CGInfo *pGInfo = CSCEDoc::getGInfo();
		CString newName = GetString();
		if(newName == ""){
			AfxMessageBox("CellName不能为空");
			SetString(m_strLab);
			return;
		}
		if(newName == CString(' ',newName.GetLength())){
			AfxMessageBox("CellName不能是空格");
			SetString(m_strLab);
			return;
		}
		if(pGInfo->haveCellName(newName) && newName!=m_strLab){
			AfxMessageBox("CellName已经存在");
			SetString(m_strLab);
			return;
		}
		m_strLab = newName;

	}

	//反馈名字
	m_pRecordNode->refCellData();
}

/////////////////////////////////////////////////////////////////////////////
void CRecordLabel::Serialize(CArchive& ar)
{
    CGoText::Serialize(ar);
    if (ar.IsStoring())
    {       
        ar << m_pRecordNode;
    }
    else
    {
        ar >> m_pRecordNode;
    }
}


/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordField -- CRecordField实现				   //
//														   //
/////////////////////////////////////////////////////////////
IMPLEMENT_SERIAL(CRecordField, CGoText, 1)

CRecordField::CRecordField(CRecordNode* pRecNode, const CString& sLabel, DWORD lParam, int nIndex, UINT nNodePos) 
    : CGoText(pRecNode->GetTopLeft(), CSize(0,pRecNode->FieldHeight()/4*3), sLabel)
{
    // actual location set after creation
    m_pRecordNode = pRecNode;
	m_pPort = NULL;
    m_nIndex = nIndex; 
    m_lParam = lParam;
    m_sFullLabel = sLabel;
	m_nNodePos = nNodePos;
    Initialize();
}

CRecordField::CRecordField() : CGoText(CPoint(0,0), CSize(0,0), _T(""))
{
    m_pRecordNode = NULL; //pRecNode;
    // for serialization only
	m_pPort = NULL;

}

/////////////////////////////////////////////////////////////////////////////
void CRecordField::Initialize()
{
    SetTextColor(RecNode()->Field_Text_RGB());
    SetBkMode(TRANSPARENT);
    SetSelectable(FALSE);
    SetEditable(FALSE); //TRUE

    if (GetIndex() == 0) {
        SetTextColor(RecNode()->Header_Text_RGB());
        SetLineHeight(RecNode()->HeaderHeight()/4*3);
        UpdateLayout();
    }
	//curber add follow lines
	if(m_nIndex == 0){
		if(m_nNodePos != CELL_START){			
			m_pPort = new CRecordPort(m_pRecordNode,GetTopLeft(), PSLeft, PSNone, m_nIndex, PORT_ENTER);
			m_pPort->Initialize(); 
			RecNode()->AddChildAtHead(m_pPort);     // Let the CGoArea Manage these guys
			UpdateLayoutPorts();
		}
	}else{
		if(m_nNodePos != CELL_END){			
			m_pPort = new CRecordPort(m_pRecordNode,GetTopLeft(), PSNone, PSRight, m_nIndex, PORT_OUT);
			m_pPort->Initialize(); 
			RecNode()->AddChildAtHead(m_pPort);     // Let the CGoArea Manage these guys
			UpdateLayoutPorts();
		}
	}
	//end.
}

/////////////////////////////////////////////////////////////////////////////
CRecordField::~CRecordField()
{
}

/////////////////////////////////////////////////////////////////////////////
CGoObject* CRecordField::Copy() const
{   
    CRecordField* pField = (CRecordField*)CGoText::Copy();     // call the base class to create the object
    ASSERT(pField->IsKindOf(RUNTIME_CLASS(CRecordField)));                  

    pField->m_nIndex = m_nIndex;
    pField->m_lParam = m_lParam;
    pField->m_nNodePos = m_nNodePos;

    return pField;
}
/////////////////////////////////////////////////////////////////////////////
CRecordNode* CRecordField::RecNode()
{
    if (m_pRecordNode) return m_pRecordNode;
    CRecordNode* pNode = (CRecordNode*)GetParent();
    ASSERT(pNode->IsKindOf(RUNTIME_CLASS(CRecordNode)));                  
    m_pRecordNode = pNode;
    return pNode;
}

/////////////////////////////////////////////////////////////////////////////
void CRecordField::GeometryChange(CRect* pRectPrevious)      // Object has been moved/resized event
{
    CGoText::GeometryChange(pRectPrevious);
    //UpdateLayout();
}


/////////////////////////////////////////////////////////////////////////////
BOOL CRecordField::IsScrolledOffTop()
{
    if (RecNode()->Scrolled() == 0) return FALSE;
    
    if (m_nIndex == 0) return FALSE;
    
    return (RecNode()->Scrolled() >= m_nIndex);    
}


/////////////////////////////////////////////////////////////////////////////
BOOL CRecordField::UpdateLayout()
{
    // returns TRUE if Scrollbar needed.
    BOOL bSBneeded = FALSE;

    SuspendChildUpdates();
    SetUpdateNeeded(TRUE);      // force a refresh of the current area

    // Index doesn't change when this node moves, but might change when a
    // record field is inserted...   this code attempts to anticipate that.

    CRect rect = RecNode()->RecNodeRect()->GetBoundingRect();
    int y = rect.top - RecNode()->GetFieldOffset(m_nIndex);
    int yPad = (RecNode()->FieldHeight() - GetHeight()) / 2;
    if (m_nIndex == 0) {
        yPad = (RecNode()->HeaderHeight() - GetHeight()) / 2;
    }

    if (IsScrolledOffTop())
    {
        // a hidden, scrolled off the top field
        SetLocation(rect.left + RecNode()->FieldPadLeft(), rect.top - RecNode()->HeaderHeight() + (GetHeight() / 2)); 
        SetVisible(FALSE);
        bSBneeded = TRUE;
    }
    else if (y - GetHeight() > rect.bottom) 
    {
        // set the location of the field label
        
        // a visible field
        SetLocation(rect.left + RecNode()->FieldPadLeft(), y - yPad);

        if (RecNode()->MinWidth() > 0) {
            // make the minimum label width based on node width
            int newMin = RecNode()->RecNodeRect()->GetWidth() 
                    - RecNode()->FieldPadLeft() -  RecNode()->FieldPadRight();
            int nSB = 0;
            if (RecNode()->ScrollBarVisible()) nSB = RecNode()->ScrollBarWidth();
            if (m_nIndex == 0) nSB = 0; // no SB on header line
            newMin = newMin - nSB;
            if (newMin <= 0) newMin = 1;
            ForceLabelWidth(newMin);
        }
        else {
            // min width isn't specified, so grow node to fit new field if needed.
            int newMin = GetWidth() + RecNode()->FieldPadLeft() + RecNode()->FieldPadRight(); // pad the min
            int nSB = 0;
            if (RecNode()->ScrollBarVisible()) nSB = RecNode()->ScrollBarWidth();
            if (m_nIndex == 0) nSB = 0; // no SB on header line
            newMin = newMin + nSB;
            if (newMin > RecNode()->RecNodeRect()->GetWidth()) {
                // remember the minimum layout width
                //SetMinLayoutWidth(newMin);
                if (GetDocument()) GetDocument()->StartAutomation();
                RecNode()->RecNodeRect()->SetSize(newMin, RecNode()->RecNodeRect()->GetHeight());//** recursive?
                if (GetDocument()) GetDocument()->EndAutomation();
            }

        }

        SetVisible(TRUE);
    }
    else {
        // oops, fell off bottom of node
        // set y pos up by 1/2 so that the ports look reasonable.
        SetLocation(rect.left + RecNode()->FieldPadLeft(), rect.bottom + (GetHeight()/2)); 
        SetVisible(FALSE);
        bSBneeded = TRUE;
    }

    // make the port follow along

    UpdateLayoutPorts();

    // Now, turn on updates and force a repaint of the Area.
    ResumeChildUpdates();                                   
    SetUpdateNeeded(TRUE);      // force a refresh of the new area

    return bSBneeded;
}

/////////////////////////////////////////////////////////////////////////////
void CRecordField::ForceLabelWidth(int nWidth)
{
    // Force the string to fit in the nWidth space, by truncating with "..." if needed.
    // a width of -1 means no width, don't truncate.

    CString s;
    SetString(m_sFullLabel);  // GetWidth() below relies on SetString.

    if (nWidth == -1) {
        return;   // don't truncate
    }

    int len = m_sFullLabel.GetLength();

    LPCTSTR start = LPCTSTR (m_sFullLabel); 
    LPCTSTR end = start + len;

    while (GetWidth() > nWidth && end > start) {
        // CString's .Left doesn't understand MBCS, so we must use tcsdec here
        end = _tcsdec(start, end);
        s = m_sFullLabel.Left(end-start);
        s = s + _T("...");
        SetString(s);
    }

}

/////////////////////////////////////////////////////////////////////////////
void CRecordField::DoStartEdit(CGoView* pView, CPoint ptCursorSP)
{
    //use the full label, not the truncated one
    SetString(m_sFullLabel);
	m_sFullLabelBak = m_sFullLabel;
    CGoText::DoStartEdit(pView, ptCursorSP);
}

void CRecordField::DoEndEdit(CGoView* pView /* == NULL */)
{
    CGoText::DoEndEdit(pView);
    m_sFullLabel = GetString();
	if(m_sFullLabel == ""){
		CUtils::ErrorMsg("必须输入名字");
		m_sFullLabel = m_sFullLabelBak;
		m_sFullLabelBak = "";
	}
    UpdateLayout(); // this will do the appropriate ForceLabelWidth
}

/////////////////////////////////////////////////////////////////////////////
void CRecordField::UpdateLayoutPorts()
{
    CPoint  labelPt = GetSpotLocation(spotLeftCenter);  // get the middle point
    CRect   rect = RecNode()->RecNodeRect()->GetBoundingRect();

	if(m_pPort){
		CRecordPort *pTmpPort = (CRecordPort *)m_pPort;
		if (pTmpPort->m_nPortFlag == PORT_ENTER) {
			pTmpPort->SetSpotLocation(spotCenter, CPoint(rect.left, labelPt.y));
		}

		if (pTmpPort->m_nPortFlag == PORT_OUT) {
		    m_pPort->SetSpotLocation(spotCenter, CPoint(rect.right, labelPt.y));
		}
	}
}

/////////////////////////////////////////////////////////////////////////////
void CRecordField::Update()
{
    // called when ports change to force redraw of entire record 
    SetUpdateNeeded(FALSE);
}

void CRecordField::Serialize(CArchive& ar)
{
    CGoText::Serialize(ar);
    if (ar.IsStoring())
    {       
        ar << m_pPort;
        ar << m_pRecordNode;
        ar << m_nIndex;
        ar << m_lParam;
        ar << m_sFullLabel;

		ar << m_sFullLabelBak;
		ar << m_nIndex;
		ar << m_nNodePos;
    }
    else
    {
        ar >> m_pPort;
        ar >> m_pRecordNode;
        ar >> m_nIndex;
        ar >> m_lParam;
        ar >> m_sFullLabel;

		ar >> m_sFullLabelBak;
		ar >> m_nIndex;
		ar >> m_nNodePos;
    }


}


/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordPort -- CRecordPort类实现                  //
//														   //
/////////////////////////////////////////////////////////////

CBitmap*     CRecordPort::m_pPortBitmapRecord = NULL;       // must be initialized by CRecordPort  
CBitmap*     CRecordPort::m_pPortBitmapRecordMask = NULL;   // ditto

IMPLEMENT_SERIAL(CRecordPort, CGoPort, 2)
CRecordPort::CRecordPort()
{
    // this empty constructor should be used by serialization only
	m_nPortFlag = PORT_OUT;
    InitBitmaps();
    m_nFieldIndex = -1;
}

CRecordPort::CRecordPort(CRecordNode* pRecNode, CPoint location, /*int nBitMapId,*/ int nToSide, int nFromSide, int nFieldIndex,int nPortFlag)
    : CGoPort(location, 0, nToSide, nFromSide)
{
	m_nPortFlag	= nPortFlag;
    InitBitmaps();
    m_nFieldIndex = nFieldIndex;
	m_pRecordNode = pRecNode;
}

/////////////////////////////////////////////////////////////////////////////
CGoObject* CRecordPort::Copy() const
{   
    CRecordPort* pPort = (CRecordPort*)CGoPort::Copy();     // call the base class to create the object
    ASSERT(pPort->IsKindOf(RUNTIME_CLASS(CRecordPort)));                  
    pPort->m_nFieldIndex = m_nFieldIndex;
    return pPort;

}

/////////////////////////////////////////////////////////////////////////////
void CRecordPort::InitBitmaps()
{
    if (m_pPortBitmapRecord == NULL) {
        m_pPortBitmapRecord = new CBitmap;    // CGoAppMixIn will delete on ExitGoInstance
        m_pPortBitmapRecord->LoadBitmap(IDB_RECORD_PORTS);
        m_pPortBitmapRecordMask = new CBitmap;    // CGoAppMixIn will delete on ExitGoInstance
        m_pPortBitmapRecordMask->LoadBitmap(IDB_RECORD_PORTS_MASK);
    }
	//用户可以自己建立Link
    SetUserCreatedLinks(TRUE); //curber modi： SetUserCreatedLinks(FALSE);
}


/////////////////////////////////////////////////////////////////////////////
// Almost any use of CGoPort will override the following Port Bitmap Functions...

/////////////////////////////////////////////////////////////////////////////

int CRecordPort::PortMax()                          // Must be overriden
{
    return 1;
}

void CRecordPort::Serialize(CArchive& ar)
{
    CGoPort::Serialize(ar);
    if (ar.IsStoring())
    {       
        ar << m_nFieldIndex;
		ar << m_nPortFlag;

		ar << m_pRecordNode;
    }
    else
    {
        ar >> m_nFieldIndex;
		ar >> m_nPortFlag;

		ar >> m_pRecordNode;
    }
}

/////////////////////////////////////////////////////////////////////////////
int CRecordPort::GetPortWidth()        // default is 16
{
    return record_port_sizes[GetBitmapId()].cx;
}

/////////////////////////////////////////////////////////////////////////////
int CRecordPort::GetPortHeight()       // default is 16
{
    return record_port_sizes[GetBitmapId()].cy;
}

/////////////////////////////////////////////////////////////////////////////
int CRecordPort::GetPortOffset()       // default is 16*BitmapId
{
    return 16*GetBitmapId();
}

CGoLink* CRecordPort::GetToLink()
{
	if(PSRight == GetToSide()) //这不是To Port.
		return 0;

	UINT nLinks = m_oblistLinks.GetCount();
	if(nLinks <= 0 ){//To Port只有一条Link
		return 0;		
	}

	if(nLinks > 1)
		CUtils::ErrorMsg("ToPort的Linked数大于1");		

	return (CGoLink*)m_oblistLinks.GetHead(); //唯一ToLink

}

/////////////////////////////////////////////////////////////
//                                                         //
// class CGoScrollBar -- CGoScrollBar类实现                //
//														   //
/////////////////////////////////////////////////////////////

IMPLEMENT_SERIAL(CGoScrollBar, CGoRectangle, 1)

CGoScrollBar::CGoScrollBar(CRecordNode* pRecNode, CPoint location,
		CSize size) : CGoRectangle(location, size)
{
    m_pRecordNode = pRecNode;
    Initialize();
    pRecNode->SetScrollBar(this);
    m_pTimerView = NULL;
}

CGoScrollBar::CGoScrollBar() : CGoRectangle(CPoint(0,0), CSize(0,0))
{
    // for serialization only
    m_pRecordNode = NULL;
    m_pTimerView = NULL;
}

void CGoScrollBar::Initialize()
{
    SetResizable(FALSE);
    SetSelectable(TRUE);

    // GoDrawable attributes for background of "Record"
    SetStockPen(NULL_PEN);  // don't worry about border, that gets handled
    SetStockBrush(GoNoStock);
    SetBrushColor(RGB(230,230,230));             //::GetSysColor(COLOR_SCROLLBAR)
    UpdateLayout();
    m_nClickOn = GoButtonIdNone;
}

CGoScrollBar::~CGoScrollBar()
{
    // first, remove this object from the area
    
    CGoDocument* pDoc = GetDocument();
    if(m_pTimerView) m_pTimerView->GoCancelTimer(this);  // cancel no matter what - Go handles case of not enabled
    m_pTimerView = NULL;
    
    
    // if doc is non-null, this object has been deleted, as opposed to
    // being dragged out by the parent area.

    if (pDoc) {
        pDoc->RemoveObject(this);

        // now, delete the parent

        delete m_pParentArea;
    }
}

/////////////////////////////////////////////////////////////////////////////
CGoObject* CGoScrollBar::Copy() const
{   
    CGoScrollBar* pObject = (CGoScrollBar*)CGoRectangle::Copy();     // call the base class to create the object
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGoScrollBar)));                  
    return pObject;
}

/////////////////////////////////////////////////////////////////////////////
CRecordNode* CGoScrollBar::RecNode()
{
    if (m_pRecordNode) return m_pRecordNode;
    // use GetParent in case of serialization
    CRecordNode* pNode = (CRecordNode*)GetParent();
    ASSERT(pNode->IsKindOf(RUNTIME_CLASS(CRecordNode)));
    m_pRecordNode = pNode;
    return pNode;
}

void CGoScrollBar::UpdateLayout()
{
    int nOffset = 0; 

    nOffset = RecNode()->HeaderHeight();

    SetSize(50, RecNode()->RecNodeRect()->GetHeight()-nOffset);
    // position label under node.
    SetSpotLocationOffset(spotTopRight, RecNode()->RecNodeRect(),
                                      spotTopRight, 0, -nOffset);
}

/////////////////////////////////////////////////////////////////////////////
void CGoScrollBar::Update()
{
    // called when ports change to force redraw of entire record 
    SetUpdateNeeded(FALSE);
}


BOOL CGoScrollBar::DrawObject(CDC* pDC)
{
    if (!IsVisible()) return TRUE;
    
    //CGoRectangle::DrawObject(pDC);  // draw the background

    COLORREF clrBtn = ::GetSysColor(COLOR_SCROLLBAR);
    COLORREF clrBtnFace = ::GetSysColor(COLOR_BTNFACE);
    
    CRect rect = GetBoundingRect();
    CRect rectNode = RecNode()->RecNodeRect()->GetBoundingRect();

    // make the "scroll bar area" smaller than the rectnode rect
    pDC->LPtoDP(&rect);
    rect.top = rect.top + 1;
    rect.bottom = rect.bottom - 3;
    rect.right = rect.right - 2;
    pDC->DPtoLP(&rect);
    rectNode.bottom = rect.bottom;

    // draw the background
    pDC->FillSolidRect(rect, GetBrushColor());

    CRect rectDraw = rect;
    int height = rectDraw.Width();
    m_rectUpButton = CRect(0,0,0,0);
    m_rectDownButton = CRect(0,0,0,0);
    m_rectThumbButton = CRect(0,0,0,0);

    
    // draw top scroll btn
    rectDraw.bottom = rectDraw.top - height;
    if (rectDraw.bottom > rectNode.bottom) {   // don't draw if off bottom of node
        pDC->FillSolidRect(rectDraw, clrBtnFace);
        int edge = (m_nClickOn == GoButtonIdUpArrow && GetButtonState()== GoButtonStateDown) ? EDGE_SUNKEN : EDGE_RAISED;
        pDC->DrawEdge(rectDraw, edge, BF_RECT);
        m_rectUpButton = rectDraw;  // save
    }

    // draw bottom scroll btn
    rectDraw.top = rect.bottom + height;
    if (rectDraw.top > rectDraw.bottom) rectDraw.top = rectDraw.bottom; // don't let this button go above first
    rectDraw.bottom = rectDraw.top - height;
    if (rectDraw.bottom >= rectNode.bottom) {   // don't draw if off bottom of node
        pDC->FillSolidRect(rectDraw, clrBtn);
        int edge = (m_nClickOn == GoButtonIdDownArrow && GetButtonState()== GoButtonStateDown) ? EDGE_SUNKEN : EDGE_RAISED;
        pDC->DrawEdge(rectDraw, edge, BF_RECT);
        m_rectDownButton = rectDraw;  // save

    // draw thumb btn (but only if bottom btn present
    
        CRect rectThumb = rectDraw; // set left & right
        rectThumb.top = m_rectUpButton.bottom;
        rectThumb.bottom = m_rectDownButton.top;
        pDC->LPtoDP(&rectThumb);
        rectThumb.top = rectThumb.top + 2;
        rectThumb.bottom = rectThumb.bottom - 2;
        
        int nT = RecNode()->Scrolled();    // amt scrolled on top
        int nVis = RecNode()->FieldsVisible(); // # visible
        int nF = RecNode()->Fields();
        
        int hPix = rectThumb.bottom - rectThumb.top;
        double pixPerField = (double)hPix / (double)nF;

        rectThumb.top = rectThumb.top + (int)(pixPerField*nT);
        rectThumb.bottom = rectThumb.top + (int)(pixPerField*nVis);

        pDC->DPtoLP(&rectThumb);

        pDC->FillSolidRect(rectThumb, clrBtn);
        pDC->DrawEdge(rectThumb, EDGE_RAISED, BF_RECT);
        m_rectThumbButton = rectDraw;  // save
    }



    return TRUE;
}
/////////////////////////////////////////////////////////////////////////////
BOOL CGoScrollBar::DoLButtonDown(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView)
{
    if (GetButtonState() == GoButtonStateDisabled) return TRUE;
    
    SetButtonState(GoButtonStateDown);
    //int nId = GetBitmapId();
    //if (nId == bmpTopScroll) nId = bmpTopScrollPressed;
    //else if (nId == bmpBotScroll) nId = bmpBotScrollPressed;
    //SetBitmapId(nId);
    m_nClickOn = GoButtonIdNone;

    if ((pointLP.y <= m_rectUpButton.top) && (pointLP.y >= m_rectUpButton.bottom)) {
        m_nClickOn = GoButtonIdUpArrow;
    }
    else if ((pointLP.y <= m_rectDownButton.top) && (pointLP.y >= m_rectDownButton.bottom)) {
        m_nClickOn = GoButtonIdDownArrow;
    }
    //else 

    pView->GoSetTimer(500, this);  // initially half a second
    m_pTimerView = pView;
    Update();

    return TRUE;  // return TRUE to GOVIEW puts view in "Button down" state.
}

BOOL CGoScrollBar::DoTimer(CGoView* pView)
{
    pView->GoCancelTimer(this);
    if (GetButtonState() == GoButtonStateDown) {
        pView->GoSetTimer(1000/50, this);  // 50 times per second
        DoScroll();
    }
    return TRUE;    // continue timer...
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoScrollBar::DoButtonDownLeave(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView)
{
    if (GetButtonState() == GoButtonStateDisabled) return TRUE;
    SetButtonState(GoButtonStateUp);
    return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoScrollBar::DoButtonDownEnter(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView) 
{
    if (GetButtonState() == GoButtonStateDisabled) return TRUE;
    SetButtonState(GoButtonStateDown);
    return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoScrollBar::DoLButtonUp(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView)
{
    if (GetButtonState() == GoButtonStateDisabled) return TRUE;

    //int nId = GetBitmapId();
    //if (nId == bmpTopScrollPressed) nId = bmpTopScroll;
    //else if (nId == bmpBotScrollPressed) nId = bmpBotScroll;
    //SetBitmapId(nId);

    pView->GoCancelTimer(this);
    m_pTimerView = NULL;

    // The button has really been clicked on if State is GoButtonStateDown
    if (GetButtonState() == GoButtonStateDown) {
        DoScroll();
    }
    SetButtonState(GoButtonStateUp);
    m_nClickOn = GoButtonIdNone;
    return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
void CGoScrollBar::DoScroll()
{
    //CFvpEdNode* pEdNode = EdNode();
    //pEdNode->DoScrollPorts(this);

    switch (m_nClickOn) {
        case GoButtonIdUpArrow: 
            {
            RecNode()->ScrollUp();
            break;
            }
        case GoButtonIdDownArrow: 
            {
            RecNode()->ScrollDown();
            break;
            }
    }


}

BOOL CGoScrollBar::DoLButtonDblClk(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView)
{

    // a click - click has been reports as a click/dbl click.  convert the dbl click to normal click.
    DoLButtonDown(nFlags, pointDP, pointLP, pDC, pView);
    DoLButtonUp(nFlags, pointDP, pointLP, pDC, pView);
    return TRUE;    // handled dbl click
}

/////////////////////////////////////////////////////////////////////////////
void CGoScrollBar::EnableButton(BOOL bEnable)
{
    // will transition state 
    // note that if button is Down and bEnable=TRUE, 
    // that button state is still down on return

    int nState = GetButtonState();

    if (bEnable && nState == GoButtonStateDisabled) {
        SetButtonState(GoButtonStateUp);
    }
    else if (!bEnable) {
        SetButtonState(GoButtonStateDisabled);
    }

}

/////////////////////////////////////////////////////////////////////////////
void CGoScrollBar::SetButtonState(int nState)
{
    if (GetButtonState() == nState) return;
    
    m_nState = nState;
    
    switch (m_nState) {  
        case GoButtonStateDown:
        {
            break;  
        }
        
        case GoButtonStateUp:
        {
            break;  
        }   

    } // end switch    

    //** should we change bitmaps here???
    SetUpdateNeeded(TRUE);      // force a refresh of the current area

}      

/////////////////////////////////////////////////////////////////////////////
int CGoScrollBar::GetButtonState()
{ 
    return m_nState;
}


/////////////////////////////////////////////////////////////////////////////
void CGoScrollBar::Serialize(CArchive& ar)
{
    CGoRectangle::Serialize(ar);
    if (ar.IsStoring())
    {       
        ar << m_pRecordNode;
        //ar << m_nSelectedField;
    }
    else
    {
        ar >> m_pRecordNode;
        //ar >> m_nSelectedField;
    }
}



/////////////////////////////////////////////////////////////
//                                                         //
// class CRecordArrowLink -- CRecordArrowLink类实现        //
//														   //
/////////////////////////////////////////////////////////////

#define XLABEL_OFFSET 10
#define YLABEL_OFFSET 5

#define MoveRight(pt, a) pt.x = pt.x + a
#define MoveLeft(pt, a) pt.x = pt.x - a
#define MoveUp(pt, a) pt.y = pt.y + a
#define MoveDown(pt, a) pt.y = pt.y - a

#define NORMAL_LINK_COLOR  RGB(255,255,255)
#define SELECTED_LINK_COLOR    RGB(255,0,0)

IMPLEMENT_SERIAL(CRecordArrowLink, CGoLink, VERSIONABLE_SCHEMA|4)

/////////////////////////////////////////////////////////////////////////////
CRecordArrowLink::CRecordArrowLink()
{
    // this empty constructor should be used by serialization only
}

/////////////////////////////////////////////////////////////////////////////
CRecordArrowLink::CRecordArrowLink(CGoPort* pFrom, CGoPort* pTo) 
: CGoLink(pFrom, pTo)
{   
	SetHighlightColor(NORMAL_LINK_COLOR); //未选中时的颜色
	SetHighlightWidth(5);

	//request an arrowhead on the To node
	SetArrowHeads(FALSE,TRUE);
	SetStockBrush(BLACK_BRUSH);
	AutoStroke(); 
}

/////////////////////////////////////////////////////////////////////////////
CRecordArrowLink::~CRecordArrowLink()
{
}

void CRecordArrowLink::GainedSelection(CGoSelection* pSelection)
{
	CGoLink::GainedSelection(pSelection);
	SetHighlightColor(SELECTED_LINK_COLOR); //选中时的颜色

	//选中Link时,Link在最'前面'
	CMDIChildWnd* pChild=(CMDIChildWnd*)((CFrameWnd*)AfxGetApp()->m_pMainWnd)->GetActiveFrame();
	if(pChild == 0)
		return;
	CSCEDoc* pDoc=(CSCEDoc*)pChild->GetActiveDocument();
	if(pDoc == 0)
		return;
	pDoc->BringObjectToFront(this);
	//结束
}

void CRecordArrowLink::LostSelection(CGoSelection* pSelection)
{
	CGoLink::LostSelection(pSelection);
	SetHighlightColor(NORMAL_LINK_COLOR); //未选中时的颜色
}



/////////////////////////////////////////////////////////////////////////////
void CRecordArrowLink::AutoStroke()
{
    CPoint fromPt, toPt;
    int fromDir, toDir;
    
    // fromPt is an x,y to start from.  fromDir is an angle that the first link must 
    //    obey (0,90,180,270 for now)
    //
    //   0 - right
    //  90 - up
    // 180 - left
    // 270 - down
    
    fromPt  = m_pFrom->GetFromLinkPoint();
    fromDir = m_pFrom->GetFromLinkDir();
    
    toPt    = m_pTo->GetToLinkPoint();
    toDir   = m_pTo->GetToLinkDir();
                           
    // draw a line between the two points.
    
    StartStroke();
    AddPoint(fromPt);     // point 1
	int xseg = 30; //100	   // new for rect links
	int yseg = 20; //200

    int fromMinXOffset = m_pFrom->GetMinXOffset();
    if (GetArrowHeadFrom()) xseg = 20; //200
    int xsegFrom = (xseg > fromMinXOffset) ?  xseg : fromMinXOffset;
	xseg = 30; //100	   // reset
    
    int toMinXOffset = m_pTo->GetMinXOffset(); 
    if (GetArrowHeadTo()) xseg = 20; //200
    int xsegTo = (xseg > toMinXOffset) ?  xseg : toMinXOffset;

	int ysegTo = yseg;

    //note: no getminYoffset, makes more sense for sides ports with labels. 

    // draw the initial offset in initial direction
    CPoint pt = fromPt;

    Direction butnot = left;
    if (fromDir == 0) {
        MoveRight(pt, xsegFrom);
        butnot = left;
    }
    if (fromDir == 90) {
        MoveUp(pt, yseg);
        butnot = down;
    }
    if (fromDir == 180) {
        MoveLeft(pt, xsegFrom);
        butnot = right;
    }
    if (fromDir == 270) {
        MoveDown(pt, yseg);
        butnot = up;
    }
    AddPoint(pt);    
    
// now, compute the next to the last point, since that's where we're heading to...
    
    CPoint toPts[3];    // a "stack" of up to 3 points on the "to" end of the link.
    int nToPts = 0;

    toPts[nToPts++] = toPt;

    // do the required offset from the port
    if (toDir == 0) {
        MoveRight(toPt, xsegFrom);
        toPts[nToPts++] = toPt;
        if (pt.x < toPt.x) {
            // from is to left of this right headed path.  Move up or down to give a better target
            toPt.y = pt.y;
            toPts[nToPts++] = toPt;
        }
    }
    if (toDir == 90) {
        MoveUp(toPt, yseg);
        toPts[nToPts++] = toPt;
        if (pt.y < toPt.y) {
            // from is below of this up headed path.  
            toPt.x = pt.x;
            toPts[nToPts++] = toPt;
        }
        else if (pt.y > toPt.y && pt.x < toPt.x) {
            // from is above of this up headed path.  
            toPt.y = pt.y;
            toPts[nToPts++] = toPt;
        }
    }
    if (toDir == 180) {
        MoveLeft(toPt, xsegFrom);
        toPts[nToPts++] = toPt;
        //if (pt.x > toPt.x) {
            // from is to right of this left headed path.  Move up or down to give a better target
        //    toPt.y = pt.y;
        //    toPts[nToPts++] = toPt;
        //}
    }
    if (toDir == 270) {
        MoveDown(toPt, yseg);
        toPts[nToPts++] = toPt;
        if (pt.y > toPt.y) {
            // from is to above of this down headed path.  
            toPt.x = pt.x;
            toPts[nToPts++] = toPt;
        }
    }

// now, if the path from the other node will cross the node, offset the "to" point to avoid this.    


    // now, recurse to find path
    Path(pt,toPt, butnot);

//    if (toDir == 0 || toDir == 180) {
//		pt = CPoint(fromPt.x, toPt.y);
//	}
//    else if (toDir == 90 || toDir == 270) {
//		pt = CPoint(toPt.x, fromPt.y);
//	}
//    

    for (int i=nToPts-1 ; i>=0 ; i--) {
        AddPoint(toPts[i]);
    }
    FinishStroke();
}

/////////////////////////////////////////////////////////////////////////////
CPoint CRecordArrowLink::Path(CPoint ptCur, CPoint ptTo, Direction butNot)
{
    if (ptTo == ptCur) return ptCur;

    int by2 = 2;
    if (butNot == horizontal || butNot == vertical) by2 = 1;
    if ((butNot != right && butNot != horizontal) && (ptCur.x < ptTo.x)) {
        MoveRight(ptCur, (ptTo.x - ptCur.x)/by2);
        AddPoint(ptCur);
        return Path(ptCur, ptTo, horizontal);
    }
    else if ((butNot != down && butNot != vertical) && (ptCur.y > ptTo.y)) {
        MoveDown(ptCur, abs(ptTo.y - ptCur.y)/by2);
        AddPoint(ptCur);
        return Path(ptCur, ptTo, vertical);
    }
    else if ((butNot != up && butNot != vertical) && (ptCur.y < ptTo.y)) {
        MoveUp(ptCur, abs(ptCur.y - ptTo.y)/by2);
        AddPoint(ptCur);
        return Path(ptCur, ptTo, vertical);
    }
    if ((butNot != left && butNot != horizontal) && (ptCur.x > ptTo.x)) {
        MoveLeft(ptCur, (ptCur.x - ptTo.x)/by2);
        AddPoint(ptCur);
        return Path(ptCur, ptTo, horizontal);
    }

    return ptCur;
}

/////////////////////////////////////////////////////////////////////////////
void CRecordArrowLink::Serialize(CArchive& ar)
{
    CGoLink::Serialize(ar);
    if (ar.IsStoring())
    {       
        //  ar << m_pLabel;
    }
    else
    {
        //  ar >> m_pLabel; 
    }
} 


