-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
spool a.log
connect internal

create rollback segment r0 tablespace system
storage (initial 16k next 16k minextents 2 maxextents 20);

REM # install data dictionary views:

@$ORACLE_HOME/rdbms/admin/catalog.sql

REM * Create additional rollback segment in SYSTEM before creating tablespace.
REM *
REM * Use ALTER ROLLBACK SEGMENT ONLINE to put r0 online without shutting
REM * down and restarting the database.
REM *
alter rollback segment r0 online;

REM * Create a tablespace for rollback segments.
REM * Rollback segment configuration guidelines:
REM *   1 rollback segments for every 4 concurrent xactions.
REM *   No more than 50 rollback segments.
REM *   All rollback segments the same size.
REM *   Between 2 and 4 homogeneously-sized extents per rollback segment.
REM * Attempt to keep rollback segments to 4 extents.
REM *
connect internal

create tablespace rbs datafile
	'/usr/users/oracle/dbs/oradata/unident/dfile/rbsdbs.dbf'	size   150M
default storage (
	initial        128k
	next		 128k
	pctincrease	   0
	minextents	   2
);

REM * Create a tablespace for temporary segments.
REM * Temporary tablespace configuration guidelines:
REM *   Initial and next extent sizes = k * SORT_AREA_SIZE, k in {1,2,3,...}.
REM *
create temporary tablespace temp 
 tempfile
   '/usr/users/oracle/dbs/oradata/unident/dfile/tempdbs.dbf'	size   500M
 extent management local uniform size 5M;

REM * Create a tablespace for database tools.
REM *
create tablespace tools datafile
	'/usr/users/oracle/dbs/oradata/unident/system/tooldbs.dbf'	size   10M;

REM * Create a tablespace for miscellaneous database user activity.
REM *
/*
create tablespace users datafile
	'/usr/users/oracle/dbs/oradata/bjisp/system/usrdbs.dbf'	size   20M;
*/
REM * Create rollback segments.
REM *
create public rollback segment r01 tablespace rbs 
storage(
	initial 	128k
	next		128k
	optimal 	5M
	minextents	20
	maxextents	121);
create public rollback segment r02 tablespace rbs
storage(
	initial       128k
	next		128k
	optimal	5M
	minextents	20
	maxextents	121);
create public rollback segment r03 tablespace rbs
storage(
	initial	128k
	next		128k
	optimal	5M
	minextents	20
	maxextents	121);
create public rollback segment r04 tablespace rbs
storage(
	initial	128k
	next		128k
	optimal	5M
	minextents	20
	maxextents	121);

REM * Use ALTER ROLLBACK SEGMENT ONLINE to put rollback segments online 
REM * without shutting down and restarting the database.  Only put one
REM * of the rollback segments online at this time so that it will always
REM * be the one used.  When the user shuts down the database and starts
REM * it up with initSID.ora, all four will be brought online.
REM *
alter rollback segment r01 online;
REM * alter rollback segment r02 online;
REM * alter rollback segment r03 online;
REM * alter rollback segment r04 online;

REM * Since we've created and brought online 2 more rollback segments,
REM * we no longer need the second rollback segment in the SYSTEM tablespace.
alter rollback segment r0 offline;
drop rollback segment r0;

REM * Alter SYS and SYSTEM users.
REM *
alter user sys temporary tablespace temp;
#revoke resource from system;
#revoke resource on system from system;
#grant resource on tools to system;
alter user system temporary tablespace temp;

REM * For each DBA user, run DBA synonyms SQL script.  Don't forget that EACH
REM * DBA USER created in the future needs dba_syn.sql run from its account.
REM *
connect system/manager
@$ORACLE_HOME/rdbms/admin/catdbsyn.sql

REM * To execute catproc.sql, enable to use stored procedure and pl/sql
connect internal
@$ORACLE_HOME/rdbms/admin/catproc.sql

spool off
