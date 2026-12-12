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
 
#ifndef _CELLRECVMSG_H
#define _CELLRECVMSG_H

#include "base.h"


class CCellRecvMsg : public CCellObject
{
public:
	DECLARE_SERIAL_CELL(CCellRecvMsg)

public:
	CCellRecvMsg();
	CCellRecvMsg(CString strCellName,UINT nCellID);	
	virtual ~ CCellRecvMsg();
public:
    virtual void Serialize(CArchive& ar);
	
public:
	BOOL  createNode(CPoint loc);
	virtual void  doDlg();
	virtual void  mkKVP();	
private:

	//Dialog成员数据,这些成员数据最终生成KVPairs。
	CString	m_strCmd;
	BOOL    m_bSensitivity; 
	UINT	m_nParamCounts;
	CString	m_strSeperate;
	CString	m_strParams[MAX_PARAM_COUNTS][2];	

	//记录RecvMsg中哪些是要新增加的变量
	BOOL	m_bNewVar[MAX_PARAM_COUNTS];
};
	
#endif //_CELLRECVMSG_H