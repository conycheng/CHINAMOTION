-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
Create table members_personal
(members_id      	varchar2(8) not null,
 login_name		varchar2(20) ,
 like_name		varchar2(20),
 password		varchar2(16)    ,
 birthday		date   ,
 question		varchar2(50)    ,
 answer			varchar2(50)    ,
 email			varchar2(50),
 real_name		varchar2(20),
 sex			varchar2(2)  ,
 country		varchar2(20),
 area			varchar2(20),
 city			varchar2(20),
 if_hidden		varchar2(2),
 if_contact		varchar2(2),
 status			varchar2(10),
 created_date		date,
 url			varchar2(30),
 stature		varchar2(10),
 weight			varchar2(10),
 diploma		varchar2(50),
 nation			varchar2(50),
 works			varchar2(50),
 blood_type		varchar2(2),
 belief			varchar2(20),
 marriage		varchar2(20),
 native			varchar2(50),
 intro			varchar2(1000),
 selfhood		varchar2(250),
 fond			varchar2(250),
 star_date		date,
 star_sign		number,
 star_apply		number,
 usercredit		number,
 userlevel		number,
 usericon		varchar2(50),
 userarming		varchar2(50),
 userenable		number,
 useroicq		varchar2(12),
 userphoto		varchar2(255),
 userresume		varchar2(255),
 userlastip		varchar2(50), 
 modifydate		date,
 flea_attest		char(1),
 flea_estop		char(1)
 );

ALTER TABLE members_personal ADD (CONSTRAINT members_personal_pk PRIMARY KEY(members_id));
                