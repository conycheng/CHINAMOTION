/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// MyTest.cpp : Defines the entry point for the console application.
//

#include "../../include/inc.h"
#include "../../include/base.h"
#include "../../include/VarHouse.h"
#include "../../include/Log.h"
#include "../../include/Var.h"
#include "../../include/If.h"
#include "../../include/Algorithm.h"

String g_GW2SMMID_PIPE = GW2SMMID_PIPE;
String g_SMMID2GW_PIPE = SMMID2GW_PIPE;
String g_LOAD_SERVICE_PATH = LOAD_SERVICE_PATH;
String g_PID_FILE = PID_FILE;
String g_RUNASUSER = RUNASUSER;
String g_SMPLOG_PATH = SMPLOG_PATH;
int    g_DEBUG = 1;
int    g_ENLOG = 1;


#include <stdio.h>
void main(){
//##############################Var#####################
	CSysVarHouse sysvars;
  	Int rtn = -1;
	
    CSMPVarHouse smpvars;
    smpvars.BindSysHouse(&sysvars);
    
    CVar *pEVar = new CVar(100,&smpvars);
    pEVar->setExpress("cc[]","INT","1,2,30,4");
    rtn = pEVar->toDo();      

    pEVar->setExpress("bb","STRING","qweuyuierwu");
    rtn = pEVar->toDo();   
		
pEVar->setExpress("bb1","STRING"," XOR ");
    rtn = pEVar->toDo();   
		

	pEVar->setExpress("BB1","FLOAT","28");
    rtn = pEVar->toDo();      

	pEVar->setExpress("DD","DATE","20020605000000");
	rtn = pEVar->toDo();

	pEVar->setExpress("aa","INT","12");
	rtn = pEVar->toDo();

	CDate pDate;
	smpvars.getVar("DD",pDate);

	string userend;
	pDate.GetFormatString(userend,"%YYYY%Year%MM%Month%DD%Day");
	cout << userend.c_str() << endl;
    int val = -9999;
/*
//##############################Log###################	
	CLog* pLog =  new CLog;
	string a = 
	"cc[1] cc[@BB] 时间 =  @BB 数据变量 CC( @BB )= cc[@BB]";
	pLog->logString(a);

    cout << "###### 日志输入: #####" << a.c_str() << endl;
	
	string fname("ask.txt");
	pLog->SetLogFileName(fname);
	pLog->SetVarHouse(&smpvars);

	pLog->logString("User Test : @aa");
	pLog->toDo();
	pLog->logString("User Test ok: @dddd");
	pLog->toDo();

	delete pLog;

	/*
//###########################If#########################
	//
	int  t;
	CIf If;
	If.SetVarHouse(&smpvars);
	string cond;
	cond = " cc[2] >@BB ";
	cond = " 'AAA' >='AA01' ";
//	cond = " 20010124000000 > 20000103112233 "; 
	cond = "@DD == 20020605000000 "; 
	cond = "20020605000000 !=@DD "; 
	cond = "@DD ==@DD "; 
	cond = "@DD !=@DD "; 
//	If.setCondition(cond);
//	t = If.toDo();
	if(t == 1)
		cout << "日期 is TRUE" <<endl;
	else if(t == 2)
		cout << "日期 is FALSE" << endl;
	else
		cout << "日期 is Uncertain" << endl;

//###########################Algorithm#####################
	*///
	CAlgorithm algo;
	algo.SetVarHouse(&smpvars);
	//int float
	string sss = "cc[1] + 100 - 4 / 3+ @BB1+30 - cc[@BB] ";

	sss = "  @zz =   @bb +  ' UO21323' + @bb1";
	//date
	
	//sss = "   @aa =  @aa +   1 ";//@DD + 2 + 60 * 2 + 30 + 30 * 4";
	algo.setExpress(sss);
	string res;
	VARTYPE xml;
	algo.toDo();

	cout << "\n 表达式" 
			<< sss.c_str() 
			<< " 计算结果是 " << endl;
			
	xml = algo.GetResultType();

	switch(xml)
	{
	case XMLINT:
		{
			int ii;
			algo.GetResult(ii);
			cout << ii <<endl;
			break;
		}
	case XMLFLOAT:
		{
			float ii;
			algo.GetResult(ii);
			cout << ii <<endl;
			break;
		}
	case XMLSTRING:
		{
			string ii;
			algo.GetResult(ii);
			cout << ii <<endl;
			break;
		}
	case XMLDATE:
		{
			CDate ii;
			algo.GetResult(ii);
			string res;
			ii.GetFormatString(res,"%YYYY%-%MM%-%DD% %HH%:%MI%:%SS%");
			cout << res.c_str() <<endl;
			break;
		}
	}

	cout << "End" << endl;
//	delete pLog;
/*
	CDate kk;
	kk = CDate::Current();
	string ssss;
	kk.GetFormatString(ssss,"%YYYY%%MM%%DD% %HH%%MI%%SS%");
	cout << ssss.c_str() << endl;
	CIf* pIf[200];
	for(int i = 0;i< 200;i++)
	{
		pIf[i] = new CIf;
		pIf[i]->setCondition("ss");
	}
	for(i=0;i<200;i++)
	{
		delete pIf[i];
	}
*/
}
