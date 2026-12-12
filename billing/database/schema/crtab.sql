-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
/*==============================================================*/
/* Database name:  PhysicalDataModel_11                         */
/* DBMS name:      ORACLE Version 8i2 (8.1.6)                   */
/* Created on:     2003-4-28 14:23:15                           */
/*==============================================================*/

spool crt_tab.log

/*==============================================================*/
/* Table : msg_deliver                                          */
/*==============================================================*/

drop table msg_deliver;

create table msg_deliver  (
   log_i_SN             NUMBER(20)                       not null,
   smc_id               VARCHAR2(32)                     not null,
   Msg_Type             NUMBER(5)                        not null,
   SRC_NO               VARCHAR2(21)                     not null,
   DST_NO               VARCHAR2(21)                     not null,
   RegDelivery          NUMBER(1)                        not null,
   GW_O_SN              NUMBER(7),
   MsgLength            NUMBER(10)                       not null,
   MsgContent           VARCHAR2(4000),
   IfEncode             NUMBER(1),
   recv_Time            DATE                             not null,
   Status               NUMBER(3),
   Return_Code          NUMBER(10),
   Delv_Time            DATE,
   RETRY_TIMES          NUMBER(2),
   TRY_TIME             DATE,
   Vsp_SN               NUMBER(20)
)storage(initial 20M next 5M pctincrease 0)

/
alter table msg_deliver add constraint pk_msg_deliver primary key(log_i_sn)
using index storage(initial 5M next 1M pctincrease 0) tablespace smsgw_idx
/

CREATE INDEX idx_msgdel_dno on msg_deliver(dst_no) storage
(initial 5M next 1M pctincrease 0) tablespace smsgw_idx
/

CREATE INDEX idx_msgdel_rtime on msg_deliver(recv_time) storage
(initial 5M next 1M pctincrease 0) tablespace smsgw_idx
/


/*==============================================================*/
/* Table : smc_msg_error                                        */
/*==============================================================*/

drop table smc_msg_error;

create table smc_msg_error  (
   log_i_SN             NUMBER(20)                       not null,
   smc_Id               VARCHAR2(32)                     not null,
   Msg_Type             NUMBER(5)                        not null,
   SRC_NO               VARCHAR2(21)                     not null,
   DST_NO               VARCHAR2(21)                     not null,
   DelivRecp            NUMBER(1)                        not null,
   MSG_O_SN             NUMBER(20),
   AtTime               DATE                             not null,
   Status               NUMBER(3)                        not null,
   Return_Code          NUMBER(10)                       not null
)storage(initial 20M next 5M pctincrease 0)

/
alter table smc_msg_error add constraint pk_msgerr primary key(log_i_sn)
using index storage(initial 3M next 1M pctincrease 0) tablespace smsgw_idx
/


/*==============================================================*/
/* Table : smc_msg_init                                         */
/*==============================================================*/

drop table smc_msg_init;

create table smc_msg_init  (
   LOG_I_SN             NUMBER(20)                       not null,
   Smc_Id               VARCHAR2(32)                     not null,
   Smc_MsgType          NUMBER(10)                       not null,
   Src_NO               VARCHAR2(21)                     not null,
   DST_NO               VARCHAR2(21)                     not null,
   DelivRecp            NUMBER(1)                        not null,
   BodyLength           NUMBER(10)                       not null,
   Recv_Time            DATE                             not null,
   CONTENT              VARCHAR2(4000)
)storage(initial 300M next 50M pctincrease 0)
/

alter table smc_msg_init add constraint pk_msginit primary key(log_i_sn)
using index storage(initial 30M next 10M pctincrease 0) tablespace smsgw_idx
/


/*==============================================================*/
/* Table : smc_msg_session                                      */
/*==============================================================*/

drop table smc_msg_session;

create table smc_msg_session  (
   log_i_SN             NUMBER(20)                       not null,
   smc_Id               VARCHAR2(32)                     not null,
   Msg_Type             NUMBER(5)                        not null,
   SRC_NO               VARCHAR2(21)                     not null,
   DST_NO               VARCHAR2(21)                     not null,
   RegDelivery          NUMBER(1)                        not null,
   GW_O_SN              NUMBER(7),
   recv_Time            DATE                             not null,
   Status               NUMBER(3),
   Return_Code          NUMBER(10),
   DelvTime             DATE,
   Vsp_SN               NUMBER(20)
) storage(initial 50M next 10M pctincrease 0)
/
alter table smc_msg_session add constraint pk_smcmsgsess primary key(log_i_sn)
using index storage(initial 10M next 3M pctincrease 0) tablespace smsgw_idx
/

CREATE INDEX idx_smcmsgses_rtime on smc_msg_session(recv_time) storage
(initial 10M next 3M pctincrease 0) tablespace smsgw_idx
/


/*==============================================================*/
/* Table : vsp_msg_error                                        */
/*==============================================================*/

drop table vsp_msg_error;

create table vsp_msg_error  (
   MSG_O_SN             NUMBER(20)                       not null,
   GW_O_SN              NUMBER(7),
   LOG_O_SN             NUMBER(20)                       not null,
   Queue_Id             NUMBER(5)                        not null,
   ROUTE_ID             NUMBER(5),
   Msg_Type             NUMBER(5)                        not null,
   Vsp_SN               NUMBER(20)                       not null,
   Block_No             NUMBER(2)                        not null,
   VSP_ID               VARCHAR2(32)                     not null,
   ERROR_CODE           NUMBER(10),
   AtTime               DATE                             not null
) storage(initial 50M next 10M pctincrease 0)

/
alter table vsp_msg_error add constraint pk_vspmsgerr primary key(msg_o_sn)
using index storage(initial 5M next 2M pctincrease 0) tablespace smsgw_idx
/


drop table vsp_msg_filtered;

create table vsp_msg_filtered  (
   LOG_O_SN             NUMBER(20)                       not null,
   Vsp_SN               NUMBER(10)                       not null,
   Vsp_Id               VARCHAR2(32)                     not null,
   Filter_Code          VARCHAR2(3)                      not null
)
/


/*==============================================================*/
/* Table : vsp_msg_init                                         */
/*==============================================================*/

drop table vsp_msg_init;

create table vsp_msg_init  (
   log_o_sn             NUMBER(20)                       not null,
   GW_O_SN              VARCHAR2(7),
   Msg_Type             NUMBER(5)                        not null,
   Vsp_sn               NUMBER(20)                       not null,
   vsp_id               VARCHAR2(32)                     not null,
   Src_NO               VARCHAR2(21)                     not null,
   DST_NO               VARCHAR2(21)                     not null,
   Service_Id           VARCHAR2(20),
   FeeUser_Type         NUMBER(3),
   Fee_Type             VARCHAR2(10),
   Fee_Code             VARCHAR2(10),
   FeeUser_Id           VARCHAR2(32),
   Data_Type            NUMBER(3)                        not null,
   Data_Encode          NUMBER(3)                        not null,
   RegDelivery          NUMBER(1)                        not null,
   Body_Length          NUMBER(10)                       not null,
   Receive_Time         DATE,
   CONTENT              VARCHAR2(4000)
) storage(initial 500M next 50M pctincrease 0)
/
alter table vsp_msg_init add constraint pk_vspmsginit primary key(log_o_sn)
using index storage(initial 50M next 10M pctincrease 0) tablespace smsgw_idx
/


/*==============================================================*/
/* Table : vsp_msg_session                                      */
/*==============================================================*/

drop table vsp_msg_session;

create table vsp_msg_session  (
   MSG_O_SN             NUMBER(20)                       not null,
   log_o_sn             NUMBER(20),
   GW_O_SN              NUMBER(7),
   Queue_Id             NUMBER(5)                        not null,
   ROUTE_ID             NUMBER(5),
   Msg_Type             NUMBER(5)                        not null,
   Vsp_SN               NUMBER(20)                       not null,
   Block_No             NUMBER(2)                        not null,
   VSP_ID               VARCHAR2(32)                     not null,
   SRC_NO               VARCHAR2(21)                     not null,
   DST_NO               VARCHAR2(21)                     not null,
   RegDelivery          NUMBER(1)                        not null,
   SmcMsg_Id            VARCHAR2(64),
   Submit_Time          DATE                             not null,
   Resp_Time            DATE,
   Status               NUMBER(3)                        not null,
   Return_Code          NUMBER(10),
   Retry_Times          NUMBER(2)                        not null,
   Vsp_RespTime         DATE,
   Vsp_Status           NUMBER(3)                        not null,
   Vsp_ReturnCode       NUMBER(10),
   Vsp_RetryTimes       NUMBER(2),
   FEE_TYPE             VARCHAR2(10),
   RECP_STATE           VARCHAR2(15),
   RECP_TIME            DATE,
   BLOCK_TOTAL          NUMBER(3)                        not null,
   SERVICE_ID           VARCHAR2(20),
   TRY_TIME             DATE
) storage(initial 50M next 10M pctincrease 0)

/
alter table vsp_msg_session add constraint pk_msgsess primary key(msg_o_sn)
using index storage(initial 5M next 2M pctincrease 0) tablespace smsgw_idx
/

CREATE INDEX idx_msgses_status on vsp_msg_session(status) storage
(initial 5M next 2M pctincrease 0) tablespace smsgw_idx
/

CREATE INDEX idx_msgses_stime on vsp_msg_session(submit_time) storage
(initial 5M next 2M pctincrease 0) tablespace smsgw_idx
/

create index idx_vspmsgses_logsn on vsp_msg_session (log_o_sn ASC)
storage(initial 5M next 2M pctincrease 0) tablespace smsgw_idx
/

CREATE INDEX idx_msgses_smcmsg_id on vsp_msg_session(smcmsg_id) storage
(initial 10M next 2M pctincrease 0) tablespace smsgw_idx
/


/*==============================================================*/
/* Table : msg_submit                                           */
/*==============================================================*/

drop table msg_submit;

create table msg_submit  (
   MSG_O_SN             NUMBER(20)                       not null,
   log_o_sn             NUMBER(20),
   GW_O_SN              NUMBER(7),
   Queue_Id             NUMBER(5)                        not null,
   ROUTE_ID             NUMBER(5),
   Msg_Type             NUMBER(5)                        not null,
   Vsp_SN               NUMBER(20)                       not null,
   Block_No             NUMBER(2)                        not null,
   VSP_ID               VARCHAR2(32)                     not null,
   SRC_NO               VARCHAR2(21)                     not null,
   DST_NO               VARCHAR2(21)                     not null,
   RegDelivery          NUMBER(1)                        not null,
   MsgLength            NUMBER(10)                       not null,
   MsgContent           VARCHAR2(4000),
   IfEncode             NUMBER(1),
   SmcMsg_Id            VARCHAR2(64),
   Submit_Time          DATE                             not null,
   Resp_Time            DATE,
   Status               NUMBER(3)                        not null,
   Return_Code          NUMBER(10),
   Retry_Times          NUMBER(2)                        not null,
   FEE_TYPE             VARCHAR2(10),
   BLOCK_TOTAL          NUMBER(3)                        not null,
   SERVICE_ID           VARCHAR2(20),
   TRY_TIME             DATE
) storage(initial 20M next 5M pctincrease 0)

/
alter table msg_submit add constraint pk_msgsubmit primary key(msg_o_sn)
using index storage(initial 5M next 2M pctincrease 0) tablespace smsgw_idx
/

CREATE INDEX idx_msgsub_qid on msg_submit(queue_id) storage
(initial 5M next 2M pctincrease 0) tablespace smsgw_idx
/

CREATE INDEX idx_msgsub_stime on msg_submit(submit_time) storage
(initial 5M next 2M pctincrease 0) tablespace smsgw_idx
/

create index idx_msgsubmit_logsn on msg_submit(log_o_sn ASC)
storage (initial 5M next 2M pctincrease 0) tablespace smsgw_idx
/

CREATE INDEX idx_msgsubmit_smcmsg_id on msg_submit(smcmsg_id) storage
(initial 5M next 2M pctincrease 0) tablespace smsgw_idx
/

/*==============================================================*/
/* Table : vsp_msg_bak                                          */
/*==============================================================*/

drop table vsp_msg_bak;

create table vsp_msg_bak  (
   MSG_O_SN             NUMBER(20)                       not null,
   log_o_sn             NUMBER(20),
   GW_O_SN              NUMBER(7),
   Queue_Id             NUMBER(5)                        not null,
   ROUTE_ID             NUMBER(5),
   Msg_Type             NUMBER(5)                        not null,
   Vsp_SN               NUMBER(20)                       not null,
   Block_No             NUMBER(2)                        not null,
   VSP_ID               VARCHAR2(32)                     not null,
   SRC_NO               VARCHAR2(21)                     not null,
   DST_NO               VARCHAR2(21)                     not null,
   RegDelivery          NUMBER(1)                        not null,
   SmcMsg_Id            VARCHAR2(64),
   Submit_Time          DATE                             not null,
   Resp_Time            DATE,
   Status               NUMBER(3)                        not null,
   Return_Code          NUMBER(10),
   Retry_Times          NUMBER(2)                        not null,
   Vsp_RespTime         DATE,
   Vsp_Status           NUMBER(3)                        not null,
   Vsp_ReturnCode       NUMBER(10),
   Vsp_RetryTimes       NUMBER(2),
   FEE_TYPE             VARCHAR2(10),
   RECP_STATE           VARCHAR2(15),
   RECP_TIME            DATE,
   BLOCK_TOTAL          NUMBER(3)                        not null,
   SERVICE_ID           VARCHAR2(20),
   TRY_TIME             DATE
) storage(initial 300M next 30M pctincrease 0)

/
alter table vsp_msg_bak add constraint pk_vspmsgbak primary key(msg_o_sn)
using index storage(initial 30M next 10M pctincrease 0) tablespace smsgw_idx
/

CREATE INDEX idx_vspbak_stime on vsp_msg_bak(submit_time) storage
(initial 30M next 10M pctincrease 0) tablespace smsgw_idx
/

CREATE INDEX idx_vspbakSmcMsgId on vsp_msg_bak(SmcMsg_Id) storage
(initial 100M next 10M pctincrease 0) tablespace smsgw_idx
/



/*==============================================================*/
/* Table : smc_msg_bak                                          */
/*==============================================================*/

drop table smc_msg_bak;

create table smc_msg_bak  (
   log_i_SN             NUMBER(20)                       not null,
   smc_Id               VARCHAR2(32)                     not null,
   Msg_Type             NUMBER(5)                        not null,
   SRC_NO               VARCHAR2(21)                     not null,
   DST_NO               VARCHAR2(21)                     not null,
   RegDelivery          NUMBER(1)                        not null,
   GW_O_SN              NUMBER(7),
   recv_Time            DATE                             not null,
   Status               NUMBER(3),
   Return_Code          NUMBER(10),
   DelvTime             DATE,
   Vsp_SN               NUMBER(20)
) storage(initial 300M next 30M pctincrease 0)
/
alter table smc_msg_bak add constraint pk_smcmsgbak primary key(log_i_sn)
using index storage(initial 30M next 10M pctincrease 0) 
tablespace smsgw_idx
/

CREATE INDEX idx_smcmsgbak_rtime on smc_msg_bak(recv_time) storage
(initial 30M next 10M pctincrease 0) tablespace smsgw_idx
/

spool off
