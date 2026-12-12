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
#include "../include/DS.h"
int main() {
    CDS ds;
    ds.setUser("scott");
    ds.setPass("tiger");
    int code;
    code = ds.toDo();
    cout << "connect status:" << code << endl;
    while (1)
        sleep(10000);
    return 0;
}
