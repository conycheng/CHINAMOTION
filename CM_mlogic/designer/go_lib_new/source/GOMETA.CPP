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

// gometa.cpp : implementation of the CGoMetaFile class
//   




// Change History
//
//  8-Dec-97    JLV     Change made to allow playing of metafiles > 65K, 
//                      based on ifdef "VERYLARGE".  Work to be done to
//                      incorporate this new code as mainline.
//
//	Jul-10-97	JLV		Changes to fix print preview.  
//                      Print Preview now uses bitmap cache and 
//                      does not try to render metafile.  There is still
//                      a problem with the destination rectangle if it
//                      does not have a bitmap in the cache and it
//                      trys to use the metafile.
//
//                      Also removed code that rendered metafile at
//                      scales > 100.  Now favors speed over accuracy.
//                      Probably should be a settable value in future.
  
#include "gostdafx.h"
#include "go.h"
#include "goimpl.h"
#include "goapp.h"
#include "gocliapp.h"
#include "wmfdcode.h"   // for metafile routines
#include "mmsystem.h"   // for devicecaps Transparent stuff
#include "math.h"       // for aspect ratio calculations
#include "gometa.h"
#include "goobject.h"   
#include "godoc.h"
#include "goview.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

static BOOL bTransparentBM = TRUE;

// the Global*Ptr defines are stolen from WINDOWSX.H, they are copied here
// because windowsx.h has symbols like "GetStockPen" which conflict with godraw.h

#ifdef _WIN32

#define     GlobalPtrHandle(lp)         \
                ((HGLOBAL)GlobalHandle(lp))
#define     GlobalAllocPtr(flags, cb)        \
                (GlobalLock(GlobalAlloc((flags), (cb))))
#define     GlobalFreePtr(lp)                \
                (GlobalUnlockPtr(lp), (BOOL)GlobalFree(GlobalPtrHandle(lp)))
#define     GlobalLockPtr(lp)                \
                ((BOOL)GlobalLock(GlobalPtrHandle(lp)))
#define     GlobalUnlockPtr(lp)      \
                GlobalUnlock(GlobalPtrHandle(lp))
#define     GlobalSizePtr(lp)       \
                (GlobalUnlockPtr(lp), (BOOL)GlobalSize(GlobalPtrHandle(lp)))

#ifdef VERYLARGE

// Aldus Placeable Header ===================================================
// Since we are a 32bit app, we have to be sure this structure compiles to
// be identical to a 16 bit app's version. To do this, we use the #pragma
// to adjust packing, we use a WORD for the hmf handle, and a SMALL_RECT
// for the bbox rectangle.
#pragma pack( push )
#pragma pack( 2 )
typedef struct
{
	DWORD		dwKey;
	WORD		hmf;
	SMALL_RECT	bbox;
	WORD		wInch;
	DWORD		dwReserved;
	WORD		wCheckSum;
} PAPMHEADER, FAR *LPPAPMHEADER;

#pragma pack( pop )

#endif //VERYLARGE

#else      // WIN 16

#define     GlobalPtrHandle(lp)         \
                ((HGLOBAL)LOWORD(GlobalHandle(SELECTOROF(lp))))
#define     GlobalLockPtr(lp)           \
                ((BOOL)SELECTOROF(GlobalLock(GlobalPtrHandle(lp))))
#define     GlobalUnlockPtr(lp)         \
                GlobalUnlock(GlobalPtrHandle(lp))
#define     GlobalAllocPtr(flags, cb)   \
                (GlobalLock(GlobalAlloc((flags), (cb))))
#define     GlobalFreePtr(lp)           \
                (GlobalUnlockPtr(lp), (BOOL)GlobalFree(GlobalPtrHandle(lp)))

#endif  // WIN32 - WIN16 split

/////////////////////////////////////////////////////////////////////////////
// CGoMetaFile

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoMetaFile, CGoObject, 2)

/////////////////////////////////////////////////////////////////////////////
CGoMetaFile::CGoMetaFile()
{
    // this empty constructor is used by serialization and copying
    m_sMetaFileName = _T("");
    m_pBitmapDesc = NULL;
    m_fAspectRatio = 1.0F;
    m_bMaintainAspect = FALSE;
}

/////////////////////////////////////////////////////////////////////////////

CGoMetaFile::CGoMetaFile(CRect* pRect, const CString& pMetaFile) : CGoObject(pRect)
{
    m_sMetaFileName = _T("");
    m_fAspectRatio = 1.0F;
    m_pBitmapDesc = NULL;
    m_bMaintainAspect = FALSE;
    SetMetaFileName(pMetaFile); // SetMetaFileName will set aspect ratio
}

CGoMetaFile::CGoMetaFile(CPoint location, CSize size, const CString& pMetaFile, BOOL bMaintainAspect) 
    : CGoObject(location, size)
{                            
    m_sMetaFileName = _T("");
    m_fAspectRatio = 1.0F;
    m_pBitmapDesc = NULL;
    m_bMaintainAspect = bMaintainAspect;
    SetMetaFileName(pMetaFile);

    // now, see if the aspect ratio needs to take effect
    
    if (size.cx == 0)
    {
        // width is 0, use aspect ratio to set width from Height
        size.cx = int(size.cy * AspectRatio());
        SetSize(size);
    }                                                         
    else if (size.cy == 0)
    {
        // height is 0, use aspect ratio to set Height from Width
        size.cy = int(size.cx * (1.0/AspectRatio()));
        SetSize(size);
    }
    else if (bMaintainAspect)
    {
        // use the width and height as maximums and force the
        // biggest graphic possible within these bounds.
        int w = int(size.cy * AspectRatio());
        int h = int(size.cx * (1.0/AspectRatio()));
        if (w < size.cx)
        {
            size.cx = w;
        }
        else
        {
            size.cy = h;
        }
        SetSize(size);
    }
}

CGoMetaFile::~CGoMetaFile()
{
    ClearBitmapCache(GetWidth(), GetHeight()); 
}

CGoObject* CGoMetaFile::Copy() const
{   
    CGoObject* pObject = CGoObject::Copy();     // call the base class to create the object
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGoMetaFile)));                  
    CGoMetaFile* pMetaFile =(CGoMetaFile*) pObject; 
    pMetaFile->m_bMaintainAspect = m_bMaintainAspect;
    pMetaFile->m_fAspectRatio = m_fAspectRatio;
    pMetaFile->SetMetaFileName(m_sMetaFileName);
    return pObject;
}
 
/////////////////////////////////////////////////////////////////////////////
// CGoMetaFile diagnostics

#ifdef _DEBUG
void CGoMetaFile::AssertValid() const
{                                                                                      
    CGoObject::AssertValid();
}

void CGoMetaFile::Dump(CDumpContext& dc) const
{
    CGoObject::Dump(dc);
    CString sMetaFileName = MetaFileName();
    dc << _T(" meta = ") << sMetaFileName << _T(" BM Desc:") << m_pBitmapDesc;
}

#endif //_DEBUG 

/////////////////////////////////////////////////////////////////////////////
// Object has been moved/resized event
/////////////////////////////////////////////////////////////////////////////

void CGoMetaFile::GeometryChange(CRect* pRectPrevious)
{
// if the size of this object has changed, punt the bitmap cache

    int w,h;
    w = abs(pRectPrevious->right - pRectPrevious->left);
    h = abs(pRectPrevious->bottom - pRectPrevious->top);
    if ((GetWidth() != w) || GetHeight() != h)
    {
        ClearBitmapCache(w, h);         
    }
    
}

/////////////////////////////////////////////////////////////////////////////
CString CGoMetaFile::MetaFileName() const
{
    return m_sMetaFileName;
}

/////////////////////////////////////////////////////////////////////////////
CString CGoMetaFile::SetMetaFileName(const CString& sNewMetaFileName)
{
    if (m_sMetaFileName != sNewMetaFileName)
    {
        ClearBitmapCache(GetWidth(), GetHeight());
        m_sMetaFileName = sNewMetaFileName;
        m_fAspectRatio = GetAspectRatio(sNewMetaFileName); 
        SetUpdateNeeded(TRUE);
    }
    return MetaFileName();
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoMetaFile::DrawObject(CDC* pDC)
{
    if (!CGoObject::IsVisible()) return TRUE;
    
    // allow for the MetaFileName() function to be overriden and actually
    // change the name behind our backs!
    
    CString sMetaFileName = MetaFileName();
    if (m_sMetaFileName != sMetaFileName) SetMetaFileName(sMetaFileName);

#ifdef VERYLARGE
	HENHMETAFILE henh = ReadEnhMetaFile(sMetaFileName);
	pDC->SetStretchBltMode(COLORONCOLOR );
	::PlayEnhMetaFile(pDC->m_hDC, henh, GetBoundingRect() );
	return TRUE;
#endif

    if (sMetaFileName.IsEmpty()){
        TRACE0("CGoMetaFile with no Metafile\n");
        CGoObject::DrawObject(pDC); // call the base class default draw
        return TRUE;
        }
    
    CClientApp* theApp = (CClientApp*) AfxGetApp();
    CGoView* pView;
    if (m_pDocument) pView = m_pDocument->GetCurrentDrawView();
    else pView = m_pView;
    int nScale =100;
    if (pView) nScale = pView->GetScale();
    
    // only use the bitmap cache if the scale factor is 1:1 or smaller.  If we are
    // scaling things larger, draw the metafile directly.

    BOOL bReallyPrinting = pDC->IsPrinting();
    BOOL bPrintPreview = (pView && pView->IsPrintPreview());
    if (bPrintPreview) bReallyPrinting = FALSE;  // not really printing if this is print preview...
    
    if (theApp->GetMetafileUseBitmap() && !bReallyPrinting /*&& (nScale <= 100)*/)  //if we are using bitmaps but not printing...
    {               
        if (DrawBitmap(pDC, nScale)) return TRUE;               
        // if error, fall through to metafile code
        // DrawBitmap can fail because there was no bitmap cache for this object and
        // scale was not = to 100.
    }
    // set the viewport/window to be the bounding rectangle...

    CRect devRect = GetBoundingRect();
    if (bPrintPreview) {
        CDC* pATC = CDC::FromHandle(pDC->m_hAttribDC);
        pATC->LPtoDP(&devRect);
    } else {
        pDC->LPtoDP(&devRect);
    }
    
    int saved = pDC->SaveDC();
                                 
    if (!ProcessFile(sMetaFileName.GetBuffer(0)))
        return FALSE; 
    if (!PlayMetaFileToDest(pDC->m_hDC, sMetaFileName, devRect, pDC->IsPrinting()))  // draw file to devRect area
        return FALSE;
    MetafileCleanup();

    pDC->RestoreDC(saved);    // reset DC
        
    return TRUE;
}                                                                            

/////////////////////////////////////////////////////////////////////////////
BOOL CGoMetaFile::DrawBitmap(CDC* pDC, int nScale)
{
    BOOL status;
    if (!m_pBitmapDesc || !m_pBitmapDesc->IsValid()) 
    {
        // there is no valid bitmap for this object.  However, creating the bitmap when scale
        // is less than 100 will cause jaggies when scale is set back to 100.  So, if scale is
        // less than 100, just return an error and let the caller draw the metafile directly.

        if (nScale < 100) 
            return FALSE;

        // OK to create the bitmap from the metafile.
        if (!CreateBitmap(pDC)) 
            return FALSE;
    }
    ASSERT(m_pBitmapDesc != NULL);  
    
///////////////////////////////////////////////////
// now display the bitmap to the screen
///////////////////////////////////////////////////
    
    CDC dcMemSrc, dcMemMask;
    CSize sizeLP (GetWidth(), -GetHeight());

    // set up the source
    CBitmap* pBitmapSrc = m_pBitmapDesc->GetBitmapSrc();     // "source" bitmap
    ASSERT (pBitmapSrc != NULL);
    CPoint ptOffsetSrc =  m_pBitmapDesc->GetBitmapSrcOffset();  // offset to start of source bitmap
    CSize sizeBitmapDP =   m_pBitmapDesc->GetBitmapSize();    // size of both bitmaps (in pixels)
    
    status = dcMemSrc.CreateCompatibleDC(pDC);
    CBitmap* pbmOld = dcMemSrc.SelectObject(pBitmapSrc);
    int nmmOld = dcMemSrc.SetMapMode(MM_TEXT);  //! shall use pixels 

    // do the palette selection
    CClientApp* theapp =(CClientApp*)AfxGetApp();
    CPalette* pPal = theapp->GetCPalette();
    CPalette* pOldPal;
    if (pPal) 
    {
        pOldPal = dcMemSrc.SelectPalette (pPal, TRUE);
        //UINT nChanged = dcMemSrc.RealizePalette();
    }   
    
    CRect rect = CGoObject::GetBoundingRect();

/*	
	if(pDC->GetDeviceCaps(CAPS1) & C1_TRANSPARENT)
    {
        // special transparency mode (see "Bitmaps with Transparency" on MSDN CD)
        // note that this doesn't seem to be supported by video drivers yet
        int oldmode = pDC->SetBkMode(NEWTRANSPARENT);
        pDC->StretchBlt(rect.left, rect.top, sizeLP.cx, sizeLP.cy, &dcMemSrc, 
            ptOffsetSrc.x, ptOffsetSrc.y, sizeBitmapDP.cx, sizeBitmapDP.cy, SRCCOPY);
        pDC->SetBkMode(oldmode);
    }
    else 
*/		
	if (bTransparentBM)
    {
        // set up the mask
        CBitmap* pBitmapMask = m_pBitmapDesc->GetBitmapMask();    // "mask" bitmap
        ASSERT (pBitmapMask != NULL);
        CPoint ptOffsetMask =  m_pBitmapDesc->GetBitmapMaskOffset();  // offset to start of Mask bitmap
    
        status = dcMemMask.CreateCompatibleDC(pDC);
        CBitmap* pbmOldMask = dcMemMask.SelectObject(pBitmapMask);
        int nmmOldMask = dcMemMask.SetMapMode(MM_TEXT); //! shall use pixels 

        COLORREF oldBk = dcMemSrc.SetBkColor(RGB(255,255,255));     // set WHITE to be transparent color
        COLORREF oldTC = dcMemSrc.SetTextColor(RGB(0,0,0));     // set BLACK to be fg color

        // The Black Source Method of bitmap transparency
        ASSERT (ptOffsetSrc.y == 0);
        
        int saved2 = pDC->SaveDC();
    
        CPoint pt;
        pt.x = rect.left;
        pt.y = rect.top;         
        
   /*   7/9/97
        scale check = 100 has been removed to make print preview behave.
        it was a dubious performance optimization anyway...
   
     if (nScale == 100) {
            // if scale is 100%, we will BLT directly using pixel (DP) sizes
            pDC->LPtoDP(&pt);

            pDC->SetMapMode(MM_TEXT);   
            pDC->SetViewportOrg(0,0);
            pDC->SetWindowOrg(0,0);

            pDC->BitBlt(pt.x, pt.y, sizeBitmapDP.cx, sizeBitmapDP.cy, 
                        &dcMemMask, ptOffsetSrc.x, ptOffsetSrc.y, SRCAND);
            pDC->BitBlt(pt.x, pt.y, sizeBitmapDP.cx, sizeBitmapDP.cy, 
                        &dcMemSrc, ptOffsetSrc.x, ptOffsetSrc.y, SRCPAINT);
        }
        else */
        
        {
            // use LP coordinates and StretchBlt for scaling.     
            status = pDC->StretchBlt(pt.x, pt.y, sizeLP.cx, sizeLP.cy, &dcMemMask, 
                 ptOffsetSrc.x, ptOffsetSrc.y, sizeBitmapDP.cx, sizeBitmapDP.cy, SRCAND);   
            status = pDC->StretchBlt(pt.x, pt.y, sizeLP.cx, sizeLP.cy, &dcMemSrc, 
                 ptOffsetSrc.x, ptOffsetSrc.y, sizeBitmapDP.cx, sizeBitmapDP.cy, SRCPAINT); 
        }
        pDC->RestoreDC(saved2);    // reset DC
        // end of Black Source Method
        dcMemSrc.SetBkColor(oldBk);
        dcMemSrc.SetTextColor(oldTC); 
        
        dcMemMask.SetMapMode(nmmOldMask);
        dcMemMask.SelectObject(pbmOldMask);
    }
    else
    {
        status = pDC->StretchBlt(rect.left, rect.top, sizeLP.cx, sizeLP.cy, &dcMemSrc, 
             ptOffsetSrc.x, ptOffsetSrc.y, sizeBitmapDP.cx, sizeBitmapDP.cy, SRCCOPY);      
    }       
    if (pPal) dcMemSrc.SelectPalette (pOldPal, TRUE);
    dcMemSrc.SetMapMode(nmmOld);
    dcMemSrc.SelectObject(pbmOld);

    return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoMetaFile::CreateBitmap(CDC* pDC)
{

    // can be called here to create the bitmap, or simply to refresh it from the
    // file (if the BitmapDesc is marked invalid);

    // determine required size of bitmap to request 

    CRect rectDP = GetBoundingRect();
    CSize sizeBitmapLP (rectDP.right-rectDP.left, abs(rectDP.bottom-rectDP.top));  // rect still LP here
    pDC->LPtoDP (&rectDP);            // size in pixels                            // now rect is DP
    CSize sizeBitmapDP (rectDP.right-rectDP.left, abs(rectDP.bottom-rectDP.top));

    // ask the application to allocate a bitmap cache descriptor for this metafile 
    CClientApp* theapp = (CClientApp*) AfxGetApp(); 
    CString sMetaFileName = MetaFileName();
    
    if (!m_pBitmapDesc) // can already be allocated if this is just an invalidate refresh
    {
        CString sName;
        sName.Format(_T("%d %d %s"), sizeBitmapLP.cx, sizeBitmapLP.cy, sMetaFileName); 
    
        m_pBitmapDesc = theapp->AllocBitmapDesc (pDC, sName, sizeBitmapDP, bTransparentBM); 
        if (!m_pBitmapDesc) return FALSE;
        
        // if the reference count of this bitmap descriptor is > 1, then some other
        // metafile with this name has already created it, so we just return
    
        if (m_pBitmapDesc->RefCnt() > 1) return TRUE;
    }

    CBitmap* pBitmapSrc = m_pBitmapDesc->GetBitmapSrc();     // "source" bitmap
    ASSERT (pBitmapSrc != NULL);
    CPoint ptOffsetSrc =  m_pBitmapDesc->GetBitmapSrcOffset();  // offset to start of source bitmap
                  
    // setup and save the source bitmap DC
    CDC dcMemSrc;
    dcMemSrc.CreateCompatibleDC(pDC);
    int saved = dcMemSrc.SaveDC();

    CBitmap* pOldBitmap = dcMemSrc.SelectObject(pBitmapSrc);
    dcMemSrc.SetMapMode(MM_TEXT);
    // do the palette selection
    CPalette* pPal = theapp->GetCPalette();
    CPalette* pOldPal;
    if (pPal) 
    {
        pOldPal = dcMemSrc.SelectPalette (pPal, TRUE);
        //UINT nChanged = dcMemSrc.RealizePalette();
    }   

    // draw a rectangle in the background (window) color
    CRect rectSrc(ptOffsetSrc.x, ptOffsetSrc.y, 
                    sizeBitmapDP.cx + ptOffsetSrc.x, 
                    sizeBitmapDP.cy + ptOffsetSrc.y);

    // Is a problem here with background color?  

    CBrush brBackground;  
    brBackground.CreateStockObject(WHITE_BRUSH);  // fill source bitmap with WHITE 
    
    dcMemSrc.FillRect(rectSrc, &brBackground);
    
    // play the metafile into the bitmap
    if (!ProcessFile(sMetaFileName.GetBuffer(0)))
        return FALSE;
    int saved_for_meta = dcMemSrc.SaveDC();
    
    // draw file to rect area in bitmap 
    if (!PlayMetaFileToDest(dcMemSrc.m_hDC, sMetaFileName, rectSrc, FALSE)) 
    {  
        MetafileCleanup();
        return FALSE;
    }
    dcMemSrc.RestoreDC(saved_for_meta);

// done here if not doing transparent bitmap
    if (!bTransparentBM) 
    {
        if (pPal) dcMemSrc.SelectPalette (pOldPal, TRUE);
        dcMemSrc.SelectObject(pOldBitmap);
        dcMemSrc.RestoreDC(saved);
        m_pBitmapDesc->Validate();      // signal the bitmap is OK to use 
        MetafileCleanup(); 
        return TRUE;
    }
    
// Now, do the mask (which is a 1 plane b/w version of color bitmap)
// Note that the size is the same

    CBitmap* pBitmapMask = m_pBitmapDesc->GetBitmapMask();    // "mask" bitmap
    ASSERT (pBitmapMask != NULL);
    CPoint ptOffsetMask =  m_pBitmapDesc->GetBitmapMaskOffset();  // offset to start of Mask bitmap
    
    // setup the mask bitmap DC
    CDC dcMemMask;
    dcMemMask.CreateCompatibleDC(pDC);
    CBitmap* pbmOldMask = dcMemMask.SelectObject(pBitmapMask);
    int nmmOldMask = dcMemMask.SetMapMode(MM_TEXT);         //! shall use pixels 

    COLORREF oldBk = dcMemMask.SetBkColor(RGB(255,255,255));    // set WHITE to be transparent color
    COLORREF oldTC = dcMemMask.SetTextColor(RGB(0,0,0));        // set BLACK to be fg color
    int status = dcMemMask.BitBlt(rectSrc.left, rectSrc.top, sizeBitmapDP.cx, sizeBitmapDP.cy, 
            &dcMemSrc, ptOffsetMask.x, ptOffsetMask.y, SRCCOPY); // create mask
    dcMemMask.SetBkColor(oldBk);
    dcMemMask.SetTextColor(oldTC);
                                                                       
// now, create the source bitmap with BLACK background...

    CBrush brBackgroundBlack(RGB (0,0,0));  // fill source bitmap with BLACK
    dcMemSrc.FillRect(rectSrc, &brBackgroundBlack);
    if (!PlayMetaFileToDest(dcMemSrc.m_hDC, sMetaFileName, rectSrc, FALSE))  // draw file to rect area in bitmap
    {
        MetafileCleanup();
        return FALSE;
    }
// done with black background work  
            
    dcMemMask.SetMapMode(nmmOldMask);
    dcMemMask.SelectObject(pbmOldMask);
                            
    if (pPal) dcMemSrc.SelectPalette (pOldPal, TRUE);
    dcMemSrc.SelectObject(pOldBitmap);
    dcMemSrc.RestoreDC(saved);
    m_pBitmapDesc->Validate();      // signal the bitmap is OK to use 
    MetafileCleanup(); 
    return TRUE;
} 

void CGoMetaFile::ClearBitmapCache(int width, int height)
{
    if (m_pBitmapDesc == NULL) return;
    
    // width and height are from the previous rectangle in Logical (LP) units

    // tell the application object that we are done with our reference to the bitmap

    // ask the application to allocate a bitmap cache descriptor for this metafile 
    CClientApp* theApp = (CClientApp*) AfxGetApp(); 
    CString sMetaFileName = MetaFileName();
    
    CString sName;
    sName.Format(_T("%d %d %s"), width, height, sMetaFileName); 

    theApp->DeallocBitmapDesc (sName);
    m_pBitmapDesc = NULL;
}


/////////////////////////////////////////////////////////////////////////////
void CGoMetaFile::Serialize(CArchive& ar)
{   
    CGoObject::Serialize(ar);
    if (ar.IsStoring())
    {
        ar << MetaFileName();
        ARC_BOOL(m_bMaintainAspect);
    }
    else
    {
        CString sMetaFileName;
        ar >> sMetaFileName;
        DEARC_BOOL(m_bMaintainAspect);
       SetMetaFileName(sMetaFileName);
    }
}



/////////////////////////////////////////////////////////////////////////////
float CGoMetaFile::GetAspectRatio(const CString& lpFileName)
{
    int        wBytesRead;
    DWORD      dwIsAldus;

    float fAspectRatio = 1.0F;

    // try to open the file.  It's existence has already been
    // checked by OpenFileDialog 
    CFile file;

    // if opened successfully
    if (file.Open(lpFileName, CFile::modeRead))  
    {
        //
        // read the first dword of the file to see if it is a placeable wmf 
        //
        wBytesRead = file.Read((void*)&dwIsAldus, sizeof(dwIsAldus));

        if (wBytesRead < sizeof(dwIsAldus))
        {
            TRACE0("GoMeta::GetAspectRatio, Unable to read file\n");
            return (fAspectRatio);
        }
        //
        // if this is a placeable wmf 
        //
        if (dwIsAldus == ALDUSKEY)  
        {
            //
            //seek to beginning of file and read Aldus header 
            //
            file.Seek(0, CFile::begin);
            //
            //read the placeable header 
            //
            wBytesRead = file.Read((void*)&aldusMFHeader, sizeof(ALDUSMFHEADER));
            //
            //if there is an error, return 
            //
            if(wBytesRead < sizeof(ALDUSMFHEADER) )
            {
                TRACE0("GoMeta::GetAspectRatio, Unable to read file header\n");
                return (fAspectRatio);
            }

            int div = aldusMFHeader.bbox.right - aldusMFHeader.bbox.left;
            if (div != 0)    // don't divide by zero, leave aspect at 1.0
            {
                fAspectRatio = 
                    float(fabs (double(div)
                       / double(aldusMFHeader.bbox.top - aldusMFHeader.bbox.bottom)));
            }
        }
    }
    return fAspectRatio;
}

#ifdef VERYLARGE
// ==========================================================================
/*

  FUNCTION   : ReadEnhMetaFile

  PARAMETERS : LPTSTR  szFileName  -  Filename for the metafile to open
			   HWND    hWndParent  -  The parent window

  PURPOSE    : Read a metafile as an enhanced metafile

  RETURNS    : HENHMETAFILE - the handle of the new enhanced metafile

  COMMENTS   : This function will read either an enhanced metafile, or a
               regular 16bit windows metafile, or an Aldus Placeable metafile
			   and convert it into an enhanced metafile.
			   This function first tries to load the metafile as an enhanced
			   metafile. If that fails, it tries to load it as a 16bit windows
			   metafile. If that fails, it tries to load it as a 16bit Aldus
			   Placeable metafile. If all fail, NULL is returned.
  
  HISTORY    : 1/10/96 - Created

*/
HENHMETAFILE CGoMetaFile::ReadEnhMetaFile(const CString& sFileName)
{
	HENHMETAFILE	hTemp;
	HMETAFILE		hOld;
	DWORD			dwSize;
	METAFILEPICT	mp;
	LPBYTE			pBits;
	HDC				hDC;
	HANDLE			hFile;

	// First try to read it as an enhanced metafile
	// If it works, simply return the handle
	if( (hTemp = ::GetEnhMetaFile( sFileName )) != NULL )
		return hTemp;
	// It was apparently not an enhanced metafile, so try 16bit windows metafile
	if( (hOld = ::GetMetaFile( sFileName )) != NULL )
	{
		// Ok, it is a 16bit windows metafile
		// How big are the bits?
		if( (dwSize = ::GetMetaFileBitsEx( hOld, 0, NULL )) == 0 )
		{
			DeleteMetaFile( hOld );
			TRACE0(_T("Failed to Get MetaFile Bits Size -- Error Reading MetaFile\n"));
			return NULL;
		}
		// Allocate that much memory
		if( (pBits = (LPBYTE)malloc( dwSize )) == NULL )
		{
			::DeleteMetaFile( hOld );
			TRACE0(_T("Failed to Allocate Memory for Metafile Bits -- Error Reading MetaFile\n"));
			return NULL;
		}
		// Get the metafile bits
		if( ::GetMetaFileBitsEx( hOld, dwSize, pBits ) == 0 )
		{
			free( pBits );
			::DeleteMetaFile( hOld );
			TRACE0(_T("Failed to Get MetaFile Bits -- Error Reading MetaFile\n"));
			return NULL;
		}
		// Fill out a METAFILEPICT structure
		mp.mm = MM_ANISOTROPIC;
		mp.xExt = 1000;
		mp.yExt = 1000;
		mp.hMF = NULL;
		// Get a reference DC
		hDC = ::GetDC( NULL );
		// Make an enhanced metafile from the windows metafile
		hTemp = ::SetWinMetaFileBits( dwSize, pBits, hDC, &mp );
		// Clean up
		::ReleaseDC( NULL, hDC );
		::DeleteMetaFile( hOld );
		free( pBits );
		if( hTemp == NULL )
			TRACE0(_T("Failed to Create MetaFile from Bits -- Error Reading MetaFile\n"));
		return hTemp;
	}
	// If we got here, the file of interest is neither an enhanced metafile nor a
	// 16bit windows metafile. Let's assume it's a placeable metafile and move on.
	// First, open the file for reading
	hFile = CreateFile( sFileName, GENERIC_READ, 0, NULL, OPEN_EXISTING, FILE_ATTRIBUTE_NORMAL, NULL );
	if( hFile == INVALID_HANDLE_VALUE )
	{
		TRACE1(_T("Error Opening File: %s\n", sFileName));
		return NULL;
	}
	// How big is the file?
	dwSize = GetFileSize( hFile, NULL );
	// Allocate enough memory to hold it
	pBits = (LPBYTE)malloc( dwSize );
	// Read it in
	ReadFile( hFile, pBits, dwSize, &dwSize, NULL );
	// Close the file
	CloseHandle( hFile );
	// Is it a placeable metafile? (check the key)
	if( ((LPPAPMHEADER)pBits)->dwKey != 0x9ac6cdd7l )
	{
		// Not a metafile that we know how to recognise - bail out
		free( pBits );
		TRACE1(_T("Not a Valid Metafile: %s\n", sFileName));
		return NULL;
	}
	// Ok, its a placeable metafile
	// Fill out a METAFILEPICT structure
	mp.mm = MM_ANISOTROPIC;
	mp.xExt = ((LPPAPMHEADER)pBits)->bbox.Right - ((LPPAPMHEADER)pBits)->bbox.Left;
	mp.xExt = ( mp.xExt * 2540l ) / (DWORD)(((LPPAPMHEADER)pBits)->wInch);
	mp.yExt = ((LPPAPMHEADER)pBits)->bbox.Bottom - ((LPPAPMHEADER)pBits)->bbox.Top;
	mp.yExt = ( mp.yExt * 2540l ) / (DWORD)(((LPPAPMHEADER)pBits)->wInch);
	mp.hMF = NULL;
	// Get a reference DC
	hDC = ::GetDC( NULL );
	// Create an enhanced metafile from the bits
	hTemp = ::SetWinMetaFileBits( dwSize, &(pBits[sizeof(PAPMHEADER)]), hDC, &mp );
	// Clean up
	::ReleaseDC( NULL, hDC );
	free( pBits );
	if( hTemp == NULL )
		TRACE0(_T("Failed to Create MetaFile from Bits -- Error Reading MetaFile\n"));
	return hTemp;
}
// End ReadEnhMetaFile
// ==========================================================================

#endif // VERYLARGE

/***********************************************************************

  FUNCTION   : PlayMetaFileToDest

  PARAMETERS : HWND hWnd

  PURPOSE    : begin the enumeration of the metafile to the user selected
               destination.  Perform the housekeeping needs appropriate
               to that destination.

  CALLS      : WINDOWS
                 GetClientRect
                 InvalidateRect
                 GetDC
                 SetMapMode
                 OpenFileDialog
                 CreateMetaFile
                 DeleteMetaFile
                 CloseMetaFile

               APP
                 SetPlaceableExts
                 GetMetaFileAndEnum

  MESSAGES   : none

  RETURNS    : int

  COMMENTS   :

  HISTORY    : 1/16/91 - created - drc

************************************************************************/

BOOL PlayMetaFileToDest(HDC hDC, const CString& OpenName, CRect rect, BOOL bPrinting)  // 16-32
{
      
  /* if the file opened contained a valid metafile */
  if (bValidFile) {

    /* placeable metafile */
    if (bAldusMeta) {
        SetPlaceableExts(hDC, aldusMFHeader, rect);
    }   
    else
    {   
        // use mfHeader instead of aldusheader
        // set the windows origin to correspond to the bounding box origin
        //   contained in the placeable header 
        //SetWindowOrgEx(hDC, ahdr.bbox.left, ahdr.bbox.top, NULL);
    
        // set the window extents based on the abs value of the bbox coords
       // SetWindowExtEx(hDC,abs(ahdr.bbox.left) + abs(ahdr.bbox.right),
          //             abs(ahdr.bbox.top) + abs(ahdr.bbox.bottom), NULL);
        
        // non-placeable metafile. do the best we can.
        SetViewportOrgEx(hDC, rect.left, rect.top, NULL);
        SetViewportExtEx(hDC, rect.right-rect.left, rect.bottom-rect.top, NULL);
    
    }

    /* "traditional" windows metafile */
//   if (!bMetaInRam)
//      SetMapMode(hDC, MM_TEXT);
    //ASSERT(bMetaInRam);     // the above is obsolete, I believe.

    /* begin the enumeration of the metafile */
    GetMetaFileAndEnum(hDC, OpenName, bPrinting);

    /* success */
    return (TRUE);
  }
  else
    /* not a valid metafile */
    return (FALSE);
}

 
/***********************************************************************

  FUNCTION   : GetMetaFileAndEnum

  PARAMETERS : HDC hDC

  PURPOSE    : load the metafile if it has not already been loaded and
               begin enumerating it

  CALLS      : WINDOWS
                 GetMetaFile
                 MakeProcInstance
                 EnumMetaFile
                 FreeProcInstance
                 DeleteMetaFile

  MESSAGES   : none

  RETURNS    : void

  COMMENTS   :

  HISTORY    : 1/16/91 - created - drc

************************************************************************/

void GetMetaFileAndEnum(HDC hDC, const CString& OpenName, BOOL bPrinting)    // 16-32
{

#ifdef _WIN32
    if (bEnhMeta && hemf)
    {
         //
         //enumerate the EMF.  this is a bit odd simply because PlayEnhMetaFile
         //really obviates the need for doing this (this cannot be said for WMFs). 
         //this app does it simply because it may be stepping the metafile records.  
         //Most apps are generally not concerned about doing this.
         //
         //** hDC below was changed to NULL during VERYLARGE work...change not kept here
         EnumEnhMetaFile(hDC, hemf, (ENHMFENUMPROC)EnhMetaFileEnumProc, NULL, NULL);    //** 2nd NULL was &rc
    }
    else 
#endif // _WIN32    
    //
    // if there is a valid handle to a metafile begin enumerating it 
    //
    if (hMF) 
    {  
        EnumMetaFile(hDC, hMF, (MFENUMPROC)MetaEnumProc, (LPARAM) bPrinting);
        /* if this metafile was loaded using GetMetaFile delete it as we
           are done with it now */
        if (!bMetaInRam) {
          DeleteMetaFile(hMF);
        }
    }
}

/***********************************************************************

  FUNCTION   : MetaEnumProc

  PARAMETERS : HDC           hDC
               LPHANDLETABLE lpHTable
               LPMETARECORD  lpMFR
               int           nObj
               BYTE FAR *    lpClientData


  PURPOSE    : callback for EnumMetaFile.  Handles the stepping of
               each metafile record.

  CALLS      : WINDOWS
                 GlobalAlloc
                 GlobalUnlock
                 GlobalFree
                 MakeProcInstance
                 DialogBox
                 FreeProcInstance
                 lstrcat
                 SendDlgItemMessage
                 PlayMetaFileRecord


  MESSAGES   : none

  RETURNS    : int

  COMMENTS   : ENUMMFSTEP is used whenever records are to be played,
               regardless of whether you are playing records from the
               list, stepping all, or stepping a range.

               ENUMMFLIST is used when you need to add strings to a listbox
               that describe the type of reocrd.

  HISTORY    : 1/16/91 - created - drc

************************************************************************/

int CALLBACK MetaEnumProc(HDC hDC, LPHANDLETABLE lpHTable,
    LPMETARECORD lpMFR, int nObj, LPARAM lpClientData)     // 16-32 for WMF
{

    //  lpClientData is a boolean flag for "isPrinting"
    BOOL bPrinting = (BOOL)(WORD)lpClientData;
 
    CClientApp* theApp = (CClientApp*) AfxGetApp();
    
    BOOL bPlay = TRUE;
    if (!bPrinting) {   // don't do anything special if printing???
    switch (lpMFR->rdFunction)  {
    
    case META_ESCAPE:       // escape is for printers only
        if (!bPrinting) bPlay = FALSE;
        break;  

    case META_CREATEPALETTE: 
        bPlay = TRUE;           // must be played to create a record in the HandleTable
        break;
    
    case META_REALIZEPALETTE:
        bPlay = FALSE;          // ignore the palette that is created...
        break;      

    case META_SELECTPALETTE:
        // force the palette selection into the background
        // (work-around for Windows bug, see "Palette Awareness" MSDN CD 
        //  article by Ron Gery, dated Apr 15, 92
        // this change made post-rev 6.6
        //::SelectPalette(hDC, (HPALETTE)lpHTable->objectHandle[(lpMFR->rdParm[0])], TRUE);
        bPlay = FALSE;
        break;
    
    case META_CREATEBRUSHINDIRECT:
        {
        LOGBRUSH16* pLB = (LOGBRUSH16*)&lpMFR->rdParm[0];
        pLB->lbColor = theApp->GetPaletteIndex(pLB->lbColor);       
        break;
        }
         
    case META_CREATEPENINDIRECT:
        {
        LOGPEN16* pLP = (LOGPEN16*)&lpMFR->rdParm[0];
        pLP->lopnColor = theApp->GetPaletteIndex(pLP->lopnColor);       
        break;
        }
    
    case META_SETTEXTCOLOR: 
    case META_SETBKCOLOR:
        {
        COLORREF color = (COLORREF)lpMFR->rdParm[0];  //** bug here?  Why don't I call GetPaletteIndex?
        break;
        }

    case META_RECTANGLE:
        {
        int bottom = (short)lpMFR->rdParm[0];
        int right =  (short)lpMFR->rdParm[1];
        int top =    (short)lpMFR->rdParm[2];
        int left =   (short)lpMFR->rdParm[3];
        if ((aldusMFHeader.bbox.left >= left) && (aldusMFHeader.bbox.top >= top) && 
            (aldusMFHeader.bbox.right <= right) && (aldusMFHeader.bbox.bottom <= bottom))
            {
                bPlay = FALSE;  // this is the background rectangle, ignore it.
            }
        break;
        }
         
    default:
        // default is to play record
        break;
   
   }  // end switch
   }
   if (bPlay) PlayMetaFileRecord(hDC, lpHTable, lpMFR, (WORD)nObj);
   /* if we made it this far then continue the enumeration */
   return(1);

}
 
/***********************************************************************

  FUNCTION   : ProcessFile

  PARAMETERS : HWND  hWnd
               LPSTR lpFileName

  PURPOSE    : open the metafile, determine if it contains a valid
               metafile, decide what type of metafile it is (wmf,
               clipboard, or placeable) and take care of some menu
               housekeeping tasks.

  CALLS      :
  
  MESSAGES   : none

  RETURNS    : BOOL

  COMMENTS   :

  HISTORY    : 1/16/91 - created - drc

************************************************************************/

BOOL ProcessFile(const CString& lpFileName)  // 16-32
{
    CString strFileName(lpFileName);

    // Upcase the file name
    strFileName.MakeUpper();
    //
    //if the file is a Windows metafile or a Windows or placeable metafile
    //as per the normal naming conventions 
    //
    if (strFileName.Find(_T(".WMF")) >= 0) 
        return ProcessWMF(lpFileName);
    //
    //if the file is an enhanced metafile 
    // 
    #ifdef _WIN32  
    if (strFileName.Find(_T(".EMF")) >= 0) 
        return ProcessEMF(lpFileName);
    #endif // _WIN32

    // something went wrong, one of the ifs above should have matched
    TRACE0("CGoMetafile::ProcessFile, did not recognize file extension\n");
    return FALSE;
}

/*********************************************************************** 

//
// deallocate any storage allocated to process the metafile
//

***********************************************************************/

void MetafileCleanup()
{
    bEnhMeta = FALSE;

    if (lpMFBits)
    {
        GlobalFreePtr(lpMFBits);    
        lpMFBits = NULL;
        hMF = NULL;
#ifdef _WIN32    
        hemf = NULL;
#endif
    }

#ifdef _WIN32    
    //
    //if the memory for the emf header, desc string and palette
    //is still around then nuke it
    //
    if (EmfPtr.lpEMFHdr)
        GlobalFreePtr(EmfPtr.lpEMFHdr);
    if (EmfPtr.lpDescStr)
        GlobalFreePtr(EmfPtr.lpDescStr);
    //  if (EmfPtr.lpPal)
    //    GlobalFreePtr(EmfPtr.lpPal);    //GO ignores palette
    //
#endif // _WIN32    

}
/***********************************************************************

  FUNCTION   : ProcessWMF

  PARAMETERS : HWND  hWnd
               LPSTR lpFileName

  PURPOSE    : open the metafile and determine if it is a Windows metafile or
               placeable metafile.  Then take care of some menu housekeeping 
               tasks.

  CALLS      : 

  MESSAGES   : none

  RETURNS    : BOOL

  COMMENTS   :

  HISTORY    : 6/23/93 - created - drc

************************************************************************/

BOOL ProcessWMF(const CString& lpFileName)   // 16-32
{
    int        wBytesRead;
    DWORD      dwIsAldus;

    // try to open the file.  It's existence has already been
    // checked by OpenFileDialog 
    CFile file;

    // if opened successfully
    if (file.Open(lpFileName, CFile::modeRead))  
    {
      //
      // read the first dword of the file to see if it is a placeable wmf 
      //
      wBytesRead = file.Read((void*)&dwIsAldus, sizeof(dwIsAldus));

      if (wBytesRead < sizeof(dwIsAldus))
      {
        TRACE0("GoMeta::ProcessWMF, Unable to read file\n");
        return (FALSE);

      }
      //
      // if this is windows metafile, not a placeable wmf 
      //
      if (dwIsAldus != ALDUSKEY)  
      {
        //  if (!bMetaInRam)
        hMF = GetMetaFile(lpFileName);
        //
        //seek to the beginning of the file 
        //
        file.Seek(0, CFile::begin);
        //
        //read the wmf header 
        //
        wBytesRead = file.Read((void*)&mfHeader, sizeof(METAHEADER));
        //
        //if read failed 
        //
        if (wBytesRead < sizeof(dwIsAldus))  
        {
          TRACE0("GoMeta::ProcessWMF, Unable to read metafile header\n");
          return (FALSE);
        }
      }
      //
      //this is a placeable metafile 
      //
      else  
      {
        //
        //convert the placeable format into something that can
        //be used with GDI metafile functions 
        //
        RenderPlaceableMeta(file);
      }
      //
      //at this point we have a metafile header regardless of whether
      //the metafile was a windows metafile or a placeable metafile
      //so check to see if it is valid.  There is really no good
      //way to do this so just make sure that the mtType is either
      //1 or 2 (memory or disk file) 
      //
      if ( (mfHeader.mtType != 1) && (mfHeader.mtType != 2) )  
      {
        //
        //set the program flags appropriately 
        //
        bValidFile = FALSE;
        //
        //let the user know that this is an invalid metafile 
        //
        TRACE0("GoMeta::ProcessWMF, this file is not a valid metafile\n");
      }
      //
      //this is a valid metafile...at least based on the above criteria 
      //
      else  
      {
        //
        //set global flags appropriately 
        //
        bValidFile = TRUE;

        if (dwIsAldus != ALDUSKEY)  
        {
          bAldusMeta = FALSE;
          bMetaInRam = TRUE;
        }
        else  
        {
          bAldusMeta = TRUE;
          bMetaInRam = TRUE;
        }
      }
      return (TRUE);

    } //if fh != -1
    else
    {
        TRACE1("GoMeta::ProcessWMF, unable to open metafile %s\n",lpFileName);
        return (FALSE);
    }  
}


/***********************************************************************

  FUNCTION   : SetPlaceableExts

  PARAMETERS : HDC           hDC
               ALDUSMFHEADER ahdr
               int           nDest

  PURPOSE    : set the origins and extents on the DC to correspond with
               the origins and extents specified within the placeable
               metafile header

  CALLS      : WINDOWS
                 GetClientRect
                 SetMapMode
                 SetWindowOrg
                 SetWindowExt
                 SetViewportOrg
                 SetViewportExt

               C runtime
                 labs

  MESSAGES   : none

  RETURNS    : void

  COMMENTS   :

  HISTORY    : 1/16/91 - created - drc

************************************************************************/

void SetPlaceableExts(HDC hDC, ALDUSMFHEADER ahdr, CRect rect)  // 16-32
{
    SetMapMode(hDC, MM_ANISOTROPIC);

    // set the windows origin to correspond to the bounding box origin
    //   contained in the placeable header 
    SetWindowOrgEx(hDC, ahdr.bbox.left, ahdr.bbox.top, NULL);

    // set the window extents based on the abs value of the bbox coords
    SetWindowExtEx(hDC,abs(ahdr.bbox.left) + abs(ahdr.bbox.right),
                   abs(ahdr.bbox.top) + abs(ahdr.bbox.bottom), NULL);

    // place the metafile in the desired location

    // rect is the device coordinates locating the metafile.  Note that the
    // double buffering code can make rect look really strange here.

    SetViewportOrgEx(hDC, rect.left, rect.top, NULL);
    SetViewportExtEx(hDC, rect.right-rect.left, rect.bottom-rect.top, NULL);
}



/***********************************************************************

  FUNCTION   : RenderPlaceableMeta

  PARAMETERS : int fh - filehandle to the placeable metafile

  PURPOSE    : read the metafile bits, metafile header and placeable
               metafile header of a placeable metafile.

  CALLS      : WINDOWS
                 GlobalAlloc
                 GlobalLock
                 Global
                 DeleteMetaFile
                 SetMetaFileBits
                 _llseek
                 _lread
                 _lclose


  MESSAGES   : none

  RETURNS    : BOOL

  COMMENTS   :

  HISTORY    : 1/16/91 - created - drc
               7/1/93 - modified for win32 - denniscr

************************************************************************/

BOOL RenderPlaceableMeta(CFile& file)   // 16-32
{
  int      wBytesRead;
  long     lBytesRead;
  //
  //if there is currently a metafile loaded, get rid of it 
  //
  if (bMetaInRam && hMF && !bEnhMeta)
    DeleteMetaFile(hMF);
  //
  //seek to beginning of file and read aldus header 
  //
  file.Seek(0, CFile::begin);
  //
  //read the placeable header 
  //
  wBytesRead = file.Read((void*)&aldusMFHeader, sizeof(ALDUSMFHEADER));
  //
  //if there is an error, return 
  //
  if (wBytesRead < sizeof(ALDUSMFHEADER) )  {
        TRACE0("CGoMetafile::RenderPlaceableMeta, Unable to read placeable header\n");
        return(FALSE);
  }
  //
  //return to read metafile header 
  //
  file.Seek(sizeof(aldusMFHeader), CFile::begin);
  //
  //read the metafile header 
  //
  wBytesRead = file.Read((void*)&mfHeader, sizeof(METAHEADER));
  //
  //if there is an error return 
  //
  if(wBytesRead < sizeof(METAHEADER) )  {
        TRACE0("CGoMetafile::RenderPlaceableMeta, Unable to read metafile header\n");
        return(FALSE);
  }
  //
  //allocate memory for the metafile bits 
  //
  if (!(lpMFBits = (char*)GlobalAllocPtr(GHND, (mfHeader.mtSize * 2L)))) 
  {
        TRACE0("CGoMetafile::RenderPlaceableMeta, Unable to allocate memory for metafile\n");
        return(FALSE);
  }
  //
  //seek to the metafile bits 
  //
  file.Seek(sizeof(aldusMFHeader), CFile::begin);
  //
  //read metafile bits 
  //
  lBytesRead = file.Read(lpMFBits, (WORD)(mfHeader.mtSize * 2));
  //
  //if there was an error 
  //
  if( lBytesRead == -1 )  
  {
    TRACE0("CGoMetafile::RenderPlaceableMeta, Unable to read metafile bits\n");
    GlobalFreePtr(lpMFBits);
    return(FALSE);
  }
  //
  //set the metafile bits to the memory that we allocated 
  //

#ifdef _WIN32
    DWORD dwSize = GlobalSizePtr(lpMFBits);
    if (!(hMF = SetMetaFileBitsEx(dwSize, (BYTE*)lpMFBits)))
        return(FALSE);
#else
    if (!(hMF = SetMetaFileBits(GlobalPtrHandle(lpMFBits))))
        return(FALSE);
#endif

  return(TRUE);
}

////////////////////////////////////////////////////////////////////////
//                  WIN32 only below this line
////////////////////////////////////////////////////////////////////////

#ifdef _WIN32

/***********************************************************************

  FUNCTION   : EnhMetaFileEnumProc

  PARAMETERS : HDC           hDC
               LPHANDLETABLE lpHTable
               LPMETARECORD  lpMFR
               int           nObj
               LPARAM        lpData


  PURPOSE    : callback for EnumEnhMetaFile.  
  
  CALLS      : EnumMFIndirect()

  MESSAGES   : none

  RETURNS    : int

  COMMENTS   : 
  
  HISTORY    : created 6/30/93 - denniscr

************************************************************************/
int CALLBACK EnhMetaFileEnumProc(HDC hDC, LPHANDLETABLE lpHTable, 
                                 LPENHMETARECORD lpEMFR, int nObj, LPARAM lpData)   // 32
{
  return EnumMFIndirect(hDC, lpHTable, NULL, lpEMFR, nObj, lpData);
}

/***********************************************************************

  FUNCTION   : EnumMFIndirect

  PARAMETERS : HDC             hDC
               LPHANDLETABLE   lpHTable
               LPMETARECORD    lpMFR
               LPENHMETARECORD lpEMFR
               int             nObj
               LPARAM          lpData


  PURPOSE    : called by EnumMetaFile and EnumEnhMetaFile.  Handles the stepping of
               each metafile record.

  MESSAGES   : none

  RETURNS    : int

  COMMENTS   : ENUMMFSTEP is used whenever records are to be played,
               regardless of whether you are playing records from the
               list, stepping all, or stepping a range.

               ENUMMFLIST is used when you need to add strings to a listbox
               that describe the type of reocrd.

  HISTORY    : created 7/1/93 - denniscr

************************************************************************/

int EnumMFIndirect(HDC hDC, LPHANDLETABLE lpHTable, 
                            LPMETARECORD lpMFR, 
                            LPENHMETARECORD lpEMFR, 
                            int nObj, LPARAM lpClientData)  // 32
{
    //  lpClientData is a boolean flag for "isPrinting"
    BOOL bPrinting = (BOOL)(WORD)lpClientData;
 
    CClientApp* theApp = (CClientApp*) AfxGetApp();
    
    BOOL bPlay = TRUE;    
    switch (lpMFR->rdFunction)  {
    
    case META_ESCAPE:       // escape is for printers only
        if (!bPrinting) bPlay = FALSE;
        break;  

    case META_CREATEPALETTE: 
        bPlay = TRUE;           // must be played to create a record in the HandleTable
        break;
    
    case META_REALIZEPALETTE:
        bPlay = FALSE;          // ignore the palette that is created...
        break;      

    case META_SELECTPALETTE:
        // force the palette selection into the background
        // (work-around for Windows bug, see "Palette Awareness" MSDN CD 
        //  article by Ron Gery, dated Apr 15, 92
        // this change made post-rev 6.6
        //::SelectPalette(hDC, (HPALETTE)lpHTable->objectHandle[(lpMFR->rdParm[0])], TRUE);
        bPlay = FALSE;
        break;
    
    case META_CREATEBRUSHINDIRECT:
        {
        LOGBRUSH* pLB = (LOGBRUSH*)&lpMFR->rdParm[0];
        pLB->lbColor = theApp->GetPaletteIndex(pLB->lbColor);       
        break;
        }
         
    case META_CREATEPENINDIRECT:
        {
        LOGPEN* pLP = (LOGPEN*)&lpMFR->rdParm[0];
        pLP->lopnColor = theApp->GetPaletteIndex(pLP->lopnColor);       
        break;
        }
    
    case META_SETTEXTCOLOR: 
    case META_SETBKCOLOR:
        {
        COLORREF color = (COLORREF)lpMFR->rdParm[0];  //** bug here?  Why don't I call GetPaletteIndex?
        break;
        }
        
    default:
        // default is to play record
        break;
   
    }  // end switch


    if (bPlay)
     if (bEnhMeta)
       return PlayEnhMetaFileRecord(hDC, lpHTable, lpEMFR, (UINT)nObj);
     else
       return PlayMetaFileRecord(hDC, lpHTable, lpMFR, (UINT)nObj);

    // some error
    TRACE0("CGoMetafile::EnumMFIndirect, did not play record\n");
    return FALSE;
}

/***********************************************************************

  FUNCTION   : ProcessEMF

  PARAMETERS : HWND  hWnd
               LPSTR lpFileName

  PURPOSE    : open the metafile contained in the clipboard file and 
               take care of some menu housekeeping tasks.

  CALLS      : 

  MESSAGES   : none

  RETURNS    : BOOL

  COMMENTS   :

  HISTORY    : 6/23/93 - created - drc

************************************************************************/

BOOL ProcessEMF(const CString& lpFileName)  // 32
{

    TRACE0("CGoMetafile::ProcessEMF, Enhanced metafiles have not been tested\n");
    bEnhMeta = FALSE;
    //
    //if emf was successfully opened
    //
    if (!hemf)
      hemf = GetEnhMetaFile(lpFileName);

    if (hemf)
    {
      GetEMFCoolStuff();
      //
      //set the program flags appropriately 
      //
      bValidFile = TRUE;
      bEnhMeta = TRUE;
      bMetaInRam = FALSE;
      bAldusMeta = FALSE;

    }
//    DeleteEnhMetaFile(hemf);
    else
    {
      bEnhMeta = FALSE;
      bValidFile = FALSE;
      //
      //let the user know 
      //
      TRACE0("GoMeta::ProcessEMF, This EMF file doesn't contain a valid metafile\n");
    }

    return TRUE;
}

/***********************************************************************

  FUNCTION   : GetEMFCoolStuff

  PARAMETERS : 

  PURPOSE    :  
  
  CALLS      : 

  MESSAGES   : 

  RETURNS    : 

  COMMENTS   : 
  
  HISTORY    : created 7/8/93 - denniscr

************************************************************************/

BOOL GetEMFCoolStuff()    // 32
{
    //
    //init these ptrs
    //
    EmfPtr.lpEMFHdr  = NULL;
    EmfPtr.lpDescStr = NULL;
    EmfPtr.lpPal     = NULL;

    if (hemf)
    {
      //
      //obtain the sizes of the emf header, description string and palette
      //
      UINT uiHdrSize = GetEnhMetaFileHeader(hemf, 0, NULL);
      UINT uiDescStrSize = GetEnhMetaFileDescription(hemf, 0, NULL);
      UINT uiPalEntries = GetEnhMetaFilePaletteEntries(hemf, 0, NULL);
      //
      //if these are lengths > 0 then allocate memory to store them
      //
      if (uiHdrSize)
        EmfPtr.lpEMFHdr = (LPENHMETAHEADER)GlobalAllocPtr(GHND, uiHdrSize);
      if (uiDescStrSize)
        EmfPtr.lpDescStr = (LPTSTR)GlobalAllocPtr(GHND, uiDescStrSize);
      if (uiPalEntries)
        EmfPtr.lpPal = (LPPALETTEENTRY)GlobalAllocPtr(GHND, uiPalEntries * sizeof(PALETTEENTRY));
      //
      //so far the emf seems to be valid so continue
      //
      if (uiHdrSize)
      {
        //
        //get the actual emf header and description string
        //
        if (!GetEnhMetaFileHeader(hemf, uiHdrSize, EmfPtr.lpEMFHdr))
        {
          TRACE0("GoMeta::ProcessEMF, unable to read enhanced metafile header\n");
          bValidFile = FALSE;
          return (FALSE);
        }
        else
        {
          //
          //get the description string if it exists
          //
          if (uiDescStrSize)
            GetEnhMetaFileDescription(hemf, uiDescStrSize, EmfPtr.lpDescStr);
          //
          //get the palette if it exists
          //
          if (uiPalEntries)
          {
            GetEnhMetaFilePaletteEntries(hemf, uiPalEntries, EmfPtr.lpPal);
            EmfPtr.palNumEntries = (WORD)uiPalEntries;
          }
        }
      }
   }
   return (TRUE);
}

#endif  // _WIN32
