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

// gometa.h : interface of the CGoMetaFile class

#ifndef _GOMETA_H_
#define _GOMETA_H_

#include "godll.h"
#include "goobject.h" 
#include "gobmcach.h"

/////////////////////////////////////////////////////////////////////////////
// class CGoMetaFile
//

//:display .WMF file
//<p>
//To create a new metafile:
//<br>CGoBitmap* pBM = new CGoMetaFile(CPoint(100, -100), CSize(50,50), "meta.wmf", TRUE);
//

class CLASS_DECL_GODLL CGoMetaFile : public CGoObject
{
public:
    CGoMetaFile();
    DECLARE_SERIAL_EXTDLL(CGoMetaFile)
    //:Null Constructor
    CGoMetaFile(CRect* pRect, const CString& pMetaFile);
    //:Constructor with CRect and metafile
    CGoMetaFile(CPoint location, CSize size, const CString& pMetaFile, BOOL bMaintainAspect);
    //:Constructor with location, size, metafile, and Aspect ratio flag
    virtual ~CGoMetaFile();
    //:Destructor
    virtual CString MetaFileName() const;
    //:returns metafile name
    virtual CString SetMetaFileName(const CString& sNewMetaFileName);
    //:sets the metafile name

    virtual float AspectRatio() {return m_fAspectRatio;}
    //:returns the aspect ration from a placeable metafile

    virtual CGoObject* Copy() const;
    //:make a copy of this

/* Attributes */
private:
    CString             m_sMetaFileName;        //: metafile name from palette
    CGoBitmapCacheDesc* m_pBitmapDesc;          //: bitmap cache pointer
    float               m_fAspectRatio;         //: Aspect Ratio. (multipy height time this number for width)
    BOOL                m_bMaintainAspect;      //: maintain aspect ratio flag.

public:

/* Operations */
public:
    virtual BOOL DrawObject(CDC* pDC);
    //:draw this metafile
    virtual void GeometryChange(CRect* pRectPrevious);
    //:override to handle move or resize

#ifdef _DEBUG
    virtual void AssertValid() const;
    //:debug support
    virtual void Dump(CDumpContext& dc) const;
    //:debug support
#endif
    
/* Helper functions */
protected:
    BOOL DrawBitmap(CDC* pDC, int nScale);
    //:Internal method for drawing from cache
    BOOL CreateBitmap(CDC* pDC);
    //:Internal method for creating bitmap cache
    void ClearBitmapCache(int width, int height);
    //:Internal method for managing cache

#ifdef VERYLARGE
    HENHMETAFILE ReadEnhMetaFile(const CString& sFileName);
    //:unsupported - read enhanced metafile
#endif
    
public:
    virtual void Serialize(CArchive& ar);
    //:Serialization support
    static float GetAspectRatio(const CString& lpFileName);
    //:read aspect ratio for given file.
};
 
//////////////////////////////////////////////////////////////////////////

#endif // _GOMETA_H_ 
