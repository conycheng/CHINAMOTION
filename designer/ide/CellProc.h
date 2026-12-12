/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/******************************************************************
 *     润迅短信业务中间件SCE CM Short Message Short Middleware SCE
 *     Code: curber.     Date: 2002-11-08.
 *     Note
 *         Modify: 
 *
 *****************************************************************/
 
#ifndef _CELLPROC_H
#define _CELLPROC_H

#include "base.h"


class CCellProc : public CCellObject
{
public:
	DECLARE_SERIAL_CELL(CCellProc)

public:
	CCellProc();
	CCellProc(CString strCellName,UINT nCellID);	
	virtual ~ CCellProc();
public:
    virtual void Serialize(CArchive& ar);
	
public:
	BOOL  createNode(CPoint loc);
	virtual void  doDlg();
	virtual void  mkKVP();	
private:

	//Dialog成员数据,这些成员数据最终生成KVPairs。
	CString	m_strDS;
	CString	m_strName;
	CString	m_strParams[MAX_PARAM_COUNTS][3];	

	UINT    m_nParamCounts;

};
	
#endif //_CELLPROC_H