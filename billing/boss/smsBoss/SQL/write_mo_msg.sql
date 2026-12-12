-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
/*
**  Log MO Message 记录正常上行信息 (NOT include Delivery Message)
**  History:
**    01. 2003/07/15 Created by lauhwa
*/
create or replace procedure write_mo_msg
 (p_dest_id         in  varchar2,  -- SP接入号
  p_src_id          in  varchar2,  -- 手机号
  p_content         in  varchar2,  -- 短信内容
  p_copartner       in  varchar2,  -- 合作供应商(CP)ID
  p_app_code        in  varchar2,  -- 应用代码
  rtn_code          out varchar2,  -- '0': ok, '1':error
  rtn_seq           out number     -- 消息流水号
 )
is
c_mo_seq  number(20);
c_service_ind service_list.service_ind%type;
c_fee_type    service_list.fee_type%type;
c_fee_code    servicepack_list.fee_code%type;
c_packet_id   servicepack_list.packet_id%type;
have_ordered  varchar2(1);
chk_code      varchar2(1);
c_is_menu     service_list.is_menu%type;
err_txt       varchar2(500);
begin
  if (ltrim(rtrim(p_dest_id)) = '' or ltrim(rtrim(p_dest_id)) is null) or
     (ltrim(rtrim(p_src_id)) = '' or ltrim(rtrim(p_src_id)) is null) or 
     (ltrim(rtrim(p_app_code)) = '' or ltrim(rtrim(p_app_code)) is null) then 
    rtn_code := '1';
    insert into errmsg values (sysdate, 'write_mo_msg:  parameter null.');
    commit;
    return;
  end if; 

  select mo_msg_seq.nextval into c_mo_seq from dual;
  insert into message_mo (msgup_seq, dest_id, src_terminal_id, msg_content,
     receive_time, status, copartner_code)
    values (c_mo_seq, p_dest_id, p_src_id, p_content, sysdate,
            '8', p_copartner);
  commit;

  begin
    select service_ind, fee_type, is_menu
        into c_service_ind, c_fee_type, c_is_menu
      from service_list
      where smc_ind = p_dest_id and app_code = p_app_code;
    exception
      when no_data_found then
        rtn_code := '1';
        insert into errmsg values (sysdate, 'write_mo_msg: service not defined.');
        commit;
        return;
  end;

  if c_is_menu = 0 then    -- 非菜单
     if c_fee_type = '03' then  -- '包月'
       check_user_orders(p_src_id, c_service_ind, have_ordered, c_packet_id,
         c_fee_code, chk_code);
       if chk_code = '0' then
         if have_ordered = '0' then  -- 未曾定制过
           insert into customer_orders (mobile_number, packet_id,
             order_time, fee_code, valid_days, status)
           values (p_src_id, c_packet_id, sysdate, c_fee_code, 0, 0);
           commit; 
         end if; 
       end if;    -- End of chk_code = '0'
     end if;   -- End of c_fee_type = '01'
  end if;  -- End of c_is_flag = 0
  rtn_code := '0';
  rtn_seq := c_mo_seq;
exception
  when others then
    err_txt := sqlerrm;
    rollback;
    rtn_code := '1';
    rtn_seq := 0;
    insert into errmsg values (sysdate, 'write_mo_msg: '||err_txt);
    commit;
end;
/
show errors;

