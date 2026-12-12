-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
set serveroutput on
set verify OFF

variable rtn_seq number;
variable rtn_code varchar2(2);

execute write_mo_msg('09580','13809891313','abc', 'YH001','DXXD', :rtn_code,:rtn_seq );

print rtn_code;
print rtn_seq;


