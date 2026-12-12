-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
drop table members_personal;
Create table members_personal
(members_id      	varchar2(8) not null,
 login_name		varchar2(80) ,
 like_name		varchar2(80),
 password		varchar2(20)    ,
 birthday		varchar2(32)   ,
 question		varchar2(100)    ,
 answer			varchar2(100)    ,
 email			varchar2(80),
 real_name		varchar2(100),
 sex			varchar2(20)  ,
 country		varchar2(50),
 area			varchar2(50),
 city			varchar2(50),
 status			varchar2(50),
 created_date		varchar2(32),
 nation			varchar2(100),
 native			varchar2(60),
 userlastip		varchar2(50), 
 modifydate		varchar2(32)
)STORAGE (INITIAL 50M NEXT 10M  MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0);

ALTER TABLE members_personal ADD (CONSTRAINT members_personal_pk PRIMARY KEY(members_id)
                          USING INDEX TABLESPACE uas_idx
                          STORAGE (INITIAL 50M NEXT 10M
                         MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0));

CREATE SEQUENCE radiusid_seq
    START WITH 1
    MAXVALUE 99999999
    INCREMENT BY 1
    NOCYCLE
CACHE 3;
                