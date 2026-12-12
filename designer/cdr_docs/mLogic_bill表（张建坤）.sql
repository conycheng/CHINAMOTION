-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
--操作员表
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

ALTER TABLE BMS_USER ADD  CONSTRAINT BMS_USER_ROLE_FK
 FOREIGN KEY (ROLE_ID)
  REFERENCES SMSBL.ROLE (ROLE_ID) ;

--业务表

CREATE TABLE BUSINESS (
  VSP_ID             VARCHAR2 (32)  NOT NULL,
  SERVICE_ID         VARCHAR2 (20)  NOT NULL,
  BUSINESS_NAME      VARCHAR2 (50)  NOT NULL,
  BUSINESS_TEMPLATE  VARCHAR2 (50)  NOT NULL,
  COMMAND_NAME       VARCHAR2 (100),
  FEEUSER_TYPE       NUMBER (3),
  FEE_TYPE           VARCHAR2 (10),
  FEE_CODE           VARCHAR2 (10),
  SERVE_DATE         VARCHAR2 (20),
  DESIGNER           VARCHAR2 (30)  NOT NULL,
  OPERATOR           VARCHAR2 (30))

--CDR表，加了City_id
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


--号段表
  CREATE TABLE SEGMENT (
  INDEX      VARCHAR2 (5)  NOT NULL,
  M_CITY     VARCHAR2 (20)  NOT NULL,
  M_SEGMENT  VARCHAR2 (10)  NOT NULL)
CREATE UNIQUE INDEX SEGMENT_X ON
  "SMSBL".SEGMENT(INDEX);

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

--按条计费表
 CREATE TABLE SETTLE_PIECE (
  VSP_ID         VARCHAR2 (32),
  SERVICE_ID     VARCHAR2 (20),
  FEE_USER       VARCHAR2 (21)  NOT NULL,
  TRANSACT_TIME  DATE          NOT NULL,
  FEE_CODE       VARCHAR2 (10),
  QUEUE_ID       NUMBER (5),
  SETTLE_DATE    VARCHAR2 (7)  NOT NULL)
