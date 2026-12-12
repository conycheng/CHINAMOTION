-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
REM * Set terminal output and command echoing on; log output of this script.
REM *
#set termout on
#set echo on
spool $ORACLE_HOME/dbs/isr.lst

REM * Start the <sid> instance (ORACLE_SID here must be set to <sid>).
REM *
connect internal
startup nomount pfile=$ORACLE_HOME/dbs/inituas.ora

REM * Create the <dbname> database.  
REM * SYSTEM tablespace configuration guidelines:
REM *   General-Purpose ORACLE RDBMS		    5Mb
REM *   Additional dictionary for applications	10-50Mb 
REM * Redo Log File configuration guidelines:
REM *   Use 3+ redo log files to relieve ``cannot allocate new log...'' waits.
REM *   Use ~100Kb per redo log file per connection to reduce checkpoints.
REM *
create database "uas"
    maxinstances 8
    maxlogfiles  32
    noarchivelog
    character set "zhs16cgb231280"
    datafile
	'/export/home/oradata/uas/dfile/systemdbs.dbf'	size   200M
    logfile
	'/export/home/oradata/uas/lfile/redo1.log'	size 10M,
	'/export/home/oradata/uas/lfile/redo2.log'	size 10M,
	'/export/home/oradata/uas/lfile/redo3.log'	size 10M,
       '/export/home/oradata/uas/lfile/redo4.log'	size 10M;
disconnect
spool off
