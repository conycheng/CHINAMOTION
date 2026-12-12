/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// SCEDoc.h : interface of the CSCEDoc class
//
/////////////////////////////////////////////////////////////////////////////

#if !defined(AFX_SCEDOC_H__E102A6D0_74B8_4815_B9C9_C83CCD3928B4__INCLUDED_)
#define AFX_SCEDOC_H__E102A6D0_74B8_4815_B9C9_C83CCD3928B4__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

//DengJian added begin
#include <stack>
#include <deque>

#include "godoc.h"
class CGInfo;

class CCompileDlg;
class CRecordNode;
class CCellObject;
class CSCEDoc : public CGoDocument
{
protected: // create from serialization only
	CSCEDoc();
	DECLARE_DYNCREATE(CSCEDoc)

// Operations
public:
	
// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSCEDoc)
	public:
	virtual BOOL OnNewDocument();
	virtual void Serialize(CArchive& ar);
	virtual void OnCloseDocument();
	protected:
	virtual BOOL SaveModified();
	//}}AFX_VIRTUAL

// Implementation
public:
	virtual ~CSCEDoc();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

// Generated message map functions
protected:
	//{{AFX_MSG(CSCEDoc)
		// NOTE - the ClassWizard will add and remove member functions here.
	void OnLinkXml();
		//    DO NOT EDIT what you see in these blocks of generated code !
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

/////////////////////////////////////
//Cell支持方法
/*
public:
	BOOL		 Compile();	
	static  UINT mkCellID();
	CRecordNode *getToLinkedNode(CRecordNode *pNode, UINT nTagIndex); //nTagIndex > 0

private:
	void    stepCompile(CRecordNode *pNode);
	static  UINT nCellID;	
	CCompileDlg  *m_pCompileDlg;
	*/
	public:
	BOOL		 Compile();	
	CRecordNode *getToLinkedNode(CRecordNode *pNode, UINT nTagIndex); //nTagIndex > 0
	static  CGInfo* getGInfo(BOOL bFlag = TRUE);
	CGInfo       *m_pGInfo;

private:
	void    stepCompile(CRecordNode *pNode);
	CCompileDlg  *m_pCompileDlg;
	CObArray      m_CellObjArray;

public:
	CSCEDoc *GetDocument(){return this;}
	//UINT Count(){return nCellID;}
	int iid;

//DengJian added begin 2002/12/10
public:
	BOOL		CreateXML(CFile& f);
//	BOOL		CreateXML(CFile& f,CString &smpName);

private:
	CObArray	m_VisitedCellObjArray;
	void		CreateCellXML(CFile& f,CCellObject *pObj);
	void		LogMe(CFile& f,UINT nTags,CString s);
	CString		KVPReplace(CString src);
	CString		entityReplace(CString src,CString spstr);
public:
	int			getCellObjCount();
//DengJian added end
	
//get from zjb 2003-1-22 by zhst:begin
	
private:
	int     m_nCplWarnCounts;
	void    CompileCell(CRecordNode *pNode);
	CObArray	  m_ComiledObjArray; //防止编译死循环
	CObArray	  m_BuildedObjArray; //防止生成XML死循环

	//void    CreateCellXML(CCellObject *pObj);
	std::stack<CString> m_StringStack;

	BOOL  FindObj(CObArray* pObjArray,CCellObject *pObj);
	BOOL  GetCellKVP(CCellObject *pObj,UINT nIndex,CString &strKVP);

//get from zjb 2003-1-22 by zhst:end

};

class CPaletteDoc : public CGoDocument
{
protected: // create from serialization only
	CPaletteDoc();
	DECLARE_DYNCREATE(CPaletteDoc)

// Operations
public:
	
// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSCEDoc)
	public:
	virtual BOOL OnNewDocument();
	virtual void Serialize(CArchive& ar);
	virtual void OnCloseDocument();
	protected:
	virtual BOOL SaveModified();
	//}}AFX_VIRTUAL
	CRecordNode *getToLinkedNode(CRecordNode *pNode, UINT nTagIndex); //nTagIndex > 0

// Implementation
public:
	virtual ~CPaletteDoc();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

// Generated message map functions
protected:
	//{{AFX_MSG(CSCEDoc)
		// NOTE - the ClassWizard will add and remove member functions here.
		//    DO NOT EDIT what you see in these blocks of generated code !
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

public:
	BOOL SetName();
	CPaletteDoc *GetDocument(){return this;}
	static  UINT mkCellID();
	static  UINT nCellID;	
//	static  CGInfo* getGInfo();
	CGInfo       *m_pGInfo;
public:
	void OnSettings();
	void CreateXML();
//dengjian added end
//dengjian added begin
	public:
	void CreateSMPRelation(CFile& f);
//	void CreateXML();
	BOOL Compile();
private:
	void SMP2SMP(CFile& f,CCellObject *pCurrentNode);
	void WriteFollowElement(CMapStringToString *map,CFile& f);
private:
	CObArray      m_CellObjArray;
//dengjian added end

public:
	CString m_VSPID;
	CString m_ServiceID;
	CString m_FeeCode;
	CString m_Introduction;
private:
	CString m_FeeType;
	CString m_FeeUserType;

public:
	BOOL JudgeSettings(CString &msg);
	BOOL SMPJudgeFlag();
	
	CString GetFeeType(){	
		CString m_SMPFeeType;
		m_SMPFeeType = m_FeeType.Left(2);
		return m_SMPFeeType;
		}
	CString GetFeeUserType(){
		CString m_SMPFeeUserType;
		m_SMPFeeUserType = m_FeeUserType.Left(1);
		return m_SMPFeeUserType;
		}
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SCEDOC_H__E102A6D0_74B8_4815_B9C9_C83CCD3928B4__INCLUDED_)
