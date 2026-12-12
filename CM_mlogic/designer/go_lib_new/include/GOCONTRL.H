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

// gocontrl.h : interface of the CGoControl class

#ifndef _GOCONTRL_H_
#define _GOCONTRL_H_

#include "godll.h"
#include "gorect.h"

class CGoView;

/////////////////////////////////////////////////////////////////////////////
// class CGoControl
//

#define CGoControlPARENT CGoRectangle

class CLASS_DECL_GODLL CGoControl : public CGoControlPARENT
{

    DECLARE_SERIAL_EXTDLL(CGoControl)
public:
    CGoControl();
    CGoControl(CPoint location, CSize size, const CString& string, DWORD dwStyle);
    virtual ~CGoControl();
    
protected:
    virtual CGoObject* Copy() const;
    virtual void UpdateControlGeometry(CGoView* pView);
    virtual void SetDocument(CGoDocument* pDocument);
     
// Attributes

public:
    CWnd* GetControlWnd();
    void SetEditingMode(BOOL m) {m_editingMode = m;}
    BOOL InEditingMode() {return m_editingMode;}

// Implementation
 
protected:

    CWnd*       m_pControlWnd;    
    CGoView*    m_pControlView;
    CString     m_strText;
    DWORD       m_dwStyle;
    BOOL        m_editingMode;
    
// Operations
public:

// overrides of CGoObject members

    virtual BOOL DrawObject(CDC* pDC);

    virtual void GeometryChange(CRect* pRectPrevious);      // Object has been moved/resized event

    virtual BOOL HandleResizing(CClientDC* pDC, CGoView* pView, CRect* pRect, CPoint pPoint, 
        int nHandleHit, int nEvent, 
        int nMinWidth = MIN_OBJECT_ON_RESIZE, int nMinHeight = MIN_OBJECT_ON_RESIZE);      

#ifdef _DEBUG
    virtual void AssertValid() const;
    virtual void Dump(CDumpContext& dc) const;
#endif

// Helper functions  

protected:
    virtual BOOL CreateControl(CGoView* pView);  // must be overriden
    virtual void DoEndEdit(CGoView* pView);

private:
    void Init (const CString& string, DWORD dwStyle);
                    
public:
    virtual void Serialize(CArchive& ar);
}; 

/////////////////////////////////////////////////////////////////////////////
// class CGoButton
//

#define CGoButtonPARENT CGoControl

// Forward declaration
class CGoCButton;

class CLASS_DECL_GODLL CGoButton : public CGoButtonPARENT
{ 
    DECLARE_DYNCREATE(CGoButton)
public:
    CGoButton();  //** not sure we need DYNCREATE
    CGoButton(CPoint location, CSize size, const CString& pString, DWORD dwStyle);
    virtual ~CGoButton();  
    virtual BOOL CreateControl(CGoView* pView);
    virtual CGoCButton* GetControlButton();
    
protected:
    CGoCButton* m_pControlButton;    
 
// Operations
public:

protected:
    
    
// Helper functions
protected:
    
public:    

// Generated message map functions
protected:  

};

/////////////////////////////////////////////////////////////////////////////
// class CGoCButton
//

class CLASS_DECL_GODLL CGoCButton : public CButton
{ 
    DECLARE_DYNCREATE(CGoCButton)
public:
    CGoCButton();  //** not sure we need DYNCREATE
    CGoCButton(CGoButton* goControl);
    virtual ~CGoCButton();  
    virtual CGoButton* GetControlButton();
    
protected:
    CGoButton* m_pControlButton;    
 
// Operations
public:

protected:
    
    
// Helper functions
protected:
    
public:    

// Message map functions
protected:
    //{{AFX_MSG(CGoControl)
    afx_msg UINT OnNcHitTest(CPoint point);
    //}}AFX_MSG
    DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////
// class CGoStatic
//

#define CGoStaticPARENT CGoControl

// Forward declaration
class CGoCStatic;

class CLASS_DECL_GODLL CGoStatic : public CGoStaticPARENT
{ 
    DECLARE_DYNCREATE(CGoStatic)
public:
    CGoStatic();  //** not sure we need DYNCREATE
    CGoStatic(CPoint location, CSize size, const CString& pString, DWORD dwStyle);
    virtual ~CGoStatic();  
    virtual BOOL CreateControl(CGoView* pView);
    virtual CGoCStatic* GetControlStatic();
    
protected:
    CGoCStatic* m_pControlStatic;    
 
// Operations
public:

protected:
    
    
// Helper functions
protected:
    
public:    

// Generated message map functions
protected:  

};

/////////////////////////////////////////////////////////////////////////////
// class CGoCStatic
//

class CLASS_DECL_GODLL CGoCStatic : public CStatic
{ 
    DECLARE_DYNCREATE(CGoCStatic)
public:
    CGoCStatic();  //** not sure we need DYNCREATE
    CGoCStatic(CGoStatic* goControl);
    virtual ~CGoCStatic();  
    virtual CGoStatic* GetControlStatic();
    
protected:
    CGoStatic* m_pControlStatic;    
 
// Operations
public:

protected:
    
    
// Helper functions
protected:
    
public:    

// Message map functions
protected:
    //{{AFX_MSG(CGoControl)
    afx_msg UINT OnNcHitTest(CPoint point);
    //}}AFX_MSG
    DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////
// class CGoEdit
//

#define CGoEditPARENT CGoControl

// Forward declaration
class CGoCEdit;

class CLASS_DECL_GODLL CGoEdit : public CGoEditPARENT
{ 
    DECLARE_DYNCREATE(CGoEdit)
public:
    CGoEdit();  //** not sure we need DYNCREATE
    CGoEdit(CPoint location, CSize size, const CString& pString, DWORD dwStyle);
    virtual ~CGoEdit();  
    virtual BOOL CreateControl(CGoView* pView);
    virtual CGoCEdit* GetControlEdit();
    
protected:
    CGoCEdit* m_pControlEdit;    
 
// Operations
public:

protected:
    
    
// Helper functions
protected:
    
public:    

// Generated message map functions
protected:  

};

/////////////////////////////////////////////////////////////////////////////
// class CGoCEdit
//

class CLASS_DECL_GODLL CGoCEdit : public CEdit
{ 
    DECLARE_DYNCREATE(CGoCEdit)
public:
    CGoCEdit();  //** not sure we need DYNCREATE
    CGoCEdit(CGoEdit* goControl);
    virtual ~CGoCEdit();  
    virtual CGoEdit* GetControlEdit();
    
protected:
    CGoEdit* m_pControlEdit;    
 
// Operations
public:

protected:
    
    
// Helper functions
protected:
    
public:    

// Message map functions
protected:
    //{{AFX_MSG(CGoControl)
    afx_msg UINT OnNcHitTest(CPoint point);
    //}}AFX_MSG
    DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////
// class CGoComboBox
//

#define CGoComboBoxPARENT CGoControl

// Forward declaration
class CGoCComboBox;

class CLASS_DECL_GODLL CGoComboBox : public CGoComboBoxPARENT
{ 
    DECLARE_DYNCREATE(CGoComboBox)
public:
    CGoComboBox();  //** not sure we need DYNCREATE
    CGoComboBox(CPoint location, CSize size, const CString& pString, DWORD dwStyle);
    virtual ~CGoComboBox(); 
    
    virtual BOOL CreateControl(CGoView* pView);
    virtual CGoCComboBox* GetControlComboBox();      
    
protected:
    CGoCComboBox* m_pControlComboBox;    
        
// Operations
public:

protected:
    
    
// Helper functions
protected:
    
public:    

// Generated message map functions
protected:  

};

/////////////////////////////////////////////////////////////////////////////
// class CGoCComboBox
//

class CLASS_DECL_GODLL CGoCComboBox : public CComboBox
{ 
    DECLARE_DYNCREATE(CGoCComboBox)
public:
    CGoCComboBox();  //** not sure we need DYNCREATE
    CGoCComboBox(CGoComboBox* goControl);
    virtual ~CGoCComboBox();  
    virtual CGoComboBox* GetControlComboBox();
    
protected:
    CGoComboBox* m_pControlComboBox;    
 
// Operations
public:

protected:
    
    
// Helper functions
protected:
    
public:    

// Message map functions
protected:
    //{{AFX_MSG(CGoControl)
    afx_msg UINT OnNcHitTest(CPoint point);
    //}}AFX_MSG
    DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////
// class CGoListBox
//

#define CGoListBoxPARENT CGoControl

// Forward declaration
class CGoCListBox;

class CLASS_DECL_GODLL CGoListBox : public CGoListBoxPARENT
{ 
    DECLARE_DYNCREATE(CGoListBox)
public:
    CGoListBox();  //** not sure we need DYNCREATE
    CGoListBox(CPoint location, CSize size, const CString& pString, DWORD dwStyle);
    virtual ~CGoListBox();  
    virtual BOOL CreateControl(CGoView* pView);
    virtual CGoCListBox* GetControlListBox();      
    
protected:
    CGoCListBox* m_pControlListBox;    
        
// Operations
public:

protected:
    
    
// Helper functions
protected:
    
public:    

// Generated message map functions
protected:  

};

/////////////////////////////////////////////////////////////////////////////
// class CGoCListBox
//

class CLASS_DECL_GODLL CGoCListBox : public CListBox
{ 
    DECLARE_DYNCREATE(CGoCListBox)
public:
    CGoCListBox();  //** not sure we need DYNCREATE
    CGoCListBox(CGoListBox* goControl);
    virtual ~CGoCListBox();  
    virtual CGoListBox* GetControlListBox();
    
protected:
    CGoListBox* m_pControlListBox;    
 
// Operations
public:

protected:
    
    
// Helper functions
protected:
    
public:    

// Message map functions
protected:
    //{{AFX_MSG(CGoControl)
    afx_msg UINT OnNcHitTest(CPoint point);
    afx_msg void CGoCListBox::OnPaint();
    //}}AFX_MSG
    DECLARE_MESSAGE_MAP()
};

#endif //  _GOCONTRL_H_
