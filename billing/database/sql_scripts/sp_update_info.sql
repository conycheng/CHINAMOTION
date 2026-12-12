-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
create or replace procedure sp_update_info
(vs_sid		in	varchar2,
 vs_code	in	varchar2,
 as_respcode	in	varchar2
)
is 
begin
    if vs_code='0' then
       update p_SmsSwitch set sendflag='Y' where sid=vs_sid;
       commit;
    else
       update p_SmsSwitch set sendflag='E',servicetype=vs_code where sid=vs_sid;
       commit;
    end if;
    as_respcode :='0';
Exception when others then
   rollback;
   as_respcode :='1';
end;
/