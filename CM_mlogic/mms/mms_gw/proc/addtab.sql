-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
drop table mms_category 
/
create table mms_category(category_id varchar2(30),filepath varchar2(250))
storage(initial 20M next 5M pctincrease 0)
/
alter table mms_category add constraint pk_mms_category primary key(category_id)
using index storage(initial 5M next 1M pctincrease 0) tablespace smsgw_idx
/
drop table mms_mt_ind
/
create table mms_mt_ind(mms_id varchar2(250),filepath varchar2(250),filename varchar2(250),category_id varchar2(30))
storage(initial 20M next 5M pctincrease 0)
/
alter table mms_mt_ind add constraint pk_mms_mt_ind primary key(mms_id)
using index storage(initial 5M next 1M pctincrease 0) tablespace smsgw_idx
/
drop table mms_mo_ind
/
create table mms_mo_ind(mms_id varchar2(250),filepath varchar2(250),filename varchar2(250),category_id varchar2(30))
storage(initial 20M next 5M pctincrease 0)
/
alter table mms_mo_ind add constraint pk_mms_mo_ind primary key(mms_id)
using index storage(initial 5M next 1M pctincrease 0) tablespace smsgw_idx
/
