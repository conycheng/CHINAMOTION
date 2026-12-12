-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
/*
**  fetch records from Session table to build 
**  the SMS CDR base on the input Begin & End date 
**
**    History:
**    01. 2002/07/25 created by lauhwa
**    02. 2003/05/23 lauhwa add "and msg_type <> 5" for deliver msg
*/
create or replace procedure build_cdr
  (fromdate in  varchar2,
   todate   in  varchar2,
   rtn_rows out number,
   rtn_code out varchar2
  ) is 

cursor c_mt(from_date date, to_date date) is
  select msg_o_sn, log_o_sn, gw_o_sn, vsp_id, service_id, src_no,
         dst_no, regdelivery, submit_time, queue_id,
         resp_time, status, block_total, block_no, recp_state
    from vsp_msg_bak
    where submit_time >= from_date and submit_time <= to_date
  union
  select msg_o_sn, log_o_sn, gw_o_sn, vsp_id, service_id, src_no,
         dst_no, regdelivery, submit_time, queue_id,
         resp_time, status, block_total, block_no, recp_state
    from vsp_msg_session
    where submit_time >= from_date and submit_time <= to_date;

cursor c_mo(from_date date, to_date date) is
  select log_i_sn, smc_id, gw_o_sn, msg_type, src_no, dst_no,
         regdelivery, recv_time, status, delvtime 
    from smc_msg_bak
    where recv_time >= from_date and recv_time<= to_date
      and msg_type <> 5
  union
  select log_i_sn, smc_id, gw_o_sn, msg_type, src_no, dst_no,
         regdelivery, recv_time, status, delvtime 
    from smc_msg_session
    where recv_time >= from_date and recv_time<= to_date
      and msg_type <> 5;

cursor c_mt_init(this_log_o_sn number) is
  select msg_type, feeuser_type, fee_type, fee_code,
         feeuser_id, substrb(content, 1, 200) content
    from vsp_msg_init
    where log_o_sn = this_log_o_sn;

cursor c_mo_init(this_log_i_sn number) is
  select substrb(content, 1, 200) content
    from smc_msg_init
    where log_i_sn = this_log_i_sn;

c_mt_row     c_mt%rowtype;
c_mo_row     c_mo%rowtype;
c_mt_init_row c_mt_init%rowtype;
c_mo_init_row c_mo_init%rowtype;

c_from_date  date;
c_to_date    date;
trunc_status number;
c_mt_kind    smscdr.msg_kind%type := '0';
c_mo_kind    smscdr.msg_kind%type := '1';

c_count      number(10) := 0;

begin
  trunc_table('smscdr', trunc_status);
  if trunc_status <> 0 then
     rtn_code := '1';
     return;
  end if;

  c_from_date := to_date(rtrim(fromdate) || ' 00:00:00','YYYYMMDD HH24:MI:SS'); 
  c_to_date   := to_date(rtrim(todate) || ' 23:59:59','YYYYMMDD HH24:MI:SS'); 

  set transaction use rollback segment r_large;
--
--  fetch MT Message first
--
  open c_mt(c_from_date, c_to_date);
  loop
     fetch c_mt into c_mt_row;
     exit when c_mt%notfound;

     open c_mt_init(c_mt_row.log_o_sn);
     fetch c_mt_init into c_mt_init_row;
     if c_mt_init%found then
        insert into smscdr (vsp_id, service_id, msg_kind, gw_o_sn, src_no,
              dst_no, regdelivery, transact_time, queue_id, smc_id,
              status, resp_time, block_no, block_total,
              feeuser_type, fee_type, fee_code, feeuser_id, msg, recp_state)
         values (c_mt_row.vsp_id, c_mt_row.service_id, c_mt_kind,
                 c_mt_row.gw_o_sn, c_mt_row.src_no, c_mt_row.dst_no,
                 c_mt_row.regdelivery, c_mt_row.submit_time,
                 c_mt_row.queue_id, '', c_mt_row.status,
                 c_mt_row.resp_time, c_mt_row.block_no, c_mt_row.block_total,
                 c_mt_init_row.feeuser_type, c_mt_init_row.fee_type,
                 c_mt_init_row.fee_code, c_mt_init_row.feeuser_id,
                 c_mt_init_row.content, c_mt_row.recp_state);
     end if;
     close c_mt_init;
  end loop;
  c_count := c_mt%rowcount;
  close c_mt;
  commit;
--
-- then fetch MO Message
--
  open c_mo(c_from_date, c_to_date);
  loop
     fetch c_mo into c_mo_row;
     exit when c_mo%notfound;

     open c_mo_init(c_mo_row.log_i_sn);
     fetch c_mo_init into c_mo_init_row;
     if c_mo_init%found then
        insert into smscdr (smc_id, msg_kind, gw_o_sn, src_no, dst_no,
              regdelivery, transact_time, status, resp_time, msg)
         values (c_mo_row.smc_id, c_mo_kind, c_mo_row.gw_o_sn,
                 c_mo_row.src_no, c_mo_row.dst_no, c_mo_row.regdelivery,
                 c_mo_row.recv_time, c_mo_row.status, c_mo_row.delvtime,
                 c_mo_init_row.content); 
     end if;
     close c_mo_init;
  end loop;
  c_count := c_count + c_mo%rowcount;
  close c_mo;
  commit;
  rtn_code := '0';
  rtn_rows := c_count;
exception
  when others then
    rollback;
    --dbms_output.put_line(sqlerrm);
    rtn_code := '9';
end;
/
show errors;

