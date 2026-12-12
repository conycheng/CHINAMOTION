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

// gohandle.cpp : implementation of the CGoHandle class
//   

// This class 

// Note that the view assumes something is of type CGoHandle 
// before resize will work...

  
#include "gostdafx.h"
#include "go.h"
#include "goapp.h"
#include "gocliapp.h"
#include "gohandle.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGoHandle

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoHandle, CGoRectangle, 2)

/////////////////////////////////////////////////////////////////////////////
CGoHandle::CGoHandle()
{
    // this empty constructor should be used by serialization only
}

/////////////////////////////////////////////////////////////////////////////
CGoHandle::CGoHandle(CRect* pRect, int nCursor) : CGoRectangle(pRect)
{
    Init(nCursor);
} 

/////////////////////////////////////////////////////////////////////////////
CGoHandle::CGoHandle(CPoint location, CSize size, int nCursor) : CGoRectangle(location, size)
{
    Init(nCursor);
} 

void CGoHandle::Init(int nCursor)
{
    m_pHandleFor = NULL;
    SetSelectable (FALSE);
    m_nHandleCursor = nCursor;
}   
                                                 
/////////////////////////////////////////////////////////////////////////////
CGoHandle::~CGoHandle() {}  // Null destructor

/////////////////////////////////////////////////////////////////////////////
CGoObject* CGoHandle::Copy() const
{   
    CGoObject* pObject = CGoRectangle::Copy();      // call the base class to create the object
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGoHandle)));                  
    CGoHandle* pHandle =(CGoHandle*) pObject;
    
    // incomplete, but Copying a handle is pretty strange...

    return pObject;
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoHandle::DrawObject(CDC* pDC)
{
    if (pDC->IsPrinting()) return TRUE;
	return CGoRectangle::DrawObject(pDC);
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoHandle::DoUncapturedMouseMove(UINT nFlags, CPoint pointDP, 
                                        CPoint pointLP, CClientDC* pDC, CGoView* pView)
{
	// If there is no cursor, allow the DoUncaptured to go to the next object...
    if (m_nHandleCursor == CGoAppMixIn::CURSOR_ARROW) return FALSE;
	
	((CClientApp*)AfxGetApp())->SetCursor(m_nHandleCursor);     
    return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
void CGoHandle::Serialize(CArchive& ar)
{
    if (ar.IsStoring())
    {
        CGoRectangle::Serialize(ar);
    }
    else
    {
        CGoRectangle::Serialize(ar);
    }
}
                             
