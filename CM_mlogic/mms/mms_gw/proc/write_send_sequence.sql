-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
/*
**  向发送队列写入消息，由VSP发起消息监视器调用
**
**  History:
**    01. 2002/06/01 created by lauhwa
**    02. 2002/08/05 lauhwa add block_total column
**    03. 2002/08/12 lauhwa add service_id column
**    04. 2002/08/30 lauhwa modify rtrim(service_id)
**    05. 2003/11/17 zhst add mms_id(varchar2(50))
*/
create or replace procedure write_send_sequence
 (p_log_o_sn    in number,
  p_gw_o_sn     in number,
  p_block_total in number,
  p_block_no    in number,
  p_queue_id    in number,
  p_route_id    in number,
  p_msg_type    in number,
  p_vsp_sn      in number,
  p_vsp_id      in varchar2,
  p_src_no      in varchar2,
  p_dst_no      in varchar2,
  p_service_id  in varchar2,
  p_fee_type    in varchar2,
  p_regdelivery in number,
  p_msglength   in number,
  p_msgcontent  in varchar2,  -- Column is CLOB
  p_ifencode    in number,
  p_status      in number,
  p_mms_id      in varchar2, -- added by zhst 
  rtn_code      out varchar2,    -- '0': ok, '1': error
  rtn_desc      out varchar2
 )
is

c_msg_o_sn msg_submit.msg_o_sn%type;

begin
  select vsp_msg_sequence.nextval into c_msg_o_sn from dual;

  insert into msg_submit (msg_o_sn, log_o_sn, gw_o_sn, queue_id, msg_type,
       vsp_sn, block_total, block_no, vsp_id, src_no, dst_no, service_id,
       regdelivery, msglength, msgcontent, ifencode, submit_time, status,
       retry_times, route_id, fee_type,
	mms_id) -- zhst
    values
      (c_msg_o_sn, p_log_o_sn, p_gw_o_sn, p_queue_id, p_msg_type,
       p_vsp_sn, p_block_total, p_block_no, p_vsp_id, p_src_no, p_dst_no,
       rtrim(p_service_id), p_regdelivery,p_msglength, p_msgcontent, p_ifencode,
       sysdate, p_status, 0, p_route_id, p_fee_type,
	p_mms_id); -- zhst
  commit;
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

