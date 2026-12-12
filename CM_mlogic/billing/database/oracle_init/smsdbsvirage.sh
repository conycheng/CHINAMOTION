#!/bin/sh
# CM_MLogic - China Motion middleware archive (1992-2004)
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# Archived source code. No open-source license is granted.
# See LICENSE and NOTICE for details.
ORACLE_SID=smsgwdbs
export ORACLE_SID

/home/oracle/bin/svrmgrl << EOF
spool /home/oracle/install/virinst.log;
connect internal/
@/home/oracle/ord/vir/admin/virinst.sql;
spool off
exit;

EOF
