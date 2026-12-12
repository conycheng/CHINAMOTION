#!/bin/sh
# CM_MLogic - China Motion middleware archive (1992-2004)
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# Archived source code. No open-source license is granted.
# See LICENSE and NOTICE for details.
ORACLE_HOME=/usr/users/oracle
LD_LIBRARY_PATH=/usr/users/oracle/lib
export ORACLE_HOME
export LD_LIBRARY_PATH
ORACLE_SID=dbcmis
export ORACLE_SID
ORACLE_OWNER=oracle;export ORACLE_OWNER
PATH=$PATH:$ORACLE_HOME/bin;export PATH
cd /usr/users/oracle/process
$ORACLE_HOME/bin/sqlplus uas/szpttuas168@uas @do_sendmsgtolog >/dev/null  


