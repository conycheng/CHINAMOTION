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

// gomframe.cpp : implementation of the CGoMDIFrameWnd class
//

#include "gostdafx.h"
#include "goapp.h"      // for color palette stuff
#include "gocliapp.h"
#include "goview.h"
#include "goedit.h"
#include "gomframe.h"   

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGoMDIFrameWnd 

// Applications that want to use CGoPalette can use this class as a convenience
// for handling the Windows Palette Messages.  It is to be used to derive
// CMainFrame from instead of CMDIFrameWnd.

// If you are not using CGoPalette, there is no reason to use this class
// right now. (Note anyone using Metafiles should be using CGoPalette.)

IMPLEMENT_DYNCREATE(CGoMDIFrameWnd, CMDIFrameWnd)

BEGIN_MESSAGE_MAP(CGoMDIFrameWnd, CMDIFrameWnd)
    //{{AFX_MSG_MAP(CMainFrame)
    ON_WM_PALETTECHANGED()
    ON_WM_QUERYNEWPALETTE()
    ON_WM_CREATE()
    //}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CMainFrame construction/destruction

CGoMDIFrameWnd::CGoMDIFrameWnd()
{
    // TODO: add member initialization code here
	m_pInLineEditView = NULL;
}

CGoMDIFrameWnd::~CGoMDIFrameWnd()
{
}

////////////////////////////////////////////////////////////
int CGoMDIFrameWnd::OnCreate(LPCREATESTRUCT lpCreateStruct)
{
    if (CMDIFrameWnd::OnCreate(lpCreateStruct) == -1)
        return -1;

	// following two lines avoid flicker on resize (needs to be in view too)
	DWORD dwStyle = ::GetClassLong(m_hWnd, GCL_STYLE);
	::SetClassLong(m_hWnd, GCL_STYLE, dwStyle & ~(CS_HREDRAW | CS_VREDRAW));

	    return 0;
}

////////////////////////////////////////////////////////////
BOOL CGoMDIFrameWnd::PreTranslateMessage(MSG* pMsg)
{
    if (CMDIFrameWnd::PreTranslateMessage(pMsg))
        return TRUE;
    else
    {
        //  Test for actions that should end in-place editing.
        if (m_pInLineEditView)
        {    
            BOOL end = FALSE;            
            //  If this is a mouse button down the mouse is outside of the edit control...
            //  If a menu is selected is tested in OnMenuSelect...
            if (pMsg->message == WM_LBUTTONDOWN || 
                pMsg->message == WM_RBUTTONDOWN ||
                pMsg->message == WM_MBUTTONDOWN)
            {                        
                if (pMsg->hwnd != m_pInLineEditView->EditControl()->m_hWnd)
                    end = TRUE;
            }
                
            if (end) {
                m_pInLineEditView->DoEndEdit();
                return TRUE;
            }
        }
    }

    return FALSE;
}

/////////////////////////////////////////////////////////////////////////////
// CGoMDIFrameWnd diagnostics

#ifdef _DEBUG
void CGoMDIFrameWnd::AssertValid() const
{
    CMDIFrameWnd::AssertValid();
}

void CGoMDIFrameWnd::Dump(CDumpContext& dc) const
{
    CMDIFrameWnd::Dump(dc);
}

#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CGoMDIFrameWnd message handlers
 

void CGoMDIFrameWnd::OnPaletteChanged(CWnd* pFocusWnd)
{
    CMDIFrameWnd::OnPaletteChanged(pFocusWnd);
    
    // TODO: Add your message handler code here
    
    CClientApp* theapp =(CClientApp*)AfxGetApp();
    theapp->OnPaletteChanged(pFocusWnd);  
}

BOOL CGoMDIFrameWnd::OnQueryNewPalette()
{
    // TODO: Add your message handler code here and/or call default
    
    CClientApp* theapp =(CClientApp*)AfxGetApp();
    BOOL status = theapp->OnQueryNewPalette();  
    //status?
        
    return CMDIFrameWnd::OnQueryNewPalette();
}
