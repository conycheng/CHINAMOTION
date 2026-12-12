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

// gobmcach.cpp : implementation of the CGo Bitmap Cache classes
//   
  
#include "gostdafx.h"
#include "go.h"
#include "goapp.h"
#include "gocliapp.h"
#include "gobmcach.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGoBitmapCacheDesc

IMPLEMENT_DYNCREATE(CGoBitmapCacheDesc, CObject)

/////////////////////////////////////////////////////////////////////////////
CGoBitmapCacheDesc::CGoBitmapCacheDesc()
{
}

/////////////////////////////////////////////////////////////////////////////
CGoBitmapCacheDesc::CGoBitmapCacheDesc(CDC* pDC, CSize sizeBitmapDP, BOOL bTransparentBM)
{
    m_nRefCnt = 0;
    m_bValid = FALSE;   // not valid until drawn into
    m_sizeBitmapDP.cx = sizeBitmapDP.cx;
    m_sizeBitmapDP.cy = sizeBitmapDP.cy;
    
    // allocate a hunk of bitmap storage, CGoAppMixIn helps manage this storage
    
    CClientApp* theApp = (CClientApp*) AfxGetApp(); 
    m_pBitmapStore = theApp->AllocBitmapStore (pDC, this, sizeBitmapDP, bTransparentBM); 
    ASSERT (m_pBitmapStore);
}


/////////////////////////////////////////////////////////////////////////////
CGoBitmapCacheDesc::~CGoBitmapCacheDesc()
{
    // the descriptor just has pointers to bitmaps in the Store that
    // are cleaned up with the Store.  Do nothing here.
}


/////////////////////////////////////////////////////////////////////////////
// CGoBitmapCacheDesc diagnostics

#ifdef _DEBUG
void CGoBitmapCacheDesc::AssertValid() const
{
    CObject::AssertValid();
}

void CGoBitmapCacheDesc::Dump(CDumpContext& dc) const
{
    dc << _T(" refcnt: ") << m_nRefCnt << _T(" MaxW:") << m_nWidthWhenAllocated;
    dc << _T(" W:") << m_sizeBitmapDP.cx <<  _T(" H:") << m_sizeBitmapDP.cy;
    dc << _T(" Store Offset:") << m_ptSrcOffset.x << _T(",") << m_ptSrcOffset.y;
    dc << _T(" Store:") << m_pBitmapStore->GetStoreID() << _T(" ") ;
    CObject::Dump(dc);
    dc << _T("\n");
}

#endif //_DEBUG
 
int CGoBitmapCacheDesc::DecrementRefCnt()
{
    --m_nRefCnt;
    return m_nRefCnt;
}  

// public interface functions

CBitmap* CGoBitmapCacheDesc::GetBitmapSrc()
{
    // return a pointer to the color "source" bitmap
    return m_pBitmapStore->m_pBitmapSrc;
}
 
CPoint CGoBitmapCacheDesc::GetBitmapSrcOffset()
{
    // offset to start of source bitmap     
    return m_ptSrcOffset;
}

CSize CGoBitmapCacheDesc::GetBitmapSize()           
{
    // size of both bitmaps (in pixels)   
    return m_sizeBitmapDP;
}

void CGoBitmapCacheDesc::SetBitmapSize(CSize szBitmapDP)
{
    m_sizeBitmapDP.cx = szBitmapDP.cx;
    m_sizeBitmapDP.cy = szBitmapDP.cy; 
}

void CGoBitmapCacheDesc::ResetBitmapSize()
{
    // resets width and height to the maximum (allocation width and Store's height)
    // this function should be called when a CGoBitmapCacheDesc is deallocated so
    // that it can be re-allocated based on its largest possible size.
    m_sizeBitmapDP.cx = m_nWidthWhenAllocated;
    m_sizeBitmapDP.cy = m_pBitmapStore->GetHeight();    
}

    
CBitmap* CGoBitmapCacheDesc::GetBitmapMask()            
{
    // return a pointer to the 1 plane b/w "mask" bitmap
    return m_pBitmapStore->m_pBitmapMask;
}

CPoint CGoBitmapCacheDesc::GetBitmapMaskOffset()
{   
    // offset to start of Mask bitmap
    return m_ptMaskOffset;
}


/////////////////////////////////////////////////////////////////////////////
// class CGoBitmapCacheStore
/////////////////////////////////////////////////////////////////////////////

IMPLEMENT_DYNCREATE(CGoBitmapCacheStore, CObject)

/////////////////////////////////////////////////////////////////////////////
CGoBitmapCacheStore::CGoBitmapCacheStore()
{
}

/////////////////////////////////////////////////////////////////////////////
CGoBitmapCacheStore::CGoBitmapCacheStore (CDC* pDC, int nWidth, int nHeight, BOOL bTransparent)
{
    m_pBitmapMask = NULL;
    
    // note that policy of width and height of bitmap store is decided by caller
    // (in this case CGoAppMixIn).

    m_nSizeStorePixels.cx = nWidth;
    m_nSizeStorePixels.cy = nHeight; 
    
    m_nFreeMark = 0;
    
    // create a screen compatible bitmap
                      
    m_pBitmapSrc = new CBitmap();   // create the Bitmap object
    m_pBitmapSrc->CreateCompatibleBitmap (pDC, m_nSizeStorePixels.cx, m_nSizeStorePixels.cy);
    ASSERT(m_pBitmapSrc->m_hObject != NULL);
    
    // done now if not using the mask for transparency
    if (!bTransparent) return;
        
    //  create a b/w bitmap
    
    m_pBitmapMask = new CBitmap();
    m_pBitmapMask->CreateBitmap(m_nSizeStorePixels.cx, m_nSizeStorePixels.cy, 1, 1, NULL); 
    ASSERT(m_pBitmapMask->m_hObject != NULL);        
}


/////////////////////////////////////////////////////////////////////////////
CGoBitmapCacheStore::~CGoBitmapCacheStore()
{
    //delete the allocated bitmaps
    delete m_pBitmapSrc;          
    m_pBitmapSrc = NULL;
    delete m_pBitmapMask;
    m_pBitmapMask = NULL;
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoBitmapCacheStore::AllocBitmaps (CGoBitmapCacheDesc* pDesc,
                     CSize sizeBitmapDP, BOOL bTransparentBM)
{
    // first, check to see if this bitmap store is tall enough
    if (sizeBitmapDP.cy > m_nSizeStorePixels.cy) return FALSE;
    
    // next, check to see if there is enough (width) left in this store to allocate
    if (sizeBitmapDP.cx > (m_nSizeStorePixels.cx - m_nFreeMark)) return FALSE;
    
    // ok, tall enough and enough free, allocate some Store for this Bitmap Desc
    
    // this code assumes that Source and Mask bitmaps are allocated together
    // also note that the CacheDesc is a friend class...
    
    int nOldFreeMark = m_nFreeMark;
    pDesc->m_ptSrcOffset.y = 0;
    pDesc->m_ptSrcOffset.x = m_nFreeMark;
    pDesc->m_ptMaskOffset.y = 0;
    pDesc->m_ptMaskOffset.x = m_nFreeMark;
    
    m_nFreeMark = m_nFreeMark + sizeBitmapDP.cx;   // bump up the Free Mark
    m_nFreeMark = (m_nFreeMark + 7) & ~7;           // round off to byte boundary
    
    pDesc->m_nWidthWhenAllocated = m_nFreeMark - nOldFreeMark; // maximum width
    return TRUE;
}                    


/////////////////////////////////////////////////////////////////////////////
// CGoBitmapCacheStore diagnostics

#ifdef _DEBUG
void CGoBitmapCacheStore::AssertValid() const
{
    CObject::AssertValid();
}

void CGoBitmapCacheStore::Dump(CDumpContext& dc) const
{
    dc << _T(" Store:") << m_nStoreID;
    dc << _T(" W:") << m_nSizeStorePixels.cx <<  _T(" H:") << m_nSizeStorePixels.cy;
    dc << _T(" Free Mark:") << m_nFreeMark << _T(" ");
    CObject::Dump(dc);
    dc << _T("\n");
}

#endif //_DEBUG

