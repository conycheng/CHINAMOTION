/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef __CELLSMP_H__
#define __CELLSMP_H__

#include "GoRecNod.h"

#include "Base.h"
#include "CellObject.h"


#include "GoRecNod.h"

#include "Base.h"
#include "CellObject.h"

typedef struct
{
		CString Name;
		CString RecvMsg;
}FOLLOW;

typedef std::map<long,FOLLOW> FollowList;

class CCellSMP : public CCellObject
{
	DECLARE_SERIAL_CELL(CCellSMP)
public:
	CCellSMP();
	virtual ~CCellSMP();
	CCellSMP(CString strCellName,UINT nCellID);	

public:
    virtual void Serialize(CArchive& ar);

public:
	BOOL  createNode(CPoint loc);
	virtual void doDlg();	
	void  mkKVP();
private:
	CString m_nName;
	CString m_nFlag;
	FollowList m_nFollowList;
public:
	void SetName(CString strName){m_nName = strName;}
	CString GetName(){return m_nName;}
public:
	UINT GetCellID(){return m_nCellID;};
	FollowList GetList(){return m_nFollowList;}
	void SetList(FollowList fList){m_nFollowList = fList;}
};
#endif __CELLSMP_H__