-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
/*==============================================================*/
/* Database name:  ConceptualDataModel_1                        */
/* DBMS name:      ORACLE Version 8i2 (8.1.6)                   */
/* Created on:     2003-9-10 16:25:24                           */
/*==============================================================*/


/*==============================================================*/
/* Table : Customer                                             */
/*==============================================================*/


create table Customer  (
   Customer_Id          NUMBER(10)                       not null,
   Mobile_Number        VARCHAR2(21)                     not null,
   Balance              NUMBER(10,2),
   flag                 VARCHAR2(2),
   Description          VARCHAR2(100)
)
pctfree 20
pctused 40
initrans 1
storage
(
    initial 20M
    next 5M
    minextents 1
    maxextents unlimited
    pctincrease 0
)
/

alter table customer add constraint PK_CUSTOMER primary key (Mobile_Number)
using index storage(initial 5M next 2M pctincrease 0)
tablespace smsboss_idx
/



/*==============================================================*/
/* Table : Message_Mo                                           */
/*==============================================================*/


create table Message_Mo  (
   Msgup_Seq            NUMBER(20)                       not null,
   Dest_Id              VARCHAR2(21)                     not null,
   Src_terminal_id      VARCHAR2(21)                     not null,
   Msg_Content          VARCHAR2(2000),
   Receive_Time         DATE                             not null,
   Status               NUMBER(1)                        not null,
   Copartner_Code       VARCHAR2(32)
 )
pctfree 20
pctused 40
initrans 1
storage
(
    initial 20M
    next 5M
    pctincrease 0
)
/

alter table message_mo add constraint PK_MESSAGE_MO primary key (Msgup_Seq)
using index storage(initial 5M next 1M pctincrease 0) tablespace smsboss_idx
/

/*==============================================================*/
/* Table : Message_Mo_Bak                                       */
/*==============================================================*/


create table Message_Mo_Bak  (
   Msgup_Seq            NUMBER(20)                       not null,
   Dest_Id              VARCHAR2(21)                     not null,
   Src_terminal_id      VARCHAR2(21)                     not null,
   Msg_Content          VARCHAR2(2000),
   Receive_Time         DATE                             not null,
   Status               NUMBER(1)                        not null,
   Copartner_Code       VARCHAR2(32),
    constraint FK_MESSAGE__SS_1_MESSAGE_ foreign key (Msgup_Seq)
         references Message_Mo (Msgup_Seq)
)
pctfree 5
pctused 40
initrans 1
storage
(
    initial 300M
    next 50M
    minextents 1
    pctincrease 0
)
/

alter table message_mo_bak add constraint PK_MESSAGE_MO_BAK primary key (Msgup_Seq)
using index storage(initial 50M next 10M pctincrease 0) tablespace smsboss_idx
/


/*==============================================================*/
/* Table : Message_Mt                                           */
/*==============================================================*/


create table Message_Mt  (
   Msgdown_Seq          NUMBER(20)                       not null,
   Registered_Delivery  NUMBER(1)                        not null,
   Service_Code         VARCHAR2(20)                     not null,
   Service_Id           VARCHAR2(10)                     not null,
   Fee_Type             VARCHAR2(2),
   Fee_Code             VARCHAR2(6),
   Src_Id               VARCHAR2(21)                     not null,
   Dest_terminal_Id     VARCHAR2(21)                     not null,
   Msg_Content          VARCHAR2(2000),
   Submit_Time          DATE                             not null,
   Resp_Time            DATE,
   Gateway_Rsp_Code     NUMBER(6),
   Smc_Rsp_Code         NUMBER(6),
   Deliver_Status       NUMBER(2),
   Deliver_Time         DATE,
   Mot_Flag             VARCHAR2(1),
   Copartner_Code       VARCHAR2(32)
)
pctfree 20
pctused 40
initrans 1
storage
(
    initial 40M
    next 10M
    pctincrease 0
)
/

alter table message_mt add constraint PK_MESSAGE_MT primary key (Msgdown_Seq)
using index storage(initial 5M next 1M pctincrease 0) tablespace smsboss_idx
/

/*==============================================================*/
/* Table : Message_Mt_Bak                                       */
/*==============================================================*/


create table Message_Mt_Bak  (
   Msgdown_Seq          NUMBER(20)                       not null,
   Registered_Delivery  NUMBER(1)                        not null,
   Service_Code         VARCHAR2(20)                     not null,
   Service_Id           VARCHAR2(10)                     not null,
   Fee_Type             VARCHAR2(2),
   Fee_Code             VARCHAR2(6),
   Src_Id               VARCHAR2(21)                     not null,
   Dest_terminal_Id     VARCHAR2(21)                     not null,
   Msg_Content          VARCHAR2(2000),
   Submit_Time          DATE                             not null,
   Resp_Time            DATE,
   Gateway_Rsp_Code     NUMBER(6),
   Smc_Rsp_Code         NUMBER(6),
   Deliver_Status       NUMBER(2),
   Deliver_Time         DATE,
   Mot_Flag             VARCHAR2(1),
   Copartner_Code       VARCHAR2(32),
   constraint FK_MESSAGE__INHERITAN_MESSAGE_ foreign key (Msgdown_Seq)
         references Message_Mt (Msgdown_Seq)
)
pctfree 10
pctused 40
initrans 1
storage
(
    initial 1000M
    next 200M
    pctincrease 0
)
/

alter table message_mt_bak add constraint PK_MESSAGE_MT_BAK primary key (Msgdown_Seq)
using index storage(initial 100M next 20M pctincrease 0) tablespace smsboss_idx
/


/*==============================================================*/
/* Table : ServicePack_List                                     */
/*==============================================================*/


create table ServicePack_List  (
   Packet_ID            VARCHAR2(5)                      not null,
   Packet_Name          VARCHAR2(50)                     not null,
   Fee_Type             VARCHAR2(2)                      not null,
   Fee_Code             VARCHAR2(6),
   Favoured_Code        VARCHAR2(4),
   Description          VARCHAR2(100)
)
/

alter table servicepack_list add constraint PK_SERVICEPACK_LIST primary key (Packet_ID)
using index tablespace smsboss_idx
/

/*==============================================================*/
/* Table : Service_Rest                                         */
/*==============================================================*/


create table Service_Rest  (
   Restriction_Id       VARCHAR2(2)                      not null,
   Restriction_Name     VARCHAR2(20)                     not null,
   Source_No            VARCHAR2(21),
   Start_No             VARCHAR2(21),
   End_No               VARCHAR2(21)
)
/


/*==============================================================*/
/* Table : SmcId_List                                           */
/*==============================================================*/


create table SmcId_List  (
   Smc_Ind              VARCHAR2(10)                     not null,
   TeleCom_Id           VARCHAR2(6)                      not null,
   TeleCom_Name         VARCHAR2(20)
)
/

alter table smcid_list add constraint PK_Smcid_list primary key (smc_Ind)
using index tablespace smsboss_idx
/

/*==============================================================*/
/* Table : Bill_Message                                         */
/*==============================================================*/


create table Bill_Message  (
   Mobile_No            VARCHAR2(21)                     not null,
   Packet_ID            VARCHAR2(5),
   Fee_Code             VARCHAR2(6),
   Sent_Time            DATE,
   Try_Times            NUMBER(2)                        not null,
   Delivery_Status      NUMBER(6),
   Delivery_Time        DATE,
   constraint FK_BILL_MES_RELATIONS_SERVICEP foreign key (Packet_ID)
         references ServicePack_List (Packet_ID)
)
pctfree 10
pctused 40
initrans 1
storage
(
    initial 100M
    next 10M
    minextents 1
    pctincrease 0
)
/

alter table bill_message add constraint PK_BILL_MESSAGE primary key (Mobile_No)
using index storage(initial 10M next 2M pctincrease 0) tablespace smsboss_idx
/


/*==============================================================*/
/* Index: Relationship_8_FK                                     */
/*==============================================================*/
create index Relationship_8_FK on Bill_Message (
   Packet_ID ASC
)
storage
(
    initial 10M
    next 2M
    pctincrease 0
)
tablespace smsboss_idx
/


/*==============================================================*/
/* Table : Service_List                                         */
/*==============================================================*/


create table Service_List  (
   Service_Ind          VARCHAR2(6)                      not null,
   Smc_Ind              VARCHAR2(10)                     not null,
   Service_Name         VARCHAR2(50)                     not null,
   App_Code             VARCHAR2(20)                     not null,
   Service_Id           VARCHAR2(10)                     not null,
   Fee_User_Type        NUMBER(1)                        not null,
   Fee_Type             VARCHAR2(2)                      not null,
   Fee_Code             VARCHAR2(6),
   Is_Menu              VARCHAR2(1)                      not null,
   Action_Code          VARCHAR2(20),
   Long_Port            VARCHAR2(21),
   Delivery_Flag        NUMBER(1),
   Bill_Date            VARCHAR2(2),
   Copartner_Code       VARCHAR2(32),
   Restriction          VARCHAR2(20),
   Description          VARCHAR2(100),
   constraint FK_SERVICE__RELATIONS_SMCID_LI foreign key (Smc_Ind)
         references SmcId_List (Smc_Ind)
)
/

alter table service_list add constraint PK_SERVICE_LIST primary key (Service_Ind)
using index tablespace smsboss_idx
/

/*==============================================================*/
/* Index: idx_service_smcid                                     */
/*==============================================================*/
create index idx_service_smcid on Service_List (
   Smc_Ind ASC
)
tablespace smsboss_idx
/


/*==============================================================*/
/* Table : Customer_Orders                                      */
/*==============================================================*/


create table Customer_Orders  (
   Mobile_Number        VARCHAR2(21)                     not null,
   Packet_ID            VARCHAR2(5)                      not null,
   Order_Time           DATE                             not null,
   Fee_Code             VARCHAR2(6)                      not null,
   Valid_Days           NUMBER(3),
   Expire_Time          DATE,
   Last_Use_Time        DATE,
   Status               NUMBER(1)                        not null,
   constraint FK_CUSTOMER_RELATIONS_CUSTOMER foreign key (Mobile_Number)
         references Customer (Mobile_Number),
   constraint FK_CUSTOMER_RELATIONS_SERVICEP foreign key (Packet_ID)
         references ServicePack_List (Packet_ID)
)
pctfree 30
pctused 40
initrans 1
storage
(
    initial 30M
    next 10M
    minextents 1
    maxextents unlimited
    pctincrease 0
)
/

alter table customer_orders add constraint PK_CUSTOMER_ORDERS primary key (Mobile_Number, Packet_ID)
using index storage(initial 5M next 2M pctincrease 0) tablespace smsboss_idx
/

/*==============================================================*/
/* Index: Relationship_7_FK                                     */
/*==============================================================*/
create index Relationship_7_FK on Customer_Orders (
   Packet_ID ASC
)
pctfree 20
storage
(
    initial 5M
    next 2M
    pctincrease 0
)
tablespace smsboss_idx
/


/*==============================================================*/
/* Table : Packet_Detail                                        */
/*==============================================================*/


create table Packet_Detail  (
   Packet_ID            VARCHAR2(5)                      not null,
   Service_Ind          VARCHAR2(6)                      not null,
   Mult_Flag            VARCHAR2(1)                      not null,
   Description          VARCHAR2(100),
    constraint FK_PACKET_D_RELATIONS_SERVICEP foreign key (Packet_ID)
         references ServicePack_List (Packet_ID),
   constraint FK_PACKET_D_RELATIONS_SERVICE_ foreign key (Service_Ind)
         references Service_List (Service_Ind)
)
storage
(
    initial 5M
    next 1M
    minextents 1
    maxextents unlimited
    pctincrease 0
)
/

alter table packet_detail add constraint PK_PACKET_DETAIL primary key (Packet_ID, Service_Ind)
using index storage(initial 1M next 500k) tablespace smsboss_idx
/

create table Message_Delivery  (
   Msgrecv_Seq          NUMBER(20)                       not null,
   Receive_Time         DATE                             not null,
   Message_State        VARCHAR2(20)
)
pctfree 10
pctused 40
initrans 1
storage
(
    initial 50M
    next 20M
    minextents 1
    pctincrease 0
)
/

alter table message_delivery add constraint PK_MESSAGE_DELIVERY primary key (Msgrecv_Seq)
using index storage(initial 10M next 2M pctincrease 0) tablespace smsboss_idx
/