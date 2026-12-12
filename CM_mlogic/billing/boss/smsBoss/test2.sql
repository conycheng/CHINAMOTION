-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
set serveroutput on
set verify OFF

variable  rtn_msg_seq      number;
variable  rtn_src_id       varchar2(21);
variable  rtn_service_id   varchar2(21);
variable  rtn_feeusertype  number;
variable  rtn_fee_type     varchar2(10);
variable  rtn_fee_code     varchar2(10);
variable  rtn_reg_delivery number;
variable  rtn_partner_id   varchar2(10);
variable  rtn_code         varchar2(2);

execute mt_get_fee_info('13809891313','09580','DXXD', 'lauhwa test','', '', :rtn_msg_seq, :rtn_src_id, :rtn_service_id, :rtn_feeusertype,:rtn_fee_type, :rtn_fee_code, :rtn_reg_delivery,:rtn_partner_id, :rtn_code);

print rtn_code;
print rtn_src_id;
print rtn_service_id;
print rtn_feeusertype;
print rtn_fee_type;
print rtn_fee_code;
print rtn_reg_delivery;
print rtn_partner_id;
