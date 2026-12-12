#!/bin/sh
# CM_MLogic - China Motion middleware archive (1992-2004)
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# Archived source code. No open-source license is granted.
# See LICENSE and NOTICE for details.
ORACLE_SID=smsgwdbs
export ORACLE_SID

/home/oracle/bin/svrmgrl << EOF
spool /home/oracle/install/crdb3.log
connect internal
@/home/oracle/rdbms/admin/catproc.sql
@/home/oracle/rdbms/admin/caths.sql
@/home/oracle/rdbms/admin/otrcsvr.sql
connect system/manager
@/home/oracle/sqlplus/admin/pupbld.sql

disconnect
spool off
exit


EOF
