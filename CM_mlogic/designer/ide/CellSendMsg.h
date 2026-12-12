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
 
#ifndef _CELLSENDMSG_H
#define _CELLSENDMSG_H

class CCellSendMsg : public CCellObject
{
public:
	DECLARE_SERIAL_CELL(CCellSendMsg)

public:
	CCellSendMsg();
	CCellSendMsg(CString strCellName,UINT nCellID);	
	virtual ~ CCellSendMsg();
public:
    virtual void Serialize(CArchive& ar);
	
public:
	BOOL  createNode(CPoint loc);
	virtual void  doDlg();
	virtual void  mkKVP();	
private:

	//Dialog成员数据,这些成员数据最终生成KVPairs。
	BOOL	m_bDecode;
	CString	m_strContent;
	CString	m_strSendTo;

};
	
#endif //_CELLSENDMSG_H