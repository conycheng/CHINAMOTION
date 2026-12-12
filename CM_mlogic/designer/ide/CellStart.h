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
 
#ifndef _CELLSTART_H
#define _CELLSTART_H

class CCellStart : public CCellObject
{
public:
	DECLARE_SERIAL_CELL(CCellStart)

public:
	CCellStart();
	CCellStart(CString strCellName,UINT nCellID);	
	virtual ~ CCellStart();

public:
    virtual void Serialize(CArchive& ar);

public:
	BOOL  createNode(CPoint loc);
	virtual void doDlg();	
	void  mkKVP();
	
private:

};
	
#endif //_CELLRECVMSG_H