#!/bin/sh
# CM_MLogic - China Motion middleware archive (1992-2004)
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# Archived source code. No open-source license is granted.
# See LICENSE and NOTICE for details.
ORACLE_SID=smsgwdbs
export ORACLE_SID

/home/oracle/bin/svrmgrl << EOF
spool /home/oracle/install/ctxtbls.log;
connect sys/change_on_install
CREATE TABLESPACE DRSYS DATAFILE '/home/oracle/oradata/smsgwdbs/drsys01.dbf' SIZE 80M;
spool off
exit;

EOF
