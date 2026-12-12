#!/bin/sh
# CM_MLogic - China Motion middleware archive (1992-2004)
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# Archived source code. No open-source license is granted.
# See LICENSE and NOTICE for details.
ORACLE_SID=smsgwdbs;export ORACLE_SID

/home/oracle/bin/svrmgrl << EOF
spool /home/oracle/install/crdb1.log
connect internal
startup nomount pfile = /home/oracle/admin/smsgwdbs/pfile/initsmsgwdbs.ora
CREATE DATABASE "smsgwdbs"
   maxdatafiles 254
   maxinstances 8
   maxlogfiles 32
   character set ZHS16GBK
DATAFILE '/home/oracle/oradata/smsgwdbs/system01.dbf' SIZE 185M
logfile '/home/oracle/oradata/smsgwdbs/redo01.log' SIZE 8192K, 
    '/home/oracle/oradata/smsgwdbs/redo02.log' SIZE 8192K,
    '/home/oracle/oradata/smsgwdbs/redo03.log' SIZE 8192K;
disconnect
spool off
exit


EOF
