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
 
#ifndef _GINFO_H
#define _GINFO_H

#include "Base.h"

#include <map>

class CGInfo : public CObject
{
public:
	DECLARE_SERIAL_CELL(CGInfo)
public:
	CGInfo();
	virtual ~CGInfo();
	
//	static CGInfo * getGInfo(){ return &m_GInfo; }
//	static CGInfo   m_GInfo;
public:
    virtual void Serialize(CArchive& ar);	

public:
	UINT 		mkCellID(){ return m_nCellID++; }

	BOOL        addVarName(CString strVarName,VAR_TYPE vartype);
	BOOL        delVarName(CString strVarName);
	CStringList& getVarName(VARTYPE vartype = XMLNULL); //XMLNULL for All Variable.
	BOOL        haveVarName(CString strVarName,VAR_TYPE &type);

	BOOL        addCellName(CString strCellName,SMETYPE smetype);
	BOOL        delCellName(CString strCellName); 
	CStringList& getCellName(SMETYPE smetype = SME_NULL); //SME_NULL for All CellName
	BOOL        haveCellName(CString strCellName)  { return m_CellNameList.Find(strCellName) != 0; }

	UINT 		m_nCellID;	
	CStringList m_DataTypeList; //视图中数据类型列表:INT，STRING，FLOAT，DATE, BOOL

private:
	CStringList m_CellNameList;					//视图中Cell名字列表
	std::map<CString, SMETYPE> m_hashCellType;  //每个名字对应的SME类型

	CStringList m_SysVarNameList;                  //系统变量名列表	
	CStringList m_UserVarNameList;                  //变量名列表	
	std::map<CString, VAR_TYPE>  m_hashVarType;	//每个变量对应的VAR类型
public:
	static long version;
};

#endif   //_GINFO_H