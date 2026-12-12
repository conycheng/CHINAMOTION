-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
create table msg_deliver  (
   log_i_SN             NUMBER(20)                       not null,
   smc_Id               VARCHAR2(20)                     not null,
   Msg_Type             NUMBER(5)                        not null,
   SRC_NO               VARCHAR2(15)                     not null,
   DST_NO               VARCHAR2(15)                     not null,
   RegDelivery          NUMBER(1)                        not null,
   GW_O_SN              NUMBER(7),
   MsgLength            NUMBER(10)                       not null,
   MsgContent           CLOB,
   IfEncode             NUMBER(1),
   recv_Time            DATE                             not null,
   Status               NUMBER(3),
   Return_Code          NUMBER(10),
   Delv_Time            DATE,
   RETRY_TIMES          NUMBER(2)
 ) storage(initial 10M next 2M pctincrease 0)

/

alter table msg_deliver add constraint pk_msgdeliver primary key(log_i_sn)
using index storage(initial 5M next 1M pctincrease 0) tablespace sms_idx

/

CREATE INDEX idx_msgdel_dno on msg_deliver(dst_no) storage
(initial 5M next 1M pctincrease 0) tablespace sms_idx
/

CREATE INDEX idx_msgdel_rtime on msg_deliver(recv_time) storage
(initial 5M next 1M pctincrease 0) tablespace sms_idx
/


/*==============================================================*/
/* Table : smc_msg_error                                        */
/*==============================================================*/


create table smc_msg_error  (
   log_i_SN             NUMBER(20)                       not null,
   smc_Id               VARCHAR2(20)                     not null,
   Msg_Type             NUMBER(5)                        not null,
   SRC_NO               VARCHAR2(15)                     not null,
   DST_NO               VARCHAR2(15)                     not null,
   DelivRecp            NUMBER(1)                        not null,
   MSG_O_SN             NUMBER(20),
   AtTime               DATE                             not null,
   Status               NUMBER(3)                        not null,
   Return_Code          NUMBER(10)                       not null
) storage(initial 20M next 5M pctincrease 0)
/

alter table smc_msg_error add constraint pk_msgerr primary key(log_i_sn)
using index storage(initial 5M next 2M pctincrease 0) tablespace sms_idx

/


/*==============================================================*/
/* Table : smc_msg_init                                         */
/*==============================================================*/


create table smc_msg_init  (
   LOG_I_SN             NUMBER(20)                       not null,
   Smc_Id               VARCHAR2(20)                     not null,
   Smc_MsgType          NUMBER(10)                       not null,
   Src_NO               VARCHAR2(15)                     not null,
   DST_NO               VARCHAR2(15)                     not null,
   DelivRecp            NUMBER(1)                        not null,
   BodyLength           NUMBER(10)                       not null,
   Recv_Time            DATE                             not null,
   MsgBody              CLOB                             not null,
   Content              VARCHAR2(4000)
) storage(initial 1000M next 200M pctincrease 0)
/

alter table smc_msg_init add constraint pk_msginit primary key(log_i_sn)
using index storage(initial 100M next 20M pctincrease 0) tablespace sms_idx
/

/*==============================================================*/
/* Table : smc_msg_session                                      */
/*==============================================================*/


create table smc_msg_session  (
   log_i_SN             NUMBER(20)                       not null,
   smc_Id               VARCHAR2(20)                     not null,
   Msg_Type             NUMBER(5)                        not null,
   SRC_NO               VARCHAR2(15)                     not null,
   DST_NO               VARCHAR2(15)                     not null,
   RegDelivery          NUMBER(1)                        not null,
   GW_O_SN              NUMBER(7),
   recv_Time            DATE                             not null,
   Status               NUMBER(3),
   Return_Code          NUMBER(10),
   DelvTime             DATE
 ) storage(initial 20M next 5M pctincrease 0)
/

alter table smc_msg_session add constraint pk_smcmsgsess primary key(log_i_sn)
using index storage(initial 5M next 2M pctincrease 0) tablespace sms_idx
/

CREATE INDEX idx_smcmsgses_rtime on smc_msg_session(recv_time) storage
(initial 5M next 2M pctincrease 0) tablespace sms_idx
/


/*==============================================================*/
/* Table : vsp_msg_error                                        */
/*==============================================================*/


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
) storage(initial 20M next 5M pctincrease 0)
/

alter table vsp_msg_error add constraint pk_vspmsgerr primary key(msg_o_sn)
using index storage(initial 5M next 2M pctincrease 0) tablespace sms_idx
/

/*==============================================================*/
/* Table : vsp_msg_filtered                                     */
/*==============================================================*/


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


create table vsp_msg_init  (
   log_o_sn             NUMBER(20)                       not null,
   GW_O_SN              NUMBER(7),
   Msg_Type             NUMBER(5)                        not null,
   Vsp_sn               NUMBER(20)                       not null,
   vsp_id               VARCHAR2(32)                     not null,
   Src_NO               VARCHAR2(15)                     not null,
   DST_NO               VARCHAR2(15)                     not null,
   Service_Id           VARCHAR2(20),
   FeeUser_Type         NUMBER(3),
   Fee_Type             VARCHAR2(10),
   Fee_Code             VARCHAR2(10),
   FeeUser_Id           VARCHAR2(32),
   Data_Type            NUMBER(3)                        not null,
   Data_Encode          NUMBER(3)                        not null,
   RegDelivery          NUMBER(1)                        not null,
   Body_Length          NUMBER(10)                       not null,
   MSGBODY              CLOB,
   Receive_Time         DATE,
   Content              VARCHAR2(4000)
) storage(initial 1000M next 200M pctincrease 0) 
/

alter table vsp_msg_init add constraint pk_vspmsginit primary key(log_o_sn)
using index storage(100M next 20M pctincrease 0) tablespace sms_idx
/

/*==============================================================*/
/* Table : vsp_msg_session                                      */
/*==============================================================*/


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
   SRC_NO               VARCHAR2(15)                     not null,
   DST_NO               VARCHAR2(15)                     not null,
   RegDelivery          NUMBER(1)                        not null,
   SmcMsg_Id            VARCHAR2(20),
   Submit_Time          DATE                             not null,
   Resp_Time            DATE,
   Status               NUMBER(3)                        not null,
   Return_Code          NUMBER(10),
   Retry_Times          NUMBER(2)                        not null,
   Vsp_RespTime         DATE,
   Vsp_Status           NUMBER(3)                        not null,
   Vsp_ReturnCode       NUMBER(10),
   Vsp_RetryTimes       NUMBER(2),
   Fee_type             VARCHAR2(10),
   Recp_state           VARCHAR2(15),
   Recp_time            DATE,
   Block_Total          NUMBER(3)                        not null,
   Service_Id           VARCHAR2(20)
 ) storage(initial 20M next 5M pctincrease 0)
/

alter table vsp_msg_session add constraint pk_msgsess primary key(msg_o_sn)
using index storage(initial 5M next 2M pctincrease 0) tablespace sms_idx
/

CREATE INDEX idx_msgses_status on vsp_msg_session(status) storage
(initial 5M next 1M pctincrease 0) tablespace sms_idx
/

CREATE INDEX idx_msgses_stime on vsp_msg_session(submit_time) storage
(initial 5M next 1M pctincrease 0) tablespace sms_idx
/



/*==============================================================*/
/* Index: Relationship_2_FK                                     */
/*==============================================================*/
create index idx_vspmsgses_logsn on vsp_msg_session (log_o_sn ASC)
storage(initial 5M next 2M pctincrease 0) tablespace sms_idx
/


/*==============================================================*/
/* Table : SMC_MSG_BAK                                          */
/*==============================================================*/


create table SMC_MSG_BAK  (
   log_i_SN             NUMBER(20)                       not null,
   smc_Id               VARCHAR2(20)                     not null,
   Msg_Type             NUMBER(5)                        not null,
   SRC_NO               VARCHAR2(15)                     not null,
   DST_NO               VARCHAR2(15)                     not null,
   RegDelivery          NUMBER(1)                        not null,
   GW_O_SN              NUMBER(7),
   recv_Time            DATE                             not null,
   Status               NUMBER(3),
   Return_Code          NUMBER(10),
   DelvTime             DATE
) storage(initial 500M next 100M pctincrease 0)
/

alter table smc_msg_bak add constraint pk_smcmsgbak primary key(log_i_sn)
using index storage(initial 50M next 10M pctincrease 0) 
tablespace sms_idx
/

CREATE INDEX idx_smcmsgbak_rtime on smc_msg_bak(recv_time) storage
(initial 50M next 10M pctincrease 0) tablespace sms_idx
/



/*==============================================================*/
/* Table : msg_submit                                           */
/*==============================================================*/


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
   SRC_NO               VARCHAR2(15)                     not null,
   DST_NO               VARCHAR2(15)                     not null,
   RegDelivery          NUMBER(1)                        not null,
   MsgLength            NUMBER(10)                       not null,
   MsgContent           CLOB,
   IfEncode             NUMBER(1),
   SmcMsg_Id            VARCHAR2(20),
   Submit_Time          DATE                             not null,
   Resp_Time            DATE,
   Status               NUMBER(3)                        not null,
   Return_Code          NUMBER(10),
   Retry_Times          NUMBER(2)                        not null,
   Fee_type             VARCHAR2(10),
   Block_Total          NUMBER(3)                        not null,
   Service_Id           VARCHAR2(20)
) storage(initial 20M next 5M pctincrease 0)
/

alter table msg_submit add constraint pk_msgsubmit primary key(msg_o_sn)
using index storage(initial 5M next 2M pctincrease 0) tablespace sms_idx
/

CREATE INDEX idx_msgsub_qid on msg_submit(queue_id) storage
(initial 5M next 2M pctincrease 0) tablespace sms_idx
/

CREATE INDEX idx_msgsub_stime on msg_submit(submit_time) storage
(initial 5M next 1M pctincrease 0) tablespace sms_idx
/


/*==============================================================*/
/* Index: Relationship_1_FK                                     */
/*==============================================================*/
create index idx_msgsubmit_logsn on msg_submit(log_o_sn ASC)
storage (initial 5M next 2M pctincrease 0) tablespace sms_idx

/


/*==============================================================*/
/* Table : VSP_MSG_bAK                                          */
/*==============================================================*/


create table VSP_MSG_bAK  (
   MSG_O_SN             NUMBER(20)                       not null,
   GW_O_SN              NUMBER(7),
   Queue_Id             NUMBER(5)                        not null,
   ROUTE_ID             NUMBER(5),
   Msg_Type             NUMBER(5)                        not null,
   Vsp_SN               NUMBER(20)                       not null,
   Block_No             NUMBER(2)                        not null,
   VSP_ID               VARCHAR2(32)                     not null,
   SRC_NO               VARCHAR2(15)                     not null,
   DST_NO               VARCHAR2(15)                     not null,
   RegDelivery          NUMBER(1)                        not null,
   SmcMsg_Id            VARCHAR2(20),
   Submit_Time          DATE                             not null,
   Resp_Time            DATE,
   Status               NUMBER(3)                        not null,
   Return_Code          NUMBER(10),
   Retry_Times          NUMBER(2)                        not null,
   Vsp_RespTime         DATE,
   Vsp_Status           NUMBER(3)                        not null,
   Vsp_ReturnCode       NUMBER(10),
   Vsp_RetryTimes       NUMBER(2),
   Fee_type             VARCHAR2(10),
   Recp_state           VARCHAR2(15),
   Recp_time            DATE,
   Block_Total          NUMBER(3)                        not null,
   Service_Id           VARCHAR2(20),
   LOG_O_SN             NUMBER(20),
   constraint PK_VSP_MSG_BAK primary key (MSG_O_SN),
) storage(initial 500M next 100M pctincrease 0)
/

alter table vsp_msg_bak add constraint pk_vspmsgbak primary key(msg_o_sn)
using index storage(initial 100M next 10M pctincrease 0) tablespace sms_idx
/

CREATE INDEX idx_vspbak_stime on vsp_msg_bak(submit_time) storage
(initial 100M next 10M pctincrease 0) tablespace sms_idx
/





