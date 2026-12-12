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
 *         Modify: 增加 m_bMMS ,strMMS_ID 用来支持 MMS 
 *					zhst  Date: 2003-11-13
 *				
 *					
 *
 *****************************************************************/
 
#ifndef _CELLSENDMMS_H
#define _CELLSENDMMS_H

class CCellSendMMS : public CCellObject
{
public:
	DECLARE_SERIAL_CELL(CCellSendMMS)

public:
	CCellSendMMS();
	CCellSendMMS(CString strCellName,UINT nCellID);	
	virtual ~ CCellSendMMS();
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

	// 新增加2003-11-13
	CString m_strMMS_ID;
	CString m_strMMSContent;
	// 2003-11-13 
public:
	//新加的复制粘贴功能：2003-6-18
	CCellSendMMS* CloneAttrs(CCellSendMMS* old);
	//新加的复制粘贴功能：2003-6-18

};
	
#endif //_CELLSENDMSG_H