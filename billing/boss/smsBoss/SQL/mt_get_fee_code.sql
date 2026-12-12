-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
/*
**  下行信息代码转换及取资费，同时记录下行LOG
**  History:
**    01. 2003/07/22 Created by lauhwa
*/
create or replace procedure mt_get_fee_info
 (p_mobile         in  varchar2,  -- 手机号
  p_src_id         in  varchar2,  -- SP服务代码
  p_app_code       in  varchar2,  -- 内部用业务代码
  p_content        in  varchar2,  -- 短信内容
  p_fee_terminal   in  varchar2,  -- 被计费用户号码
  p_mot_flag       in  varchar2,  -- SGIP需要的消息上下行关联标识 
  rtn_msg_seq      out number,    -- 下行信息唯一流水号
  rtn_src_id       out varchar2,  -- SP服务代码，可能被长号替代
  rtn_service_id   out varchar2,  -- 业务类型（计费代码）
  rtn_feeusertype  out number,    -- 计费用户类型
  rtn_fee_type     out varchar2,  -- 收费类型
  rtn_fee_code     out varchar2,  -- 资费代码
  rtn_reg_delivery out number,    -- 是否需要状态报告, 0:not need, 1: need
  rtn_partner_id   out varchar2,  -- 合作商标识
  rtn_code         out varchar2   -- '0': ok, '1':error
 )
is
cursor c1(this_src_id varchar2, this_app_code varchar2) is
  select service_ind, service_id, fee_user_type, fee_type, fee_code,
         delivery_flag, long_port, copartner_code
    from service_list
    where smc_ind = this_src_id
      and app_code = this_app_code;

cursor c2(this_mobile varchar2, this_service varchar2) is
  select fee_type, fee_code
    from servicepack_list
    where packet_id in
      (select packet_id from packet_detail
         where service_ind = this_service
           and packet_id in
              (select packet_id from customer_orders
               where mobile_number = this_mobile and status = 0));

c_down_seq     message_mt.msgdown_seq%type;
c_service_info c1%rowtype;
c_order_info   c2%rowtype;
c_count        number(2);
c_src_id       service_list.long_port%type;
c_fee_user_type  service_list.fee_user_type%type;
err_txt        varchar2(500);
begin
  if (ltrim(rtrim(p_mobile)) = '' or ltrim(rtrim(p_mobile)) is null) or
     (ltrim(rtrim(p_src_id)) = '' or ltrim(rtrim(p_src_id)) is null) or
     (ltrim(rtrim(p_app_code)) = '' or ltrim(rtrim(p_app_code)) is null) then
    rtn_code := '1';
    insert into errmsg values (sysdate, 'mt_get_fee_info: parameter null.');
    commit;
    return;
  end if;

  open c1(p_src_id, p_app_code);  -- 先查服务字典表
  fetch c1 into c_service_info;
  if c1%notfound then
    rtn_code := '1';
    close c1;
    insert into errmsg values (sysdate, 'mt_get_fee_info: service not found.');
    commit;
    return;
  end if;
  close c1;

  if c_service_info.long_port = '' or c_service_info.long_port is null then
    c_src_id := p_src_id;
  else
    c_src_id := c_service_info.long_port;
  end if;
  if p_fee_terminal = '' or p_fee_terminal is null then
     c_fee_user_type := c_service_info.fee_user_type;
  else
     c_fee_user_type := 3;
  end if;

  open c2(p_mobile, c_service_info.service_ind);
  fetch c2 into c_order_info;

  select mt_msg_seq.nextval into c_down_seq from dual;

  if c2%notfound then  -- 用户正在使用非定制包月服务
    insert into message_mt (msgdown_seq, registered_delivery, app_code,
        service_id, fee_user_type, fee_type, fee_code, src_id,
        dest_terminal_id, msg_content, fee_terminal_id,
        submit_time, mot_flag, copartner_code)
      values (c_down_seq, c_service_info.delivery_flag, p_app_code,
        c_service_info.service_id, c_fee_user_type, 
        c_service_info.fee_type, c_service_info.fee_code, c_src_id,
        p_mobile, p_content, p_fee_terminal,
        sysdate, p_mot_flag, c_service_info.copartner_code);

    rtn_fee_type := c_service_info.fee_type;
    rtn_fee_code := c_service_info.fee_code;
  else   -- 使用包月服务
    insert into message_mt (msgdown_seq, registered_delivery, app_code,
        service_id, fee_user_type, fee_type, fee_code, src_id,
        dest_terminal_id, msg_content, fee_terminal_id,
        submit_time, mot_flag, copartner_code)
      values (c_down_seq, c_service_info.delivery_flag, p_app_code,
        c_service_info.service_id, c_service_info.fee_user_type,
        c_order_info.fee_type, c_order_info.fee_code, c_src_id,
        p_mobile, p_content, p_fee_terminal,
        sysdate, p_mot_flag, c_service_info.copartner_code);

    rtn_fee_type := c_order_info.fee_type;
    rtn_fee_code := c_order_info.fee_code;
  end if;
  close c2;
  commit;

  rtn_msg_seq      := c_down_seq;
  rtn_feeusertype  := c_fee_user_type;
  rtn_src_id       := c_src_id;
  rtn_service_id   := c_service_info.service_id;
  rtn_reg_delivery := c_service_info.delivery_flag;
  rtn_partner_id   := c_service_info.copartner_code;
  rtn_code         := '0';
exception
  when others then
    err_txt := sqlerrm;
    if c1%isopen then
      close c1;
    end if;
    if c2%isopen then
      close c2;
    end if;
    rollback;
    rtn_code := '1';
    rtn_msg_seq := 0;
    insert into errmsg values (sysdate, 'mt_get_fee_info: '||err_txt);
    commit;
end;
/
show errors;
 
