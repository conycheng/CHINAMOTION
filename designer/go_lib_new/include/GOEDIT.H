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

// goedit.h : interface of the CGoTextEdit class

#ifndef _GOEDIT_H_
#define _GOEDIT_H_

#include "godll.h"
#include "go.h"

class CGoText;
          
/////////////////////////////////////////////////////////////////////////////
// class CGoTextEdit
//

class CLASS_DECL_GODLL CGoTextEdit : public CEdit
{ 
    DECLARE_DYNCREATE(CGoTextEdit)
public:
    CGoTextEdit();  //** not sure we need DYNCREATE
    CGoTextEdit(const CString& pString, BOOL bAlwaysFit, CGoText* pGoTextObject);
    BOOL Create(DWORD dwStyle, const RECT& rect, CWnd* pParentWnd, UINT nID, CFont* pFont, CPoint cursorSP);
    
    virtual ~CGoTextEdit();  
    
    

protected:

// Attributes 
    CPoint      m_ptUpperLeftDP;        // upper left relative to parent (in DP)
    CPoint      m_ptOriginDP;           // origin (left, center or right) (in DP)
    CPoint      m_ptCursorSP;           // location of mouse click that started this in screen points
    CGoText*    m_pGoTextObject;        // Related Text Object
    CFont*      m_pOldFont;             // previous font
    CFont*      m_pFont;
    CString     m_strInitial;           // Initial String.
    int         m_nAlign;               // one of 'enum TextAlign' from go.h
    BOOL        m_bMultiline;           // multiline control
    BOOL        m_bAlwaysFitExactly;    // always fit editing rectangle to size needed
    BOOL        m_bFontSetupDone;       
    DWORD       m_dwStyle;
    UINT        m_lLastKey;             // set during OnChar

public:

    CGoText*    GetTextObject() {return m_pGoTextObject;}        // Related Text Object
  
// Operations
public:

protected:
    
    
// Helper functions
protected:
    
public:    
    afx_msg void OnEnUpdate();

// Generated message map functions
protected:
    //{{AFX_MSG(CGoTextEdit)
    afx_msg void OnChar (UINT nChar, UINT nRepCnt, UINT nFlags);
    afx_msg void OnPaint();
    afx_msg void OnSetFocus(CWnd* pWnd);
    //}}AFX_MSG
    DECLARE_MESSAGE_MAP()
};
 
////////////////////////////////////////////////////////////////////// 

#endif // _GOEDIT_H_ 
