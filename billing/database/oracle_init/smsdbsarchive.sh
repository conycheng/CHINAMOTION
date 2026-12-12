#!/bin/sh
# CM_MLogic - China Motion middleware archive (1992-2004)
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# Archived source code. No open-source license is granted.
# See LICENSE and NOTICE for details.
ORACLE_SID=smsgwdbs
export ORACLE_SID

/home/oracle/bin/svrmgrl << EOF
connect internal/
shutdown normal;
startup mount pfile=/home/oracle/admin/smsgwdbs/pfile/initsmsgwdbs.ora;
alter database archivelog;
alter database open;
alter system archive log start;

EOF
