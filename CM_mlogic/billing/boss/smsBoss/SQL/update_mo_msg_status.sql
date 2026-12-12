-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
/*
** 更新上行信息送往应用系统的结果状态
**
** History:
**   01. 2003/07/22 Creared by lauhwa
*/
create or replace procedure update_mo_msg_status
 (p_seq    in  number,    -- 流水号, Write_Mo_Msg返回之rtn_seq
  p_status in  number,    -- 状态，0:送应用系统OK, other:送应用系统Error
  rtn_code out varchar2   -- '0': ok, '1':error
 )
is
begin
  if (p_seq is null or to_char(p_seq)='') or
     (p_status is null or to_char(p_status)='') then
    rtn_code := '1';
    return;
  end if;
  update message_mo set status = p_status
    where msgup_seq = p_seq;
  commit;
  rtn_code := '0';
exception
  when others then
    rollback;
    rtn_code := '1';
end;
/
show errors;

