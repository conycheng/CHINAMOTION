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
 
#ifndef _CELLFILE_H
#define _CELLFILE_H

class CCellFile : public CCellObject
{
public:
	DECLARE_SERIAL_CELL(CCellFile)

public:
	CCellFile();
	CCellFile(CString strCellName,UINT nCellID);	
	virtual ~ CCellFile();
public:
    virtual void Serialize(CArchive& ar);
	
public:
	BOOL  createNode(CPoint loc);
	virtual void  doDlg();
	virtual void  mkKVP();	
private:

	//Dialog成员数据,这些成员数据最终生成KVPairs。
	BOOL	m_bEncode;
	CString	m_strFileName;
	CString	m_strSaveVar;

};
	
#endif //_CELLFILE_H