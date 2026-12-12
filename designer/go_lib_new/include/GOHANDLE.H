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

// gohandle.h : interface of the CGoHandle class

#ifndef _GOHANDLE_H_
#define _GOHANDLE_H_

#include "godll.h"
#include "gorect.h"
#include "goapp.h"

/////////////////////////////////////////////////////////////////////////////
// class CGoHandle
//

//Internal Object - selection handles
//CGoHandles are simply CGoRectangles that have the added feature that they can be 
//set to only draw in a single view. 
//These are special purpose and would probably only be created by CGoSelection.

class CLASS_DECL_GODLL CGoHandle : public CGoRectangle
{
    DECLARE_SERIAL_EXTDLL(CGoHandle)
public:
    CGoHandle();
    //Null Constructor
    CGoHandle(CRect* pRect, int nCursor = CGoAppMixIn::CURSOR_ARROW);
    //Constructor with location, size, cursor
    CGoHandle(CPoint location, CSize size, int nCursor = CGoAppMixIn::CURSOR_ARROW);
    virtual ~CGoHandle();

protected:
    virtual CGoObject* Copy() const; 

/* Attributes */

public:


protected:                  
 
/* Operations */

public:

    virtual BOOL DoUncapturedMouseMove(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView);
	BOOL DrawObject(CDC* pDC);
    
    void SetHandleFor (CGoObject* pObject) {m_pHandleFor = pObject; }
    CGoObject* GetHandleFor () {return m_pHandleFor;}

    void SetHandleType (int nHandleType) {m_nHandleType = nHandleType;}
    int GetHandleType () {return m_nHandleType;}

    void SetCursor (int nCursor) {m_nHandleCursor = nCursor;}
    int GetCursor() {return m_nHandleCursor;}
            
/* Helper functions */
/* Implementation */

private:

    CGoObject* m_pHandleFor;
    int m_nHandleType;
    int m_nHandleCursor;
    
    void Init(int nCursor);
    
public:
    virtual void Serialize(CArchive& ar);
};

#endif //  _GOHANDLE_H_
