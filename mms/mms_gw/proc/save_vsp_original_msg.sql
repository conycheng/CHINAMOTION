-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
/*
**  保存VSP消息原始信息，由VSP发起消息监视器调用
**
**  History:
**    01. 2002/06/01 created by lauhwa
**    02. 2002/08/30 lauhwa modify rtrim(p_service_id)
**    03. 2003/09/05 lauhwa modify: do not save msgbody 
**    04. 2003/11/17 zhst add mms_id(varchar2(50))
*/
create or replace procedure save_vsp_original_msg
 (p_msg_type     in number,
  p_vsp_sn       in number,
  p_vsp_id       in varchar2,
  p_src_no       in varchar2,
  p_dst_no       in varchar2,
  p_service_id   in varchar2,
  p_feeuser_type in number,
  p_fee_type     in varchar2,
  p_fee_code     in varchar2,      -- 费率
  p_feeuser_id   in varchar2,
  p_data_type    in number,
  p_data_encode  in number,
  p_regdelivery  in number,
  p_content      in varchar2,
  p_body_length  in number,
  p_msgbody      in varchar2,     -- Column type is CLOB
  p_mms_id       in varchar2,     -- added by zhst 2003/11/17
  rtn_log_seqno  out number,      -- 消息顺序流水号
  rtn_gw_seqno   out number,      -- 网关消息流水号
  rtn_code       out varchar2,    -- '0': ok, '1':error
  rtn_desc       out varchar2
 )
is 

c_log_o_sn vsp_msg_init.log_o_sn%TYPE;
c_gw_o_sn  vsp_msg_init.gw_o_sn%TYPE;

begin
  select vsp_log_sequence.nextval into c_log_o_sn from dual;
  select gw_msg_sequence.nextval into c_gw_o_sn from dual;

  insert into vsp_msg_init (log_o_sn, gw_o_sn, msg_type, vsp_sn, vsp_id,
     src_no, dst_no, service_id, feeuser_type, fee_type, fee_code, feeuser_id,
     data_type, data_encode, regdelivery, content, body_length,
     receive_time,
     mms_id) -- added by zhst
    values
     (c_log_o_sn, c_gw_o_sn, p_msg_type, p_vsp_sn, p_vsp_id,
      p_src_no, p_dst_no, rtrim(p_service_id), p_feeuser_type, p_fee_type,
      p_fee_code, p_feeuser_id, p_data_type, p_data_encode, p_regdelivery,
      p_content, p_body_length, sysdate,
	p_mms_id); -- added by zhst
  commit;
  rtn_log_seqno := c_log_o_sn;
  rtn_gw_seqno  := c_gw_o_sn;
  rtn_code := '0';
  rtn_desc := 'OK';
exception
  when others then
    rollback;
    rtn_code := '1';
    rtn_desc := sqlerrm;
    -- dbms_output.put_line(sqlerrm);
end;
/
show errors;

