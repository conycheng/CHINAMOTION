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

// go3drect.h : interface of the CGo3DRect class

#ifndef _GO3DRECT_H_
#define _GO3DRECT_H_

#include "godll.h"
#include "gorect.h"
#include "goapp.h"

/////////////////////////////////////////////////////////////////////////////
// class CGo3DRect
//

class CLASS_DECL_GODLL CGo3DRect : public CGoRectangle
{
    DECLARE_SERIAL_EXTDLL(CGo3DRect)
public:
    CGo3DRect();
    CGo3DRect(CPoint location, CSize size);
    virtual ~CGo3DRect();

protected:
    virtual CGoObject* Copy() const;    // create a copy of this

// Attributes

public:

enum Go3DButtonStates {
        Go3DButtonStateDown=1,
        Go3DButtonStateUp,
        Go3DButtonStateToggled
        };
        
    void SetState(int nState);
    int GetState();
    
// Implementation

protected:                  

    int m_nState;
 
// Operations

public:

    virtual BOOL DrawObject(CDC* pDC);

// Helper functions

protected:

private:
    void Init();
    
public:
    virtual void Serialize(CArchive& ar);
};

// class CGo3DRect
//

class CLASS_DECL_GODLL CGo3DNoteRect : public CGoRectangle
{
    DECLARE_SERIAL_EXTDLL(CGo3DNoteRect)
public:
    CGo3DNoteRect();
    CGo3DNoteRect(CPoint location, CSize size);
    virtual ~CGo3DNoteRect();

protected:
    virtual CGoObject* Copy() const;    // create a copy of this

// Attributes

public:

enum CGo3DNoteRectStyle {
        CGo3DNoteRectStyleDefault=1
        };
        
    void SetStyle(int nState);
    int GetStyle();
    
// Implementation

protected:                  

    int m_nStyle;
 
// Operations

public:

    virtual BOOL DrawObject(CDC* pDC);

// Helper functions

protected:

private:
    void Init();
    
public:
    virtual void Serialize(CArchive& ar);
};

#endif //  _GO3DRECT_H_
