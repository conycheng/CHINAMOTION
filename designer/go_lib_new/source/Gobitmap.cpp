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

// gobitmap.cpp : implementation of the CGoBitmap class
//   
 
#include "gostdafx.h"
#include "go.h"       
#include "goimpl.h"       
#include "goapp.h"
#include "gocliapp.h"
#include <afxwin.h>
#include "gobitmap.h"
#include "GoCDib.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGoBitmap

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoBitmap, CGoObject, VERSIONABLE_SCHEMA|4)

/////////////////////////////////////////////////////////////////////////////
CGoBitmap::CGoBitmap()
{
    // this empty constructor should be used by serialization only
    Init();
}

/////////////////////////////////////////////////////////////////////////////
CGoBitmap::CGoBitmap(CPoint location, CSize size) : CGoObject (location, size)
{
    Init();
}

/////////////////////////////////////////////////////////////////////////////
void CGoBitmap::Init()
{
    m_sFileName = _T("");
    m_pDib = NULL;
    m_bScale = TRUE;
    m_sResourceName = _T("");
    m_nBitmapWidth = 0;
    m_nBitmapHeight = 0;
    m_bBitmapLoaded = FALSE;
    m_colorTransparent = -1;
	m_pIPictureDisp = NULL;
}

/////////////////////////////////////////////////////////////////////////////
CGoBitmap::~CGoBitmap() 
{
	if (m_pIPictureDisp != NULL) {
		int nRefCount = m_pIPictureDisp->Release();
	}
    delete m_pDib;
}
                                                 
/////////////////////////////////////////////////////////////////////////////
CGoObject* CGoBitmap::Copy() const
{   
    CGoObject* pObject = CGoObject::Copy();       // call the base class to create the object
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGoBitmap)));                  
    CGoBitmap* pNewBM =(CGoBitmap*) pObject;

    pNewBM->m_pDib = NULL;
    if (m_sResourceName == _T("")) {
        // This is a file based bitmap
        pNewBM->OpenDib(FileName());
        pNewBM->m_colorTransparent = m_colorTransparent;
    }
    else
    {
        // this is a resource bitmap
        pNewBM->m_sResourceName = m_sResourceName;
        pNewBM->m_nBitmapWidth =  m_nBitmapWidth;
        pNewBM->m_nBitmapHeight = m_nBitmapHeight;
    }

    return pObject;
}

/////////////////////////////////////////////////////////////////////////////
CDib*   CGoBitmap::Dib() 
{
    if (m_pDib == NULL) {
        m_pDib = new CDib();
    }
    return m_pDib;
}

/////////////////////////////////////////////////////////////////////////////
CString CGoBitmap::FileName() const
{
    return m_sFileName;
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoBitmap::SetFileName(const CString& sNewFileName)
{
    BOOL status = TRUE;
    if (m_sFileName != sNewFileName)
    {
        status = OpenDib(sNewFileName);  // actually sets the name into m_sFileName
        Measure();
        SetUpdateNeeded(TRUE);
    }
    return status;
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoBitmap::OpenDib(const CString& sNewFileName)
{
    // a way to set the name without the measure happening.
    m_sFileName = sNewFileName;
    CFile File;
    if (!File.Open(m_sFileName, CFile::modeRead | CFile::shareDenyNone)) return FALSE;
    return Dib()->Read(&File);    // file must be open.
}

/////////////////////////////////////////////////////////////////////////////
void CGoBitmap::Measure()
{
    // The same as measure, but called when we have no DC

    // use the application's main window to create a DC
    // Then, we can measure the text.
    
    CClientDC dc(AfxGetApp()->m_pMainWnd);
    CClientApp* theapp = (CClientApp*) AfxGetApp();
    theapp->OnPrepareDC(&dc, NULL, 100);
    Measure(&dc);
}

/////////////////////////////////////////////////////////////////////////////
void CGoBitmap::Measure(CDC* pDC)
{
    // will compute width and height in logical coordinates, given the pixel sizes of the bitmap

    CPoint size(Dib()->GetSize());
    pDC->DPtoLP(&size);
    SetSize(size.x, abs(size.y));
}

/////////////////////////////////////////////////////////////////////////////

/* used in evaluation copies of GoControl.

long CGoBitmap::VerifyBitmap()
{
    // Determine a magic number identifying this bitmap by simply exclusive
    // ORing all the bytes together.  Used by XGo control to insure that
    // people can't steal control and simply edit the bitmap resources.
    long nMagicNumber = 0;
    if (m_sResourceName != _T("")) {
        if (!m_bBitmapLoaded) {
            if (!m_Bitmap.Load(AfxGetApp()->m_hInstance, m_sResourceName)) {
                 TRACE0("CGoBitmap::VerifyBitmap: Couldn't load the bitmap");
                 return 0;
            }
        }
        m_bBitmapLoaded = TRUE;

        BITMAP Bitmap;
        m_Bitmap.GetObject(sizeof(BITMAP), &Bitmap);
        long nNumBytes = Bitmap.bmHeight * Bitmap.bmWidthBytes;
        short* pByteArray = new short[nNumBytes];
        long bytes = m_Bitmap.GetBitmapBits(nNumBytes, pByteArray);
        for (int i=0; i<bytes; i++) {
            nMagicNumber = nMagicNumber ^ pByteArray[i];
        }
        delete pByteArray;
    }
    return nMagicNumber;
}

*/

/////////////////////////////////////////////////////////////////////////////
BOOL CGoBitmap::DrawObject(CDC* pDC)
{
    if (!CGoObject::IsVisible()) return TRUE;

    CWinApp* pApp = AfxGetApp();
	if (m_pIPictureDisp != NULL) {
	// We're dealing with an IPictureDisp defined image
		if (!m_bBitmapLoaded) {
			if (!m_Bitmap.Load(AfxGetApp()->m_hInstance, m_pIPictureDisp)) {
				AfxMessageBox(_T("CGoBitmap::DrawObject: Couldn't load the bitmap"));
				TRACE0("CGoBitmap::DrawObject: Couldn't load the bitmap\n");
				CRect Rect = GetBoundingRect();
				pDC->FillRect(Rect, CBrush::FromHandle((HBRUSH)GetStockObject(LTGRAY_BRUSH)));
				return TRUE;
			}
			m_bBitmapLoaded = TRUE;
        }
        CDC dcMem;
        if (!dcMem.CreateCompatibleDC(pDC)) {
            TRACE0("CGoBitmap::DrawObject: Couldn't CreateCompatibleDC\n");
            CRect Rect = GetBoundingRect();
            pDC->FillRect(Rect, CBrush::FromHandle((HBRUSH)GetStockObject(LTGRAY_BRUSH)));
            return TRUE;
        }
        if (!dcMem.SelectObject(&m_Bitmap)) {
            TRACE0("CGoBitmap::DrawObject: Couldn't SelectObject\n");
            CRect Rect = GetBoundingRect();
            pDC->FillRect(Rect, CBrush::FromHandle((HBRUSH)GetStockObject(LTGRAY_BRUSH)));
            return TRUE;
        }
        CSize size(GetSize());
        size.cy = -size.cy;
        BOOL bStatus = pDC->StretchBlt(GetTopLeft().x, GetTopLeft().y, size.cx, size.cy,
            &dcMem, 0, 0, m_nBitmapWidth, m_nBitmapHeight,
//            &dcMem, 0, 0, m_Bitmap.GetBitmapDimension().cx, m_Bitmap.GetBitmapDimension().cy,
            SRCCOPY);
        return TRUE;
	}
    if (m_sResourceName != _T("")) {
    // We're dealing with a linked in bitmap resource rather than a bitmap file
        if (!m_bBitmapLoaded) {
            if (!m_Bitmap.Load(AfxGetApp()->m_hInstance, m_sResourceName)) {
                TRACE0("CGoBitmap::DrawObject: Couldn't load the bitmap\n");
                CRect Rect = GetBoundingRect();
                pDC->FillRect(Rect, CBrush::FromHandle((HBRUSH)GetStockObject(LTGRAY_BRUSH)));
                return TRUE;
            }
            m_bBitmapLoaded = TRUE;
        }
        CDC dcMem;
        if (!dcMem.CreateCompatibleDC(pDC)) {
            TRACE0("CGoBitmap::DrawObject: Couldn't CreateCompatibleDC\n");
            CRect Rect = GetBoundingRect();
            pDC->FillRect(Rect, CBrush::FromHandle((HBRUSH)GetStockObject(LTGRAY_BRUSH)));
            return TRUE;
        }
        if (!dcMem.SelectObject(&m_Bitmap)) {
            TRACE0("CGoBitmap::DrawObject: Couldn't SelectObject\n");
            CRect Rect = GetBoundingRect();
            pDC->FillRect(Rect, CBrush::FromHandle((HBRUSH)GetStockObject(LTGRAY_BRUSH)));
            return TRUE;

//            CDib2 Dib;
//            Dib.Load(AfxGetApp()->m_hInstance, m_sResourceName);
//            CBitmap* pOldBitmap2 = dcMem.SelectObject(&Dib);
//            if (pOldBitmap2 != NULL)
//                pOldBitmap2->DeleteObject();
//            CSize size2(GetSize());
//            size2.cy = -size2.cy;
//            BOOL bStatus2 = pDC->StretchBlt(GetTopLeft().x, GetTopLeft().y, size2.cx, size2.cy,
//                &dcMem, 0, 0, m_nBitmapWidth, m_nBitmapHeight,
//                SRCCOPY);
//            return TRUE;


//            HBITMAP hBitmapMono = ColorDDBToMonoDDB((HBITMAP)m_Bitmap, 0, 0, NULL);
//            CBitmap* pOldBitmap = dcMem.SelectObject(CBitmap::FromHandle(hBitmapMono));
//            if (pOldBitmap != NULL)
//                pOldBitmap->DeleteObject();
//            CSize size(GetSize());
//            size.cy = -size.cy;
//            BOOL bStatus = pDC->StretchBlt(GetTopLeft().x, GetTopLeft().y, size.cx, size.cy,
//                &dcMem, 0, 0, m_nBitmapWidth, m_nBitmapHeight,
//                SRCCOPY);
//            return TRUE;
        }
        CSize size(GetSize());
        size.cy = -size.cy;
        BOOL bStatus = pDC->StretchBlt(GetTopLeft().x, GetTopLeft().y, size.cx, size.cy,
            &dcMem, 0, 0, m_nBitmapWidth, m_nBitmapHeight,
//            &dcMem, 0, 0, m_Bitmap.GetBitmapDimension().cx, m_Bitmap.GetBitmapDimension().cy,
            SRCCOPY);
        return TRUE;
    }

    // We're dealing with a bitmap file
    if (!m_bScale && !pDC->IsPrinting()) {
        Dib()->Display(pDC, GetTopLeft());
    }
    else if (m_colorTransparent == -1)    // if no transparent color
    {
        CSize size(GetSize());
        size.cy = -size.cy;
        Dib()->Stretch(pDC, GetTopLeft(), size);
    }
    else 
    {
        CSize size(GetSize());
        size.cy = -size.cy;
        Dib()->StretchTransparent(pDC, GetTopLeft(), size, m_colorTransparent);
    }
    return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
void CGoBitmap::Serialize(CArchive& ar)
{
    if (ar.IsStoring())
    {
        CGoObject::Serialize(ar);
        ar << m_sFileName;
        ARC_BOOL(m_bScale);
        ar << m_sResourceName;
        ar << m_nBitmapWidth;
        ar << m_nBitmapHeight;
        ar << m_colorTransparent;
    }
    else
    {
        // Loading, different versions of data on disk are possible
        CString sFileName;
        int nVersion = ar.GetObjectSchema();
        switch(nVersion)        
        {
        case 2: 
            CGoObject::Serialize(ar);
            ar >> sFileName;
            DEARC_BOOL(m_bScale);
            OpenDib(sFileName);
            break;        
        case 3:
            // read in current version of this object
            CGoObject::Serialize(ar);
            ar >> sFileName;
            DEARC_BOOL(m_bScale);
            OpenDib(sFileName);
            ar >> m_sResourceName;
            ar >> m_nBitmapWidth;
            ar >> m_nBitmapHeight;
            break;        
        case 4:
            // read in current version of this object
            CGoObject::Serialize(ar);
            ar >> sFileName;
            DEARC_BOOL(m_bScale);
            OpenDib(sFileName);
            ar >> m_sResourceName;
            ar >> m_nBitmapWidth;
            ar >> m_nBitmapHeight;
            ar >> m_colorTransparent;
            break;        
        default:            
			// schema doesn't match 
			AfxThrowArchiveException(CArchiveException::badSchema,
				ar.m_strFileName);
            break;        
        }


    }
}
                             
/////////////////////////////////////////////////////////////////////////////
// CDib2
//      This device independent bitmap class is a subclass of CBitmap.
//      It allows us to load a device independent bitmap from a resource

IMPLEMENT_DYNAMIC(CDib2, CBitmap)

CDib2::CDib2()
{
    memset(&m_bm, 0, sizeof(m_bm));
}

CDib2::~CDib2()
{
	// Don't delete the bitmap object itself!!  It was allocated by the
	// user.  Let the user deallocate it.  The user may wish to share the
	// same bitmap across multiple Go objects.  Deleting it here can cause
	// disaster!
//    DeleteObject();
	Detach();
}

BOOL CDib2::Load(HINSTANCE hInst, LPCTSTR lpResourceName)
{
#ifdef _WIN32
    return Attach(::LoadImage(hInst, lpResourceName, IMAGE_BITMAP, 0, 0, 
        LR_CREATEDIBSECTION | LR_DEFAULTSIZE));
#else
    return Attach(::LoadBitmap(hInst, lpResourceName));
#endif
}

BOOL CDib2::Load(HINSTANCE hInst, LPDISPATCH pDispatch)
{
	// Convert IPictureDisp to HBITMAP
	HRESULT hr;
	OLE_HANDLE handle;
	IPictureDisp* pictureDisp = (IPictureDisp*)pDispatch;
	IPicture* picture = NULL;
	hr = pictureDisp->QueryInterface(IID_IPicture, (void**)&picture);
	if (SUCCEEDED(hr)) {
		picture->get_Handle(&handle);
		picture->Release();
	}
	else
		AfxMessageBox(_T("CDib2::Load() unable to QueryInterface for IPicture"));
	HBITMAP hBitmapHandle = (HBITMAP)handle;
	
	return Attach(hBitmapHandle);
}

BOOL CDib2::Attach(HGDIOBJ hbm)
{
    if (CBitmap::Attach(hbm)) {
#ifdef _WIN32
        if (!GetBitmap(&m_bm))
            return FALSE;
#else
        if (!GetObject(sizeof(BITMAP), &m_bm))
            return FALSE;
#endif
        return TRUE;
    }
    return FALSE;
}
