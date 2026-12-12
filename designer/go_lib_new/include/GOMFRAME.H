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

// gomframe.h : interface of the CGoMDIFrameWnd class
           
#ifndef _GOMFRAME_H_
#define _GOMFRAME_H_ 

#include "godll.h"

class CGoView;

class CLASS_DECL_GODLL CGoMDIFrameWnd : public CMDIFrameWnd
{
    DECLARE_DYNCREATE(CGoMDIFrameWnd)
public:
    CGoMDIFrameWnd();

// Attributes
public:
    virtual BOOL PreTranslateMessage(MSG* pMsg);

    void SetInLineEditView(CGoView* inLineEditView){m_pInLineEditView = inLineEditView;}
    CGoView* InLineEditView() {return m_pInLineEditView;}

// Operations
public:

// Implementation
public:
	virtual ~CGoMDIFrameWnd();
#ifdef _DEBUG
    virtual void AssertValid() const;
    virtual void Dump(CDumpContext& dc) const;
#endif

protected:
    CGoView*    m_pInLineEditView;

// Generated message map functions
protected:
    //{{AFX_MSG(CGoMDIFrameWnd)
    afx_msg void OnPaletteChanged(CWnd* pFocusWnd);
    afx_msg BOOL OnQueryNewPalette();
    afx_msg int OnCreate(LPCREATESTRUCT lpCreateStruct);  
    //}}AFX_MSG
    DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////

#endif // _GOMFRAME_H_
