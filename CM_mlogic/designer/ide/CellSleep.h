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
 
#ifndef _CELLSLEEP_H
#define _CELLSLEEP_H

class CCellSleep : public CCellObject
{
public:
	DECLARE_SERIAL_CELL(CCellSleep)

public:
	CCellSleep();
	CCellSleep(CString strCellName,UINT nCellID);	
	virtual ~ CCellSleep();
public:
    virtual void Serialize(CArchive& ar);
	
public:
	BOOL  createNode(CPoint loc);
	virtual void  doDlg();
	virtual void  mkKVP();	
private:

	//Dialog成员数据,这些成员数据最终生成KVPairs。
	UINT	m_nPeriod;

};
	
#endif //_CELLSLEEP_H