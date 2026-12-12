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
 
#ifndef _CELLDLLCALL_H
#define _CELLDLLCALL_H

#include "base.h"

class CCellDllCall : public CCellObject
{
public:
	DECLARE_SERIAL_CELL(CCellDllCall)

public:
	CCellDllCall();
	CCellDllCall(CString strCellName,UINT nCellID);	
	virtual ~ CCellDllCall();
public:
    virtual void Serialize(CArchive& ar);
	
public:
	BOOL  createNode(CPoint loc);
	virtual void  doDlg();
	virtual void  mkKVP();	
private:

	//Dialog成员数据,这些成员数据最终生成KVPairs。
	CString	m_strFunction;	
	CString	m_strLib;
	CString	m_strParams[MAX_PARAM_COUNTS][3];	

};
	
#endif //_CELLDLLCALL_H