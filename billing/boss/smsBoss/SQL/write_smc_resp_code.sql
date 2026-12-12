-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
/*
**  更新下行信息的状态，即运营商SMC返回的Error Code
**  History:
**    01. 2003/07/24 Created by lauhwa
*/
create or replace procedure write_smc_resp_code
 (p_gw_message_id in  number,   -- 下行信息流水号,mt_get_fee_info.rtn_msg_seq
  p_error_code    in  number,   -- 运营商SMC返回的Error Code
  rtn_code        out varchar2
 )
is
begin
  if (ltrim(rtrim(to_char(p_gw_message_id))) = '' or p_gw_message_id is null) or
     (ltrim(rtrim(to_char(p_error_code))) = '' or p_error_code is null) then
    rtn_code := '1';
    return;
  end if;
  update message_mt set error_code= p_error_code,
                        smc_rsp_time = sysdate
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

