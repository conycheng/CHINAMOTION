-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
create table users(
user_id 		varchar2(20) not null,
emp_name		varchar2(20),
password		varchar2(20),
user_type		number(1) not null,
status			number(1)  not null,
first_name		varchar2(20),
last_name		varchar2(20),
nick_name		varchar2(40),
sex			number(1),
notion			varchar2(20),
country			varchar2(20),
city			varchar2(20),
birth_date		date,
email			varchar2(20),
radius_id		number(8),
attribute		varchar2(20)
);

create table user_pwd(
user_id 	varchar2(20),
pw_question		varchar2(100),
pw_answer		varchar2(100),
email			varchar2(40)
);

create table user_log (
user_id      	varchar2(20),
last_login_time	date,
user_ip		varchar2(20)
);

