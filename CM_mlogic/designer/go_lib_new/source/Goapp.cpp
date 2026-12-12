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

// goapp.cpp : Defines the class behaviors for the application.
//

#include "gostdafx.h"
#include "goapp.h"
#include "gocliapp.h"
#include "goport.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

CConsole  g_Debug;

/////////////////////////////////////////////////////////////////////////////
// CGoAppMixIn

/////////////////////////////////////////////////////////////////////////////
// CGoAppMixIn construction

CGoAppMixIn::CGoAppMixIn()
{
    // Place all significant initialization in InitGoInstance 
}

/////////////////////////////////////////////////////////////////////////////
// CGoAppMixIn initialization

BOOL CGoAppMixIn::InitGoInstance()
{
#ifdef EVALKIT
        AfxMessageBox(_T("Evaluation copy of GO++ from Northwoods Software\n")
            _T("please visit www.nwoods.com for ordering information"));
#endif
    
	// Standard initialization

    m_nPortGravity = DEFAULT_GRAVITY;       // probably should be a user-preference
    m_bMetafileUseBitmap = TRUE;            // use metafile bitmap cache
    m_bDoubleBuffer = TRUE;                 // turn on double buffering
    m_nPixelsPerUnit = 100;                 // default 100 units per CM (1/10 mm)

#ifdef _DEBUG  
    m_nStoreCount = 0;
    m_dwTimerFlags = 0;       // tflagDoDraw | tflagDoSelectionInBox;  
#endif

    // color initialization
    
    m_colorPrimary =   PRIMARY_RGB;
    m_colorSecondary = SECONDARY_RGB;
    
    m_pPalette = NULL;
    m_bUsingPalette = FALSE;
    
    // Initial the Pen/Brush Cache array to NULLs
    
    InvalidateStockCache();
    for (int i=0; i < 256; i++)
        m_arrayGdiCache[i] = NULL;

    // Initialize cursors that need application instance

    m_nCursorFreeSlot = CURSOR_STANDARD_MAX;

    for (i = m_nCursorFreeSlot; i < CURSOR_MAX; i++)    // make sure remainder of array is NULL
        arrayCursors[i] = NULL; 

    m_szResolution.cx = 32;   // number of pixels per CM
    m_szResolution.cy = 32;
        
    // Force the VC++ Linker to include gostdafx.obj in all images
    // (i.e., avoid a CVPACK fatal error).

    extern int nGoStdafx;
    
    nGoStdafx = 1;

//+ curber add for debuging.
//	g_Debug.Create("Go++ Debug", FALSE);
//+ end.	
    return TRUE;
}

int CGoAppMixIn::ExitGoInstance()
{
    CGoPort::AppRunDown();
    
    delete m_pPalette;          // delete palette
    m_pPalette = NULL;
    
    PurgeBitmapCaches();
    
    PurgePenAndBrushCaches();
    
    PurgeHandleCache();

    for (int i = 0; i < CURSOR_MAX; i++)
    {
        if (arrayCursors[i]) DestroyCursor(arrayCursors[i]);
    }

//+ curber add for debuging.
	g_Debug.Close();
//+ end.
    
    return 0;   //mixin: no errors  
    
//  return CWinApp::ExitInstance();
}

/////////////////////////////////////////////////////////////////////////////
// CGoAppMixIn CGoPalette Support (1 Palette per application)

BOOL CGoAppMixIn::InitializePalette()
{
    CWinApp* theapp = AfxGetApp();
    ASSERT (theapp->m_pMainWnd != NULL);    
    
    m_pPalette = new CGoPalette();
    m_bUsingPalette = m_pPalette->Initialize (theapp->m_pMainWnd);

    // Convert the selection colors to palette indices.
    
    m_colorPrimary   = m_pPalette->GetPaletteIndex (m_colorPrimary);
    m_colorSecondary = m_pPalette->GetPaletteIndex (m_colorSecondary);
    m_colorBlack     = m_pPalette->GetPaletteIndex (RGB(0,0,0));               // index for Black
    m_colorWhite     = m_pPalette->GetPaletteIndex (RGB(255,255,255));         // index for White
    
    return m_bUsingPalette;
}

CGoPalette* CGoAppMixIn::GetPalette()
{
    return m_pPalette;
}

CPalette* CGoAppMixIn::GetCPalette()
{
    if (m_bUsingPalette) return m_pPalette->GetPalette(); 
    return NULL;    
} 

COLORREF CGoAppMixIn::GetPaletteIndex (COLORREF color)
{
    if (m_bUsingPalette)
        return m_pPalette->GetPaletteIndex (color);
    else
        return color;
}

/////////////////////////////////////////////////////////////////////////////
// CGoAppMixIn diagnostics

#ifdef _DEBUG
//void CGoAppMixIn::AssertValid() const
//{
    //CWinApp::AssertValid();
//}

void CGoAppMixIn::DumpBitmapCaches(CDumpContext& dc) const
{
    dc << _T("\n-----------Dump of In-use Bitmap Cache Descriptors------------\n");
    
    CGoBitmapCacheDesc* pDesc;
    CString key;
    for (POSITION pos = m_mapBitmapDesc.GetStartPosition(); pos != NULL; ) 
    {
        m_mapBitmapDesc.GetNextAssoc(pos, key, (CObject*&)pDesc);
        dc << key << _T(": ");
        pDesc->Dump(dc);    
    }

    dc << _T("-----------Dump of Free Bitmap Cache Descriptors------------\n");
    for( pos = m_listFreeBitmapDesc.GetHeadPosition(); pos != NULL; )
    {                   
        pDesc = (CGoBitmapCacheDesc*)m_listFreeBitmapDesc.GetNext(pos);
        pDesc->Dump(dc);
    }   
        
    CGoBitmapCacheStore* pStore;
    dc << _T("-----------Dump of Bitmap Store Objects------------\n");
    for( pos = m_listBitmapStore.GetHeadPosition(); pos != NULL; )
    {
        pStore =  (CGoBitmapCacheStore*)m_listBitmapStore.GetNext(pos);
        pStore->Dump(dc);
    }

    
}

// Timer support

DWORD CGoAppMixIn::GetTimerMs()
{
#ifdef _WIN32
    LARGE_INTEGER curtime;
    static DWORD freq = 0;
    BOOL status;

    if (!freq)
    {
        status = QueryPerformanceFrequency(&curtime);
        if (status) 
            freq =  curtime.LowPart /1000; // tick per ms
        else
        {
            freq = 1; // 
        }
    }

    if (freq > 1) // if there is a counter
    {
        status = QueryPerformanceCounter(&curtime);
        return curtime.LowPart / freq;
    }
    else return GetTickCount(); 
#else
    return GetTickCount();    // ms since Windows started (18.5 ms increment)
#endif
}

DWORD CGoAppMixIn::StartTimer(const CString& sTagLine, DWORD TimerMask)
{
    // if TimerMask is 0, then we ignore the TimerFlags
    if (TimerMask == 0 || (TimerMask & m_dwTimerFlags))
    {
        if (sTagLine.GetLength() > 0) TRACE1("Start Timer: %s\n", sTagLine);
        return GetTimerMs();
    }
    else return 0;
}

void CGoAppMixIn::EndTimer(const CString& sTagLine, DWORD timeStart, DWORD TimerMask)
{
    if (TimerMask == 0 || (TimerMask & m_dwTimerFlags))
    {
        DWORD delta = GetTimerMs() - timeStart;
        TRACE2(".End Timer: %s took %d ms\n", sTagLine, delta);
    }
}

#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// Color control

void CGoAppMixIn::SetPrimarySelectionColor (COLORREF color)
{
	if (m_pPalette != NULL)
		m_colorPrimary = m_pPalette->GetPaletteIndex (color);
	else
		m_colorPrimary = color;
}

void CGoAppMixIn::UseSystemSelectionColor()
{                                                    
    // Note:  We not trapping the system message WM_SYSCHANGECOLOR;
    // so this isn't as dynamic as it could be.

    m_colorPrimary = m_pPalette->GetPaletteIndex (::GetSysColor (COLOR_HIGHLIGHT));
}

void CGoAppMixIn::SetSecondarySelectionColor (COLORREF color)
{
	if (m_pPalette != NULL)
		m_colorSecondary = m_pPalette->GetPaletteIndex (color);
	else
		m_colorSecondary = color;
}

COLORREF CGoAppMixIn::GetPrimarySelectionColor()
{
    return m_colorPrimary;
}

COLORREF CGoAppMixIn::GetSecondarySelectionColor()
{
    return m_colorSecondary;
}

    
/////////////////////////////////////////////////////////////////////////////
// Bitmap cache is application wide
    
CGoBitmapCacheDesc* CGoAppMixIn::AllocBitmapDesc (CDC* pDC, const CString& sName, 
        CSize sizeBitmapDP, BOOL bTransparentBM)
{
    // GetBitmapDesc returns a pointer to a CGoBitmapCacheDesc object.
                          
    CGoBitmapCacheDesc* pDesc;                        
    if (m_mapBitmapDesc.Lookup (sName, (CObject*&)pDesc))   // if a bitmap for this name already exists
    {
        pDesc->IncrementRefCnt();
        return pDesc;
    }
    
    // Check the free list of Descriptors to see if there is one that fits.
    // The algorithm is best fit.
    
    CGoBitmapCacheDesc* pDescCur;
    CSize szBitmapCur;
    CSize szBitmapBest; 
    pDesc = NULL;
    
    POSITION pos;
    for( pos = m_listFreeBitmapDesc.GetHeadPosition(); pos != NULL; )
    {                   
        pDescCur = (CGoBitmapCacheDesc*)m_listFreeBitmapDesc.GetNext(pos);
        szBitmapCur = pDescCur->GetBitmapSize();    // size of bitmap on free list
        if ((szBitmapCur.cx >= sizeBitmapDP.cx) && 
            (szBitmapCur.cy >= sizeBitmapDP.cy))
        {
            // it fits.  see if this one is better than "best", if one exists yet
            if (pDesc)
            {            
                if ((szBitmapCur.cx < szBitmapBest.cx) && 
                    (szBitmapCur.cy < szBitmapBest.cy))
                    { 
                    pDesc = pDescCur;               
                    szBitmapBest = pDesc->GetBitmapSize();    // size of bitmap on free list
                    }
            }
            else
                {
                pDesc = pDescCur;
                szBitmapBest = pDesc->GetBitmapSize();    // size of bitmap on free list
                }           
        }
    } // for loop
    
    // if pDesc in non-null, the loop found a bitmap that is big enough
    
    if (pDesc) 
    {
        ASSERT (pDesc->RefCnt() == 0);
        pos = m_listFreeBitmapDesc.Find (pDesc);// find its position again
        m_listFreeBitmapDesc.RemoveAt (pos);    // pull pDesc out of Free list
        pDesc->SetBitmapSize(sizeBitmapDP);     // set the size of the requestor
        
    }
    else
    {
        // the cache didn't exist, it is time to create it      
        pDesc = new CGoBitmapCacheDesc(pDC, sizeBitmapDP, bTransparentBM);  // create the object
    }

    m_mapBitmapDesc.SetAt (sName, pDesc);       // save it in the map
    pDesc->IncrementRefCnt();                   // increment the reference count
    return pDesc;
    
}

/////////////////////////////////////////////////////////////////////////////
void CGoAppMixIn::DeallocBitmapDesc (const CString& sName)
{
    CGoBitmapCacheDesc* pDesc;   
    if (m_mapBitmapDesc.Lookup (sName, (CObject*&)pDesc))       //  this name better exist
    {
        if (pDesc->DecrementRefCnt() == 0)                      // decrement reference count
        {
            // count has gone to zero
            m_mapBitmapDesc.RemoveKey (sName);
            pDesc->ResetBitmapSize();                           // reset size to max on free
            m_listFreeBitmapDesc.AddHead (pDesc);               // add to free list         
        }                   
    }
}

/////////////////////////////////////////////////////////////////////////////
void CGoAppMixIn::InvalidateBitmapDesc(const CString& sName)
{
    // call this function when the contents of a metafile.wmf file have changed
    // and you want to invalidate all of the bitmap caches created from the
    // old file contents.  
           
    CGoBitmapCacheDesc* pDesc;
    CString key;
    for (POSITION pos = m_mapBitmapDesc.GetStartPosition(); pos != NULL; ) 
    {
        m_mapBitmapDesc.GetNextAssoc(pos, key, (CObject*&)pDesc);
        if (key.Find(sName) >= 0) 
            pDesc->Invalidate();  
    }
}

/////////////////////////////////////////////////////////////////////////////
void CGoAppMixIn::PurgeBitmapCaches()
{           
    // Purges all of the bitmap caches

    if (!m_mapBitmapDesc.IsEmpty())
        TRACE0("CGoAppMixIn::PurgeBitmapCaches, BitmapDesc Map not empty\n"); // assume that the in-use list in empty

    // Now go through the Free Descriptor list and delete them.

    CGoBitmapCacheDesc* pDesc;
    while (!m_listFreeBitmapDesc.IsEmpty())
    {
        pDesc =(CGoBitmapCacheDesc*)m_listFreeBitmapDesc.RemoveHead();
        delete pDesc;     // delete it
    }

    // Finally, delete the bitmap Stores.

    CGoBitmapCacheStore* pStore;
    while (!m_listBitmapStore.IsEmpty())
    {
        pStore =(CGoBitmapCacheStore*)m_listBitmapStore.RemoveHead();
        delete pStore;     // delete it
    }

    
}

/////////////////////////////////////////////////////////////////////////////
CGoBitmapCacheStore* CGoAppMixIn::AllocBitmapStore (CDC* pDC, CGoBitmapCacheDesc* pDesc, 
                                           CSize sizeBitmapDP, BOOL bTransparent)
{
    // Look down the list of existing Bitmap Stores to see if there is a 
    // chunk of bitmap that can be allocated from an existing one.
    
    CGoBitmapCacheStore* pStore;
    POSITION pos;
    
    for( pos = m_listBitmapStore.GetHeadPosition(); pos != NULL; )
    {
        pStore =  (CGoBitmapCacheStore*)m_listBitmapStore.GetNext(pos);
        if (pStore->AllocBitmaps (pDesc, sizeBitmapDP, bTransparent)) return pStore;
    }
    
    // If we fall through to here, there was no existing Store with bitmaps 
    // to allocate.  Create a new one and add it to the list.

    int nHeight = (sizeBitmapDP.cy + 7) & ~7;  // round height up to even 8
    int nWidth =  (sizeBitmapDP.cx + 7) & ~7;  // round width up to even 8
    nWidth = nWidth * BITMAP_CACHE_WIDTH_MULTIPLIER;    // wide enough for n of these bitmaps
    
    pStore = new CGoBitmapCacheStore (pDC, nWidth, nHeight, bTransparent);
    ASSERT(pStore != NULL);
#ifdef _DEBUG  
    m_nStoreCount++;  
    pStore->SetStoreID(m_nStoreCount);
#endif
    
    m_listBitmapStore.AddHead (pStore); // add to list
    
    BOOL status = pStore->AllocBitmaps (pDesc, sizeBitmapDP, bTransparent); // should not fail
    if (status) return pStore;
    ASSERT (status);
    return NULL;

}


/* Stock Logical Objects */
/*
#define WHITE_BRUSH         0
#define LTGRAY_BRUSH        1
#define GRAY_BRUSH          2
#define DKGRAY_BRUSH        3
#define BLACK_BRUSH         4
#define NULL_BRUSH          5
#define HOLLOW_BRUSH        NULL_BRUSH
#define WHITE_PEN           6
#define BLACK_PEN           7
#define NULL_PEN            8
#define OEM_FIXED_FONT      10
#define ANSI_FIXED_FONT     11
#define ANSI_VAR_FONT       12
#define SYSTEM_FONT         13
#define DEVICE_DEFAULT_FONT 14
#define DEFAULT_PALETTE     15
#define SYSTEM_FIXED_FONT   16
#define DEFAULT_GUI_FONT    17
#define DC_BRUSH            18
#define DC_PEN              19
#define STOCK_LAST          19
*/

#ifndef DEFAULT_GUI_FONT
#define DEFAULT_GUI_FONT    17
#endif
#ifndef DC_BRUSH
#define DC_BRUSH            18
#endif
#ifndef DC_PEN
#define DC_PEN              19
#endif

/////////////////////////////////////////////////////////////////////////////
// Pen and Brush cache

void CGoAppMixIn::InvalidateStockCache()
{
    m_nLastStockPen = 9999;     // out of bounds stock index 
    m_nLastStockBrush = 9999;   // not used yet
}

CPen* CGoAppMixIn::AllocPen(int wStockIndex)
{
    if (wStockIndex != GoNoStock)
    {
        if (wStockIndex == m_nLastStockPen) return (CPen*) NULL; // if the last one was the same, already set in DC
        
        ASSERT (wStockIndex <= GO_STOCK_LAST);  // until Go Stock objects are supported
        if (m_arrayGdiCache[wStockIndex] == NULL)
            {
            ASSERT ((wStockIndex >= WHITE_PEN && wStockIndex <= NULL_PEN) || wStockIndex == DC_PEN);
            m_arrayGdiCache[wStockIndex] = new CPen();
            m_arrayGdiCache[wStockIndex]->CreateStockObject(wStockIndex);
            }
        ASSERT (m_arrayGdiCache[wStockIndex]->IsKindOf(RUNTIME_CLASS(CPen)));
        
        m_nLastStockPen = wStockIndex;
        return  (CPen*)m_arrayGdiCache[wStockIndex];
    }


    if (m_listPenCache.IsEmpty())   
    {
        return new CPen();
    }
    else
    {
        return  (CPen*) m_listPenCache.RemoveHead();
    }
}

void CGoAppMixIn::DeallocPen(CPen* pPen, int wStockIndex)  
{
    if (wStockIndex != GoNoStock) return;
    ASSERT (pPen != NULL);
    pPen->DeleteObject();
    m_listPenCache.AddHead(pPen);
}

/////////////////////////////////////////////////////////////////////////////
CBrush* CGoAppMixIn::AllocBrush(int wStockIndex)
{
    if (wStockIndex != GoNoStock)
    {
        if (wStockIndex == m_nLastStockBrush) return (CBrush*) NULL; // if the last one was the same, already set in DC

        ASSERT (wStockIndex <= GO_STOCK_LAST);  // until Go Stock objects are supported
        if (m_arrayGdiCache[wStockIndex] == NULL)
            {
            ASSERT ((wStockIndex >= WHITE_BRUSH && wStockIndex <= NULL_BRUSH) || wStockIndex == DC_BRUSH);
            m_arrayGdiCache[wStockIndex] = new CBrush();
            m_arrayGdiCache[wStockIndex]->CreateStockObject(wStockIndex);
            }
        ASSERT (m_arrayGdiCache[wStockIndex]->IsKindOf(RUNTIME_CLASS(CBrush)));

        m_nLastStockBrush = wStockIndex;
        return  (CBrush*)m_arrayGdiCache[wStockIndex];
        }

    if (m_listBrushCache.IsEmpty()) 
    {
        return new CBrush();
    }
    else
    {
        return  (CBrush*) m_listBrushCache.RemoveHead();
    }
}

void CGoAppMixIn::DeallocBrush(CBrush* pBrush, int wStockIndex)    
{
    if (wStockIndex != GoNoStock) return;
    ASSERT (pBrush != NULL);
    pBrush->DeleteObject();
    m_listBrushCache.AddHead(pBrush);
}

void CGoAppMixIn::PurgePenAndBrushCaches()
{
    // Delete all of the Pens and Brushes in the lookaside lists.
    
    CPen* pPen;
    while (!m_listPenCache.IsEmpty())
    {
        pPen =(CPen*)m_listPenCache.RemoveHead();
        delete pPen;
    }

    CBrush* pBrush;
    while (!m_listBrushCache.IsEmpty())
    {
        pBrush =(CBrush*)m_listBrushCache.RemoveHead();
        delete pBrush;
    }
    
    for (int i=0; i < 255; i++)
        if (m_arrayGdiCache[i])
        {
             delete m_arrayGdiCache[i];
             m_arrayGdiCache[i] = NULL;
        }
}

/////////////////////////////////////////////////////////////////////////////
// CGoHandle cache

/////////////////////////////////////////////////////////////////////////////
CGoHandle* CGoAppMixIn::AllocHandle() 
{
    if (m_listFreeHandles.IsEmpty()) 
    {
        return NULL;
    }
    else
    {
        return  (CGoHandle*) m_listFreeHandles.RemoveHead();
    }
}

/////////////////////////////////////////////////////////////////////////////
void CGoAppMixIn::DeallocHandle(CGoHandle* pHandle)
{
    m_listFreeHandles.AddHead((CObject*)pHandle);    
}

/////////////////////////////////////////////////////////////////////////////
void CGoAppMixIn::PurgeHandleCache()
{
    while (!m_listFreeHandles.IsEmpty())
    {
        delete m_listFreeHandles.RemoveHead();
    }
}


/////////////////////////////////////////////////////////////////////////////
HCURSOR CGoAppMixIn::SetCursor (int nCursorIndex, CWnd* pWnd)
{

    // returns the previous cursor, or NULL if failure to load a cursor.

    if (!arrayCursors[nCursorIndex])    // if the cursor hasn't been loaded yet, load it now.
    {
        HCURSOR cursorTemp;
        switch (nCursorIndex) 
        {  
            case CURSOR_ARROW:
                 cursorTemp = ::LoadCursor(NULL, IDC_ARROW);
                 break;
            case CURSOR_IBEAM:
                cursorTemp = ::LoadCursor(NULL, IDC_IBEAM);
                break;
            case CURSOR_WAIT:
                cursorTemp = ::LoadCursor(NULL, IDC_WAIT);
                break;
            case CURSOR_CROSS:
                cursorTemp = ::LoadCursor(NULL, IDC_CROSS);
                break;
            case CURSOR_UPARROW: 
                cursorTemp = ::LoadCursor(NULL, IDC_UPARROW);
                break;
            case CURSOR_SIZE:
                cursorTemp = ::LoadCursor(NULL, IDC_SIZEALL);
                break;
            case CURSOR_ICON:
                cursorTemp = ::LoadCursor(NULL, IDC_ICON);
                break;
            case CURSOR_SIZENWSE:
                cursorTemp = ::LoadCursor(NULL, IDC_SIZENWSE);
                break;
            case CURSOR_SIZENESW:
                cursorTemp = ::LoadCursor(NULL, IDC_SIZENESW);
                break;
            case CURSOR_SIZEWE:
                cursorTemp = ::LoadCursor(NULL, IDC_SIZEWE);
                break;
            case CURSOR_SIZENS:
                cursorTemp = ::LoadCursor(NULL, IDC_SIZENS);
                break;
            case CURSOR_NODROP:
#ifdef _WIN32
                cursorTemp = ::LoadCursor(NULL, IDC_NO);
#else
                cursorTemp = ::LoadCursor(AfxGetInstanceHandle(), MAKEINTRESOURCE(AFX_IDC_NODROPCRSR));
#endif
                break;
            default:
                TRACE0("Attempt to do invalid SetCursor\n");
                cursorTemp = NULL;
                break;
        } // end switch 

        if (!cursorTemp) return NULL;
        arrayCursors[nCursorIndex] = cursorTemp;   
    }
    HCURSOR cursor = ::GetCursor();
    if (cursor == arrayCursors[nCursorIndex]) return cursor;    // if cursor is already the one we want...
    if (pWnd != NULL)
        SetClassLong(pWnd->GetSafeHwnd(), GCL_HCURSOR, (long)(arrayCursors[nCursorIndex]));
    return ::SetCursor(arrayCursors[nCursorIndex]);
}

/////////////////////////////////////////////////////////////////////////////
// Mapping mode support

void CGoAppMixIn::OnPrepareDC(CDC* pDC, CPrintInfo* pInfo, int nScale)
{
    // In this application I want the x and y dimentions to be equal, so i could use MM_ISOTROPIC
    // however, since I calc the sizes myself , I use MM_ANISOTROPIC.

    double PixelsPerUnit_x,PixelsPerUnit_y;
        
    pDC->SetMapMode(MM_ANISOTROPIC) ;  
    pDC->SetWindowExt(m_nPixelsPerUnit, m_nPixelsPerUnit) ;         
    int cxx;
    int cyy;    
                        
    if (pInfo != NULL)
    {
        // We are printing or print previewing
        // So we must recalc the PixelsPerUni to be accurate on the device...
        PixelsPerUnit_x =  10.0 * pDC->GetDeviceCaps(HORZRES) / pDC->GetDeviceCaps(HORZSIZE);
        PixelsPerUnit_y =  10.0 * pDC->GetDeviceCaps(VERTRES) / pDC->GetDeviceCaps(VERTSIZE);  
        // Do not allow scaling of print views...
        cxx = (int) (PixelsPerUnit_x);
        cyy = (int) (-PixelsPerUnit_y) ;  
    }
    else
    {    
//         PixelsPerUnit_x = (int) ( 10.0 * pDC->GetDeviceCaps(HORZRES) /
//                                       pDC->GetDeviceCaps(HORZSIZE) ); ;
//         PixelsPerUnit_y = (int)( 10.0 * pDC->GetDeviceCaps(VERTRES) / 
//                                       pDC->GetDeviceCaps(VERTSIZE) ) ;
        CSize szRes = GetPixelsPerCM();
        PixelsPerUnit_x = (double)szRes.cx;
        PixelsPerUnit_y = (double)szRes.cy;
        cxx = (int) (PixelsPerUnit_x * nScale / 100 ) ;
        cyy = (int) (-PixelsPerUnit_y * nScale / 100 ) ;  
    }

    pDC->SetViewportExt(cxx , cyy ) ;
}   

CSize CGoAppMixIn::GetPixelsPerCM()
{
    return m_szResolution;
}

void CGoAppMixIn::SetPixelsPerCM(CSize szRes)
{
    m_szResolution = szRes;
}                

/////////////////////////////////////////////////////////////////////////////
// CGoAppMixIn commands
  
/////////////////////////////////////////////////////////////////////////////
//  CGoAppMixIn message handlers
 

void CGoAppMixIn::OnPaletteChanged(CWnd* pFocusWnd)
{
    // Some other application has changed the system palette.  It is
    // time to re-realize our colors in the background and re-paint.

    CWinApp* theapp = AfxGetApp();
    if (pFocusWnd == theapp->m_pMainWnd) return;    // this is our own message
        
    if (m_bUsingPalette) m_pPalette->GoPaletteChanged(pFocusWnd);
}

BOOL CGoAppMixIn::OnQueryNewPalette()
{ 
    // Application just got focus -- time to establish our palette as the
    // foreground palette.
    
    CClientDC appDC(AfxGetApp()->m_pMainWnd);

    if (!m_bUsingPalette) return FALSE;
    ASSERT (m_pPalette);
    CPalette* pPal = m_pPalette->GetPalette();
    CPalette* oldPalette = appDC.SelectPalette(pPal, FALSE);

    if (oldPalette != NULL)
    {
        UINT nColorsChanged = appDC.RealizePalette();
        if (nColorsChanged > 0)
            RefreshAllWindows();
        appDC.SelectPalette(oldPalette, TRUE);
    }
    //return    m_pPalette->GoQueryNewPalette(); 
    return TRUE;
}

void CGoAppMixIn::RefreshAllWindows()
{
    CWinApp* theapp = AfxGetApp();
    theapp->m_pMainWnd->SendMessageToDescendants (WM_DOREFRESH);    
}
