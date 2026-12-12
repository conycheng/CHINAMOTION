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
#include "../include/Proc.h"

int main() {
    int evt;
    CSysVarHouse sysVars;
    CSMPVarHouse smpVars;
    smpVars.AttachSysHouse(&sysVars);

    CVar dclVar(100, &smpVars);
    dclVar.setExpress("@aa", "STRING", "i am chinese!");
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

    CProc proc(102, &smpVars);
    proc.BindDS(&ds);
    proc.setProcName("test1");
    proc.setParamCounts(2);
    proc.setParam(0, 1, "1"); //IN Param
    proc.setParam(1, 0, "@aa"); //OUT Param
    evt = proc.toDo();
    cout << "proc.toDo():" << evt << endl;

    String result = "";
    smpVars.getVar("aa", result);
    cout << "now @aa is:" << result << endl;

    return 0;
}
