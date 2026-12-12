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
 	
#include "stdafx.h"
#include "Base.h"
#include "GInfo.h"

IMPLEMENT_SERIAL(CGInfo, CObject, 1) 

long CGInfo::version = 20030109;

//2003-06-04

CGInfo::CGInfo()
{
	m_nCellID = 0;
//增加系统变量
	m_SysVarNameList.AddTail("@VSP_ID");
	m_hashVarType.insert(std::make_pair(CString("@VSP_ID"),XMLSTRING));

	m_SysVarNameList.AddTail("@SERVICE_ID");
	m_hashVarType.insert(std::make_pair(CString("@SERVICE_ID"),XMLSTRING));

	m_SysVarNameList.AddTail("@FEE_USER_TYPE");
	m_hashVarType.insert(std::make_pair(CString("@FEE_USER_TYPE"),XMLINT));	

	m_SysVarNameList.AddTail("@FEE_TYPE");
	m_hashVarType.insert(std::make_pair(CString("@FEE_TYPE"),XMLSTRING));

	m_SysVarNameList.AddTail("@FEE_CODE");
	m_hashVarType.insert(std::make_pair(CString("@FEE_CODE"),XMLSTRING));

	m_SysVarNameList.AddTail("@DATA_TYPE");
	m_hashVarType.insert(std::make_pair(CString("@DATA_TYPE"),XMLINT));

	m_SysVarNameList.AddTail("@DATA_ENCODE");
	m_hashVarType.insert(std::make_pair(CString("@DATA_ENCODE"),XMLINT));

	m_SysVarNameList.AddTail("@MOBILE_VENDOR");
	m_hashVarType.insert(std::make_pair(CString("@MOBILE_VENDOR"),XMLINT));

	m_SysVarNameList.AddTail("@MOBILE_MODEL");
	m_hashVarType.insert(std::make_pair(CString("@MOBILE_MODEL"),XMLINT));

	m_SysVarNameList.AddTail("@REGISTERED_DELIVERY");
	m_hashVarType.insert(std::make_pair(CString("@REGISTERED_DELIVERY"),XMLINT));

	m_SysVarNameList.AddTail("@MOT_FLAG");
	m_hashVarType.insert(std::make_pair(CString("@MOT_FLAG"),XMLINT));

	m_SysVarNameList.AddTail("@FEE_MOBILE");
	m_hashVarType.insert(std::make_pair(CString("@FEE_MOBILE"),XMLSTRING));

	m_SysVarNameList.AddTail("@SERVICE_NUM");
	m_hashVarType.insert(std::make_pair(CString("@SERVICE_NUM"),XMLSTRING));

	m_SysVarNameList.AddTail("@CURYEAR");
	m_hashVarType.insert(std::make_pair(CString("@CURYEAR"),XMLINT));

	m_SysVarNameList.AddTail("@CURMONTH");
	m_hashVarType.insert(std::make_pair(CString("@CURMONTH"),XMLINT));

	m_SysVarNameList.AddTail("@CURDAY");
	m_hashVarType.insert(std::make_pair(CString("@CURDAY"),XMLINT));

	m_SysVarNameList.AddTail("@CURHOUR");
	m_hashVarType.insert(std::make_pair(CString("@CURHOUR"),XMLINT));

	m_SysVarNameList.AddTail("@CURMINUTE");
	m_hashVarType.insert(std::make_pair(CString("@CURMINUTE"),XMLINT));

	m_SysVarNameList.AddTail("@CURSECOND");
	m_hashVarType.insert(std::make_pair(CString("@CURSECOND"),XMLINT));

	m_SysVarNameList.AddTail("@CURDATE");
	m_hashVarType.insert(std::make_pair(CString("@CURDATE"),XMLDATE));

	m_SysVarNameList.AddTail("@ORGIMOBILE");
	m_hashVarType.insert(std::make_pair(CString("@ORGIMOBILE"),XMLSTRING));

	m_SysVarNameList.AddTail("@MSGCONTENT");
	m_hashVarType.insert(std::make_pair(CString("@MSGCONTENT"),XMLSTRING));

	m_SysVarNameList.AddTail("@CMD");
	m_hashVarType.insert(std::make_pair(CString("@CMD"),XMLSTRING));


	m_SysVarNameList.AddTail("@INPUTPARAMCOUNTS");
	m_hashVarType.insert(std::make_pair(CString("@INPUTPARAMCOUNTS"),XMLINT));

	m_SysVarNameList.AddTail("@INPUTSEPERATE");	
	m_hashVarType.insert(std::make_pair(CString("@INPUTSEPERATE"),XMLSTRING));

	m_SysVarNameList.AddTail("@DESTMOBILE");
	m_hashVarType.insert(std::make_pair(CString("@DESTMOBILE"),XMLSTRING));

	m_SysVarNameList.AddTail("@MSGSEQ");
	m_hashVarType.insert(std::make_pair(CString("@MSGSEQ"),XMLINT));
	
	m_SysVarNameList.AddTail("@MESSAGE_STATE");
	m_hashVarType.insert(std::make_pair(CString("@MESSAGE_STATE"),XMLSTRING));
	
	m_SysVarNameList.AddTail("@ERROR_CODE");
	m_hashVarType.insert(std::make_pair(CString("@ERROR_CODE"),XMLINT));
	
	m_SysVarNameList.AddTail("@GW_MESSAGE_ID");
	m_hashVarType.insert(std::make_pair(CString("@GW_MESSAGE_ID"),XMLINT));
	
	m_SysVarNameList.AddTail("@FIXED_MESSAGE_STYLE");
	m_hashVarType.insert(std::make_pair(CString("@FIXED_MESSAGE_STYLE"),XMLINT));
	
	m_SysVarNameList.AddTail("@FIXED_SUBSCRIBE_TYPE");
	m_hashVarType.insert(std::make_pair(CString("@FIXED_SUBSCRIBE_TYPE"),XMLINT));
	
	m_SysVarNameList.AddTail("@FIXED_REQUEST_METHOD");
	m_hashVarType.insert(std::make_pair(CString("@FIXED_REQUEST_METHOD"),XMLINT));
	
	m_SysVarNameList.AddTail("@FIXED_AREA_CODE");
	m_hashVarType.insert(std::make_pair(CString("@FIXED_AREA_CODE"),XMLINT));
	
	m_SysVarNameList.AddTail("@FIXED_OPERATION_CODE");
	m_hashVarType.insert(std::make_pair(CString("@FIXED_OPERATION_CODE"),XMLINT));
	
	m_SysVarNameList.AddTail("@FIXED_TOP_FEE");
	m_hashVarType.insert(std::make_pair(CString("@FIXED_TOP_FEE"),XMLINT));
//=======OVER========
	
	
	m_DataTypeList.AddTail("INT");
	m_DataTypeList.AddTail("FLOAT");
	m_DataTypeList.AddTail("STRING");
	m_DataTypeList.AddTail("DATE");
	m_DataTypeList.AddTail("BOOL");

}

CGInfo::~CGInfo()
{
	
}

BOOL  CGInfo::addVarName(CString strVarName,VAR_TYPE vartype)
{
	if(m_UserVarNameList.Find(strVarName)) //变量已经存在.
		return FALSE; 

	if(m_SysVarNameList.Find(strVarName)) //变量已经存在.
		return FALSE; 

	m_UserVarNameList.AddTail(strVarName);	
	m_hashVarType.insert(std::make_pair(strVarName,vartype));	
	
	return TRUE;
}

BOOL  CGInfo::delVarName(CString strVarName)
{
	POSITION pos = m_UserVarNameList.Find(strVarName);
	if(pos){ //变量存在.
		m_UserVarNameList.RemoveAt(pos);		
		m_hashVarType.erase(strVarName);
		return TRUE;
	}
	return FALSE;
}

CStringList& CGInfo::getVarName(VARTYPE vartype)
{
	//XMLNULL for All Variable.
	static CStringList varlist;
	VAR_TYPE type;

	varlist.RemoveAll();
	std::map<CString, VAR_TYPE>::iterator pi;	

	for(pi = m_hashVarType.begin(); pi != m_hashVarType.end(); pi++)
	{
		type = (*pi).second;
		if(vartype == XMLNULL){
			varlist.AddTail((*pi).first);
			continue;
		}
		if(type == vartype)
			varlist.AddTail((*pi).first);
	}
	return varlist;
}

BOOL  CGInfo::addCellName(CString strCellName,SMETYPE smetype)
{
	if(m_CellNameList.Find(strCellName)) //Cell已经存在.
		return FALSE; 

	m_CellNameList.AddTail(strCellName);
	m_hashCellType.insert(std::make_pair(strCellName,smetype));	
	return TRUE;
}

BOOL  CGInfo::delCellName(CString strCellName)
{
	POSITION pos =m_CellNameList.Find(strCellName);
	if(pos){ //Cell存在.
		m_CellNameList.RemoveAt(pos);		
		m_hashCellType.erase(strCellName);
		return TRUE;
	}
	return FALSE;	
}

CStringList& CGInfo::getCellName(SMETYPE smetype)
{ 
	//SME_NULL for All CellName
	static CStringList celllist;
	SMETYPE type;

	celllist.RemoveAll();
	std::map<CString, SMETYPE>::iterator pi;	
	for(pi = m_hashCellType.begin(); pi != m_hashCellType.end(); pi++)
	{
		type = (*pi).second;
		if(smetype == SME_NULL){
			celllist.AddTail((*pi).first);
			continue;
		}

		if(type == smetype)
			celllist.AddTail((*pi).first);
	}
	return celllist;
}

BOOL CGInfo::haveVarName(CString strVarName,VAR_TYPE &type)
{ 
	 std::map<CString, VAR_TYPE>::iterator pv;
	 pv = m_hashVarType.find(strVarName);
	 if(pv != m_hashVarType.end()){
		type = (*pv).second;
		return TRUE;
	 }

	 return FALSE; 
}
	
void CGInfo::Serialize(CArchive& ar)
{
	UINT varcounts = 0;
	UINT cellcounts = 0;
	CString varname,cellname;
	VAR_TYPE vartype;
	SMETYPE celltype;
	std::map<CString, VAR_TYPE>::iterator pv;
	std::map<CString, SMETYPE>::iterator pc;

	m_CellNameList.Serialize(ar);
	m_UserVarNameList.Serialize(ar);
	
	//计算变量个数
	for(pv = m_hashVarType.begin(); pv != m_hashVarType.end(); pv++)
		 varcounts++;
    //计算Cell个数
	for(pc = m_hashCellType.begin(); pc != m_hashCellType.end(); pc++)
		 cellcounts++;

    if (ar.IsStoring())
    {
		ar << m_nCellID;
		ar << varcounts;
		for(pv = m_hashVarType.begin(); pv != m_hashVarType.end(); pv++){
			varname = (*pv).first;
			vartype = (*pv).second;		
			ar << varname;
			ar << (UINT)vartype;
		} //================
		
		ar << cellcounts;
		for(pc = m_hashCellType.begin(); pc != m_hashCellType.end(); pc++){
			cellname = (*pc).first;
			celltype = (*pc).second;		
			ar << cellname;
			ar << (UINT)celltype;
		} //================

	}else{
		ar >> m_nCellID;
		ar >> varcounts;
		for(int i=0; i<varcounts; i++){
			ar >> varname;
			UINT tmp;
			ar >> tmp;
				if(tmp==0) vartype = XMLNULL;
				if(tmp==1) vartype = XMLINT;
				if(tmp==2) vartype = XMLFLOAT;
				if(tmp==3) vartype = XMLSTRING;
				if(tmp==4) vartype = XMLBOOL;
			m_hashVarType.insert(std::make_pair(varname,vartype));	
		} //==================

		ar >> cellcounts;
		for(i=0; i<cellcounts; i++){
			ar >> cellname;
			UINT tmp;
			ar >> tmp;
				if(tmp==0) celltype = SME_NULL;
				if(tmp==1) celltype = SME_VAR;
				if(tmp==2) celltype = SME_ASSIGN;
				if(tmp==3) celltype = SME_ALGORITHM;
				if(tmp==4) celltype = SME_IF;
				if(tmp==5) celltype = SME_DS;
				if(tmp==6) celltype = SME_SQL;
				if(tmp==7) celltype = SME_PROC;
				if(tmp==8) celltype = SME_FILE;
				if(tmp==9) celltype = SME_RECVMSG;
				if(tmp==10) celltype = SME_SENDMSG;
				if(tmp==11) celltype = SME_LOG;
				if(tmp==12) celltype = SME_EXIT;
				if(tmp==13) celltype = SME_SLEEP;
				if(tmp==14) celltype = SME_DLLLIB;
				if(tmp==15) celltype = SME_DLLCALL;
				if(tmp==99) celltype = SME_START;
			m_hashCellType.insert(std::make_pair(cellname,celltype));	
		} //==================
	}	
}
