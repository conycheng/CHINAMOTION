-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
/*
**  Create Sequence for sms-BOSS
*/
-- for message_mo.msgup_seq
--------------------------------
drop sequence mo_msg_seq;

create sequence mo_msg_seq 
  start with 1
  increment by 1
  maxvalue 99999999999999999999
  order
  nocycle;


-- for customer_orders.order_seq
--------------------------------
drop sequence orders_seq;

create sequence orders_seq
  start with 1
  increment by 1
  maxvalue 999999999
  order
  nocycle;

-- for message_mt.msgdown_seq 
--------------------------------
-- max: 2^32 = 4294967296
drop sequence mt_msg_seq;

create sequence mt_msg_seq
  start with 1
  increment by 1
  maxvalue 4294967000
  order
  cycle;

