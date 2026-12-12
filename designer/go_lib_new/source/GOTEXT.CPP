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

// gotext.cpp : implementation of the CGoText class
//   
  
#include "gostdafx.h"
#include "go.h"
#include "goapp.h"
#include "gocliapp.h"
#include "gotext.h"
#include "godoc.h"
#include "goselect.h"
#include "goedit.h"
#include "goview.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif

// statics

// m_nScaleNoDraw means "do not draw text below this scale factor"
// m_nScaleFakeDraw means "draw a line in the correct location below this scale factor"
// m_nScaleNoDraw is checked first.

int CGoText::m_nScaleNoDraw = 10;
int CGoText::m_nScaleFakeDraw = 40;

/////////////////////////////////////////////////////////////////////////////
// CGoText

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoText, CGoObject, 2)

/////////////////////////////////////////////////////////////////////////////
CGoText::CGoText()
{
    // this empty constructor should be used by serialization only
    m_pTextEdit = NULL;
    m_pFontEditText = NULL;
    m_pEditView = NULL;
    m_nEscapement = 0;
    SetIgnoreGeometryChange(FALSE);
}

/////////////////////////////////////////////////////////////////////////////
CGoText::CGoText(CPoint location, CSize size, LPCTSTR pString, 
        LPCTSTR pFaceName, int nWeight, BOOL bUnderline, 
        BOOL bItalic, int nAlignment, BOOL bMultiLine, BOOL bEditable) : CGoObject(location, size)
{       
    Init (pString, pFaceName, nWeight, bUnderline, bItalic, nAlignment, bMultiLine, bEditable);
    
    // The height of size is used for the height of a single line.

    m_nHeightLine = size.cy;            // set the height of a single line

    // Single line: Width must be zero.
    
    if (!bMultiLine && size.cx != 0) {
        TRACE(_T("CGoText::CGoText, single line text should be created with width=0\n"));
        size.cx = 0;
    }

    // Multi-line: Width is the maximum width of a single line.
    //      A zero width indicates that there is no maximum.

    m_nWidthLine = size.cx;             // width of a line
    
    // Set the bounding rectangle for all lines of the Text object.

    Measure();    
}                                        


CString CGoText::DefaultFaceName = _T("Arial");

/////////////////////////////////////////////////////////////////////////////
void CGoText::Init (LPCTSTR pString, LPCTSTR pFaceName, int nWeight,
        BOOL bUnderline, BOOL bItalic, int nAlignment,
        BOOL bMultiLine, BOOL bEditable)
{       
    m_sString = (pString ? pString : _T(""));
    m_nWeight = nWeight;
    m_nAlignment = nAlignment;
    m_nEscapement = 0;
    
    m_wTextFlags = 0;
    if (bUnderline) m_wTextFlags = m_wTextFlags | flagUnderline;
    if (bItalic)    m_wTextFlags = m_wTextFlags | flagItalic;
    if (bMultiLine) m_wTextFlags = m_wTextFlags | flagMultiLine;
    if (bEditable)  m_wTextFlags = m_wTextFlags | flagEditable;
        
    if (pFaceName && (pFaceName[0] != _T('\0')))
        m_sFaceName = pFaceName;
    else
        m_sFaceName = CGoText::DefaultFaceName;

    m_clrText = NULL;   // default is black
    m_clrBack = NULL;   // default is white
    m_nBkMode = OPAQUE; // use the Windows default

    m_pTextEdit = NULL;
    m_pFontEditText = NULL;
    m_pEditView = NULL;
}                                        

          
/////////////////////////////////////////////////////////////////////////////
CGoText::~CGoText() 
{
    delete m_pFontEditText;
    m_pFontEditText = NULL;                 
    
    // need to tell all of the views that any active edits should be shut down.
    
    delete m_pTextEdit;
    m_pTextEdit = NULL;
    m_pEditView = NULL;
} 

/////////////////////////////////////////////////////////////////////////////
CGoObject* CGoText::Copy() const
{   
    CGoObject* pObject = CGoObject::Copy();     // call the base class to create the object
    ASSERT(pObject->IsKindOf(RUNTIME_CLASS(CGoText)));                  
    CGoText* pText =(CGoText*) pObject;
    pText->m_sString = m_sString;
    pText->m_nWeight = m_nWeight;
    pText->m_nHeightLine = m_nHeightLine;    
    pText->m_nWidthLine = m_nWidthLine;
    pText->m_nAlignment = m_nAlignment;
    pText->m_wTextFlags = m_wTextFlags;
    pText->m_sFaceName = m_sFaceName;
    pText->m_clrText = m_clrText;
    pText->m_clrBack = m_clrBack;
    pText->m_nBkMode = m_nBkMode;
    pText->m_pTextEdit = NULL;
    pText->m_pFontEditText = NULL;
    pText->m_pEditView = NULL;
    return pObject;
}

/////////////////////////////////////////////////////////////////////////////
void CGoText::MeasureAndUpdateHandles()
{
    // This function whenever the object needs to be measured, and the resulting
    // change in size might cause the selection handles to be in the wrong place,
    // This function "resets" the selection handles if necessary.

    // use the application's main window to create a DC
    // Then, we can measure the text.
    
    if (Measure())          // if measure returns that a change happened
        if (!m_pTextEdit)   // and we are not editing
        {                 
            // the size has changed, erase and redraw selection handles at new location
            if (m_pDocument && !m_pDocument->UpdatesSuspended()) {
                m_pDocument->UpdateAllViews(NULL, Update_ClearSelectionHandles, NULL);
                m_pDocument->UpdateAllViews(NULL, Update_RestoreSelectionHandles, NULL);
            }
        }   
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoText::Measure()
{
    // The same as measure, but called when we have no DC

    // use the application's main window to create a DC
    // Then, we can measure the text.
    
    CClientDC dc(AfxGetApp()->m_pMainWnd);
    
    BOOL bChanged;
    
    // If we can get the View and use its OnPrepareDC, Try to set it up...
    
    CGoView* pView;
    if (m_pDocument) pView = m_pDocument->GetCurrentDrawView();
    else pView = m_pView;
    
    if (pView != NULL) {
        pView->OnPrepareDC(&dc);
    }
    else {
        CClientApp* theapp =(CClientApp*)AfxGetApp(); 
        theapp->OnPrepareDC(&dc, NULL, 100);
    }

    bChanged = Measure(&dc);        
    return bChanged;
}

/////////////////////////////////////////////////////////////////////////////
BOOL CGoText::Measure(CDC* pDC)
{
    // will compute width, given the height for single line
    // will compute height, given the width for multi line

    // Measures the width of the bounding box, given the height of a single
    // line of text.

// the check here of GetString() != m_sString is to see if an override definition of
// GetString has changed the string since the last time, and m_sString is the cached
// output from the last time

    LOGFONT lf;
    PrepareLogfont(lf);
    CFont font;
    font.CreateFontIndirect(&lf);
    CFont* pOldFont = pDC->SelectObject(&font);
    if (!pOldFont) TRACE0("CGoText: Error doing SelectObject on Font\n");
        
    m_sString = GetString();    //GetString() is an over-ridable function, cache result

    BOOL bChanged = FALSE;
    if (IsMultiLine())
    {
        CRect rect = GetBoundingRect();
        
        // Use DrawText to measure the rectangle
        int format = DT_CALCRECT | DT_NOPREFIX; // DT_NOCLIP?
        int nAlignmentPoint;
        
        switch (m_nAlignment) {
            case TextTopLeft:
                format = format | DT_LEFT;              // left align
                break;    
            case TextTopMiddle:
                nAlignmentPoint = rect.left + rect.Width()/2;
                format = format | DT_CENTER;                    // center align
                break;
            case TextTopRight:
                nAlignmentPoint = rect.right;                
                format = format | DT_RIGHT;                     // right align
                break;
        } //switch

        if (m_nWidthLine > 0)   // if a max width was requested, set up word breaking
        {
            format |= DT_WORDBREAK;
            rect.right = rect.left + m_nWidthLine;  // set the max width
        }    
        
        int rectleft = rect.left;
        int rectright = rect.right;
        
        pDC->DrawText(m_sString, m_sString.GetLength(), &rect, format);    // DO THE MEASURE HERE!!
        rect.right = rect.right + (rect.right/100 + 1); // add 1% to width (FUDGE FACTOR)
        
        // Win 3.1 (but not NT?) doesn't handle the rect.bottom correctly if the string is zero-length
        if (m_sString.GetLength() == 0) rect.bottom = rect.top;

        if (abs(rect.Height()) != GetHeight() || abs(rect.Width()) != GetWidth())   // if rectangle changed
        {
            if (m_nWidthLine > 0)   // must realign rectangle after work breaking
            {   
                if (rect.left > rectleft) rect.left = rectleft;  // don't allow shrinking of box for multiline...
                if (rect.right < rectright) rect.right = rectright;
                /*int newWidth = rect.Width();
                switch (m_nAlignment) {
                    case TextTopLeft:   // nothing needed here
                        break;    
                    case TextTopMiddle: // must recenter the alignment point
                        rect.left = nAlignmentPoint - newWidth/2;
                        rect.right = rect.left + newWidth;
                        break;
                    case TextTopRight:
                        rect.right= nAlignmentPoint;
                        rect.left = rect.right - newWidth;
                        break;
                } //switch   
                */
            } // if
            SetIgnoreGeometryChange(TRUE);
            SetBoundingRect(&rect);
            SetIgnoreGeometryChange(FALSE);
            bChanged = TRUE;
        }     
        
    }
    else
    {
        CSize size = pDC->GetOutputTextExtent(m_sString, m_sString.GetLength());
        
        if (GetWidth() != size.cx) 
        {
            SetSize(size);         // Width has changed, update the bounding box        
            bChanged = TRUE;        // return value for function
        }                                                  
    }
    
    pDC->SelectObject(pOldFont);// restore the old font
    
    return bChanged;
}

/////////////////////////////////////////////////////////////////////////////
void CGoText::PrepareLogfont(LOGFONT& lf)
{
    memset (&lf, 0, sizeof(LOGFONT));
    lf.lfOutPrecision = OUT_TT_ONLY_PRECIS;  // ?
    lf.lfQuality = DRAFT_QUALITY; 
    //lf.lfClipPrecision = 
    lf.lfHeight = m_nHeightLine;             // Edit Text creation assumes this is the only item that MM_ matters 
    lf.lfWeight = m_nWeight;
    lf.lfUnderline = IsUnderline();
    lf.lfItalic = IsItalic();
    lf.lfEscapement = m_nEscapement;
    lf.lfOrientation = m_nEscapement;
    _tcscpy(lf.lfFaceName, m_sFaceName);
} 


/////////////////////////////////////////////////////////////////////////////
void CGoText::GeometryChange(CRect* pRectPrevious)      // Object has been moved/resized event
{
    if (IsIgnoreGeometryChange()) return;
    if (GetHeight() != abs(pRectPrevious->Height())) Measure(); // don't really need to measure on a MOVE...
}
 
/////////////////////////////////////////////////////////////////////////////
BOOL CGoText::DrawObject(CDC* pDC)
{
    if (!IsVisible()) return TRUE;

	CGoView* pView;
	if (m_pDocument) pView = m_pDocument->GetCurrentDrawView();
	else pView = m_pView;
	int nScale =100;
	if (pView) nScale = pView->GetScale();

	if (nScale < m_nScaleNoDraw) return TRUE;    //NoDraw: don't draw at really small scales

    COLORREF clrOldBack, clrOldText;
	if (nScale < m_nScaleFakeDraw && m_nHeightLine < 100) {
        if (m_clrText) clrOldText = pDC->SetTextColor(m_clrText);
		pDC->MoveTo(GetSpotLocation(spotLeftCenter));
		pDC->LineTo(GetSpotLocation(spotRightCenter));
        if (m_clrText) pDC->SetTextColor(clrOldText);
		return TRUE;
	}
 
    LOGFONT lf;
    PrepareLogfont(lf);

    // can't do measures if we're drawing to a metafile
    BOOL bMetafile = (pDC->GetDeviceCaps(TECHNOLOGY) == DT_METAFILE);
    bMetafile = pDC->IsKindOf(RUNTIME_CLASS(CMetaFileDC));   

    if (pDC->IsPrinting()  || bMetafile)  
    {
        // printed text always seems a little bigger than it should be...
        lf.lfHeight = lf.lfHeight/10*9; // 90% of height?                         
    }

    CFont font;
    if (!font.CreateFontIndirect(&lf)) 	
	{
		TRACE0("Failed to create font\n");
		return FALSE;      // fail to create
	}
    CFont* pOldFont = pDC->SelectObject(&font);  
	if (!pOldFont) 
	{
		TRACE0("Failed to select font\n");
		return FALSE;      // fail to create
	}

    if (!bMetafile) 
    {

        if (GetString() != m_sString) 
            Measure(pDC);   // check to see if override has changed value

        // If we're zoomed, we may need to pick a smaller font to make it fit the rectangle...
    
        if (IsMultiLine())
        {
            CRect rect = GetBoundingRect();
            int bot = rect.bottom;
		    int rhs = rect.right;
            // Use DrawText to output multilines
		    //** DY_WORDBREAK handling needs to be checked for consistency of use.
            int format = DT_CALCRECT | DT_NOPREFIX | DT_WORDBREAK;       // DT_NOCLIP removed 9/26/98
        
            switch (m_nAlignment) {
                case TextTopLeft:
                    format = format | DT_LEFT;              // left align
                    break;    
                case TextTopMiddle:
                     format = format | DT_CENTER;           // center align
                    break;
                case TextTopRight:
                    format = format | DT_RIGHT;             // right align
                    break;
            } //switch
		    for (int i = 1; i < 10; i++) {

			    // do the measure to check for fit
			    pDC->DrawText(m_sString, m_sString.GetLength(), &rect, format);

			    if (rect.bottom >= bot && rect.right < rhs) break; // it fits, continue with this font to drawing
                lf.lfHeight = lf.lfHeight - 1;	// choose a smaller font
			    pDC->SelectObject(pOldFont);    
                VERIFY(font.DeleteObject( ));
		        if (!font.CreateFontIndirect(&lf)) 	
			    {
			        TRACE0("Failed to create font (2)\n");
			        return FALSE;      // fail to create
			    }
                pOldFont = pDC->SelectObject(&font);  
			    if (!pOldFont) 
			    {
			        TRACE0("Failed to select font (2)\n");
		            return FALSE;      // fail to create
			    }
		    }
        }
        else
        {
            int nWidth = GetWidth();
            for (int i = 1; i < 10; i++) {
                CSize size = pDC->GetOutputTextExtent(m_sString, m_sString.GetLength());
                if (size.cx <= nWidth) break;
                lf.lfHeight = lf.lfHeight - 1;
			    pDC->SelectObject(pOldFont);    
                VERIFY(font.DeleteObject( ));
		        if (!font.CreateFontIndirect(&lf)) 	
			    {
			        TRACE0("Failed to create font (2)\n");
			        return FALSE;      // fail to create
			    }
                pOldFont = pDC->SelectObject(&font);  
			    if (!pOldFont) 
			    {
			        TRACE0("Failed to select font (2)\n");
		            return FALSE;      // fail to create
			    }
            }
        }
    }

	// output the string here...

    int nOldBkMode;
    if (m_nBkMode != OPAQUE) nOldBkMode = pDC->SetBkMode(m_nBkMode);
    // Bug: if there has been no call to CGoText::SetTextColor or SetBkColor
    // we assumed we should just use the default DC color, respectively.
    // Fix: if either color has been set, we should set both DC's colors.
    // Note: setting color to black on non-color-mapped systems will produce
    // a m_clrXXX value of zero, which looks like the uninitialized color value.
    // On color-mapped systems, m_clrXXX for black is non-zero.
    // For compatibility with serialized text objects we have not changed the
    // initial color values to some unique distinguished value.
    if (m_clrBack || m_clrText) {
        clrOldBack = pDC->SetBkColor(m_clrBack);
        clrOldText = pDC->SetTextColor(m_clrText);
    }
    if (IsMultiLine())
    {
        CRect rect = GetBoundingRect();
        int bot = rect.bottom;

        // Use DrawText to output multilines
        int format = DT_NOPREFIX | DT_WORDBREAK;        // ? DT_NOCLIP removed 9/26/98
        
        switch (m_nAlignment) {
            case TextTopLeft:
                format = format | DT_LEFT;              // left align
                break;    
            case TextTopMiddle:
                 format = format | DT_CENTER;           // center align
                break;
            case TextTopRight:
                format = format | DT_RIGHT;             // right align
                break;
        } //switch

       pDC->DrawText(m_sString, m_sString.GetLength(), &rect, format);
    }
    else
    {
        pDC->ExtTextOut(m_rectBounding.left, m_rectBounding.top, 
            ETO_CLIPPED, m_rectBounding, m_sString, m_sString.GetLength(), NULL);
    }   

    if (m_nBkMode != OPAQUE) pDC->SetBkMode(nOldBkMode);
    if (m_clrBack || m_clrText) {
        pDC->SetBkColor(clrOldBack);
        pDC->SetTextColor(clrOldText);
    }
    pDC->SelectObject(pOldFont);    
    return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
// Attribute Management
/////////////////////////////////////////////////////////////////////////////

/////////////////////////////////////////////////////////////////////////////
void CGoText::SetString(const CString& pString)
{                       
    if (m_sString == pString) return;       // no-op if string has not changed
    m_sString = pString;
    MeasureAndUpdateHandles();              // will recompute size
    SetUpdateNeeded(TRUE);                  // Force repaint just in case size was same    
}

/////////////////////////////////////////////////////////////////////////////
int CGoText::SetLineHeight(int nHeight)
{
    if (nHeight == m_nHeightLine) return nHeight;   // no-op if no change
    int nPrev = m_nHeightLine;
    m_nHeightLine = nHeight;
    MeasureAndUpdateHandles();              // will recompute size
    return nPrev;
}
    
/////////////////////////////////////////////////////////////////////////////
int CGoText::SetLineWidth(int nWidth)
{
    if (nWidth == m_nWidthLine) return nWidth;   // no-op if no change
    int nPrev = m_nWidthLine;
    m_nWidthLine = nWidth;
    MeasureAndUpdateHandles();              // will recompute size
    return nPrev;
}

/////////////////////////////////////////////////////////////////////////////
void CGoText::SetWeight(int nWeight)
{
    if (m_nWeight == nWeight) return;       // no-op if no change      
    m_nWeight = nWeight;
    MeasureAndUpdateHandles();              // will recompute size
    SetUpdateNeeded(TRUE);                  // Force repaint just in case size was same    
}

/////////////////////////////////////////////////////////////////////////////
void CGoText::SetFaceName(const CString& pName)
{
    if (m_sFaceName == pName) return;       // no-op if no change      
    m_sFaceName = pName;
    MeasureAndUpdateHandles();              // will recompute size
    SetUpdateNeeded(TRUE);                  // Force repaint just in case size was same    
}

/////////////////////////////////////////////////////////////////////////////
void CGoText::SetUnderline(BOOL bFlag)
{
    if (bFlag)
    {
        if (IsUnderline()) return;         // no-op if already underline (avoids any flash on screen)
        m_wTextFlags = m_wTextFlags | flagUnderline;  // 'OR' in Underline bit
    }
    else
    {
        if (!IsUnderline()) return;           // no-op if already no underline (avoids any flash on screen)
        m_wTextFlags = m_wTextFlags & ~flagUnderline;  // 'AND NOT' Underline
    }
    MeasureAndUpdateHandles();              // will recompute size
    SetUpdateNeeded(TRUE);                  // Force repaint just in case size was same         
}

/////////////////////////////////////////////////////////////////////////////
void CGoText::SetItalic(BOOL bFlag)
{
    if (bFlag)
    {
        if (IsItalic()) return;         // no-op if already Italic (avoids any flash on screen)
        m_wTextFlags = m_wTextFlags | flagItalic;  // 'OR' in Italic bit
    }
    else
    {
        if (!IsItalic()) return;           // no-op if already no Italic (avoids any flash on screen)
        m_wTextFlags = m_wTextFlags & ~flagItalic;  // 'AND NOT' Italic
    }
    MeasureAndUpdateHandles();              // will recompute size
    SetUpdateNeeded(TRUE);                  // Force repaint just in case size was same    
}

/////////////////////////////////////////////////////////////////////////////
void CGoText::SetEditable(BOOL bFlag)
{
    if (bFlag)
    {
        if (IsEditable()) return;         // no-op if already Editable (avoids any flash on screen)
        m_wTextFlags = m_wTextFlags | flagEditable;  // 'OR' in Editable bit
    }
    else
    {
        if (!IsEditable()) return;           // no-op if already no Editable (avoids any flash on screen)
        m_wTextFlags = m_wTextFlags & ~flagEditable;  // 'AND NOT' Editable
    }
    // No Update needed.
}

/////////////////////////////////////////////////////////////////////////////
void CGoText::SetIgnoreGeometryChange(BOOL bFlag)
{
    if (bFlag)
        m_wTextFlags = m_wTextFlags | flagIgnoreGeometryChange;  // 'OR' in IgnoreGeometryChange bit
    else
        m_wTextFlags = m_wTextFlags & ~flagIgnoreGeometryChange;  // 'AND NOT' IgnoreGeometryChange
}

/////////////////////////////////////////////////////////////////////////////
void CGoText::SetMultiLine(BOOL bFlag)
{
    if (bFlag)
        m_wTextFlags = m_wTextFlags | flagMultiLine;  // 'OR' in MultiLine bit
    else
        m_wTextFlags = m_wTextFlags & ~flagMultiLine;  // 'AND NOT' MultiLine
}

/////////////////////////////////////////////////////////////////////////////
void CGoText::SetBkMode(int nBkMode)
{
    ASSERT (nBkMode == OPAQUE || nBkMode == TRANSPARENT);
    if (m_nBkMode == nBkMode) return;       // no-op if no change      
    m_nBkMode = nBkMode;
    SetUpdateNeeded(TRUE);                  // Force repaint
}
     
/////////////////////////////////////////////////////////////////////////////
void CGoText::SetTextColor(COLORREF color)
{
    CClientApp* theApp = (CClientApp*) AfxGetApp();
    COLORREF color2 = theApp->GetPaletteIndex(color);
    if (m_clrText == color2) return;
    m_clrText = color2;
    SetUpdateNeeded(TRUE);                  // Force repaint
}
    
/////////////////////////////////////////////////////////////////////////////
void CGoText::SetBkColor(COLORREF color)
{
    CClientApp* theApp = (CClientApp*) AfxGetApp();
    COLORREF color2 = theApp->GetPaletteIndex(color);
    if (m_clrBack == color2) return;
    m_clrBack = color2;
    SetUpdateNeeded(TRUE);                  // Force repaint
}

/////////////////////////////////////////////////////////////////////////////
void CGoText::SetEscapement(int nEscapement)
{
    // warning:  Escapement support not complete.

    if (m_nEscapement == nEscapement) return;   // no-op if already set
    m_nEscapement = nEscapement;
    MeasureAndUpdateHandles();              // will recompute size
    SetUpdateNeeded(TRUE);                  // Force repaint just in case size was same    
}

/////////////////////////////////////////////////////////////////////////////
/////////////////////////////////////////////////////////////////////////////

void CGoText::GainedSelection(CGoSelection* pSelection)
{
    // the object has gained selection, it is time to set up resize handles
    // or whatever the object uses as selection highlighting.
    
    // by default, the object has 8 resize handles if resizable or a 
    // colored bounding rect if not.

    if (!IsResizable()) {
        pSelection->CreateBoundingHandle (this);
        return;
    }
       
    int nWidth = GetWidth();
    int nHeight = GetHeight();

    CRect rect = GetBoundingRect();
    
    int x1 = rect.left;
    int x2 = rect.left + (nWidth/2);
    int x3 = rect.right;
    
    int y1 = rect.top;
    int y2 = rect.top - (nHeight/2);
    int y3 = rect.bottom;
    
    pSelection->CreateResizeHandle (this, x1, y1, NoHandle,     FALSE);
    pSelection->CreateResizeHandle (this, x2, y1, TopMiddle,    TRUE);
    pSelection->CreateResizeHandle (this, x3, y1, NoHandle,     FALSE);
    pSelection->CreateResizeHandle (this, x3, y2, NoHandle,     FALSE);
    pSelection->CreateResizeHandle (this, x3, y3, NoHandle,     FALSE);
    pSelection->CreateResizeHandle (this, x2, y3, BottomMiddle, TRUE);
    pSelection->CreateResizeHandle (this, x1, y3, NoHandle,     FALSE);
    pSelection->CreateResizeHandle (this, x1, y2, NoHandle,     FALSE);

    return;
}

/////////////////////////////////////////////////////////////////////////////
void CGoText::LostSelection(CGoSelection* pSelection)
{
    //DoEndEdit(pSelection->GetView());
    CGoObject::LostSelection(pSelection);
}                                        

/////////////////////////////////////////////////////////////////////////////

BOOL CGoText::HandleResizing(CClientDC* pDC, CGoView* pView, CRect* pRect, CPoint pPoint, 
                             int nHandleHit, int nEvent, int, int)
{ 
    // Text handles its own resize constraints, since the length and height change
    // together as the height is varied by the user

    CRect beforeRect;
    beforeRect.CopyRect(pRect);

    switch (nHandleHit) {
    case TopMiddle:
        pRect->top = pPoint.y;
        break;  
    case BottomMiddle:
        pRect->bottom = pPoint.y;
        break;  
    }
            
    // Apply minimum size
    
    #define MIN_TEXT_SIZE 12
    
    if ((pRect->top != beforeRect.top)       && ((pRect->Height()) > -MIN_TEXT_SIZE))  
        pRect->top = beforeRect.bottom + MIN_TEXT_SIZE;
    if ((pRect->bottom != beforeRect.bottom) && ((pRect->Height()) > -MIN_TEXT_SIZE))  
        pRect->bottom = beforeRect.top - MIN_TEXT_SIZE;
    
    // Now, measure the extent of the text given the current height...
    
    if (IsMultiLine())
    {
        // the "3" below is a hack to round down a little so a close divide doesn't round off                 
        int nLines = abs(beforeRect.Height())/(m_nHeightLine-3);    // height of rect divided by height of one line 
        if (nLines < 1) nLines = 1;                         // avoid divide by zero
        m_nHeightLine = abs(pRect->Height()) /nLines;       // new height
        
    }
    else // single line
        m_nHeightLine = abs(pRect->Height());     // new height
    
    Measure(pDC);
       
    return FALSE;   
} 

/////////////////////////////////////////////////////////////////////////////
BOOL CGoText::DoLButtonDblClk(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC, CGoView* pView)
{                    
    if (!IsEditable()) return FALSE;    // Indicate that the double-click has not been handled.

    CPoint pt (pointDP);
    pView->ClientToScreen(&pt); 
    DoStartEdit(pView, pt);
    
    return TRUE;     
}

/////////////////////////////////////////////////////////////////////////////
void CGoText::DoStartEdit(CGoView* pView, CPoint ptCursorSP)
{
    // first, hind the handles for this object (which should be the selection...)
    pView->ClearSelectionHandles();

    m_pTextEdit = new CGoTextEdit(m_sString, TRUE, this);
        
    m_pEditView = pView;
    pView->SetEditControl(m_pTextEdit);    // tell the view so messages can be passed here
                            
    CRect rect (GetBoundingRect());                         
    pView->GetRectDP(&rect);
            
    DWORD flags;
    flags = WS_CHILD | WS_VISIBLE | WS_BORDER;
    if (m_nAlignment == TextTopMiddle) flags = flags | ES_CENTER;
    if (m_nAlignment == TextTopRight ) flags = flags | ES_RIGHT;

    PrepareLogfont(m_FontLOGFONT);
    if (IsMultiLine()) {
        flags = flags | ES_MULTILINE | ES_AUTOVSCROLL;
        CRect rectML (0, 0, 0, -m_nHeightLine);     // need a way to covert LP to DP
        pView->GetRectDP(&rectML);
        m_FontLOGFONT.lfHeight = rectML.Height();   // height for this font needs to be DP, not LP
    }    
    else {
        flags = flags | ES_AUTOHSCROLL;
        m_FontLOGFONT.lfHeight = rect.Height();     // height for this font needs to be DP, not LP
    }
    m_pFontEditText = new CFont();
    if (!m_pFontEditText->CreateFontIndirect(&m_FontLOGFONT))
        TRACE0("CGoText: Error creating font for EditText\n");

    m_pTextEdit->Create ( flags,       
                    rect,
                    pView,
                    pView->GetTextControlId(), 
                    m_pFontEditText,
                    ptCursorSP);
                    
    SetVisible(FALSE);              // hide the GO Object                   

}

/////////////////////////////////////////////////////////////////////////////
void CGoText::DoEndEdit(CGoView* pView /* == NULL */)
{
                       
    // simply delete the text edit control, and let the destructor set the
    // new string in this CGoText object

    if (!pView) pView = m_pEditView;                           
    pView->SetEditControl(NULL);    // tell the view we're done

    delete m_pTextEdit; 
    m_pTextEdit = NULL;
    m_pEditView = NULL;
    
    delete m_pFontEditText;
    m_pFontEditText = NULL;
    
    SetVisible(TRUE);       // restore the GO Object 
    pView->RestoreSelectionHandles();
}


/////////////////////////////////////////////////////////////////////////////
void CGoText::SetSize(CSize pSize)
{
    SetSize(pSize.cx, pSize.cy);
}

void CGoText::SetSize(int cx, int cy)
{
    SetIgnoreGeometryChange(TRUE);
    if (cx == 0) cx = 5;    // force minimum width  ** gross hack, this needs work.
    switch (m_nAlignment) {
        case TextTopLeft:   // left align
            SetBoundingRect(m_rectBounding.left, m_rectBounding.top, 
                     m_rectBounding.left + cx, m_rectBounding.top - cy);
            break;  

        case TextTopMiddle: {   // center align
            int nMidpt = m_rectBounding.left + (m_rectBounding.Width()/2);  //use current loc
            int nLeft = nMidpt - (cx/2);
            SetBoundingRect(nLeft, m_rectBounding.top, 
                     nLeft + cx, m_rectBounding.top - cy);
            break;  
            }
        case TextTopRight:  // right align
            SetBoundingRect(m_rectBounding.right - cx, m_rectBounding.top, 
                     m_rectBounding.right, m_rectBounding.top - cy);        
            break;  

        default:
            TRACE0("Invalid Text Alignment in SetSize\n");
            break;
    } //switch
    SetIgnoreGeometryChange(FALSE);

}  

/////////////////////////////////////////////////////////////////////////////
void CGoText::SetLocation(int x, int y)
{
    CSize size = GetSize();
//  SetBoundingRect(x, y, x + size.cx, y - size.cy);
    switch (m_nAlignment) {
        case TextTopLeft:   // left align
            SetBoundingRect(x, y, x + size.cx, y - size.cy);
            break;  

        case TextTopMiddle: {   // center align
            int nLeft = x - (size.cx/2);
            SetBoundingRect(nLeft, y, nLeft + size.cx, y - size.cy);
            break;  
            }
        case TextTopRight:  // right align
            SetBoundingRect(x - size.cx, y, x, y - size.cy);        
            break;  

        default:
            TRACE0("Invalid Text Alignment in SetLocation\n");
            break;
    } //switch

} 

/////////////////////////////////////////////////////////////////////////////
CPoint CGoText::GetLocation()
{
    CSize size = GetSize();
    CPoint pt;
    CRect rect = GetBoundingRect();
    pt = rect.TopLeft();
    
    switch (m_nAlignment) {
        case TextTopLeft:   // left align
            // already done
            break;  

        case TextTopMiddle: {   // center align
            pt.x = pt.x + (size.cx/2);
            break;  
            }
        case TextTopRight:  // right align
            pt.x = rect.right;      
            break;  

        default:
            TRACE0("Invalid Text Alignment in GetLocation\n");
            break;
    } //switch
    return pt;
}

/////////////////////////////////////////////////////////////////////////////
// CGoText diagnostics

#ifdef _DEBUG
void CGoText::AssertValid() const
{
    CGoObject::AssertValid();
}

void CGoText::Dump(CDumpContext& dc) const
{
    CGoObject::Dump(dc);
    if (!IsEditable()) dc << _T(", noEdit");
    dc << _T(" '") << m_sString << _T("'");
}

#endif //_DEBUG 


/////////////////////////////////////////////////////////////////////////////
void CGoText::Serialize(CArchive& ar)
{
    if (ar.IsStoring())
    {
        CGoObject::Serialize(ar);
        ar << m_sString;
        ar << (WORD) m_nWeight;
        ar << (WORD) m_nAlignment;
        ar << (WORD) m_nHeightLine;
        ar << (WORD) m_nWidthLine;
        ar << (WORD) m_wTextFlags;
        ar << m_sFaceName;      
        ar << m_clrText;
        ar << m_clrBack;
        ar << (WORD) m_nBkMode;
    }
    else
    {
        CGoObject::Serialize(ar);
        ar >> m_sString;
        WORD w;
        ar >> w;
        m_nWeight = w;
        ar >> w;
        m_nAlignment = w;
        ar >> w;
        m_nHeightLine = w;
        ar >> w;
        m_nWidthLine = w;
        ar >> w;
        m_wTextFlags = w;        
        ar >> m_sFaceName;  
        ar >> m_clrText;
        ar >> m_clrBack;
        ar >> w;
        m_nBkMode = w;
    }
}
                             
