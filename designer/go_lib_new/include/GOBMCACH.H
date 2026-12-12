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

// gobmcach.h : interface of the CGoBitmap Cache classes

#ifndef _GOBMCACH_H_
#define _GOBMCACH_H_

#include "godll.h"
#include "go.h"

class CGoBitmapCacheStore; // forward declaration
          
/////////////////////////////////////////////////////////////////////////////
// class CGoBitmapCacheDesc
//

class CLASS_DECL_GODLL CGoBitmapCacheDesc : public CObject
{ 
    DECLARE_DYNCREATE(CGoBitmapCacheDesc)

friend class CGoBitmapCacheStore;

public:
    CGoBitmapCacheDesc();
    CGoBitmapCacheDesc(CDC* pDC, CSize sizeBitmapDP, BOOL bTransparentBM);
    virtual ~CGoBitmapCacheDesc();

protected:

// Attributes

    int                 m_nRefCnt;              // number of objects with pointers to this object
    int                 m_nWidthWhenAllocated;  // Original width
    CSize               m_sizeBitmapDP;         // Size of both bitmaps
    CPoint              m_ptSrcOffset;          // offset in m_pBitmapSrc
    CPoint              m_ptMaskOffset;         // offset in m_pBitmapMask
    CGoBitmapCacheStore*    m_pBitmapStore;     // pointer to Bitmap Store
    BOOL                m_bValid;               // valid bit  
        
public:
  
// Operations
public:
    CBitmap*    GetBitmapSrc(); 
    CPoint      GetBitmapSrcOffset();       // offset to start of source bitmap
    CSize       GetBitmapSize();            // size of both bitmaps (in pixels)
    void        ResetBitmapSize();          // reset to maximum, originally allocated size
    void        SetBitmapSize(CSize szBitmapDP);   // size of both bitmaps (in pixels)   
    
    CBitmap*    GetBitmapMask();            // "mask" bitmap
    CPoint      GetBitmapMaskOffset();      // offset to start of Mask bitmap

    int         RefCnt() {return m_nRefCnt;}    // return current reference count
    void        IncrementRefCnt() {m_nRefCnt++;}
    int         DecrementRefCnt();

    void        Invalidate()    {m_bValid = FALSE;}
    void        Validate()      {m_bValid = TRUE;}
    BOOL        IsValid()       {return m_bValid;}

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


/////////////////////////////////////////////////////////////////////////////
// class CGoBitmapCacheDesc
//

class CLASS_DECL_GODLL CGoBitmapCacheStore : public CObject
{
    DECLARE_DYNCREATE(CGoBitmapCacheStore)
public:
    CGoBitmapCacheStore();
    CGoBitmapCacheStore(CDC* pDC, int nWidth, int nHeight, BOOL bTransparent);
    virtual ~CGoBitmapCacheStore();

protected:

// Attributes

    CSize               m_nSizeStorePixels; // size of full bitmap as allocated originally
    int                 m_nFreeMark;        // Highwater mark of allocation
    
    
public:

    CBitmap*    m_pBitmapSrc;               // full depth compatible bitmap
    CBitmap*    m_pBitmapMask;              // 1 plane b/w bitmap

// Operations
public:

    BOOL AllocBitmaps (CGoBitmapCacheDesc* pDesc, CSize sizeBitmapDP, BOOL bTransparentBM);
    int         GetHeight() {return m_nSizeStorePixels.cy;} // return height of bitmap store;
    
protected:
    
#ifdef _DEBUG
public:
    virtual void AssertValid() const;
    virtual void Dump(CDumpContext& dc) const;
    int GetStoreID() {return m_nStoreID;}
    void SetStoreID(int nID) {m_nStoreID = nID;}
    int     m_nStoreID;
#endif
    
// Helper functions
protected:
    
public:
//  virtual void Serialize(CArchive& ar);
};
 
////////////////////////////////////////////////////////////////////// 

#endif // _GOBMCACH_H_ 
