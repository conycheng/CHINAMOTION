/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*****************************************************************
 *     润迅短信业务中间件 CM Short Message Short Middleware
 *     Code: curber.     Date: 2002-06-27.
 *     Note
 *         Modify:
 *
 *****************************************************************/
 #include "../include/inc.h"
#include "../include/base.h"
#include "../include/VarHouse.h"
#include "../include/DbgLog.h"
#include "../include/SME.h"
#include "../include/Var.h"
#include "../include/DS.h"
#include "../include/SQL.h"

int main() {
    int evt;
    CSysVarHouse sysVars;
    CSMPVarHouse smpVars;
    smpVars.AttachSysHouse(&sysVars);

    CVar dclVar(100, &smpVars);
    dclVar.setExpress("@aa", "STRING", "i am chinese!");
    evt = dclVar.toDo();
    cout << "dclVar.toDo():" << evt << endl;

    dclVar.setExpress("@bb", "INT", "10");
    evt = dclVar.toDo();
    cout << "dclVar.toDo():" << evt << endl;

    String tmp = "i am american!";
    smpVars.setVar("aa", &tmp);
    tmp = "";
    smpVars.getVar("aa", tmp);
    cout << "@aa:" << tmp << endl;

    CDS ds(101, &smpVars);
    ds.setUser("scott");
    ds.setPass("tiger");
    evt = ds.toDo();
    cout << "ds.toDo():" << evt << endl;

    CSQL sql(102, &smpVars);
    sql.BindDS(&ds);
    string strsql = "insert into testtab values(1,100,@aa)";
    sql.setSQL(strsql);
    evt = sql.toDo();
    cout << "sql.toDo():" << evt << endl;

    strsql = "select col1 @bb from testtab where col3 = @aa";
    sql.setSQL(strsql);
    evt = sql.toDo();
    cout << "sql.toDo():" << evt << endl;

    int itmp;
    smpVars.getVar("bb", itmp);
    cout << "@bb:" << itmp << endl;

    return 0;
}
