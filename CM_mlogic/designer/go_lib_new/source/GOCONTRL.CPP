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

// gocontrl.cpp : implementation of the CGoControl class
//   
  
#include "gostdafx.h"
#include "go.h"
#include "goapp.h"
#include "gocliapp.h"
#include "gocontrl.h"
#include "godoc.h"
#include "goselect.h"
#include "goedit.h"
#include "goview.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGoControl

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoControl, CGoControlPARENT, 2)

/////////////////////////////////////////////////////////////////////////////
CGoControl::CGoControl()
{
    // this empty constructor should be used by serialization only
    m_pControlWnd = NULL;
}

/////////////////////////////////////////////////////////////////////////////
CGoControl::CGoControl(CPoint location, CSize size, const CString& string, DWORD dwStyle) 
        : CGoControlPARENT(location, size)
{       
    Init (string, dwStyle);           
}                                        

/////////////////////////////////////////////////////////////////////////////
void CGoControl::Init (const CString& string, DWORD dwStyle)
{
    m_strText = string;
    m_dwStyle = dwStyle;
    
    m_pControlWnd = NULL;
    SetEditingMode(FALSE);
    //SetStockBrush(LTGRAY_BRUSH);
    SetStockBrush(NULL_BRUSH);
    SetStockPen(NULL_PEN);           
}                                        

          
/////////////////////////////////////////////////////////////////////////////
CGoControl::~CGoControl() 
{
    delete m_pControlWnd;
    m_pControlWnd = NULL;
    m_pControlView = NULL;
} 

/////////////////////////////////////////////////////////////////////////////
CGoObject* CGoControl::Copy() const
{   
    CGoObject* pObject = CGoObject::Copy();     // call the base class to create the object
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGoControl)));                  
    CGoControl* pControl =(CGoControl*) pObject;
    //** not done
    return pObject;
}

void CGoControl::SetDocument(CGoDocument* pDocument)
{   
    // this function is hooked so that we can grab the View and really create the control.

    CGoControlPARENT::SetDocument(pDocument);   // call base class

    if (pDocument == NULL) return;              // called to clear document pointer too...
    if (m_pControlWnd != NULL) return;          // already called CreateControl
    
    POSITION pos = pDocument->GetFirstViewPosition();
    CView* pView =  pDocument->GetNextView(pos);
    if (pView) {
        if (!(CreateControl((CGoView*)pView)))
            AfxThrowResourceException();
    }
    // If this lookup fails, it is because there is no View yet.  The first PAINT
    // message will cause the control to be created.   
}



/////////////////////////////////////////////////////////////////////////////
BOOL CGoControl::CreateControl(CGoView* pView)
{
    ASSERT (m_pControlWnd == NULL);  // don't allow duplicate creates.
    
    // This member function must be overriden to create a proper control
    m_pControlView = pView; 
    return 0;
} 

/////////////////////////////////////////////////////////////////////////////
void CGoControl::GeometryChange(CRect* pRectPrevious)      // Object has been moved/resized event
{
    if (!m_pControlView) return;
    
    UpdateControlGeometry(m_pControlView);
}    
    
/////////////////////////////////////////////////////////////////////////////
void CGoControl::UpdateControlGeometry(CGoView* pView)
{
    CRect rect (GetBoundingRect());                         
    m_pControlView->GetRectDP(&rect);
    CPoint loc;
    loc.x = rect.left + 1;
    loc.y = rect.top + 1;
    
    CSize sz;
    sz.cx = rect.right - loc.x - 2;
    sz.cy = rect.bottom - loc.y - 2;
    
    m_pControlWnd->MoveWindow(loc.x, loc.y, sz.cx, sz.cy, FALSE);   // new size, force repaint
//    m_pControlWnd->UpdateWindow();
}
 
/////////////////////////////////////////////////////////////////////////////
BOOL CGoControl::DrawObject(CDC* pDC)
{
    if (!IsVisible()) return TRUE;

    
    if (m_pControlWnd == NULL) {
        CGoView* pView;
        if (m_pDocument) pView = m_pDocument->GetCurrentDrawView();
        else pView = m_pView;
        ASSERT (pView);        
        
        m_pControlView = pView;
        if (!(CreateControl(pView)))
            AfxThrowResourceException();
    }
    
    m_pControlWnd->Invalidate();   // force a paint of the control
    
    return CGoControlPARENT::DrawObject(pDC);
    
}

/////////////////////////////////////////////////////////////////////////////

BOOL CGoControl::HandleResizing(CClientDC* pDC, CGoView* pView, CRect* pRect, CPoint pPoint, 
                                int nHandleHit, int nEvent, int, int)
{                              
    CGoObject::HandleResizing(pDC, pView, pRect, pPoint, nHandleHit, nEvent);
    
    SetBoundingRect(pRect); // the new size

    UpdateControlGeometry(m_pControlView);
           
    return FALSE;   
} 


/////////////////////////////////////////////////////////////////////////////
CWnd* CGoControl::GetControlWnd()
{
    return m_pControlWnd;    
}

/////////////////////////////////////////////////////////////////////////////
void CGoControl::DoEndEdit(CGoView* pView)
{
                       
    // simply delete the text edit control, and let the destructor set the
    // new string in this CGoControl object
                           
    pView->SetEditControl(NULL);    // tell the view we're done

}


/////////////////////////////////////////////////////////////////////////////
// CGoControl diagnostics

#ifdef _DEBUG
void CGoControl::AssertValid() const
{
    CGoObject::AssertValid();
}

void CGoControl::Dump(CDumpContext& dc) const
{
    CGoObject::Dump(dc);
}

#endif //_DEBUG 

/////////////////////////////////////////////////////////////////////////////
void CGoControl::Serialize(CArchive& ar)
{
    if (ar.IsStoring())
    {
        CGoObject::Serialize(ar);
    }
    else
    {
        CGoObject::Serialize(ar);
    }
}
                             
 
 
              
/////////////////////////////////////////////////////////////////////////////
// CGoButton: public CGoButtonPARENT

// CGoButton objects do not get serialized.

IMPLEMENT_DYNCREATE(CGoButton, CGoButtonPARENT)


/////////////////////////////////////////////////////////////////////////////
CGoButton::CGoButton()
{
    m_pControlButton = NULL;
}

/////////////////////////////////////////////////////////////////////////////
CGoButton::CGoButton(CPoint location, CSize size, const CString& pString, DWORD dwStyle) 
    : CGoButtonPARENT (location, size, pString, dwStyle)
{
     m_pControlButton = NULL;
}

/////////////////////////////////////////////////////////////////////////////
CGoButton::~CGoButton()
{
}

/////////////////////////////////////////////////////////////////////////////
CGoCButton* CGoButton::GetControlButton()
{
    return m_pControlButton;    
}    

/////////////////////////////////////////////////////////////////////////////
BOOL CGoButton::CreateControl(CGoView* pView)
{
    BOOL ret;
    CGoControl::CreateControl(pView);

    m_pControlButton = new CGoCButton(this);
    m_pControlWnd = (CWnd*)m_pControlButton;    //** should be a SetControlWnd...
                            
    CRect rect (GetBoundingRect());                         
    pView->GetRectDP(&rect);
    rect.top += 1;    // make the control smaller than the GO object
    rect.left += 1;
    rect.right -= 1;
    rect.bottom -= 1;
            
    DWORD flags, flags2;
    flags = WS_CHILD | WS_VISIBLE | m_dwStyle;       // BS_RADIOBUTTON, etc for style
    flags2 = 0;

    // Group Box requires special handling to look right
    // WS_CLIPSIBLINGS | WS_CLIPCHILDREN flags from Visual Studio editor
    // WS_EX_TRANSPARENT flag from Visual Studio editor       
    if (m_dwStyle &&  BS_GROUPBOX != 0) {
        flags = flags | WS_CLIPSIBLINGS | WS_CLIPCHILDREN;
        flags2 = WS_EX_TRANSPARENT;
    }

    ret = m_pControlButton->Create ( m_strText,
                    flags,       
                    rect,
                    pView,
                    pView->GetNewControlID());

    if (flags2 > 0) {
        ret = m_pControlButton->ModifyStyleEx(0, flags2);
    }


    // this call here assures rect above only has to be "close" to correct
    UpdateControlGeometry(pView);
    return ret;                    
}
   
/////////////////////////////////////////////////////////////////////////////
// CGoButton WM message handlers
                                  
                                  
 
              
/////////////////////////////////////////////////////////////////////////////
// CGoCButton: public CButton

// CGoCButton objects do not get serialized.

IMPLEMENT_DYNCREATE(CGoCButton, CButton)

BEGIN_MESSAGE_MAP(CGoCButton, CButton)
    //{{AFX_MSG_MAP(CGoCButton)
    ON_WM_NCHITTEST()
    //}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
CGoCButton::CGoCButton()
{
    m_pControlButton = NULL;
}

/////////////////////////////////////////////////////////////////////////////
CGoCButton::CGoCButton(CGoButton* button) 
    : CButton ()
{
     m_pControlButton = button;
}

/////////////////////////////////////////////////////////////////////////////
CGoCButton::~CGoCButton()
{
}

/////////////////////////////////////////////////////////////////////////////
CGoButton* CGoCButton::GetControlButton()
{
    return m_pControlButton;    
}    
   
/////////////////////////////////////////////////////////////////////////////
// CGoCButton WM message handlers
                                  
afx_msg UINT CGoCButton::OnNcHitTest(CPoint point)
{
    if (GetControlButton() && GetControlButton()->InEditingMode())
        return (UINT)HTTRANSPARENT;
    else
        return (CButton::OnNcHitTest(point));
}
                                  
                                  
/////////////////////////////////////////////////////////////////////////////
// CGoStatic: public CGoStaticPARENT

// CGoStatic objects do not get serialized.

IMPLEMENT_DYNCREATE(CGoStatic, CGoStaticPARENT)


/////////////////////////////////////////////////////////////////////////////
CGoStatic::CGoStatic()
{
    m_pControlStatic = NULL;
}

/////////////////////////////////////////////////////////////////////////////
CGoStatic::CGoStatic(CPoint location, CSize size, const CString& pString, DWORD dwStyle) 
    : CGoStaticPARENT (location, size, pString, dwStyle)
{
     m_pControlStatic = NULL;
}

/////////////////////////////////////////////////////////////////////////////
CGoStatic::~CGoStatic()
{
}

/////////////////////////////////////////////////////////////////////////////
CGoCStatic* CGoStatic::GetControlStatic()
{
    return m_pControlStatic;    
}    

/////////////////////////////////////////////////////////////////////////////
BOOL CGoStatic::CreateControl(CGoView* pView)
{
    BOOL ret;
    CGoControl::CreateControl(pView);

    m_pControlStatic = new CGoCStatic(this);
    m_pControlWnd = (CWnd*)m_pControlStatic;    //** should be a SetControlWnd...
                            
    CRect rect (GetBoundingRect());                         
    pView->GetRectDP(&rect);
    rect.top += 1;    // make the control smaller than the GO object
    rect.left += 1;
    rect.right -= 1;
    rect.bottom -= 1;
            
    DWORD flags;
    flags = WS_CHILD | WS_VISIBLE | m_dwStyle;

    ret = m_pControlStatic->Create ( m_strText,
                    flags,       
                    rect,
                    pView); // don't need Id for statics

    // this call here assures rect above only has to be "close" to correct
    UpdateControlGeometry(pView);
    return ret;                    
}
   
/////////////////////////////////////////////////////////////////////////////
// CGoStatic WM message handlers
                                  
                                  
 
              
/////////////////////////////////////////////////////////////////////////////
// CGoCStatic: public CStatic

// CGoCStatic objects do not get serialized.

IMPLEMENT_DYNCREATE(CGoCStatic, CStatic)

BEGIN_MESSAGE_MAP(CGoCStatic, CStatic)
    //{{AFX_MSG_MAP(CGoCStatic)
    ON_WM_NCHITTEST()
    //}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
CGoCStatic::CGoCStatic()
{
    m_pControlStatic = NULL;
}

/////////////////////////////////////////////////////////////////////////////
CGoCStatic::CGoCStatic(CGoStatic* sstatic) 
    : CStatic ()
{
     m_pControlStatic = sstatic;
}

/////////////////////////////////////////////////////////////////////////////
CGoCStatic::~CGoCStatic()
{
}

/////////////////////////////////////////////////////////////////////////////
CGoStatic* CGoCStatic::GetControlStatic()
{
    return m_pControlStatic;    
}    
   
/////////////////////////////////////////////////////////////////////////////
// CGoCStatic WM message handlers
                                  
afx_msg UINT CGoCStatic::OnNcHitTest(CPoint point)
{
    if (GetControlStatic() && GetControlStatic()->InEditingMode())
        return (UINT)HTTRANSPARENT;
    else
        return (CStatic::OnNcHitTest(point));
}

                         
                         
                         
/////////////////////////////////////////////////////////////////////////////
// CGoEdit: public CGoEditPARENT

// CGoEdit objects do not get serialized.

IMPLEMENT_DYNCREATE(CGoEdit, CGoEditPARENT)


/////////////////////////////////////////////////////////////////////////////
CGoEdit::CGoEdit()
{
    m_pControlEdit = NULL;
}

/////////////////////////////////////////////////////////////////////////////
CGoEdit::CGoEdit(CPoint location, CSize size, const CString& pString, DWORD dwStyle) 
    : CGoEditPARENT (location, size, pString, dwStyle)
{
     m_pControlEdit = NULL;
}

/////////////////////////////////////////////////////////////////////////////
CGoEdit::~CGoEdit()
{
}

/////////////////////////////////////////////////////////////////////////////
CGoCEdit* CGoEdit::GetControlEdit()
{
    return m_pControlEdit;    
}    

/////////////////////////////////////////////////////////////////////////////
BOOL CGoEdit::CreateControl(CGoView* pView)
{
    BOOL ret;
    CGoControl::CreateControl(pView);

    m_pControlEdit = new CGoCEdit(this);
    m_pControlWnd = (CWnd*)m_pControlEdit;    //** should be a SetControlWnd...
                            
    CRect rect (GetBoundingRect());                         
    pView->GetRectDP(&rect);
    rect.top += 1;    // make the control smaller than the GO object
    rect.left += 1;
    rect.right -= 1;
    rect.bottom -= 1;
            
    DWORD flags;
    flags = WS_CHILD | WS_VISIBLE | WS_BORDER | m_dwStyle;

    ret = m_pControlEdit->Create (
                    flags,       
                    rect,
                    pView,
                    pView->GetNewControlID()); 

    m_pControlEdit->SetWindowText(m_strText);
    
    // this call here assures rect above only has to be "close" to correct
    UpdateControlGeometry(pView);
    return ret;                
}
   
/////////////////////////////////////////////////////////////////////////////
// CGoEdit WM message handlers
                                  
                                  
 
              
/////////////////////////////////////////////////////////////////////////////
// CGoCEdit: public CEdit

// CGoCEdit objects do not get serialized.

IMPLEMENT_DYNCREATE(CGoCEdit, CEdit)

BEGIN_MESSAGE_MAP(CGoCEdit, CEdit)
    //{{AFX_MSG_MAP(CGoCEdit)
    ON_WM_NCHITTEST()
    //}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
CGoCEdit::CGoCEdit()
{
    m_pControlEdit = NULL;
}

/////////////////////////////////////////////////////////////////////////////
CGoCEdit::CGoCEdit(CGoEdit* edit) 
    : CEdit ()
{
     m_pControlEdit = edit;
}

/////////////////////////////////////////////////////////////////////////////
CGoCEdit::~CGoCEdit()
{
}

/////////////////////////////////////////////////////////////////////////////
CGoEdit* CGoCEdit::GetControlEdit()
{
    return m_pControlEdit;    
}    
   
/////////////////////////////////////////////////////////////////////////////
// CGoCEdit WM message handlers
                                  
afx_msg UINT CGoCEdit::OnNcHitTest(CPoint point)
{
    if (GetControlEdit() && GetControlEdit()->InEditingMode())
        return (UINT)HTTRANSPARENT;
    else
        return (CEdit::OnNcHitTest(point));
}



                                  
/////////////////////////////////////////////////////////////////////////////
// CGoComboBox: public CGoComboPARENT

// CGoComboBox objects do not get serialized.

IMPLEMENT_DYNCREATE(CGoComboBox, CGoComboBoxPARENT)


/////////////////////////////////////////////////////////////////////////////
CGoComboBox::CGoComboBox()
{
    m_pControlComboBox = NULL;
}

/////////////////////////////////////////////////////////////////////////////
CGoComboBox::CGoComboBox(CPoint location, CSize size, const CString& pString, DWORD dwStyle) 
    : CGoComboBoxPARENT (location, size, pString, dwStyle)
{
     m_pControlComboBox = NULL;
}

/////////////////////////////////////////////////////////////////////////////
CGoComboBox::~CGoComboBox()
{
}

/////////////////////////////////////////////////////////////////////////////
CGoCComboBox* CGoComboBox::GetControlComboBox()
{
    return m_pControlComboBox;    
}    

/////////////////////////////////////////////////////////////////////////////
BOOL CGoComboBox::CreateControl(CGoView* pView)
{
    BOOL ret;
    CGoControl::CreateControl(pView);

    m_pControlComboBox = new CGoCComboBox(this);
    m_pControlWnd = (CWnd*)m_pControlComboBox;    //** should be a SetControlWnd...
                            
    CRect rect (GetBoundingRect());                         
    pView->GetRectDP(&rect);
    rect.top += 1;    // make the control smaller than the GO object
    rect.left += 1;
    rect.right -= 1;
    rect.bottom -= 1;
            
    DWORD flags;
    flags = WS_CHILD | WS_VISIBLE | m_dwStyle;

    ret = m_pControlComboBox->Create (flags,       
                    rect,
                    pView,
                    pView->GetNewControlID()); 

    // this call here assures rect above only has to be "close" to correct
    UpdateControlGeometry(pView);
    return ret;                
}
   
/////////////////////////////////////////////////////////////////////////////
// CGoComboBox WM message handlers
                                  
                                  
 
              
/////////////////////////////////////////////////////////////////////////////
// CGoCComboBox: public CComboBox

// CGoCComboBox objects do not get serialized.

IMPLEMENT_DYNCREATE(CGoCComboBox, CComboBox)

BEGIN_MESSAGE_MAP(CGoCComboBox, CComboBox)
    //{{AFX_MSG_MAP(CGoCComboBox)
    ON_WM_NCHITTEST()
    //}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
CGoCComboBox::CGoCComboBox()
{
    m_pControlComboBox = NULL;
}

/////////////////////////////////////////////////////////////////////////////
CGoCComboBox::CGoCComboBox(CGoComboBox* comboBox) 
    : CComboBox ()
{
     m_pControlComboBox = comboBox;
}

/////////////////////////////////////////////////////////////////////////////
CGoCComboBox::~CGoCComboBox()
{
}

/////////////////////////////////////////////////////////////////////////////
CGoComboBox* CGoCComboBox::GetControlComboBox()
{
    return m_pControlComboBox;    
}    
   
/////////////////////////////////////////////////////////////////////////////
// CGoCComboBox WM message handlers
                                  
afx_msg UINT CGoCComboBox::OnNcHitTest(CPoint point)
{
    if (GetControlComboBox() && GetControlComboBox()->InEditingMode())
        return (UINT)HTTRANSPARENT;
    else
        return (CComboBox::OnNcHitTest(point));
}


                                  

/////////////////////////////////////////////////////////////////////////////
// CGoListBox: public CGoListPARENT

// CGoListBox objects do not get serialized.

IMPLEMENT_DYNCREATE(CGoListBox, CGoListBoxPARENT)


/////////////////////////////////////////////////////////////////////////////
CGoListBox::CGoListBox()
{
    m_pControlListBox = NULL;
}

/////////////////////////////////////////////////////////////////////////////
CGoListBox::CGoListBox(CPoint location, CSize size, const CString& pString, DWORD dwStyle) 
    : CGoListBoxPARENT (location, size, pString, dwStyle)
{
     m_pControlListBox = NULL;
}

/////////////////////////////////////////////////////////////////////////////
CGoListBox::~CGoListBox()
{
}

/////////////////////////////////////////////////////////////////////////////
CGoCListBox* CGoListBox::GetControlListBox()
{
    return m_pControlListBox;    
}    

/////////////////////////////////////////////////////////////////////////////
BOOL CGoListBox::CreateControl(CGoView* pView)
{
    BOOL ret;
    CGoControl::CreateControl(pView);

    m_pControlListBox = new CGoCListBox(this);
    m_pControlWnd = (CWnd*)m_pControlListBox;    //** should be a SetControlWnd...
                            
    CRect rect (GetBoundingRect());                         
    pView->GetRectDP(&rect);
    rect.top += 1;    // make the control smaller than the GO object
    rect.left += 1;
    rect.right -= 1;
    rect.bottom -= 1;
            
    DWORD flags;
    flags = WS_CHILD | WS_VISIBLE | m_dwStyle;

    ret = m_pControlListBox->Create (flags,       
                    rect,
                    pView,
                    pView->GetNewControlID()); 

    // this call here assures rect above only has to be "close" to correct
    UpdateControlGeometry(pView);
    return ret;                
}
   
/////////////////////////////////////////////////////////////////////////////
// CGoListBox WM message handlers
                                  
                                  
 
              
/////////////////////////////////////////////////////////////////////////////
// CGoCListBox: public CListBox

// CGoCListBox objects do not get serialized.

IMPLEMENT_DYNCREATE(CGoCListBox, CListBox)

BEGIN_MESSAGE_MAP(CGoCListBox, CListBox)
    //{{AFX_MSG_MAP(CGoCListBox)
    ON_WM_NCHITTEST()
    ON_WM_PAINT()
    //}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
CGoCListBox::CGoCListBox()
{
    m_pControlListBox = NULL;
}

/////////////////////////////////////////////////////////////////////////////
CGoCListBox::CGoCListBox(CGoListBox* listBox) 
    : CListBox ()
{
     m_pControlListBox = listBox;
}

/////////////////////////////////////////////////////////////////////////////
CGoCListBox::~CGoCListBox()
{
}

/////////////////////////////////////////////////////////////////////////////
CGoListBox* CGoCListBox::GetControlListBox()
{
    return m_pControlListBox;    
}    
   
/////////////////////////////////////////////////////////////////////////////
// CGoCListBox WM message handlers
                                  
afx_msg UINT CGoCListBox::OnNcHitTest(CPoint point)
{
    if (GetControlListBox() && GetControlListBox()->InEditingMode())
        return (UINT)HTTRANSPARENT;
    else
        return (CListBox::OnNcHitTest(point));
}

afx_msg void CGoCListBox::OnPaint()
{   
    //  NOTE: For some reason (which I don't know...) the list box does
    //        not repaint its border and scroll bar while we are dragging
    //        another control over it.  This does the trick.                            
    if (GetControlListBox() && GetControlListBox()->InEditingMode())
        SendMessage(WM_NCPAINT, 1);
    CListBox::OnPaint();    
}
