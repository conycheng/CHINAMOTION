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

// goedit.cpp : implementation of the CGoTextEdit classe
//   
  
#include "gostdafx.h"
#include "go.h"
#include "goview.h"
#include "goedit.h"
#include "gotext.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGoTextEdit: public CEdit

// CGoTextEdit objects do not get serialized.

IMPLEMENT_DYNCREATE(CGoTextEdit, CEdit)

BEGIN_MESSAGE_MAP(CGoTextEdit, CEdit)
    //{{AFX_MSG_MAP(CGoTextEdit)
    //}}AFX_MSG_MAP
    ON_WM_CHAR()
    ON_WM_PAINT()
    ON_WM_SETFOCUS()
//   ON_WM_SETFOCUS()   ... never got caret position to work
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
CGoTextEdit::CGoTextEdit()
{
}

/////////////////////////////////////////////////////////////////////////////
CGoTextEdit::CGoTextEdit(const CString& pString, BOOL bAlwaysFit, CGoText* pGoTextObject)
{
    m_bAlwaysFitExactly = bAlwaysFit;
    m_pGoTextObject = pGoTextObject;
    m_strInitial = pString;
//    m_pOldFont = NULL;
    m_pFont = NULL;
    m_lLastKey = 0;
}

/////////////////////////////////////////////////////////////////////////////
CGoTextEdit::~CGoTextEdit()
{
    CString string;
    if (m_hWnd) // if there is an associated GoText, set the value back
    {   
        GetWindowText(string);
    }

    // if ESC was last key, do not set new value
    if (m_lLastKey == VK_ESCAPE)
    {
        string = m_strInitial;
    }

    // Now, set the final string back into the CGoText Object
    if (m_pGoTextObject) 
    {
        m_pGoTextObject->SetString(string);
    }

}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoTextEdit::Create(DWORD dwStyle, const RECT& rect, CWnd* pParentWnd, UINT nID, CFont* pFont, CPoint cursorSP)
{
    // cursorSP is the mouse cursor in screen points
    m_ptCursorSP = cursorSP;
    
    m_ptUpperLeftDP.x = rect.left;
    m_ptUpperLeftDP.y = rect.top;
    
    m_dwStyle = dwStyle;    // save for formatting later.
    
    // Use the ES_MULTILINE flag in dwStyle to indicate whether this is a single line
    // or multiline edit field.  Note that we have to force ES_MULTILINE so that ES_CENTER 
    // and ES_RIGHT work!  If m_bMultiline==FALSE, however, the editing rectangle will not
    // be allowed to grow vertically so that any "CR" will cause a "beep".
    
    m_bMultiline = FALSE;
    if (dwStyle & ES_MULTILINE) m_bMultiline = TRUE;
    dwStyle = dwStyle | ES_MULTILINE;   
    
    // enum TextAlign {TextTopLeft, TextTopMiddle, TextTopRight};
    m_nAlign = TextTopLeft;
    if (dwStyle & ES_CENTER) m_nAlign = TextTopMiddle;
    if (dwStyle & ES_RIGHT)  m_nAlign = TextTopRight;
    m_ptOriginDP.y = m_ptUpperLeftDP.y;
    switch (m_nAlign)
    {
    case TextTopLeft:
        m_ptOriginDP.x = m_ptUpperLeftDP.x;
        break;
    case TextTopMiddle:
        m_ptOriginDP.x = m_ptUpperLeftDP.x + ((rect.right - rect.left)/2);  // original centerPoint
        break;
    case TextTopRight:
        m_ptOriginDP.x = rect.right;      // original rightPoint
        break;              
    } // end switch
    
    BOOL status = CEdit::Create (dwStyle, rect, pParentWnd, nID);
    if (!status) TRACE0("CGoTextEdit: Error in Creation\n");
                 
    m_pFont = pFont;             // for some reason, can't just do SetFont() here.
    m_bFontSetupDone = FALSE;
    
    // OnEnUpdate prepares the field for "the next character", so we must
    // call it here to prime the pump.                                                                                  g
    
    SetWindowText(m_strInitial);                 
    
    return status;
}

/////////////////////////////////////////////////////////////////////////////
// CGoTextEdit WM message handlers


afx_msg void CGoTextEdit::OnPaint()
{

// the OnPaint is hooked here so we can set up the font.  Maybe an Initialize routine would be better...?

    if (!m_bFontSetupDone) 
    {
        SetFont(m_pFont);
        OnEnUpdate();               
        m_bFontSetupDone = TRUE;    // only set font first time
        SetFocus();                 // Claim the focus 
        SetSel(0,-1);               // select the whole field
        //ShowCaret();                // just do this once  (position???)
    }   
    CWnd::OnPaint();
}

afx_msg void CGoTextEdit::OnChar (UINT nChar, UINT nRepCnt, UINT nFlags)
{
    m_lLastKey = nChar;

    // if there is an associated GoText, and this is single line, and the
    // user pressed the enter key, call DoEndEdit
    if (m_pGoTextObject && ((!m_bMultiline && nChar == VK_RETURN) || (nChar == VK_ESCAPE))) {
		CGoView* pView = (CGoView*)GetParent();
		ASSERT(pView->IsKindOf(RUNTIME_CLASS(CGoView)));
        m_pGoTextObject->DoEndEdit(pView);
    } else if (!m_pGoTextObject || (nChar != VK_BACK) || (nRepCnt != 0)) {
        CEdit::OnChar(nChar, nRepCnt, nFlags);
	}
}

//   this is commented out because I never got initial caret poition to work...
afx_msg void CGoTextEdit::OnSetFocus(CWnd* pWnd)
{
    CPoint pt1 = GetCaretPos();
    CEdit::OnSetFocus(pWnd);    // call the default
    CPoint pt2 = GetCaretPos();
    
    CPoint pt(m_ptCursorSP);    // set the caret position
    ScreenToClient(&pt);
    SetCaretPos (pt);
}

afx_msg void CGoTextEdit::OnEnUpdate()
{                                          

    // This function is called after the key is struck and the character buffer has
    // been changed, but before the edit control is drawn.  We use this hook to
    // resize the control as needed.
                                             
    CRect rectEdit;
    GetRect(&rectEdit);                 // Get the current text window
        
    // Set up the DC with the font 
    CDC* pDC = GetDC();                 // Get the control's DC (from CWnd)
    int nSavedDC = pDC->SaveDC();       //
    CGoView* pView = (CGoView*)GetParent();
    ASSERT (pView);
    pView->OnPrepareDC(pDC);            // get real info about map mode and scale factor...

    ASSERT (m_pFont);                   // make sure there is a font
    CFont* pOldFont = pDC->SelectObject(m_pFont);           // 
    CSize sizeChar =  pDC->GetTextExtent (_T("W"), 1);    // get the widest character

    // Use the text measuring in CGoText.  Set the new string back into that GO object, and
    // then force it to be measured.
    
    CString string;
    GetWindowText(string);
    ASSERT(m_pGoTextObject);
    m_pGoTextObject->SetString(string);  // should cause Text to remeasure itself
    CRect rect (m_pGoTextObject->GetBoundingRect());    // get the newly measured rectangle
    
    // now, convert the logical units to device units so the edit window can be modified
    pDC->LPtoDP(&rect);
    
    // we are done with DC now...
    pDC->RestoreDC(nSavedDC);
    ReleaseDC(pDC);                     // release DC

    CSize sizeNeeded (0, 0);
    sizeNeeded.cx = rect.Width();
    sizeNeeded.cy = rect.Height();

    // now, we need to make the rectangle big enough for a character after this one (room to grow)
    
    CPoint ptNewLoc (m_ptOriginDP);
/*
    if (m_bMultiline)
        sizeNeeded.cy = sizeNeeded.cy + sizeChar.cy; // grow box vertically...
*/ 
    // grow box horizontally for single line

    if (!m_bMultiline || m_pGoTextObject->GetLineWidth() == 0) 
	{
		// if single line or multiline with no width restriction 
		sizeNeeded.cx = sizeNeeded.cx + sizeChar.cx*2;       // leave room for two more characters   
	}
   
    if (sizeNeeded.cy == 0) sizeNeeded.cy = sizeChar.cy; // make sure it is at least 1 line tall
    switch (m_nAlign)
    {
    case TextTopLeft:
        // nothing to do
        break;
    case TextTopMiddle:
        ptNewLoc.x = ptNewLoc.x - (sizeNeeded.cx/2);            // Origin minus half needed width
        break;
    case TextTopRight:
        ptNewLoc.x = ptNewLoc.x - sizeNeeded.cx;                // Origin minus needed width
        break;              
    } // end switch
    
    // Now, if the size needed is greater than the current window, grow the window.
        
    if ( m_bAlwaysFitExactly || (sizeNeeded.cx > rectEdit.Width() || sizeNeeded.cy > rectEdit.Height()) )
    {
        if (m_dwStyle & WS_BORDER)
        {    
            // this will move the window up and over so text doesn't move.
            int nBorderX = ::GetSystemMetrics(SM_CXBORDER) + ::GetSystemMetrics(SM_CXDLGFRAME);
            int nBorderY = ::GetSystemMetrics(SM_CYBORDER) + ::GetSystemMetrics(SM_CYDLGFRAME);
            ptNewLoc.x = ptNewLoc.x - nBorderX + 1;
            ptNewLoc.y = ptNewLoc.y - nBorderY + 1;
            sizeNeeded.cx = sizeNeeded.cx + nBorderX*2;
            sizeNeeded.cy = sizeNeeded.cy + nBorderY*2;
        }
        MoveWindow(ptNewLoc.x, ptNewLoc.y,
                    sizeNeeded.cx, sizeNeeded.cy, TRUE);        // new size, force repaint

        // UpdateWindow() is needed to prevent auto-repeat from keeping the screen up to date                   
        if (m_bFontSetupDone) UpdateWindow();                   // make the repaint happen now                  
    }
}
