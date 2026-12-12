/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef __SME_IF_H__
#define __SME_IF_H__

#include "../include/inc.h"

#include "../include/base.h"

#include "../include/VarHouse.h"

#include "../include/DbgLog.h"

#include "../include/SME.h"

#define L_OP_MAX 6

enum VARJUDGE{
		Var_Constant_Common = 0,
		Var_Variable,
		Var_Constant_String,
		Var_Error
	};
/*
<IF condition = "@a > @b" >

   <onTRUE>
      ......
   </onTrue>
   <onFALSE>
      .......
   </onFALSE>
   <onError>
      .....
   </onError>
</IF>
*/


class CIf : public CSME
{
public:
	static const UINT ON_TRUE = 0;
	static const UINT ON_FALSE = 1;
        static const UINT ON_IFERROR = 2;

	static String op[];	
	
private:
	String m_nSplitter;
private:
	bool SetSplitter(string splitter);
	bool	GetSplitter(string& splitter);

public: //构造对象
   CIf();
   CIf(SMEID smeid,CVarHouse *pVar);
   virtual ~CIf();
   void debug();
public: //XPL使用方法
   static int  getEvtList(SMEEVT_ITEM evtlist[]);
   void setCondition(String condition);
   
public: //FDL使用方法
   EVENT toDo();
   
private: //SSD数据
   String m_strCondition;

private:
//	String GetAskVarValue(String sAskVarName,VARTYPE xmlType);
	String GetAskVarValue(String sAskVarName,VARTYPE& xmlType);
	bool GetAskVarValue(string sAskVarName,string& sReturn);
	bool GetAskVarName(String& sAskVarName);
	bool OmitSplitter(string& sin);//,string sSplitter);
	VARJUDGE JudgeAndGetPureDataOfCVS(string &sin,string &sReturn);

	EVENT GetLogicValue(String sLeft,String sOp,String sRight);
	//logic 
	EVENT XXYYJudge_IntFloat(
		void* f1(char*),void* f2(char*),
		String sVarLeft,String op,String sVarRight);
	EVENT XXYYJudge_String(String sVarLeft,String op,
		String sVarRight);
	EVENT XXYYJudge_Date(String sVarLeft,String op,
		String sVarRight);
	bool IsDateConst(string in);
private:
	CVarHouse* m_pVars;
public:
	void SetVarHouse(CVarHouse* pVars)
	{
		m_pVars = pVars;
	}
	CVarHouse *GetVarHouse()
	{
		return m_pVars;
	}
private:
	bool GetVarName(string varName,string& rName);

};
#endif
