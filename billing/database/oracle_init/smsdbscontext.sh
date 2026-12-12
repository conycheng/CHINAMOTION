#!/bin/sh
# CM_MLogic - China Motion middleware archive (1992-2004)
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# Archived source code. No open-source license is granted.
# See LICENSE and NOTICE for details.
ORACLE_SID=smsgwdbs
export ORACLE_SID


cd /home/oracle/ctx/admin

/home/oracle/bin/sqlplus << EOF
internal
spool /home/oracle/install/spoolctx.log;
@/home/oracle/ctx/admin/dr0csys ctxsys DRSYS DRSYS
connect ctxsys/ctxsys
@/home/oracle/ctx/admin/dr0inst /home/oracle/ctx/lib/libctxx8.so
@/home/oracle/ctx/admin/defaults/drdefus.sql
spool off
exit

EOF
