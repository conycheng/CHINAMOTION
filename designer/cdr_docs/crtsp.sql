-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
create tablespace rbs02 datafile
  '/users/oracle/oradbs/oradata/smsbill/dfile/rbsdbs02.dbf' size 500M
  default storage
   (initial 100k next 100k minextents 1 maxextents unlimited
    pctincrease 0);

create rollback segment r04 tablespace rbs02
  storage (initial 64k next 64k minextents 2 maxextents unlimited);

alter rollback segment r04 online;

create tablespace main datafile
  '/users/oracle/oradbs/oradata/smsbill/dfile/main01.dbf' size 2000M,
  '/users/oracle/oradbs/oradata/smsbill/dfile/main02.dbf' size 2000M,
  '/users/oracle/oradbs/oradata/smsbill/dfile/main03.dbf' size 2000M
  default storage
   (initial 128k next 128k minextents 1 maxextents unlimited
    pctincrease 0);

create tablespace indx datafile
  '/users/oracle/oradbs/oradata/smsbill/dfile/index01.dbf' size 600M
  default storage
   (initial 100k next 100k minextents 1 maxextents unlimited
    pctincrease 0);

alter tablespace indx add datafile
  '/users/oracle/oradbs/oradata/smsbill/dfile/index02.dbf' size 600M;
 
create user smsbl identified by smsbl default tablespace main
  temporary tablespace temp;
