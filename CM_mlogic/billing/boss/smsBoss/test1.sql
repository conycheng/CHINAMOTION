-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
set serveroutput on
set verify OFF

variable rtn_seq number;
variable rtn_code varchar2(2);
variable rtn_state varchar2(1);
variable rtn_packetid   varchar2(10);
variable rtn_feecode    varchar2(10);

execute check_user_orders('13809891313','GM0001', :rtn_state, :rtn_packetid, :rtn_feecode,:rtn_code);

print rtn_code;
print rtn_state;
print rtn_packetid;
print rtn_fee_code;
