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

// gopalett.cpp : implementation of the CGoPalette classe
//   
  
#include "gostdafx.h"
#include "go.h"
#include "gopalett.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

const int PALSIZE = 256;
const int MaxFreeIndex = PALSIZE-10;    // -10 (Windows taks the top 10.)
const int MinFreeIndex = 10;
/////////////////////////////////////////////////////////////////////////////
// CGoPalette

// Each time we change what gets serialized, we change the
// schema number.
//IMPLEMENT_SERIAL(CGoBitmapCacheDesc, CObject, 2)

IMPLEMENT_DYNCREATE(CGoPalette, CObject)

/////////////////////////////////////////////////////////////////////////////
CGoPalette::CGoPalette()
{
    // create an identity palette 
    
    m_pPalette = new CPalette;
    m_nNextFreeIndex = 0;
    m_bPaletteDevice = FALSE;   // Don't know yet
}


/////////////////////////////////////////////////////////////////////////////
CGoPalette::~CGoPalette()
{

    // LocalFree on m_hLocPal??
    delete m_pPalette;
    m_pPalette = NULL;
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoPalette::Initialize (CWnd* pWnd)
{   
    if (!pWnd) return FALSE;
    CWindowDC dc(pWnd);
    if ((dc.GetDeviceCaps (RASTERCAPS) & RC_PALETTE) == 0)
    {
        // this is not a palette based device
        m_bPaletteDevice = FALSE;
        return FALSE;
    }                        
    
    m_bPaletteDevice = TRUE;
    ASSERT (m_nNextFreeIndex == 0);     // use this as initialized flag

#ifdef _WIN32

    BOOL status = m_pPalette->CreateHalftonePalette(&dc);
    m_nNextFreeIndex = PALSIZE; // i.e. no free colors

#else

    // OLD code that we use on Win 3.1 and have used for LONG time.
    m_nNextFreeIndex = MinFreeIndex;
    
    m_hLocPal = LocalAlloc (LMEM_MOVEABLE, 
               (sizeof (LOGPALETTE) + 
                 (sizeof (PALETTEENTRY) * (PALSIZE))));
    if (!m_hLocPal) return FALSE;
    m_pLogPal=(PLOGPALETTE) LocalLock (m_hLocPal);
        
    m_pLogPal->palVersion = 0x300; /* bloody mysterious */
    m_pLogPal->palNumEntries = PALSIZE;

// initialize palette with the system palette...

    int nEntries = GetSystemPaletteEntries (dc.m_hDC, 0, PALSIZE, &m_pLogPal->palPalEntry[0]);
//    Dump(afxDump);


    BOOL status = m_pPalette->CreatePalette(m_pLogPal);
    LocalUnlock (m_hLocPal);
#endif

    return status;
    
} 

COLORREF CGoPalette::GetPaletteIndex (COLORREF color)
{
    // returns the index (via an encoded COLORREF) of the requested 
    // color, first by looking it up to see if it exists, then creating 
    // it if it doesn't.
    
    //  First, check to see if the COLORREF input is already a palette index
    //  or not a palette device, if so, do nothing
    if (( (color & PALETTEINDEX(0)) >  0) | !m_bPaletteDevice)
        return color;
                                                                
    // ask windows for the nearest color                                                                
    UINT nPalIndex = m_pPalette->GetNearestPaletteIndex (color);
                                        
    //** if the palette index that has been returned is above where
    //** we've allocated, then we've just allocated a random color somewhere
    //** and we'll trash it as the FreeIndex marches upward.  I'm not
    //** sure how to avoid this, so for now, we'll bump m_nNextFreeIndex
    //** so that it is one higher than the palette entry just allocated.
    
    if ((m_nNextFreeIndex <= nPalIndex) && (nPalIndex < MaxFreeIndex)) {
        m_nNextFreeIndex = nPalIndex + 1;
    }    
    
    // see if the color at this index matches the one requested
    // if so, return the index
                                                            
    PALETTEENTRY PalEntry;                                                      
    int nReturn = m_pPalette->GetPaletteEntries (nPalIndex, 1, &PalEntry);
    ASSERT (nReturn == 1);
    
    if ((GetRValue(color) == PalEntry.peRed) &
        (GetGValue(color) == PalEntry.peGreen) &
        (GetBValue(color) == PalEntry.peBlue)) return PALETTEINDEX(nPalIndex);

    // didn't really match, create a new color if there is still room
                    
    if (m_nNextFreeIndex >= MaxFreeIndex) return PALETTEINDEX(nPalIndex);

    // yes, still room...allocate a new index in the color map and
    // set it to the requested color
    
    PalEntry.peRed   = GetRValue(color);
    PalEntry.peGreen = GetGValue(color);
    PalEntry.peBlue  = GetBValue(color);
    nPalIndex = m_nNextFreeIndex;
    m_nNextFreeIndex++;
    nReturn = m_pPalette->SetPaletteEntries (nPalIndex, 1, &PalEntry);
    ASSERT (nReturn == 1);
    
    GoQueryNewPalette();
    
    // this new color won't be in the system palette until RealizePalette is
    // called to do that work.
    
    return PALETTEINDEX(nPalIndex);  
}

/////////////////////////////////////////////////////////////////////////////
// CGoPalette WM message handlers

void CGoPalette::GoPaletteChanged(CWnd* pFocusWnd)
{
    
    
}

BOOL CGoPalette::GoQueryNewPalette()
{
    CClientDC appDC(AfxGetApp()->m_pMainWnd);

//  if (!m_bUsingPalette) return FALSE;
//  ASSERT (m_pPalette);
//  CPalette* pPal = m_pPalette->GetPalette();
    CPalette* oldPalette = appDC.SelectPalette(m_pPalette, FALSE);

    if (oldPalette != NULL)
    {
        UINT nColorsChanged = appDC.RealizePalette();
        //if (nColorsChanged > 0)
        //  RefreshAllWindows();
        appDC.SelectPalette(oldPalette, TRUE);
    }
    return TRUE;    
}


/////////////////////////////////////////////////////////////////////////////
// CGoPalette diagnostics

#ifdef _DEBUG
void CGoPalette::AssertValid() const
{
    //CPalette::AssertValid();
}

void CGoPalette::Dump(CDumpContext& dc) const
{
//  dc << _T(" refcnt: ") << m_nRefCnt << _T(" MaxW:") << m_nWidthWhenAllocated;
//  CPalette::Dump(dc);


// note this Dump routine is only valid when called from Initialize...
// cuz the m_pLogPal is only valid then....I think.

    for (int i=0; i<PALSIZE; i++) {
        dc << _T("i:") << i;
        dc << _T(" R:") << m_pLogPal->palPalEntry[i].peRed;
        dc << _T(" G:") << m_pLogPal->palPalEntry[i].peGreen;
        dc << _T(" B:") << m_pLogPal->palPalEntry[i].peBlue;
        dc << _T(" F:") << m_pLogPal->palPalEntry[i].peFlags;
        i++;
        dc << _T("    i:") << i;
        dc << _T(" R:") << m_pLogPal->palPalEntry[i].peRed;
        dc << _T(" G:") << m_pLogPal->palPalEntry[i].peGreen;
        dc << _T(" B:") << m_pLogPal->palPalEntry[i].peBlue;
        dc << _T(" F:") << m_pLogPal->palPalEntry[i].peFlags;
        dc << _T("\n");    
    }


}

#endif //_DEBUG
 
