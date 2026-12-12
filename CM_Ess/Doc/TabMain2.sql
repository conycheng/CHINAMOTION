-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
/*
*
*   Create Table by user ess
*            (基站)
*/
----------------
/*
drop table Station;	-- 基站表
drop Table City;	-- 城市表
drop table Area;	-- 地区表
drop Table Province;	-- 省份表
drop Table Region;	-- 区域表
drop Table Country;	-- 国家表
drop table Stuff;	-- 基站建站材料表
*/
drop table Station;
drop Table City;
drop table Area;
drop Table Province;
drop Table Region;
drop Table Country;
drop table Stuff;
-----------------------------------------------------
/*
**  基站表
*/
Create Table Station
  (Id 	   Varchar2(12) Primary Key
	   USING INDEX TABLESPACE ess_index_space,  -- 基站编号 
   Name    Varchar2(40), -- 名称
   CompanyId Varchar2(3) -- 所属公司代码
  )
  STORAGE (INITIAL  100K
           NEXT 100K
           PCTINCREASE 0
           MINEXTENTS 1
           MAXEXTENTS 121
          )
/
---------------------------------------------------------
/*
**  城市表(如深圳市、广州市)
*/
Create Table City
  (Id 	   Varchar2(8) Primary Key
	   USING INDEX TABLESPACE ess_index_space,  -- 编号 
   Name    Varchar2(30) -- 名称
  )
  STORAGE (INITIAL 50K
           NEXT 50K
           PCTINCREASE 0
           MINEXTENTS 1
           MAXEXTENTS 121
          )
/
---------------------------------------------------------
/*
** 地区表(如珠江三角洲、粤东) 
*/
Create Table Area
  (Id 	   Varchar2(6) Primary Key
	   USING INDEX TABLESPACE ess_index_space,  -- 编号
   Name    Varchar2(20) -- 名称
  )
  STORAGE (INITIAL 50K
           NEXT 50K
           PCTINCREASE 0
           MINEXTENTS 1
           MAXEXTENTS 121
          )
/
---------------------------------------------------------
/*
** 省份表(如广东、北京)
*/
Create Table Province
  (Id 	   Varchar2(5) Primary Key
	   USING INDEX TABLESPACE ess_index_space,  -- 编号
   Name    Varchar2(20) -- 名称
  )
  STORAGE (INITIAL 50K
           NEXT 50K
           PCTINCREASE 0
           MINEXTENTS 1
           MAXEXTENTS 121
          )
/
---------------------------------------------------------
/*
** 区域表(如华南、华北)
*/
Create Table Region
  (Id 	   Varchar2(3) Primary Key
	   USING INDEX TABLESPACE ess_index_space,  -- 编号 
   Name    Varchar2(30) -- 名称
  )
  STORAGE (INITIAL 50K
           NEXT 50K
           PCTINCREASE 0
           MINEXTENTS 1
           MAXEXTENTS 121
          )
/
---------------------------------------------------------
/*
** 国家表 (如中国、美国)
*/
Create Table Country
  (Id 	   Varchar2(2) Primary Key
	   USING INDEX TABLESPACE ess_index_space,  -- 编号 
   Name    Varchar2(30) -- 名称
  )
  STORAGE (INITIAL 50K
           NEXT 50K
           PCTINCREASE 0
           MINEXTENTS 1
           MAXEXTENTS 121
          )
/
---------------------------------------------------------
/*
**  基站建站材料表
*/
Create Table Stuff
  (StationId 	 Varchar2(11),  -- 基站编号(代码) 
   Name 	 Varchar2(40), -- 材料名称
   SpecType	 Varchar2(20), -- 规格型号
   Amount	 Number(5),    -- 数量
   AmntofMoney 	 Number(15,2), -- 金额
   Remark 	 Varchar2(30)  -- 备注
  )
  STORAGE (INITIAL  500K
           NEXT 500K
           PCTINCREASE 0
           MINEXTENTS 1
           MAXEXTENTS 121
          )
/
Create Index i_Stuff_01 ON Stuff(StationId)
	TABLESPACE  ess_index_space
	STORAGE (INITIAL 50K
		 NEXT  50K
		 PCTINCREASE 0
		 MINEXTENTS 1
		 MAXEXTENTS 121
		)
/
-----------------------------------------------------
