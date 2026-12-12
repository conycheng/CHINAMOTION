/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef __SME_ALGRITHM_H__
#define __SME_ALGRITHM_H__

#include "inc.h"

#include "base.h"

#include "VarHouse.h"

#include "DbgLog.h"

#include "SME.h"

#include <stack>

#define 	OP_ADD  0
#define 	OP_SUB  1
#define 	OP_MUL  2
#define		OP_DIV 3
#define 	OP_MOD 4
#define     OP_COMMA 99
#define     OP_NULL 100

#define OP_NUM 7

#define OP_NOP -2002

#define ISOP true

#define CAL_INT 0
#define CAL_FLOAT 1
#define CAL_DOUBLE 2

#define XMLCONST 1001


typedef struct {
   int 	op;
   int  priority;
   const char *op_sign;
} ARGPARSE_OPTS;

typedef struct {
	int iErrorCode;
	const char* cErrorText;
}ERR_ALGR;

typedef struct{
	int type_id;
	const char* type;
}VAR_CAL_TYPE;


typedef double VAR_EXP_TYPE;

typedef stack<string> STACK_STRING;

/*************************************************
  Algorithm运算元素
**************************************************/
class CAlgorithm : public CSME
{
public:
   CAlgorithm();
   CAlgorithm(SMEID smeid,CVarHouse* pVars);
   virtual ~CAlgorithm();
 	static const UINT ON_ALGO_OK = 0;
	static const UINT ON_ALGO_DIV_OVERFLOW = 1;
    static const UINT ON_ALGO_OTHER_ERROR = 2;

   
public:  //XPL使用方法
   static int  getEvtList(SMEEVT_ITEM evtlist[]);
   void setExpress(String strExpress);
   
public:  //FDL使用方法
   EVENT toDo();
   void debug();   
private:
   String m_strExpress;

private:
	CVarHouse* m_pVars;
public:
	void SetVarHouse(CVarHouse* pVars);	
	CVarHouse *GetVarHouse();
public:

public:
	static ARGPARSE_OPTS op[];
	static ERR_ALGR ErrAlg[];
	static VAR_CAL_TYPE varCalTypes[];
private:
	string m_nSplitter;
public:
private:
	bool SetSplitter(string splitter);
	bool GetSplitter(string& splitter);


private:
	STACK_STRING m_nStackOp,m_nStackValue;
private:
	bool OmitSplitter(string& sin);
	void PushValue(STACK_STRING& MyStack,string Value);
	void PopValue(STACK_STRING& MyStack,string& Value);

	void GetPriority(string& sExp,int& iPriority);
	void GetOp(string& sExp,int& iOp);

	EVENT	 GetValueOfExpression(string& left,
							 string& right,
							 string& op);

	EVENT CalPrevStack();
	EVENT PushStack(bool& bf,string& sExp);
	bool PopStack();
	void GetParserString(string& primary,string& stdinput);

	EVENT ReturnValueOfExp(string primary_string);
///////
	bool ExpResultTypeSet(string& in,int& iResType);
	//	VARTYPE 
	int GetValue(string passin,string& getout);

private:
	string m_nResult;
	/*enum VARTYPE{
	XMLNULL,
	XMLINT,
	XMLFLOAT,
	XMLSTRING,
	XMLDATE,
	XMLBOOL
	};*/
	VARTYPE m_nResultType;
public:
	VARTYPE GetResultType();
	bool GetResult(string& sResult);
	bool GetResult(int& sResult);
	bool GetResult(float & sResult);
	bool GetResult(CDate &sResult);
private:

private:
	bool GetVarName(string varName,string& rName);
	bool GetAskVarName(String sAskVarName);
	bool GetAskVarValue(string sAskVarName,string& sReturn);
	void VarTypeSet(int varType);
	int  FindSplitter(string in);
};

//add data type determine
//string op


#define _DEBUG_EXPRESSION

#endif


