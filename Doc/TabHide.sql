-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
/*
*
*   Create Table by user ess_hide
*
*/
spool c:\temp\hide.txt
-------------------------------------------------
drop table Groups;
drop table Users;
drop table MudlAuth;
drop table GroupAuth;
drop table User_Group;
drop table SysLog;
drop table SysLogHistory;
drop table Business;
-------------------------------------------------
/*
**  组别表
*/
Create Table Groups
  (Id Number(3) Primary Key
		   USING INDEX TABLESPACE ess_index_space,-- 组别Id
   Name Varchar2(20),  -- 名称
   Describe Varchar2(50)    -- 说明
  )
  STORAGE (INITIAL  5K
           NEXT 5K
           PCTINCREASE 0
           MINEXTENTS 1
           MAXEXTENTS 121
          )
/
----------------------------------------------
/*
**  用户表
*/
Create Table Users
  (Id Number(6) Primary Key
		  USING INDEX TABLESPACE ess_index_space, -- 使用者Id
   LogName Varchar2(20),   -- 登录名称
   Name Varchar2(20),  -- 姓名
   Password Varchar2(20),  -- 口令
   StartDate Varchar2(8),  -- 起始日期
   EndDate Varchar2(8),    -- 结束日期
   Email Varchar2(30),      -- E-mail地址
   Describe Varchar2(30)    -- 说明
  )
  STORAGE (INITIAL  5K
           NEXT 5K
           PCTINCREASE 0
           MINEXTENTS 1
           MAXEXTENTS 121
          )
/
-----------------------------------------------------
/*
**  系统模块表
*/
Create Table MudlAuth
  (Id Varchar2(3) Primary Key
		  USING INDEX TABLESPACE ess_index_space,  -- 模块编号
   Name Varchar2(40) -- 模块名称
  )
  STORAGE (INITIAL 5K
           NEXT 5K
           PCTINCREASE 0
           MINEXTENTS 1
           MAXEXTENTS 121
          )
/
-----------------------------------------------------
/*
**  组别/模块授权表
*/
Create Table GroupAuth
  (GroupId Number(3),        -- 组别Id
   ModuleId Varchar2(3)  -- 模块编号
  )
  STORAGE (INITIAL 5K
           NEXT 5K
           PCTINCREASE 0
           MINEXTENTS 1
           MAXEXTENTS 121
          )
/

Create Index i_GroupAuth_01 ON GroupAuth(GroupId)
	TABLESPACE  ess_index_space
	STORAGE (INITIAL 1K
		 NEXT  1K
		 PCTINCREASE 0
		 MINEXTENTS 1
		 MAXEXTENTS 121
		)
/
Create Index i_GroupAuth_02 ON GroupAuth(ModuleId)
	TABLESPACE  ess_index_space
	STORAGE (INITIAL 1K
		 NEXT  1K
		 PCTINCREASE 0
		 MINEXTENTS 1
		 MAXEXTENTS 121
		)
/
-----------------------------------------------------
/*
**  用户_组别表
*/
Create Table User_Group
  (UserId Number(6), -- 使用者Id
   GroupId Number(3)    -- 所属组别Id
  )
  STORAGE (INITIAL  5K
           NEXT 5K
           PCTINCREASE 0
           MINEXTENTS 1
           MAXEXTENTS 121
          )
/
Create Index i_User_Group_01 ON User_Group(UserId)
	TABLESPACE  ess_index_space
	STORAGE (INITIAL 1K
		 NEXT  1K
		 PCTINCREASE 0
		 MINEXTENTS 1
		 MAXEXTENTS 121
		)
/
Create Index i_User_Group_02 ON User_Group(GroupId)
	TABLESPACE  ess_index_space
	STORAGE (INITIAL 1K
		 NEXT  1K
		 PCTINCREASE 0
		 MINEXTENTS 1
		 MAXEXTENTS 121
		)
/
-----------------------------------------------------
/*
**  系统日志表  
*/
Create Table SysLog
  (LoginTime Date,    -- 登录时间
   LogoutTime Date,   -- 退出时间
   UserId Number(6),        -- 使用者Id
   UserName Varchar2(20), -- 使用者姓名
   ModelName Varchar2(40) -- 模块名称
  )
  STORAGE (INITIAL  100K
           NEXT 100K
           PCTINCREASE 0
           MINEXTENTS 1
           MAXEXTENTS 121
          )
/
Create Index i_SysLog_01 ON SysLog(UserId)
	TABLESPACE  ess_index_space
	STORAGE (INITIAL 10K
		 NEXT  10K
		 PCTINCREASE 0
		 MINEXTENTS 1
		 MAXEXTENTS 121
		)
/
Create Index i_SysLog_02 ON SysLog(LoginTime)
	TABLESPACE  ess_index_space
	STORAGE (INITIAL 20K
		 NEXT  10K
		 PCTINCREASE 0
		 MINEXTENTS 1
		 MAXEXTENTS 121
		)
/
Create Index i_SysLog_03 ON SysLog(LogoutTime)
	TABLESPACE  ess_index_space
	STORAGE (INITIAL 20K
		 NEXT  10K
		 PCTINCREASE 0
		 MINEXTENTS 1
		 MAXEXTENTS 121
		)
/
------------------------------------------------------
/*
**  系统日志历史表
*/
Create Table SysLogHistory
  (LoginTime Date,    -- 登录时间
   LogoutTime Date,   -- 退出时间
   UserId Number(6),        -- 使用者Id
   UserName Varchar2(20), -- 使用者姓名
   ModelName Varchar2(40) -- 模块名称
  )
  STORAGE (INITIAL  100K
           NEXT 100K
           PCTINCREASE 0
           MINEXTENTS 1
           MAXEXTENTS 121
          )
/
Create Index i_SysLogHistory_01 ON SysLogHistory(UserId)
	TABLESPACE  ess_index_space
	STORAGE (INITIAL 20K
		 NEXT  10K
		 PCTINCREASE 0
		 MINEXTENTS 1
		 MAXEXTENTS 121
		)
/
Create Index i_SysLogHistory_02 ON SysLogHistory(LoginTime)
	TABLESPACE  ess_index_space
	STORAGE (INITIAL 20K
		 NEXT  10K
		 PCTINCREASE 0
		 MINEXTENTS 1
		 MAXEXTENTS 121
		)
/
Create Index i_SysLogHistory_03 ON SysLogHistory(LogoutTime)
	TABLESPACE  ess_index_space
	STORAGE (INITIAL 20K
		 NEXT  10K
		 PCTINCREASE 0
		 MINEXTENTS 1
		 MAXEXTENTS 121
		)
/

-----------------------------------------------------
/*
**  系统表
*/
Create Table Business
  (TableId Char(3),         -- 表Id
   TableName Varchar2(20),  -- 表名称
   Describe Varchar2(40)    -- 说明
  )
  STORAGE (INITIAL 10K
           NEXT 1K
           PCTINCREASE 0
           MINEXTENTS 1
           MAXEXTENTS 121
          )
/
Create Index i_Business_01 ON Business(TableId)
	TABLESPACE  ess_index_space
	STORAGE (INITIAL 1K
		 NEXT  1K
		 PCTINCREASE 0
		 MINEXTENTS 1
		 MAXEXTENTS 121
		)
/

-----------------------------------------------------
/*
**  授权
*/
grant select,insert,delete,update on Groups to ess;
grant select,insert,delete,update on Users to ess;
grant select,insert,delete,update on GroupAuth to ess;
grant select,insert,delete,update on MudlAuth to ess;
grant select,insert,delete,update on User_Group to ess;

grant select on Business to ess;
grant select,insert on SysLog to ess;
grant select,insert on SysLogHistory to ess;

-- grant select,update on Groups to ess_user;
-- grant select,update on Users to ess_user;

-----------------------
/*
** 序列号for设备清单
*/
/*
Create Sequence Seq_equip_id Increment by 1
   Start with 0000000001
   MaxValue 9999999999
   Cycle NoCache Order
/
*/
/*
Select Seq_equip_id.NextVal into :Global.Process_id from dual;
*/
-----------------------

spool off
