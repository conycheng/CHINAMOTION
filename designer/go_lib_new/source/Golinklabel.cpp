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

// golinklabel.cpp : implementation of the CGoLabeledLink class
//   

// This class adds new features to CGoLink

#include "gostdafx.h"
#include "go.h"       
#include "gotext.h"
#include "goport.h"
#include "godoc.h"

// this class
#include "golinklabel.h"

#ifdef _DEBUG
#undef THIS_FILE
static char BASED_CODE THIS_FILE[] = __FILE__;
#endif


#define XLABEL_OFFSET 10
#define YLABEL_OFFSET 5

/////////////////////////////////////////////////////////////////////////////
// CGoLabeledLink

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoLabeledLink, CGoLink, VERSIONABLE_SCHEMA|4)

/////////////////////////////////////////////////////////////////////////////
CGoLabeledLink::CGoLabeledLink()
{
    // this empty constructor should be used by serialization only
}

/////////////////////////////////////////////////////////////////////////////
CGoLabeledLink::CGoLabeledLink(CGoPort* pFrom, CGoPort* pTo) : CGoLink(pFrom, pTo)
{   
	AutoStroke();
}

/////////////////////////////////////////////////////////////////////////////
CGoLabeledLink::CGoLabeledLink(CGoPort* pFrom, CGoPort* pTo, const CString& sLabel) : CGoLink(pFrom, pTo)
{   
	
	AddLabel(CreateLabel(sLabel));
	
	AutoStroke();
}

/////////////////////////////////////////////////////////////////////////////
CGoLabeledLink::CGoLabeledLink(CGoPort* pFrom, CGoPort* pTo, const CString& sLabelfrom, const CString& sLabelto) : CGoLink(pFrom, pTo)
{   
	AddLabel(CreateLabel(sLabelfrom));
	AddLabel(CreateLabel(sLabelto));
	AutoStroke();
}

/////////////////////////////////////////////////////////////////////////////
CGoLabeledLink::~CGoLabeledLink()
{
	//  iterate labels and delete them

    for (POSITION pos = m_oblistLabels.GetHeadPosition(); pos != NULL; ) 
    {
        CGoLinkText* pLabel =(CGoLinkText*) m_oblistLabels.GetNext(pos);
        ASSERT(pLabel->IsKindOf(RUNTIME_CLASS(CGoLinkText)));
        RemoveLabel(pLabel);
		delete pLabel;
    }   
    ASSERT(m_oblistLabels.IsEmpty());  
}

/////////////////////////////////////////////////////////////////////////////
void CGoLabeledLink::SetDocument(CGoDocument* pDocument)
{	
	// call base class
	CGoLink::SetDocument(pDocument);

    // will be called here with pDocument == NULL on a delete link
    if (pDocument == NULL) return;

	// now add partner labels
    for (POSITION pos = m_oblistLabels.GetHeadPosition(); pos != NULL; ) 
    {
        CGoLinkText* pLabel =(CGoLinkText*) m_oblistLabels.GetNext(pos);
        ASSERT(pLabel->IsKindOf(RUNTIME_CLASS(CGoLinkText)));
        POSITION pos = pDocument->Find(this);   // find link in doc
		if (pos) 
        {
            // insert label just after link, so it draws above it.
            pDocument->InsertObjectAfter(pos, pLabel);
        }
        else 
        {   // punt
            pDocument->AddObjectAtTail(pLabel);   // will draw label dead last
        }
    }   
} 

/////////////////////////////////////////////////////////////////////////////
void CGoLabeledLink::AutoStroke()
{
	CGoLink::AutoStroke();

    // and drag along the label

    //LayoutLabel(cx+XLABEL_OFFSET, cy-YLABEL_OFFSET);
    LayoutLabels();

}

///////////////////////////////////////////////////////////////////////////
CGoLinkText* CGoLabeledLink::CreateLabel(const CString& sLabel, BOOL isEditable)
{
	// override this method to change the default appearance of the label
    CGoLinkText* pLabel = new CGoLinkText(GetFromPort()->GetTopLeft(), CSize(0,50), sLabel,
        NULL, FW_NORMAL, FALSE, FALSE, TextTopLeft, FALSE, isEditable);
	ASSERT(pLabel);
    
    // problem here pLabel->SetBkColor(pDoc->GetPaperColor()); //** may not have doc here
    return pLabel;
}

///////////////////////////////////////////////////////////////////////////
void CGoLabeledLink::AddLabel(CGoLinkText* pLabel)
{
	pLabel->SetPartner(this);
    m_oblistLabels.AddTail(pLabel);   

	// if link is in doc, but label isn't...
	if ((GetDocument() != NULL) && (pLabel->GetDocument() == NULL))
	{
        POSITION pos = GetDocument()->Find(this);   // find link in doc
		if (pos) 
        {   // insert label just after link, so it draws above it.
            GetDocument()->InsertObjectAfter(pos, pLabel);
        }
        else 
        {   // punt
            GetDocument()->AddObjectAtTail(pLabel);   // will draw label dead last
        }
	}
    LayoutLabels();
}

///////////////////////////////////////////////////////////////////////////
void CGoLabeledLink::RemoveLabel(CGoLinkText* pLabel)
{
    POSITION pos;  
    if( ( pos = m_oblistLabels.Find( pLabel ) ) != NULL ) // Find Object in list
    {                                        
        m_oblistLabels.RemoveAt(pos);
    }
    else
        TRACE0("CGoLabeledLink, Error removing label from link\n");

    pLabel->SetPartner(NULL);	// tell partner not to delete us 
}

///////////////////////////////////////////////////////////////////////////
void CGoLabeledLink::OnLabelEdited(CGoLinkText* pLabel, CGoView* pView)
{
	// no-op - just a hook for CGoLabeledLink derived classes
}

/////////////////////////////////////////////////////////////////////////////
void CGoLabeledLink::LayoutLabels()
{
	int nCount = m_oblistLabels.GetCount();
	int nCur = 0;

    for (POSITION pos = m_oblistLabels.GetHeadPosition(); pos != NULL; ) 
    {
        CGoLinkText* pLabel =(CGoLinkText*) m_oblistLabels.GetNext(pos);
        ASSERT(pLabel->IsKindOf(RUNTIME_CLASS(CGoLinkText)));
		LayoutLabel(pLabel, nCur, nCount);
    }   
}

/////////////////////////////////////////////////////////////////////////////
void CGoLabeledLink::LayoutLabel(CGoLinkText* pLabel, int nCur, int nCount)
{
	int x=0,y=0;

	// this is a simple default layout routine.  It handles the cases of one and two labels.
	// override this virtual function if you need to do something fancier.
	
    switch (nCount) 
	{
		case 1:
		{
			// this is label 1 of 1, center.
			int p = 0;	// for 2 point stroke
			if (NumPoints() > 2) p = 1;	// for 4 point stroke

			CPoint pt1 = GetPoint(p++);
			CPoint pt2 = GetPoint(p);

			x = pt1.x + ((pt2.x - pt1.x)/2) - (pLabel->GetWidth()/2);
			y = pt1.y + ((pt2.y - pt1.y)/2) + (pLabel->GetHeight()/2);

			break;
		}
		case 2:
		{
			switch (nCur) 
			{
				case 1:
					// this is label 1 of 2, put at From port
				case 2:
					// this is label 1 of 2, put at To port
				default:
					ASSERT(FALSE);
				break;
			}
		}

		default:
			TRACE0("Too many labels for this LayoutLabel method\n");
	}	
	
	pLabel->SetLocation(x, y);
}

/////////////////////////////////////////////////////////////////////////////
void CGoLabeledLink::Serialize(CArchive& ar)
{
    CGoLink::Serialize(ar);
    m_oblistLabels.Serialize(ar);


    if (ar.IsStoring())
    {

        //ar << m_pLabel;
    }
    else
    {
        //ar >> m_pLabel;
    }
}

/////////////////////////////////////////////////////////////////////////////
// 

// Each time we change what gets serialized, we change the
// schema number.
IMPLEMENT_SERIAL(CGoLinkText, CGoText, 2)

/////////////////////////////////////////////////////////////////////////////
CGoLinkText::CGoLinkText()
{
    // this empty constructor should be used by serialization only
    m_pPartner = NULL;
}

/////////////////////////////////////////////////////////////////////////////
CGoLinkText::CGoLinkText(CPoint location, CSize size, LPCTSTR pString, 
        LPCTSTR pFaceName, int nWeight, BOOL bUnderline, 
        BOOL bItalic, int nAlignment, BOOL bMultiLine, BOOL bEditable) : 
    CGoText(location, size, pString, pFaceName, nWeight, bUnderline, bItalic, nAlignment, bMultiLine, bEditable)
{ 
    m_pPartner = NULL;
	SetNoLayout(TRUE);		    // tells autolayout algorithm hands off
    SetBkColor(RGB(255,255,255));    // force to white background
}     

CGoLinkText::~CGoLinkText()
{
	// Take partner with us unless partner pointer already cleared
    if (m_pPartner) {
        ((CGoLabeledLink*)m_pPartner)->RemoveLabel(this); // tell partner not to delete us back
    }
	delete m_pPartner;	// NULL link a no-op
    m_pPartner = NULL;
}

/////////////////////////////////////////////////////////////////////////////
void CGoLinkText::SetPartner(CGoObject* pObject)        
{
    // partner object gets selection
    // partner object is deleted if we are.

    m_pPartner = pObject;
}

/////////////////////////////////////////////////////////////////////////////
CGoObject* CGoLinkText::RedirectSelection()
{
    if (m_pPartner) 
        return m_pPartner;
    else
        return this;
}

/////////////////////////////////////////////////////////////////////////////
void CGoLinkText::Serialize(CArchive& ar)
{
    CGoText::Serialize(ar);
    if (ar.IsStoring())
    {       
        ar << m_pPartner;
    }
    else
    {
        ar >> m_pPartner;
    }
}

/////////////////////////////////////////////////////////////////////////////
void CGoLinkText::SetUpdateNeeded(BOOL bFlag)
{
	// Call parent class
	CGoText::SetUpdateNeeded(bFlag);

    if (m_pPartner) {
        ((CGoLabeledLink*)m_pPartner)->LayoutLabels(); // tell partner not to delete us back
    }
}

/////////////////////////////////////////////////////////////////////////////
void CGoLinkText::DoEndEdit(CGoView* pView)
{
    // Call superclass
    CGoText::DoEndEdit(pView);

    // Tell the node we've been edited
    if (m_pPartner) {
		((CGoLabeledLink*)m_pPartner)->OnLabelEdited(this, pView);
	}
}
