-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
/*alter table company modify(name varchar2(21));
...                 add  ...*/
/*
*
*   create table by user ess
*          (设备.第一部分)
*/

spool c:\temp\ess.txt

/*
**  无线设备基本信息表(设备清单)
*/
create table equipment
  (equipseq 	number(10) primary key
			   using index tablespace ess_index, -- 序列号
   id	 	varchar2(11),  -- 设备唯一编号
   equipname	varchar2(3),   -- 设备名称代码
   equipspec	varchar2(6),   -- 设备规格型号
   freqseg      varchar2(2),   -- 频段
   equipfreq    varchar2(2),   -- 频率
   unit 	varchar2(6),   -- 单位
   price 	number(15,4),  -- 单价
   outno 	varchar2(20),  -- 出厂号
   seriesno 	varchar2(20),  -- 序列号
   assetsno 	varchar2(12),  -- 固定资产编号
   stationid 	varchar2(12),  -- 基站编号(代码)
   indate 	varchar2(8),   -- 最初入库日期
   billno       varchar2(8),   -- 入库单编号
   outdate 	varchar2(8),   -- 最初出库日期
   status 	varchar2(2),   -- 状态(代码)
   changedate   varchar2(8),   -- 变动日期
   fcode 	varchar2(11),  -- 父设备编号(非空为模块)
   flag	        varchar2(1),   -- 类别(0-主要设备,1-辅材,2-模块)
   sign         varchar2(2),   -- 所属公司
   companyid    varchar2(3),   -- 拥有公司
   memo         varchar2(1),   -- 是否备用  (1 - 是, 2 - 否, 3 - 借用)
   stockform    varchar2(1),   -- 资产性质  (见 stockform 表)
   remark       varchar2(50),   -- 备注
   popup        varchar2(1)    -- 出库设备选择标志 (1 - 已选)
  )
  storage (initial  1m
           next 1m
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_equipment_01 on equipment(id)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_equipment_02 on equipment(equipname)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_equipment_03 on equipment(equipspec)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_equipment_04 on equipment(fcode)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_equipment_05 on equipment(stationid)
	tablespace  ess_index
	storage (initial 20k
		 next  20k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
--------------------------------------------------------------------------
/*
**  设备变动历史记录表
*/
create table equiphstry
  (seg          number(10)	NOT NULL,	-- 主键   
   id 		varchar2(11), 			-- 设备编号
   equipname	varchar2(3),			-- 设备名称
   equipspec	varchar2(6),			-- 设备规格
   freqseg      varchar2(3),			-- 频段
   old_freq	varchar2(3),			-- 变动前频率
   new_freq	varchar2(3),			-- 变动后频率
   old_com	varchar2(3),			-- 公司
   new_com	varchar2(3),
   old_sta	varchar2(12),			-- 基站
   new_sta	varchar2(12),
   old_status	varchar2(3),			-- 状态
   new_status   varchar2(3),
   billno	varchar2(8)			-- 单据编号
   chngdate	varchar2(8),			-- 变动日期
   chngtype	varchar2(30),			-- 变动类别
   qty		number(6),			-- 数量   
  )
  storage (initial  1m
           next 1m
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_equiphstry_01 on equiphstry(id)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_equiphstry_02 on equiphstry(chngdate)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
--------------------------------------------------------------------------
/*
**  主要设备库存表 (同种类型设备的当前库存数量)
*/
create table reserve
  (equipname	 varchar2(3), -- 设备名称代码
   equipspec	 varchar2(6), -- 设备规格型号
   unit 	 varchar2(6), -- 单位
   quantity 	 number(6),   -- 帐面数量
   actqty 	 number(6),   -- 实际数量(出库后数量)
   remain        number(6),   -- 可用数量(审核后数量)
   companyid     varchar2(3), -- 公司名
   stationid     varchar2(12),-- 基站名
   freqseg       varchar2(3), -- 频段
   equipfreq     varchar2(3)  -- 频率    
  )
  storage (initial 500k
           next 500k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_reserve_01 on reserve(equipname)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_reserve_02 on reserve(equipspec)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
--------------------------------------------------------------------------
/*
**  辅材低耗库存表 (同种类型设备的当前库存数量)
*/
create table reserve_other
  (equipname	 varchar2(3), -- 设备名称代码
   equipspec	 varchar2(6), -- 设备规格型号
   unit 	 varchar2(6), -- 单位
   quantity 	 number(6),   -- 帐面数量
   actqty 	 number(6),   -- 实际数量(出库后数量)
   remain        number(6),   -- 可用数量(审核后数量)
   companyid     varchar2(3), -- 公司名
   stationid     varchar2(12),-- 基站名
   price         number(8,4)  -- 单价 
  )
    storage (initial 500k
           next 500k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_reserve_03 on reserve_other(equipname)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_reserve_04 on reserve_other(equipspec)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
--------------------------------------------------------------------------
/*
**  辅材低耗库存外数量表 (同种类型设备、不同状态下的库存外数量)
*/
create table reserve_other_online
  (equipname	 varchar2(3), -- 设备名称代码
   equipspec	 varchar2(6), -- 设备规格型号
   unit 	 varchar2(6), -- 单位
   qty   	 number(6),   -- 数量
   companyid     varchar2(3), -- 公司名
   stationid     varchar2(12),-- 基站名
   status        varchar2(2), -- 状态
   price         number(8,4)  -- 单价 
  )
    storage (initial 500k
           next 500k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
--------------------------------------------------------------------------
/*
**  报损设备表
*/
create table equipscrap
  (id 	 	 char(11) primary key
			   using index tablespace ess_index, -- 设备编号
   equipname 	 varchar2(3),  -- 名称(代码)
   equipspec	 varchar2(6),  -- 设备规格型号
   freqseg       varchar2(2),  -- 频段
   equipfreq     varchar2(2),  -- 频率
   stationid 	 varchar2(12), -- 基站编号(代码)
   price 	 number(15,4), -- 单价
   indate 	 varchar2(8),  -- 入库日期
   scrapdate	 varchar2(8),  -- 报损日期
   cancelflag    varchar2(1),  -- 作废标志
   canceldate    varchar2(8),  -- 作废日期
   cancelname    varchar2(20), -- 作废操作员登录名
   sign          varchar2(2)   -- 资产性质代码
  )
  storage (initial 500k
           next 500k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_equipscrap_01 on equipscrap(equipname)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_equipscrap_02 on equipscrap(scrapdate)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
--------------------------------------------------------------------------
/*
**  设备入库单表
*/
create table inbill
  (billno      char(8) primary key
		       using index tablespace ess_index, -- 入(退)库单编号
   indate      varchar2(8),    -- 入(退)库日期
   inclass     varchar2(1),    -- 入库类别(代码)
   companyid   varchar2(3),    -- 退库公司(分公司代码)
   stationid   varchar2(12),   -- 退库基站(基站代码)
   boxbillno   varchar2(8),    -- 装箱单号
   dealwith    varchar2(12),   -- 制单人
   warehoust   varchar2(12),   -- 仓管员
   handle      varchar2(12),   -- 交货人
   cancelflag  varchar2(1),    -- 作废标志
   canceldate  varchar2(8),    -- 作废日期
   cancelname  varchar2(20),   -- 作废操作员登录名
   finance     varchar2(10)    -- 财务单据编号
  )
  storage (initial  1m
           next 1m
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_inbill_01 on inbill(companyid)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_inbill_02 on inbill(indate)
	tablespace  ess_index
	storage (initial 100k
		 next  100k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
---------------------------------------------------------
/*
**  入库单项目表
*/
create table inbillitem
  (billno 	char(8),      -- 入(退)库单编号
   contractno   varchar2(16), -- 合同号
   equipid	varchar2(11), -- 设备唯一编号(仅非新入库时用)
   equipname	varchar2(3),  -- 设备名称代码
   equipspec	varchar2(6),  -- 设备规格型号
   freqseg      varchar2(2),  -- 频段
   equipfreq    varchar2(2),  -- 频率
   unit 	varchar2(6),  -- 单位
   amount 	number(5),    -- 数量
   moneykind 	varchar2(10), -- 币种
   price 	number(15,4), -- 原币金额
   rmbprice     number(15,4), -- 人民币单价
   sum(money)   number(15,4), -- 总金额 (未用!)
   ispatch 	varchar2(1),  -- 是否已补标志 (未用!)
   isreject 	varchar2(1),  -- 是否报废标志 (未用!)
   remarks 	varchar2(30)  -- 备注
   sign         archar2(2)   -- 资产性质代码
  )
  storage (initial  1m
           next 1m
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_inbillitem_01 on inbillitem(billno)
	tablespace  ess_index
	storage (initial 100k
		 next  100k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
------------------------------------------------------------
/*
**  设备出库单(领用单)表
*/
create table outbill
  (billno    	char(8) primary key
			 using index tablespace ess_index, -- 出库单编号
   outdate      varchar2(8),   -- 出库日期
   appealno 	varchar2(8),   -- 申领单号
   inclass   	varchar2(1),   -- 出库类型(代码)
   companyid    char(3),       -- 领用部门(出库单位--分公司代码)
   stationid    varchar2(12),  -- 基站代码
   projectno    varchar2(12),  -- 工程编号
   itemno 	varchar2(12),  -- 工程项目编号
   planflag	varchar2(1),   -- 是否符合规划标志
   depincharge  varchar2(12),  -- 领用部门负责人
   handle   	varchar2(12),  -- 领用人
   warehoust 	varchar2(12),  -- 仓管员
   dealwith  	varchar2(12),  -- 制单人
   cancelflag   varchar2(1),   -- 作废标志
   canceldate   varchar2(8),   -- 作废日期
   cancelname   varchar2(20),  -- 作废操作员登录名
   memo         varchar2(1),   -- 是否备用 
   finance      varchar2(10)   -- 财务单据编号
  )
  storage (initial  1m
           next 1m
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_outbill_01 on outbill(companyid)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_outbill_02 on outbill(outdate)
	tablespace  ess_index
	storage (initial 100k
		 next  100k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
---------------------------------------------------------
/*
**  出库单项目表
*/
create table outbillitem
  (billno 	char(8),      -- 出库单编号
   equipno 	varchar2(11), -- 设备编号
   equipname	varchar2(3),  -- 设备名称代码
   equipspec	varchar2(6),  -- 设备规格型号
   freqseg      varchar2(2),  -- 频段
   equipfreq    varchar2(2),  -- 频率
   unit 	varchar2(6),  -- 单位
   amount 	number(5),    -- 数量
   price 	number(15,4), -- 单价
   sum          number(15,4), -- 金额
   moneykind 	varchar2(10), -- 币种
   ischange 	varchar2(1),  -- 是否换机标志
   coststyle 	varchar2(12), -- 费用类别
   remarks 	varchar2(30), -- 备注
   stationid    varchar2(12)  -- 基站代码
   seriesno 	varchar2(20)  -- 机身序列号
   sign         varchar2(2)   -- 资产性质代码        
  )
  storage (initial  1m
           next 1m
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_outbillitem_01 on outbillitem(billno)
	tablespace  ess_index
	storage (initial 100k
		 next  100k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
------------------------------------------------------------
/*
**  工程预算清单表
*/
create table equipapp
  (appealno 	char(8) primary key
			 using index tablespace ess_index, -- 工程预算清单表编号
   infodeptno varchar2(8),  -- 信息部编号
   appdate    varchar2(8),  -- 申领日期
   companyid  char(3),      -- 分公司编号(代码)
   stationid  varchar2(12),  -- 基站编号(代码)
   itemno 	varchar2(15), -- 项目编号
   reporter	varchar2(12), -- 填报人
   subssign     varchar2(12), -- 分公司工程部签名
   headsign  	varchar2(12), -- 总公司工程部签名(审核人1)
   verfyflg	varchar2(1),	-- 是否已审核标记
   verfydate  varchar2(8),  -- 审核日期   
   verify 	varchar2(12), -- 审核人(审核人2)
   cancelflag varchar2(1),  -- 作废标志
   canceldate varchar2(8),  -- 作废日期
   cancelname varchar2(20) -- 作废操作员登录名
   outsign    varchar2(1)  -- 是否已出库 ('1'表示已经出库)
   memo       varchat2(1)  -- 是否备用机 ('1' 为备用，'2'为否)
   instead    varchat2(1)  -- 是否换机  ('1'表示换机)
  )
  storage (initial  1m
           next 1m
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_equipapp_01 on equipapp(companyid)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_equipapp_02 on equipapp(appdate)
	tablespace  ess_index
	storage (initial 100k
		 next  100k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
------------------------------------------------------------
/*
**  工程预算清单项目表
*/
create table equipappitem
  (appealno 	char(8),      -- 工程预算清单表编号
   equipname 	varchar2(3),  -- 设备名称(代码)
   equipspec 	varchar2(6),  -- 设备规格(代码)
   equipfreq 	varchar2(2),  -- 设备频率
   freqseg      varchar2(2),  -- 设备频段
   unit 	varchar2(6),  -- 单位
   amount 	number(5),    -- 数量
   stationid 	varchar2(12),  -- 基站代码
   schemeflag varchar2(1),  -- 规划内/外标识
   coststyle 	varchar2(12), -- 费用类别
   remarks 	varchar2(30)  -- 备注
   stockform    varchar2(1)   -- 采购形式
   price        number(15,4)  -- 单价
   sum          number(20,4)  -- 金额
  )
  storage (initial  1m
           next 1m
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_equipappitem_01 on equipappitem(appealno)
	tablespace  ess_index
	storage (initial 100k
		 next  100k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
------------------------------------------------------------
/*
**  工程完工单表
*/
create table projbill
  (billno 	char(8) primary key
			 using index tablespace ess_index, -- 完工单编号
   itemno         varchar2(12),  --项目编号
   infodeptno varchar2(8),  -- 信息部编号
   companyid  char(3),      -- 分公司编号(代码)
   stationid	varchar2(12),  -- 基站编号(代码)
   overdate   varchar2(8),  -- 完工日期
   filldate   varchar2(8),  -- 填表日期
   frequency 	varchar2(8),  -- 安装频率   //作废，加入项目表中
   longitude 	varchar2(20), -- 经度
   latitude 	varchar2(20), -- 纬度
   address 	varchar2(50), -- 详细地址
   stuffcost 	number(15,2), -- 安装材料费用
   lwvalecost number(15,2), -- 低值易耗品费用
   smanager 	varchar2(12), -- 分公司工程部负责人
   incharge 	varchar2(12), -- 工程负责人(不用)
   sfinances 	varchar2(12), -- 分公司财务部负责人
   dealwith	varchar2(12), -- 制单人
   hmanager   varchar2(12), -- 总公司工程部经理(审核人1)
   hfinances 	varchar2(12), -- 计划财务部经理(意见，由审核人2填入)
   handle  	varchar2(12), -- 经手人(不用)
   verfyflg	varchar2(1),	-- 是否已审核标记
   verfydate  varchar2(8), 	-- 审核日期
   verify 	varchar2(12), -- 审核人(审核人2)
   cancelflag varchar2(1),  -- 作废标志
   canceldate varchar2(8), -- 作废日期
   cancelname varchar2(20) -- 作废操作员登录名
  )
  storage (initial  1m
           next 1m
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_projbill_01 on projbill(companyid)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_projbill_02 on projbill(stationid)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_projbill_03 on projbill(filldate)
	tablespace  ess_index
	storage (initial 100k
		 next  100k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
------------------------------------------------------------
/*
**  自购材料安装完工单表
*/
create table projbillself
  (billno 	char(8) primary key
			 using index tablespace ess_index, -- 完工单编号
   itemno         varchar2(12),  --项目编号
   infodeptno varchar2(8),  -- 信息部编号
   companyid  char(3),      -- 分公司编号(代码)
   stationid	varchar2(12),  -- 基站编号(代码)
   overdate   varchar2(8),  -- 完工日期
   filldate   varchar2(8),  -- 填表日期
   frequency 	varchar2(8),  -- 安装频率
   address 	varchar2(50), -- 详细地址
   judge     varchar2(100), --技术鉴定
   conclusion    varchar2(100), --验收结论
   smanager 	varchar2(12), -- 分公司工程部负责人
   incharge 	varchar2(12), -- 工程负责人(不用)
   sfinances 	varchar2(12), -- 分公司财务部负责人
   dealwith	varchar2(12), -- 制单人
   hmanager   varchar2(12), -- 总公司工程部经理(审核人1)
   hfinances 	varchar2(12), -- 计划财务部经理(意见，由审核人2填入)
   verfyflg	varchar2(1),	-- 是否已审核标记
   verfydate  varchar2(8), 	-- 审核日期
   verify 	varchar2(12), -- 审核人(审核人2)
   cancelflag varchar2(1),  -- 作废标志
   canceldate varchar2(8), -- 作废日期
   cancelname varchar2(20) -- 作废操作员登录名
  )

------------------------------------------------------------
/*
**  工程完工单项目表
*/
create table projbillitem
  (billno 	char(8),      -- 完工单编号
   equipno 	varchar2(11), -- 设备编号
   outbillno 	varchar2(8),  -- 出库单号
   otherindex varchar2(20), -- 其他指标
   price	number(15,4), -- 单价
   amntmoney	number(15,4), -- 金额
   remarks 	varchar2(20),  -- 备注
   equipname    varchar2(3),  --设备名称
   equipspec    varchar2(6),  --设备规格
   frequency 	varchar2(20)  -- 安装频率
   amount       number(5), --数量
  )
  storage (initial  1m
           next 1m
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_projbillitem_01 on projbillitem(billno)
	tablespace  ess_index
	storage (initial 100k
		 next  100k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
------------------------------------------------------------
/*
**  自购材料安装完工单项目表
*/
create table projbillselfitem
  (billno 	char(8),      -- 完工单编号
equipname   varchar2(3),  --设备名称
equipspec   varchar2(6), --设备规格型号
amount  number(5), --数量
price  number(15,4), --单价
sum   number(20,4), --金额
outno  vachar2(20), --出厂编号
seriesno  vachar2(20), --机身序列号
  )
 
------------------------------------------------------------
/*
**  安装材料清单表
*/
create table stufflist
  (billno 	char(8),      -- 完工单编号
   code 	varchar2(5)  -- 编号
  )
  storage (initial 100k
           next 100k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_stufflist_01 on stufflist(billno)
	tablespace  ess_index
	storage (initial 10k
		 next  10k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
------------------------------------------------------------
/*
**  低值易耗品清单表
*/
create table lowvlelist
  (billno 	char(8),      -- 完工单编号
   code 	varchar2(5)  -- 编号
  )
  storage (initial 100k
           next 100k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_lowvlelist_01 on lowvlelist(billno)
	tablespace  ess_index
	storage (initial 10k
		 next  10k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
------------------------------------------------------------
/*
**  设备变更登记表
*/
create table equipchng
  (billno	char(8) primary key
			 using index tablespace ess_index, -- 登记表编号
   companyid	char(3),	-- 公司编号(代码)
   stationid    varchar2(12),	-- 基站编号(代码)
   workdate	varchar2(8),	-- 填表时间
   equipno 	varchar2(11),	-- 变更(新)设备编号
   address	varchar2(40),	-- 变更地点
   chngdate	varchar2(8),	-- 变更时间
   producer	varchar2(30),	-- 生产厂家
   reason	varchar2(50),	-- 更换原因
   preequipno   varchar2(11),	-- 原设备编号
   dealtype	varchar2(2),	-- 原设备处理方式(代码)
   billcode	varchar2(8),	-- 单据编号(作废，不用)
   remark	varchar2(50),	-- 备注
   incharge	varchar2(12),	-- 工程负责人(不用)
   dealwith	varchar2(12),	-- 填表人
   manager	varchar2(12),	-- 工程部经理  (审核人1）
   appendix	varchar2(100),  -- 附件说明
   target	varchar2(100),  -- 技术指标说明及测试
   verfyflg	varchar2(1),	-- 是否已审核标记
   verfydate    varchar2(8),	-- 审核日期
   verify 	varchar2(12),   -- 审核人(审核人2)
   cancelflag   varchar2(1),    -- 作废标志
   canceldate   varchar2(8),    -- 作废日期
   cancelname   varchar2(20)    -- 作废操作员登录名
   equipfreq    varchar2(3)     -- 变更后的频率
  )
  storage (initial 1m
           next 1m
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_equipchng_01 on equipchng(companyid)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_equipchng_02 on equipchng(stationid)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_equipchng_03 on equipchng(workdate)
	tablespace  ess_index
	storage (initial 100k
		 next  100k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
------------------------------------------------------------
/*
** 工程物资调拨单表
*/
create table allot
  (billno	  char(8) primary key
			   using index tablespace ess_index, -- 单据编号
   infodeptno   varchar2(8),	-- 信息部编号
   prestationid varchar2(12),	-- 原规划安装地点(基站编号)
   plnstationid varchar2(12),	-- 现计划安装地点(基站编号)
   fixdate	  varchar2(8),	-- 日期
   reason	  varchar2(50),	-- 基站或设备撤消原因及去向
   headmangr	  varchar2(12),	-- 总公司工程部经理(审核人1)
   incharge	  varchar2(12),	-- 分公司工程部负责人
   verfyflg	  varchar2(1),	-- 是否已审核标记
   verfydate    varchar2(8),	-- 审核日期
   verify 	  varchar2(12), 	-- 审核人(审核人2)
   cancelflag   varchar2(1),	-- 作废标志
   canceldate   varchar2(8),	-- 作废日期
   cancelname	  varchar2(20)	-- 作废操作员登录名
  )
  storage (initial 500k
           next 500k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_allot_01 on allot(prestationid)
	tablespace  ess_index
	storage (initial 10k
		 next  10k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_allot_02 on allot(fixdate)
	tablespace  ess_index
	storage (initial 10k
		 next  10k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
------------------------------------------------------------
/*
** 工程物资调拨单项目表
*/
create table allotitem
  (billno	char(8),	-- 单据编号
   equipno 	varchar2(11),	-- 设备编号
   equipname	 varchar2(3), -- 设备名称代码
   equipspec	 varchar2(6), -- 设备规格型号
   amount 	number(5),	-- 数量
   remarks 	varchar2(20) 	-- 备注
  )
  storage (initial 500k
           next 500k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_allotitem_01 on allotitem(billno)
	tablespace  ess_index
	storage (initial 10k
		 next  10k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
------------------------------------------------------------
/*
**  设备报修单表
*/
create table maintain
  (billno	char(8) primary key
			 using index tablespace ess_index, -- 单据编号
   companyid	varchar2(3),	-- 送修单位(分公司编号)
   reporter	varchar2(12),	-- 报修人
   repdate	varchar2(8),	-- 报修日期
   equipno 	varchar2(11),	-- 设备编号
   equipname	varchar2(3),    -- 设备名称代码
   equipspec	varchar2(6),    -- 设备规格型号
   freqseg   	varchar2(2),	-- 频段
   fo		varchar2(20),	-- fo
   sn		varchar2(20),	-- sn
   usedate	varchar2(8),	-- 使用日期
   baddate	varchar2(8),	-- 故障日期
   badaddr	varchar2(12),	-- 故障地点(基站编号)
   describe	varchar2(200),  -- 故障简述
   reparedate	varchar2(8),	-- 维修日期(修复日期--厂家)
   prechecker	varchar2(12),	-- 初检人员
   preresult	varchar2(1),	-- 初检结果(代码:1-符合,2-有误,3-好设备)
   result	varchar2(60),	-- 维修结果说明
   repareman	varchar2(12),	-- 维修人员
   recommend	varchar2(50),	-- 使用建议
   amtmoney	number(15,2),	-- 维修费用总计
   sincharge	varchar2(12),	-- 送修公司负责人
   hincharge	varchar2(12),	-- 维修部门负责人
   seriesno 	varchar2(20),   -- 机身序列号//不用
   filldate	varchar2(8),	-- 填单日期
   deposit	varchar2(2),	-- 存放地点(仓库代码)
   status	varchar2(1),	-- 设备状态(好/坏)
   remarks	varchar2(50),	-- 维修备注
   recdate	varchar2(8),	-- 接收日期(厂家)
   content	varchar2(50),	-- 维修内容(厂家)	(描述说明)
   fixtarg	varchar2(50),	-- 修复后指标(厂家)	(描述说明)
   ffdate	varchar2(8),	-- 厂家填写日期
   cancelflag   varchar2(1),    -- 作废标志
   canceldate   varchar2(8),    -- 作废日期
   cancelname   varchar2(20),   -- 作废操作员登录名
   oprdate	varchar2(8), 	-- 操作日期
   equipfreq    varchar2(2),    -- 频率
   memo         varchar2(1),    -- 是否备机  (1 - 是, 2 - 否, 3 - 工具)
   outsign      varchar2(1)     -- 对应好设备是否出库('1'表示已经出库)
  )
  storage (initial 1m
           next 1m
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_maintain_01 on maintain(companyid)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_maintain_02 on maintain(repdate)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_maintain_03 on maintain(equipno)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
------------------------------------------------------------
/*
**  设备报修单历史表（结构同“设备报修单表”）
*/
create table maintainhsty
  (billno	char(8), 	-- 单据编号
   companyid	varchar2(3),	-- 送修单位(分公司编号)
   reporter	varchar2(12),	-- 报修人
   repdate	varchar2(8),	-- 报修日期
   equipno 	varchar2(11),	-- 设备编号
   equipname	 varchar2(3), -- 设备名称代码
   equipspec	 varchar2(6), -- 设备规格型号
   freqseg   	varchar2(1),	-- 频段(1-150mhz,2-280mhz)
   fo		varchar2(20),	-- fo
   sn		varchar2(20),	-- sn
   usedate	varchar2(8),	-- 使用日期
   baddate	varchar2(8),	-- 故障日期
   badaddr	varchar2(11),	-- 故障地点(基站编号)
   describe	varchar2(200),-- 故障简述
   reparedate	varchar2(8),	-- 维修日期(修复日期--厂家)
   prechecker	varchar2(12),	-- 初检人员
   preresult	varchar2(1),	-- 初检结果(代码:1-符合,2-有误)
   result	varchar2(60),	-- 维修结果说明
   repareman	varchar2(12),	-- 维修人员
   recommend	varchar2(50),	-- 使用建议
   amtmoney	number(15,2),	-- 维修费用总计
   sincharge	varchar2(12),	-- 送修公司负责人
   hincharge	varchar2(12),	-- 维修部门负责人
   seriesno 	varchar2(20), -- 机身序列号
   filldate	varchar2(8),	-- 填单日期
   deposit	varchar2(2),	-- 存放地点(仓库代码)
   status	varchar2(1),	-- 状态(好/坏)
   remarks	varchar2(50),	-- 维修备注
   recdate	varchar2(8),	-- 接收日期(厂家)
   content	varchar2(50),	-- 维修内容(厂家)	(描述说明)
   fixtarg	varchar2(50),	-- 修复后指标(厂家)	(描述说明)
   ffdate	varchar2(8),	-- 厂家填写日期
   cancelflag varchar2(1), -- 作废标志
   canceldate varchar2(8),  -- 作废日期
   cancelname varchar2(20), -- 作废操作员登录名
   oprdate	varchar2(8)	-- 操作日期
  )
  storage (initial 1m
           next 1m
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_maintainhsty_01 on maintainhsty(billno)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_maintainhsty_02 on maintainhsty(repdate)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
------------------------------------------------------------
/*
**  设备故障部位表
*/
create table reparepart
  (billno	char(8),	-- 维修单编号
   modlname	varchar2(40)	-- 模块名称
  )
  storage (initial 100k
           next 100k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_reparepart_01 on reparepart(billno)
	tablespace  ess_index
	storage (initial 10k
		 next  10k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
------------------------------------------------------------
/*
**  设备故障描述表
*/
create table troudesc
  (billno	char(8),	-- 维修单编号
   descno	varchar2(3)	-- 故障描述编号
  )
  storage (initial 50k
           next 50k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_troudesc_01 on troudesc(billno)
	tablespace  ess_index
	storage (initial 10k
		 next  10k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_troudesc_02 on troudesc(descno)
	tablespace  ess_index
	storage (initial 10k
		 next  10k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
------------------------------------------------------------
/*
**  设备维修结果表
*/
create table reparerlt
  (billno	char(8),	-- 维修单编号
   resultno	varchar2(3),	-- 维修结果类别编号
   resultval  varchar2(40)  -- 维修结果值
  )
  storage (initial 100k
           next 100k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_reparerlt_01 on reparerlt(billno)
	tablespace  ess_index
	storage (initial 10k
		 next  10k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_reparerlt_02 on reparerlt(resultno)
	tablespace  ess_index
	storage (initial 10k
		 next  10k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
------------------------------------------------------------
/*
**  设备维修更换模块表
*/
create table reparechng
  (billno	char(8),	-- 维修单编号
   modlname	varchar2(40),	-- 模块名称
   price	number(9,4)	-- 更换模块单价
  )
  storage (initial 100k
           next 100k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_reparechng_01 on reparechng(billno)
	tablespace  ess_index
	storage (initial 10k
		 next  10k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
------------------------------------------------------------
/*
**  模块变更记录表(每张表只能填写一个模块的记录)
*/
/*
-- 当前各模块编号
-- 设备型号
-- 机身号
-- fo
-- sn
*/
create table mdlchngrec
  (billno	char(8) primary key
			 using index tablespace ess_index,	-- 单据编号
   checkman	varchar2(12),	-- 检修人
   checkdate	varchar2(8),	-- 检修日期
   equipname	 varchar2(3), -- 设备名称代码
   equipspec	 varchar2(6), -- 设备规格型号
   seriesno	varchar2(20), -- 机身序列号
   fo		varchar2(20),	-- fo
   sn		varchar2(20),	-- sn
   usedate	varchar2(8),	-- 使用日期
   baddate	varchar2(8),	-- 故障日期
   address	varchar2(4),	-- 故障地点(基站编号)
   mdlname1	varchar2(40),	-- 更换模块名称一
   newmdlno1	varchar2(11),	-- 换上模块号码一
   oldmdlno1	varchar2(11),	-- 换下模块号码一
   remarks1	varchar2(30),	-- 备注一
   reparedate	varchar2(8),	-- 维修日期
   repareman	varchar2(12),	-- 维修人
   mdlname2	varchar2(40),	-- 更换模块名称二
   newmdlno2	varchar2(11),	-- 换上模块号码二
   oldmdlno2	varchar2(11),	-- 换下模块号码二
   remarks2	varchar2(30),	-- 备注二
   repdate	varchar2(8),	-- 上报日期
   cancelflag varchar2(1), -- 作废标志
   canceldate varchar2(8), -- 作废日期
   cancelname varchar2(20) -- 作废操作员登录名
  )
  storage (initial 500k
           next 500k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_mdlchngrec_01 on mdlchngrec(equipname)
	tablespace  ess_index
	storage (initial 10k
		 next  10k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_mdlchngrec_02 on mdlchngrec(repdate)
	tablespace  ess_index
	storage (initial 10k
		 next  10k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_mdlchngrec_03 on mdlchngrec(reparedate)
	tablespace  ess_index
	storage (initial 10k
		 next  10k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
------------------------------------------------------------
/*
**  模块部件更换报修单(每张单只能填一台设备的资料)
*/
create table modlchng
  (billno	char(8) primary key
			 using index tablespace ess_index, -- 单据编号
   companyid	varchar2(3),	-- 送修单位(分公司编号)
   reporter	varchar2(12),	-- 报修人
   repdate	varchar2(8),	-- 报修日期
   equipno 	varchar2(11),	-- 设备编号
   equipname	 varchar2(3), -- 设备名称代码
   equipspec	 varchar2(6), -- 设备规格型号
   describe	varchar2(200),-- 故障简述
   reparedate	varchar2(8),	-- 维修日期
   prechecker	varchar2(12),	-- 初检人员
   preresult	varchar2(1),	-- 初检结果(代码:1-符合,2-有误,3-好设备)
   repareman	varchar2(12),	-- 维修人员
   price	number(15,4),	-- 更换模块单价
   amtmoney	number(15,4),	-- 维修费用总计
   sincharge	varchar2(12),	-- 送修公司负责人
   hincharge	varchar2(12),	-- 维修部门负责人
   cancelflag varchar2(1), -- 作废标志
   canceldate varchar2(8), -- 作废日期
   cancelname varchar2(20) -- 作废操作员登录名
   seriesno 	varchar2(20), -- 机身序列号
  )
  storage (initial 1m
           next 1m
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_modlchng_01 on modlchng(companyid)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_modlchng_02 on modlchng(repdate)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
------------------------------------------------------------
/*
**  模块部件更换报修单项目(模块)
*/
create table modlchngitem
  (billno	varchar2(8),	-- 单据编号
   equipname	varchar2(3), -- 设备名称代码
   equipspec	varchar2(6), -- 设备规格型号
   modlno	varchar2(40)	-- 模块/部件编号
  )
  storage (initial 500k
           next 500k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_modlchngitem_01 on modlchngitem(billno)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_modlchngitem_02 on modlchngitem(equipname)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_modlchngitem_03 on modlchngitem(modlno)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
------------------------------------------------------------
/*
**  设备报损申请表
*/
create table scrap
  (billno	char(8) primary key
			 using index tablespace ess_index, -- 单据编号
   infodeptno	varchar2(8),	-- 信息部编号
   companyid	varchar2(3),	-- 申报单位(分公司编号)
   repdate	varchar2(8),	-- 填报日期
   equipno 	varchar2(11),	-- 资产(设备)编号
   equipvalue	number(15,2),	-- 资产原值
   depreciation number(15,2),-- 累计折旧
   netvalue	number(15,2),	-- 资产净值
   producer	varchar2(30),	-- 制造厂家
   usedyear	number(3),	-- 已使用年限
   outdate	varchar(6),	-- 出厂年月
   estivalue	number(15,2),	-- 估计处理价格
   describe	varchar2(80),	-- 描述(资产现状及处理原因)
   handle	varchar2(12),	-- 填表人
   smanager 	varchar2(12), -- (分公司)工程部负责人
   sgrlmang	varchar2(12),	-- 分公司总经理
   dealview	varchar2(60),	-- 技术鉴定及处理意见
   hmanager	varchar2(12),	-- 总公司工程管理部经理(审核人1)
   manmang 	varchar2(12),	-- 归口总监审核人意见（由审核人2填入)
   finances	varchar2(30),	-- 财务部意见（由审核人2填入)
   generalman	varchar2(30),	-- 总经理意见（由审核人2填入)
   remarks	varchar2(30),	-- 备注
   verfyflg	varchar2(1),	-- 是否已审核标记
   verify 	varchar2(12), -- 审核人2
   verfydate	varchar2(8),	-- 审核日期
   cancelflag varchar2(1), -- 作废标志
   canceldate varchar2(8), -- 作废日期
   cancelname varchar2(20) -- 作废操作员登录名
  )
  storage (initial 500k
           next 500k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_scrap_01 on scrap(companyid)
	tablespace  ess_index
	storage (initial 10k
		 next  10k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_scrap_02 on scrap(repdate)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_scrap_03 on scrap(equipno)
	tablespace  ess_index
	storage (initial 10k
		 next  10k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
------------------------------------------------------------------------------
/*
**  设备撤消申请单表
*/
create table repeal
  (billno	char(8) primary key
			 using index tablespace ess_index, -- 单据编号
   infodeptno	varchar2(8),	-- 信息部编号
   stationid	varchar2(12),	-- 基站编号
   dealdate	varchar(8),	-- 日期
   reason	varchar2(40),	-- 基站或设备撤消原因及去向
   incharge	varchar2(12),	-- 分公司工程部负责人
   headmang	varchar2(12),	-- 总公司工程部经理(审核人1)
   verfyflg	varchar2(1),	-- 是否已审核标记
   verfydate	varchar2(8),	-- 审核日期
   verify 	varchar2(12), -- 审核人2
   cancelflag varchar2(1),  -- 作废标志
   canceldate varchar2(8),  -- 作废日期
   cancelname varchar2(20) -- 作废操作员登录名
  )
  storage (initial 500k
           next 500k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_repeal_01 on repeal(stationid)
	tablespace  ess_index
	storage (initial 10k
		 next  10k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_repeal_02 on repeal(dealdate)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
------------------------------------------------------------------------------
/*
**  设备撤消申请单项目表
*/
create table repealitem
  (billno	char(8),	-- 单据编号
   equipno 	varchar2(11),	-- 设备编号
   equipname	 varchar2(3), -- 设备名称代码
   equipspec	 varchar2(6), -- 设备规格型号
   amount 	number(5),	-- 数量
   remarks	varchar2(30)	-- 备注
  )
  storage (initial 500k
           next 500k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_repealitem_01 on repealitem(billno)
	tablespace  ess_index
	storage (initial 50k
		 next  50k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/

------------------------------------------------------------------------------
------------------------------------------------------------------------------
/*
drop table chngclass;	-- 设备状态变动类别表
drop table company;		-- 公司表
drop table equipname;	-- 设备名称表
drop table equipmdle;	-- 设备名称/模块表
drop table equipspec;	-- 设备规格表
drop table equipstatus;	-- 设备状态表
drop table equiptype;	-- 设备类型表（名称+规格）??
drop table inclass;		-- 设备入库类别表
drop table outclass;		-- 设备出库类型表
drop table trouscene;	-- 故障现象表
drop table troutype;		-- 设备故障类别表
drop table warehouse;	-- 存放地点（仓库）表
drop table dealtype;		-- 变更设备处理方式表

*/
drop table chngclass;
drop table company;
drop table equipname;
drop table equipmdle;
drop table equipspec;
drop table equipstatus;
drop table equiptype;
drop table inclass;
drop table outclass;
drop table trouscene;
drop table warehouse;
drop table dealtype;
drop table troutype;
----------------------------------------------
/*
**  公司表
*/
create table company
  (id       char(3) primary key
		    using index tablespace ess_index, -- 编号
   name     varchar2(20), -- 名称
   address  varchar2(50), -- 地址
   postcode varchar2(6),  -- 邮编
   incharge varchar2(12), -- 负责人
   tel      varchar2(14), -- 电话
   fax      varchar2(14), -- 传真
   email    varchar2(30)  -- 电子邮件地址
  )
  storage (initial  20k
           next 20k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
------------------------------------------------------
/*
**  设备类型表(目前不用)
*/
create table equiptype
  (id   char(6) primary key
		using index tablespace ess_index, -- 序号
   nameid varchar2(3),  -- 名称代码
   specid varchar2(3)  -- 规格型号代码
  )
  storage (initial 10k
           next 10k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
------------------------------------------------------
/*
**  设备名称表
*/
create table equipname
  (id   char(3) primary key
		using index tablespace ess_index, -- 编号
   name varchar2(30),  -- 名称
   type varchar2(1)    -- 类别(0-主要设备,1-辅材低耗品)
  )
  storage (initial 5k
           next 5k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
-----------------------------------------------------
/*
**  设备名称/模块表
*/
create table equipmdle
  (nameid	varchar2(3),	-- 设备名称编号
   specid	varchar2(6),	-- 设备规格编号
   modulename	varchar2(3),	-- (设备包含)模块名称
   modulespec   varchar2(6),    -- (设备包含)模块规格
   price	number(10,4)	-- 模块单价
  )
  storage (initial 10k
           next 10k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_equipmdle_01 on equipmdle(nameid)
	tablespace  ess_index
	storage (initial 5k
		 next  5k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_equipmdle_02 on equipmdle(specid)
	tablespace  ess_index
	storage (initial 5k
		 next  5k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_equipmdle_03 on equipmdle(module)
	tablespace  ess_index
	storage (initial 5k
		 next  5k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
-----------------------------------------------------
/*
**  设备故障类别表
*/
create table troutype
  (nameid	varchar2(3),	-- 设备名称编号
   specid	varchar2(6),	-- 设备规格编号
   id   	varchar2(3) , -- 编号
   name 	varchar2(30)    -- 描述
  )
  storage (initial 50k
           next 50k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_troutype_01 on troutype(nameid)
	tablespace  ess_index
	storage (initial 5k
		 next  5k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_troutype_02 on troutype(specid)
	tablespace  ess_index
	storage (initial 5k
		 next  5k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_troutype_03 on troutype(id)
	tablespace  ess_index
	storage (initial 5k
		 next  5k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
-----------------------------------------------------
/*
**  设备规格表
*/
create table equipspec
  (id		varchar2(6), -- 编号
   name	varchar2(40),   -- 名称
   nameid varchar2(3) --设备名称编号
  )
  storage (initial 5k
           next 5k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
create index i_equipspec_01 on equipspec(id)
	tablespace  ess_index
	storage (initial 1k
		 next  1k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
create index i_equipspec_02 on equipspec(nameid)
	tablespace  ess_index
	storage (initial 1k
		 next  1k
		 pctincrease 0
		 minextents 1
		 maxextents 121
		)
/
--------------------------------------------------
/*
**  设备状态表
*/
create table equipstatus
  (id   char(2) primary key
		using index tablespace ess_index, -- 编号
   name varchar2(16)    -- 名称
  )
  storage (initial 1k
           next 1k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
-----------------------------------------------------
/*
**  设备频率表
*/
create table equipfreq
   ( id        varchar(2) primary key
                          using index tablespace ess_index, -- 编号
     freq      varchar2(12),   -- 名称
     equipname varchar2(3)     -- 设备名称(未用)
   )
/
-----------------------------------------------------------
/*
**  设备频段表
*/
create table freqseg
   ( id        varchar(2) primary key
                          using index tablespace ess_index, -- 编号
     name      varchar2(20),   -- 名称
     equipname varchar2(3)     -- 设备名称
   )
/
-----------------------------------------------------------
/*
**  设备入库类别表
*/
create table inclass
  (id   char(1) primary key
		using index tablespace ess_index, -- 编号
   name varchar2(20)    -- 名称
  )
  storage (initial 1k
           next 1k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
-----------------------------------------------------
/*
**  设备出库类型表
*/
create table outclass
  (id   char(1) primary key
		using index tablespace ess_index, -- 编号
   name varchar2(20)    -- 名称
  )
  storage (initial 1k
           next 1k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
------------------------------------------------------------
/*
**  设备状态变动类别表
*/
create table chngclass
  (id   char(2) primary key
		using index tablespace ess_index, -- 编号
   name varchar2(16)    -- 名称
  )
  storage (initial 1k
           next 1k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
------------------------------------------------------------
/*
**  设备故障现象表
*/
create table trouscene
  (id   char(2) primary key
		using index tablespace ess_index, -- 编号
   name varchar2(20)    -- 名称
  )
  storage (initial 1k
           next 1k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
------------------------------------------------------------
/*
**  设备(部件)存放地点表
*/
create table warehouse
  (id   char(1) primary key
		using index tablespace ess_index, -- 编号
   name varchar2(20)    -- 名称
  )
  storage (initial 1k
           next 1k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
------------------------------------------------------------
/*
**  变更设备处理方式表
*/
create table dealtype
  (id   char(2) primary key
		using index tablespace ess_index, -- 编号
   name varchar2(20)    -- 名称
  )
  storage (initial 1k
           next 1k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
------------------------------------------------------------
/*
**  设备维修结果类别表
*/
create table represult
  (id   char(3) primary key
		using index tablespace ess_index, -- 编号
   name varchar2(30)    -- 名称
  )
  storage (initial 1k
           next 1k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
------------------------------------------------------------
/*
**  设备资产性质表
*/
create table sign
  (id   char(2) constraint pk_sign primary key
                using index tablespace ess_index, --编号
   name varchar2(16)    --名称
  )
  storage ( initial 1k
          next 1k
	  pctincrease 0
	  minextents 1
	  maxextents 121
	  )
/
---------------------------------------------------------------
/*
**  工程预算采购形式表
*/
create table stockform
   (id   	char(1) constraint primary key
                	using index tablespace ess_index, --编号
   name 	varchar2(15)    --名称
   )
   storage ( initial 1k
           next 1k
	   pctincrease 0
	   minextents 1
	   maxextents 121
	   )
/ 
-----------------------------------------------------------------------
/*
**  基站表
*/
create table station
  (id 	   	varchar2(12) primary key
	   	using index tablespace ess_index,  -- 基站编号 
   name    	varchar2(40), -- 名称
   companyid 	varchar2(3) -- 公司代码
  )
  storage (initial  100k
           next 100k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
-----------------------------------------------------------------------
/*
**  基站详细信息表
*/
create table station_info  
  (stationid   		varchar2(12) primary key
               			using index tablespace ess_index,  -- 基站编号 
   address     		varchar2(50),  		-- 详细地址
   longitude   		varchar2(15),  		-- 经度
   latitude    		varchar2(15),  		-- 纬度
   height      		varchar2(5),   		-- 海拔高度
   antenna     		varchar2(5),    	-- 天线距地面高度
   lease_unit           varchar2(20),		-- 出租单位
   tele_no              varchar2(10),		-- 联系电话
   page_no              varchar2(15),		-- 传呼机号
   bargain_date         varchar2(8),		-- 合同期限
   hire                 number(10,2),		-- 租金
   elec_price           number(10,2),		-- 电价
   house_area           number(10,2),		-- 机房面积
   now_install          number(5),		-- 现装机数
   will_install         number(5),		-- 可装机数
   antenna_area         number(10,2),		-- 天线面积
   antenna_num          number(5),		-- 可装天线数
   phase                number(1),		-- 市电相数
   capacity             number(10,2),		-- 市电容量
   backup_capacity      number(10,2),		-- 备电容量
   remark               varchar2(30)		-- 备注
  )
  storage (initial  100k
           next 100k
           pctincrease 0
           minextents 1
           maxextents 121
          )
/
-------------------------------------------------------------------------
/*
**  货币类型表
*/
create table moneykind
   (id   char(1) primary key
                 using index tablespace ess_index, --编号
    name varchar2(15)    --名称
   )
   storage ( initial 1k
           next 1k
	   pctincrease 0
	   minextents 1
	   maxextents 121
	   )
/
--------------------------------------------------------------- 
/*
**  兑换汇率表
*/
create table exchangerate
   (id          char(1) primary key
                        using index tablespace ess_index, --编号
    moneykind   varchar2(15),
    rate        number(8,2)    --名称
   )
   storage ( initial 1k
           next 1k
	   pctincrease 0
	   minextents 1
	   maxextents 121
	   )
/
--------------------------------------------------------------- 
打印出库单使用的临时表
-------------------------------------------------------------------------
/*
**  cmtd-new表
*/
create table ess_cmtd_new
   (id          varchar2(11),   -- 设备编号
    equipname   varchar2(3),    -- 设备名称
    equipspec   varchar2(6),    -- 设备规格
    freqseg     varchar2(5),    -- 频段
    equipfreq   varchar2(5),    -- 频率
    unit        varchar2(8),    -- 单位
    qty         number(5),      -- 数量
    price       number(10,4),   -- 单价
    money         number(12,4), -- 金额
    stationid   varchar2(15)    -- 基站名
   )
   storage ( initial 100k
           next 100k
	   pctincrease 0
	   minextents 1
	   maxextents 121
	   )
/
--------------------------------------------------------------- 
/*
**  cmtd-old表
*/
create table ess_cmtd_old
   (id          varchar2(11),   -- 设备编号
    equipname   varchar2(3),    -- 设备名称
    equipspec   varchar2(6),    -- 设备规格
    freqseg     varchar2(5),    -- 频段
    equipfreq   varchar2(5),    -- 频率
    unit        varchar2(8),    -- 单位
    qty         number(5),      -- 数量
    price       number(10,4),   -- 单价
    money         number(12,4),   -- 金额
    stationid   varchar2(15)    -- 基站名
   )
   storage ( initial 100k
           next 100k
	   pctincrease 0
	   minextents 1
	   maxextents 121
	   )
/
--------------------------------------------------------------- 
/*
**  npn-new表
*/
create table ess_npn_new
   (id          varchar2(11),   -- 设备编号
    equipname   varchar2(3),    -- 设备名称
    equipspec   varchar2(6),    -- 设备规格
    freqseg     varchar2(5),    -- 频段
    equipfreq   varchar2(5),    -- 频率
    unit        varchar2(8),    -- 单位
    qty         number(5),      -- 数量
    price       number(10,4),   -- 单价
    money         number(12,4),   -- 金额
    stationid   varchar2(15)    -- 基站名
   )
   storage ( initial 100k
           next 100k
	   pctincrease 0
	   minextents 1
	   maxextents 121
	   )
/
--------------------------------------------------------------- 
/*
**  npn-old表
*/
create table ess_npn_old
   (id          varchar2(11),   -- 设备编号
    equipname   varchar2(3),    -- 设备名称
    equipspec   varchar2(6),    -- 设备规格
    freqseg     varchar2(5),    -- 频段
    equipfreq   varchar2(5),    -- 频率
    unit        varchar2(8),    -- 单位
    qty         number(5),      -- 数量
    price       number(10,4),   -- 单价
    money         number(12,4),   -- 金额
    stationid   varchar2(15)    -- 基站名
   )
   storage ( initial 100k
           next 100k
	   pctincrease 0
	   minextents 1
	   maxextents 121
	   )
/
--------------------------------------------------------------- 