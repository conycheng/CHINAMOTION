-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
-- 在网关机器上：

drop table listlog;

create table listlog
 (listdate  date,
  listrow   number(9),
  status    varchar2(1),
  errordesc varchar2(200)
 )
  pctfree 10 pctused 40
  storage
  (initial 1M next 1M pctincrease 0
   maxextents unlimited)
/
--------
drop table listerr;

create table listerr
 (processtime date,
  errordesc   varchar2(200)
 )
  pctfree 10 pctused 40
  storage
  (initial 1M next 1M pctincrease 0
   maxextents unlimited)
/
-------
drop table smscdr;

create table smscdr
 (vsp_id        varchar2(32),            -- 服务提供商ID
  service_id    varchar2(20),            -- 服务ID，如：1 波波Q
  msg_kind      varchar2(1)  not null,   -- 信息分类 '0':MT,'1':MO
  gw_o_sn       number(7),               -- 网关消息流水号
  src_no        varchar2(21) not null,   -- 源号码
  dst_no        varchar2(21) not null,   -- 目标号码
  regdelivery   number(1)    not null,   -- 是否需要用户收条信息标志
  transact_time date         not null,   -- 消息发送/接收时间
  queue_id      number(5),               -- 队列号，对应实际与运营商通讯端口
  smc_id        varchar2(32),            -- 短信中心标识，MO信息才有
  status        number(3)    not null,   -- 状态位
  resp_time     date,                    -- 应答时间，MT/MO其含义不同
  block_no      number(2),               -- 同一短信的序号，一般为1
  block_total   number(3),               -- 同一短信拆分总条数
  feeuser_type  number(3),               -- 收费对象：源，目标，SP
  fee_type      varchar2(10),            -- 资费类型：按条，包月等
  fee_code      varchar2(10),            -- 费率，单位：分人民币
  feeuser_id    varchar2(32),            -- 收费用户号，如果feeuser_type=3，
                                         -- 则本字段内容无效
  msg           varchar2(200),            -- 信息内容，如是二进制，则是部分内容
  recp_state    varchar2(15)
 )
  pctfree 15 pctused 60
  storage
  (initial 20M next 10M pctincrease 0
   maxextents unlimited)
/

create index cdr_date
  on smscdr(transact_time)
  pctfree 15
  storage
   (initial 5M next 1M pctincrease 0
    maxextents unlimited)
  tablespace smsgw_idx
/
-----------------------------------------------------
-- 以下在计费机器上

drop table smscdr;

create table smscdr
 (vsp_id        varchar2(32),            -- 服务提供商ID
  service_id    varchar2(20),            -- 服务ID，如：1 波波Q
  msg_kind      varchar2(1)  not null,   -- 信息分类 '0':MT,'1':MO
  gw_o_sn       number(7),               -- 网关消息流水号
  src_no        varchar2(21) not null,   -- 源号码
  dst_no        varchar2(21) not null,   -- 目标号码
  regdelivery   number(1)    not null,   -- 是否需要用户收条信息标志
  transact_time date         not null,   -- 消息发送/接收时间
  queue_id      number(5),               -- 队列号，对应实际与运营商通讯端口
  smc_id        varchar2(32),            -- 短信中心标识，MO信息才有
  status        number(3)    not null,   -- 状态位
  resp_time     date,                    -- 应答时间，MT/MO其含义不同
  block_no      number(2),               -- 同一短信的序号，一般为1
  block_total   number(3),               -- 同一短信拆分总条数
  feeuser_type  number(3),               -- 收费对象：源，目标，SP
  fee_type      varchar2(10),            -- 资费类型：按条，包月等
  fee_code      varchar2(10),            -- 费率，单位：分人民币
  feeuser_id    varchar2(32),            -- 收费用户号，如果feeuser_type=3，
                                         -- 则本字段内容无效
  msg           varchar2(200)            -- 信息内容，如是二进制，则是部分内容
  recp_state    varchar2(15)
 )
  pctfree 15 pctused 60
  storage
  (initial 1500M next 200M pctincrease 0
   maxextents unlimited)
/

create index cdr_date
  on smscdr(transact_time)
  pctfree 15
  storage
   (initial 100M next 50M pctincrease 0
    maxextents unlimited)
  tablespace indx
/

create index cdr_service
  on smscdr(service_id)
  pctfree 15
  storage
   (initial 100M next 50M pctincrease 0
    maxextents unlimited)
  tablespace indx
/

create index cdr_dstno
  on smscdr(dst_no)
  pctfree 15
  storage
   (initial 100M next 50M pctincrease 0
    maxextents unlimited)
  tablespace indx
/

create index cdr_srcno
  on smscdr(src_no)
  pctfree 15
  storage
   (initial 100M next 50M pctincrease 0
    maxextents unlimited)
  tablespace indx
/
--------------------------------------------------------------
CREATE TABLE CDR_QUERY (
  SRC_NO         VARCHAR2 (21)  NOT NULL,
  DST_NO         VARCHAR2 (21)  NOT NULL,
  SERVICE_ID     VARCHAR2 (20),
  MSG_KIND       VARCHAR2 (1)  NOT NULL,
  TRANSACT_TIME  DATE          NOT NULL,
  QUEUE_ID       NUMBER (5),
  STATUS         NUMBER (3)    NOT NULL,
  M_CITY         VARCHAR2 (20),
  VSP_ID         VARCHAR2 (30))
  pctfree 10 pctused 40
  storage
  (initial 10M next 2M pctincrease 0
   maxextents unlimited)
/

CREATE INDEX QUERY_DATE ON
  CDR_QUERY(TRANSACT_TIME)
  pctfree 15
  storage
   (initial 10M next 5M pctincrease 0
    maxextents unlimited)
  tablespace indx
/

CREATE INDEX QUERY_DSTNO ON
  CDR_QUERY(DST_NO)
  pctfree 15
  storage
   (initial 5M next 1M pctincrease 0
    maxextents unlimited)
  tablespace indx
/

CREATE INDEX QUERY_SERVICE ON
  CDR_QUERY(SERVICE_ID)
  pctfree 15
  storage
   (initial 5M next 1M pctincrease 0
    maxextents unlimited)
  tablespace indx
/
--------------------------------------------------------------
drop table business;

create table business
 (vsp_id            varchar2(32)    not null,
  service_id        varchar2(20)    not null,
  business_name     varchar2(50)    not null,
  business_template varchar2(50)    not null,
  command_name      varchar2(100),
  feeuser_type      number(3),
  fee_type          varchar2(10),
  fee_code          varchar2(10),
  serve_date        varchar2(20),
  designer          varchar2(30)    not null,
  operator          varchar2(30)
 )
  pctfree 10 pctused 40
  storage
  (initial 1M next 100K pctincrease 0
   maxextents unlimited)
/

------------------------------------------------------
CREATE TABLE ROLE ( 
  ROLE_ID    VARCHAR2 (6)  NOT NULL, 
  ROLE_NAME  VARCHAR2 (20), 
  REMARK     VARCHAR2 (100), 
  CONSTRAINT ROLE_PK
  PRIMARY KEY (ROLE_ID) 
    USING INDEX 
     TABLESPACE indx PCTFREE 10
     STORAGE ( INITIAL 100k NEXT 100k PCTINCREASE 0 ))
   PCTFREE 10
   PCTUSED 70
   INITRANS 1
  STORAGE ( 
   INITIAL 1M
   NEXT 500k
   PCTINCREASE 0
   MINEXTENTS 1
   )
   NOCACHE; 

CREATE TABLE BMS_USER ( 
  USER_ID      VARCHAR2 (15)  NOT NULL, 
  ROLE_ID      VARCHAR2 (6), 
  PASSWD       VARCHAR2 (20)  NOT NULL, 
  USERNAME     VARCHAR2 (20)  NOT NULL, 
  CREATE_DATE  DATE          NOT NULL, 
  STATUS       VARCHAR2 (1), 
  NOTE         VARCHAR2 (200),
  CONSTRAINT BMS_USER_PK
  PRIMARY KEY ( USER_ID ) 
    USING INDEX 
     TABLESPACE indx PCTFREE 10
     STORAGE ( INITIAL 100k NEXT 100k PCTINCREASE 0 ))
   PCTFREE 10
   PCTUSED 70
   INITRANS 1
  STORAGE ( 
   INITIAL 1M
   NEXT 500k
   PCTINCREASE 0
   MINEXTENTS 1
   )
   NOCACHE; 

ALTER TABLE BMS_USER ADD  CONSTRAINT BMS_USER_ROLE_FK
 FOREIGN KEY (ROLE_ID) 
  REFERENCES ROLE (ROLE_ID) ;
----------------------------------------------------------
CREATE TABLE FEE_TYPE ( 
  CODE  CHAR (1)      NOT NULL, 
  NAME  VARCHAR2 (20))
   PCTFREE 10
   PCTUSED 40
  STORAGE ( 
   INITIAL 10k
   NEXT 10k
   PCTINCREASE 0);
----------------------------------------------
CREATE TABLE FEE_USER_TYPE ( 
  CODE  CHAR (1)      NOT NULL, 
  NAME  VARCHAR2 (20), 
  PRIMARY KEY ( CODE ) 
    USING INDEX 
     TABLESPACE indx PCTFREE 10
     STORAGE ( INITIAL 4k NEXT 4k PCTINCREASE 0 ))
   PCTFREE 10
   PCTUSED 40
  STORAGE ( 
   INITIAL 10k
   NEXT 10k
   PCTINCREASE 0
   );

-----------------------------------------------------
--包月计费表
CREATE TABLE SETTLE_MONTH ( 
  VSP_ID         VARCHAR2 (32)  NOT NULL, 
  SERVICE_ID     VARCHAR2 (20)  NOT NULL, 
  FEE_USER       VARCHAR2 (21)  NOT NULL, 
  TRANSACT_TIME  DATE          NOT NULL, 
  FEE_CODE       VARCHAR2 (10), 
  QUEUE_ID       NUMBER (5), 
  SETTLE_DATE    VARCHAR2 (7)  NOT NULL, 
  PRIMARY KEY ( VSP_ID, SERVICE_ID, FEE_USER, SETTLE_DATE ) 
    USING INDEX 
     TABLESPACE indx PCTFREE 10
     STORAGE ( INITIAL 5M NEXT 5M PCTINCREASE 0 ))
   PCTFREE 30
   PCTUSED 40
  STORAGE ( 
   INITIAL 20M
   NEXT 20M
   PCTINCREASE 0
  ); 
-------------------------------------------
--按条计费表
CREATE TABLE SETTLE_PIECE ( 
  VSP_ID         VARCHAR2 (32), 
  SERVICE_ID     VARCHAR2 (20), 
  FEE_USER       VARCHAR2 (21)  NOT NULL, 
  TRANSACT_TIME  DATE          NOT NULL, 
  FEE_CODE       VARCHAR2 (10), 
  QUEUE_ID       NUMBER (5), 
  SETTLE_DATE    VARCHAR2 (7)  NOT NULL)
   PCTFREE 30
   PCTUSED 40
  STORAGE ( 
   INITIAL 50M
   NEXT 50M
   PCTINCREASE 0
  );
-----------------------------------------------
--错误信息表
CREATE TABLE PROG_ERROR (
  PROGRAM_NAME  VARCHAR2 (40)  NOT NULL,
  ERR_NO        NUMBER (10)   NOT NULL,
  ERR_TXT       VARCHAR2 (200)  NOT NULL,
  RISE_TIME     DATE          NOT NULL)
  pctfree 10 pctused 70
  storage
  (initial 5M next 1M pctincrease 0
   maxextents unlimited)
/
------------------------------------------------
--号段表
  CREATE TABLE SEGMENT (
  IDX        VARCHAR2 (5)  NOT NULL,
  M_CITY     VARCHAR2 (20)  NOT NULL,
  M_SEGMENT  VARCHAR2 (10)  NOT NULL)
  pctfree 10 pctused 70
  storage
  (initial 2M next 1M pctincrease 0
   maxextents unlimited)
/

CREATE UNIQUE INDEX SEGMENT_X ON
  SEGMENT(IDX)
  pctfree 15
  storage
   (initial 500k next 500k pctincrease 0
    maxextents unlimited)
  tablespace indx
/
