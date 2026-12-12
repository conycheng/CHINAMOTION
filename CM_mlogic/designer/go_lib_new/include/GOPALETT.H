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

// gopalett.h : interface of the CGoPalette class

#ifndef _GOPALETT_H_
#define _GOPALETT_H_

#include "godll.h"
#include "go.h"

/////////////////////////////////////////////////////////////////////////////
// class CGoPalette
//

class CLASS_DECL_GODLL CGoPalette : public CObject
{ 
    DECLARE_DYNCREATE(CGoPalette)
public:
    CGoPalette();
    virtual ~CGoPalette(); 
    
    BOOL Initialize (CWnd* pWnd);
    COLORREF GetPaletteIndex (COLORREF color);
    void GoPaletteChanged(CWnd* pFocusWnd);
    BOOL GoQueryNewPalette();

    CPalette* GetPalette() {return m_pPalette;}

protected:

// Attributes
    CPalette*       m_pPalette;
    PLOGPALETTE     m_pLogPal;
    LOCALHANDLE     m_hLocPal;
    UINT            m_nNextFreeIndex;   
    BOOL            m_bPaletteDevice;
        
public:
  
// Operations
public:

protected:
    
#ifdef _DEBUG
public:
    virtual void AssertValid() const;
    virtual void Dump(CDumpContext& dc) const;
#endif
    
// Helper functions
protected:
    
public:
//  virtual void Serialize(CArchive& ar);
};
 
////////////////////////////////////////////////////////////////////// 

#endif // _GOPALETT_H_ 
