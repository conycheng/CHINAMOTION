-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
/*
**  回写下行短信的"状态报告"
**  History:
**    01. 2003/07/25 Created by lauhwa
*/
create or replace procedure write_delivery_code
 (p_gw_message_id in  number,   -- 下行信息流水号,mt_get_fee_info.rtn_msg_seq
  p_message_state in  varchar2, -- 短信状态
  rtn_code        out varchar2  -- '0': ok, '1':error
 )
is
begin
  if (ltrim(rtrim(to_char(p_gw_message_id))) = '' or p_gw_message_id is null) or
     (ltrim(rtrim(p_message_state)) = '' or p_message_state is null) then
    rtn_code := '1';
    return;
  end if;

  insert into message_delivery (msgrecv_seq, receive_time, message_state)
    values (mo_msg_seq.nextval, sysdate, p_message_state);

  update message_mt set message_state= p_message_state,
                        deliver_time = sysdate
    where msgdown_seq = p_gw_message_id;
  commit;
  rtn_code := '0';
exception
  when others then
    rollback;
    rtn_code := '1';
end;
/
show errors;

