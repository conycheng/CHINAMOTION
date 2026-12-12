-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
CREATE TABLE p_SmsSwitch
(sid      	varchar2(10)  not null,
sourceno	varchar2(21)  not null,
targetno	varchar2(21)  not null,
sendcontent	varchar2(150) not null,
smscenterid	varchar2(10),
data_type	varchar2(12),
mobile_vendor	varchar2(23),
mobile_model	varchar2(16),
servicetype	varchar2(20),
encodetype	varchar2(2),
feeno		varchar2(21),
feetype		varchar2(10),
feevalue	number,
moflag		varchar2(1),
sendflag	varchar2(1),
intime		date,
fee_user_type	varchar2(1)
)STORAGE (INITIAL 10M NEXT 2M  MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0);
ALTER TABLE p_SmsSwitch ADD( CONSTRAINT p_smsswitch_pk PRIMARY KEY (sid) USING INDEX TABLESPACE uas_idx
                          STORAGE (INITIAL 2M NEXT 500K
                         MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0));

CREATE TABLE p_SmsSwitch_log
(sid      	varchar2(10)  not null,
sourceno	varchar2(21)  not null,
targetno	varchar2(21)  not null,
sendcontent	varchar2(150) not null,
smscenterid	varchar2(10),
data_type	varchar2(12),
mobile_vendor	varchar2(23),
mobile_model	varchar2(16),
servicetype	varchar2(20),
encodetype	varchar2(2),
feeno		varchar2(21),
feetype		varchar2(10),
feevalue	number,
moflag		varchar2(1),
sendflag	varchar2(1),
intime		date,
fee_user_type	varchar2(1)
)STORAGE (INITIAL 10M NEXT 2M  MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0);
ALTER TABLE p_SmsSwitch_log ADD( CONSTRAINT p_smsswitch_log_pk PRIMARY KEY (sid) USING INDEX TABLESPACE uas_idx
                          STORAGE (INITIAL 2M NEXT 500K
                         MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0));                         

CREATE SEQUENCE sid_seq
    START WITH 1
    MAXVALUE 9999999999
    INCREMENT BY 1
    NOCYCLE
CACHE 3;


