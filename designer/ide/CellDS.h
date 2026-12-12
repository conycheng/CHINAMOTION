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
 
#ifndef _CELLDS_H
#define _CELLDS_H

class CCellDS : public CCellObject
{
public:
	DECLARE_SERIAL_CELL(CCellDS)

public:
	CCellDS();
	CCellDS(CString strCellName,UINT nCellID);	
	virtual ~ CCellDS();
public:
    virtual void Serialize(CArchive& ar);
	
public:
	BOOL  createNode(CPoint loc);
	virtual void  doDlg();
	virtual void  mkKVP();	
private:

	//Dialog成员数据,这些成员数据最终生成KVPairs。
	CString	m_strDBName;
	CString	m_strPasswd;
	CString	m_strUser;

};
	
#endif //_CELLDS_H