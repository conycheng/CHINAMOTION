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

// goport.h : interface of the CGoPort class

#ifndef _GOPORT_H_
#define _GOPORT_H_

#include "godll.h"
#include "goobject.h"

/////////////////////////////////////////////////////////////////////////////
// class CGoPort
//

//:defines one of the endpoints of a CGoLink object
//CGoPort is abstract, all applications will have at least one override of CGoPort.
//<p>
//Example of creating a Port:<p>
//      
//  m_pInPort = new CRecordPort(GetTopLeft(), m_nBitMapIdIn, PSLeft, PSRight, m_nIndex);<br>
//  m_pInPort->Initialize(); <br>
//  RecNode()->AddChildAtTail(m_pInPort); // add to Node
//<p>
//See the CD1GoPort in Demo1/d1goport.cpp for an example of how to override the proper methods to 
//add your bitmaps for the ports.



class CLASS_DECL_GODLL CGoPort : public CGoObject
{
    DECLARE_SERIAL_EXTDLL(CGoPort)
    friend class CGoLink;

public:
    CGoPort();
    //:Constructor
    CGoPort(CPoint point, int nBitMapId, int nToSide, int nFromSide);
    //:Constructor
    //!param:point - top left of port
    //!param:nBitMapId - index into strip of bitmaps
    //!param:nToSide - one of {PSNone, PSTop, PSRight, PSBottom, PSLeft}
    //!param:nFromSide - one of {PSNone, PSTop, PSRight, PSBottom, PSLeft}

    //The nBitmapId parameter is an index into a strip of bitmaps 
    //that the CGoAppMixIn class owns. The nToSide and nFromSide take the 
    //values: {PSNone, PSTop, PSRight, PSBottom, PSLeft}.  These values 
    //give a hint to a link about which direction to leave from or apprach 
    //to when creating the path of the link.  For example, setting 
    //nToSide = PSLeft will cause a link coming "to" this port to attach 
    //to the left side of the port.

    virtual void Initialize();
    //:Initialization (You must call Initialize)
       
    virtual ~CGoPort();
    //:Destructor
    virtual CGoObject* Copy() const;
    //: create a copy of this
    static void AppRunDown();
    //:Deletes the bitmaps in use
    //called from CGoAppMixIn::ExitGoInstance()

/* Port Bitmap handlers */

    virtual int PortMax();             
    //: Must be overriden
    virtual int GetPortWidth();        
    //: override to set width for particular port BitmapID
    //default is 16
    virtual int GetPortHeight();       
    //: override to set height for particular port BitmapID
    //default is 16
    virtual int GetPortOffset();       
    //: override to set offset to a particular port BitmapID
    //default is 16*m_nBitmapId

    virtual int GetBitmapId();  
    //:returns this ports offset into bitmap images
    virtual void SetBitmapId (int nBitmapId); 
    //:sets offset into bitmap images

    BOOL IsValidLink();
    //:Internal method - returns whether this is a valid link for link creation operation in progress
    //Called from the View when the user is in the process of creating a link.
    void SetValidLink(BOOL bValid);
    //:Internal method - sets the ValidLink status
    CObList* GetLinks() {return &m_oblistLinks;}
    //:returns the list of links

protected:

/* Attributes */

    virtual CBitmap* GetPortBitmap();
    //:Override to support port bitmap
	virtual CBitmap* GetPortBitmapMask();
    //:Override to support port bitmap mask
private:
    void InitSize();
    //:called by Initialize

public:

/* Implementation */

protected:
    
    static CBitmap*     m_pPortBitmap;   
    //:the bitmap "strip" with all the port bitmaps
	static CBitmap*     m_pPortBitmapMask; 
    //:corresponding mask bitmap for transparent blits
    //:
    int         m_nFromSide;            //:determines initial direction an link takes (outbound)
    int         m_nToSide;  //:determines final direction an link takes (inbound)
    int         m_nBitmapId;    //:index into bitmap array
    
    int         m_nWidth;   //:width of this port
    int         m_nHeight;  //:height of this port
    
    CObList     m_oblistLinks;          //:list of associated links

private:
    BOOL        m_bValidLink;           // not archived - set on each mouse down on a source port
    BOOL        m_bUserCreatedLinks;    // mouse down starts link if TRUE

	static	int m_nScaleNoDraw;
	static	int m_nScaleFakeDraw;
    
/* Operations */

public:
    virtual BOOL DrawObject(CDC* pDC);
    //:Draws the object 
    //!param:pDC - device context to use for drawing to the view.
    
    virtual CPoint GetLinkPoint(int nSide);
    //:returns the x,y point to connect a link to for the side indicated
    //!param: nSide - one of PSNone, PSTop, PSRight, PSBottom, PSLeft
    //This method is called from GetFromLinkPoint and GetToLinkPoint.
    virtual CPoint GetFromLinkPoint();
    //:returns the connection point for a link coming From this port
    virtual CPoint GetToLinkPoint();
    //:returns the connection point for a link coming To this port
    
    virtual int GetLinkDir(int nSide);
    //:maps side into angle
    //!param: nSide - one of PSNone, PSTop, PSRight, PSBottom, PSLeft
    //Returns the initial angle for a link connected to a side.
    //For PSNone, returns -1.  For PSRight: 0, for PSTop: 90, PSLeft: 180, PSBottom: 270. 
    virtual int GetFromLinkDir();
    //:calls GetLinkDir with the ports "From" side
    virtual int GetToLinkDir();
    //:calls GetLinkDir with the ports "To" side
    virtual int GetMinXOffset() {return 0;}
    //:overridable - returns 0 by default.
    //CGoLink calls this function to ask "how far should the first segment of the link be".  This would let a port 
    //that has a label, for example, use the length of the label to set the links first segment.

    
    int GetFromSide() {return m_nFromSide;}
    //:returns the "From" side
    int GetToSide() {return m_nToSide;}
    //:returns the "To" side
    int SetFromSide(int nNewSide);
    //:sets the "From" side
    int SetToSide(int nNewSide);
    //:set the "To" side

    BOOL GetUserCreatedLinks() {return m_bUserCreatedLinks;}
    //:Returns whether a mouse down on this port allows the start of a link creation.
    void SetUserCreatedLinks(BOOL bCan) {m_bUserCreatedLinks = bCan;}
    //:Sets whether a mouse down on this port allows the start of a link creation.
    //!param: bCan - TRUE to allow links
    //The default is TRUE for newly created ports.
    
    virtual void GeometryChange(CRect* pRectPrevious);      
    //:called when object moved/resized
    void PortChanged();
    //:Tell CGoLinks that port has moved.

private:
    virtual void AddLink(CGoObject* pLink);       
    //:should only be called from Link
    virtual void RemoveLink(CGoObject* pLink);
    //:should only be called from Link

/* Helper functions */
 
    void Measure(CDC* pDC);                         
    //:Internal - Calculate size
    void Measure();
    //:Internal - Calculate size
    
public:
    virtual void Serialize(CArchive& ar);
    //:Serialization support
};
 
//////////////////////////////////////////////////////////////////////////////////////

#endif //  _GOPORT_H_
