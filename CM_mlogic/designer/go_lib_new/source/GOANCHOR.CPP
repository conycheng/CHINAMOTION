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

// goanchor.cpp : implementation of the CGoAnchor class
//   
  
#include "gostdafx.h"
#include "go.h"
#include "goanchor.h"
#include "godoc.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGoAnchor

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoAnchor, CGoObject, 2)

/////////////////////////////////////////////////////////////////////////////
// Constructors

CGoAnchor::CGoAnchor()
{
    // this empty constructor should be used by serialization only
}

                                                  
CGoAnchor::CGoAnchor(CPoint point) : CGoObject(point)
{
    SetSelectable (FALSE);          // CGoObject attributes
    SetResizable  (FALSE);          // fixed sized object
    SetVisible    (FALSE);          // and not visible
}

/////////////////////////////////////////////////////////////////////////////
// Destructor

CGoAnchor::~CGoAnchor()
{
    for (POSITION pos = m_oblist.GetHeadPosition(); pos != NULL; ) 
    {
        CGoObject* pObject =(CGoObject*) m_oblist.GetNext(pos);
        pObject->AnchorDeleted(this);  
    }   
    ASSERT(m_oblist.IsEmpty());    
} 


/////////////////////////////////////////////////////////////////////////////
CGoObject* CGoAnchor::Copy() const
{   
    CGoObject* pObject = CGoObject::Copy();     // call the base class to create the object
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGoAnchor)));                  
    return pObject;
}

/////////////////////////////////////////////////////////////////////////////
void CGoAnchor::GeometryChange(CRect* pRectPrevious)
{
    // call to notify the Related object of a change to one of its anchors.
    
    for (POSITION pos = m_oblist.GetHeadPosition(); pos != NULL; ) 
    {
        CGoObject* pObject = (CGoObject*) m_oblist.GetNext(pos);
        ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGoObject)));
        pObject->AnchorChange(this);        // broadcase the change to the related object.
    }  
}

/////////////////////////////////////////////////////////////////////////////
void CGoAnchor::AddToAnchor(CGoObject* pObject)
{
    m_oblist.AddTail(pObject);   
}
    
/////////////////////////////////////////////////////////////////////////////
void CGoAnchor::RemoveFromAnchor(CGoObject* pObject)
{
    POSITION pos;  
    if( ( pos = m_oblist.Find( pObject ) ) != NULL ) // Find Object in list
    {                                        
        m_oblist.RemoveAt(pos);
    }
    else
        TRACE0("CGoAnchor:Error removing object from anchor\n");
}

/////////////////////////////////////////////////////////////////////////////
void CGoAnchor::Serialize(CArchive& ar)
{
    if (ar.IsStoring())
    {
        CGoObject::Serialize(ar);
    }
    else
    {
        CGoObject::Serialize(ar);
    }
    m_oblist.Serialize(ar);
}                          

