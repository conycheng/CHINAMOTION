/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/******************************************************************
 *     润迅短信业务中间件SCE CM Short Message Short Middleware SCE
 *     Code: curber.     Date: 2002-11-25.
 *     Note
 *         Modify: 
 *
 *****************************************************************/
 
#ifndef _CELLVAR_H
#define _CELLVAR_H

class CCellVar : public CCellObject
{
public:
	DECLARE_SERIAL_CELL(CCellVar)

public:
	CCellVar();
	CCellVar(CString strCellName,UINT nCellID);	
	virtual ~ CCellVar();
public:
    virtual void Serialize(CArchive& ar);
	
public:
	BOOL  createNode(CPoint loc);
	virtual void  doDlg();
	virtual void  mkKVP();	
private:

	//Dialog成员数据,这些成员数据最终生成KVPairs。
	CString	m_strVarName;
	CString	m_strVarType;
	CString	m_strVarValue;

};
	
#endif //_CELLVAR_H