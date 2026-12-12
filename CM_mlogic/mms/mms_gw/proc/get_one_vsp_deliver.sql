-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
/*
**  读出一条接收队列表（SMC发起消息队列表，msg_deliver）中
**  待处理的消息，由VSP终止消息监视器调用
**
**  History:
**    01. 2002/06/06 created by lauhwa
**    02. 2002/07/15 add "for update" clause by lauhwa
**    03. 2002/08/27 lauhwa modify dst_no to dst_list, and return dst_no
**    04. 2002/09/05 lauhwa add new column try_time = sysdate
**    05. 2002/09/13 lauhwa modify dst_no in dst_list to dst_no like ...
**    06. 2003/01/02 lauhwa modify cancel the No.05
**    07. 2003/01/27 lauhwa modify for support accurate and faint Src_Id
**    08. 2003/03/21 lauhwa modify the String width
**    09. 2003/03/29 lauhwa add 'order by recv_time'
**    10. 2003/03/30 lauhwa remove 'where rownum<=1'
**    11. 2003/04/01 lauhwa modify 'order by recv_time' to 'order by log_i_sn'
**                          add 'retry_times+1'
**    12. 2003/04/02 lauhwa modify Select Times, and the Input Parameter
**                   p_timeout_list, p_retry_list should include '0'
**    13. 2003/05/13 lauhwa add rtn_vsp_sn parameter
**    14. 2003/09/04 lauhwa modify msgcontent to varchar2 from clob
**    15. 2003/11/17 zhst add mms_id(varchar2(50))
*/
create or replace procedure get_one_vsp_deliver
 (p_timeout_list    in  varchar2,
  p_retry_list      in  varchar2,
  p_time_interval   in  number,    -- unit : s
  p_retry_times     in  number,
  p_dst_no          in  varchar2,
  rtn_dst_no        out varchar2,
  rtn_log_i_sn      out msg_deliver.log_i_sn%type,
  rtn_src_no        out msg_deliver.src_no%type,
  rtn_regdelivery   out msg_deliver.regdelivery%type,
  rtn_gw_o_sn       out msg_deliver.gw_o_sn%type,
  rtn_msglength     out msg_deliver.msglength%type,
  rtn_msgcontent    out varchar2,
  rtn_ifencode      out msg_deliver.ifencode%type,
  rtn_retry_times   out msg_deliver.retry_times%type,
  rtn_vsp_sn        out msg_deliver.vsp_sn%type,
  rtn_type          out number,     -- 0:Timeout, 1:OverRetrytimes
  rtn_code          out varchar2,   -- '0': ok, '1': error, '9': Not Found
  rtn_desc          out varchar2,
  rtn_mms_id        out msg_deliver.mms_id%type -- added by zhst 2003-11-17
 )
is

TYPE t_Cursor IS REF CURSOR;
v_Cursor t_Cursor;

v_Select_Clause     varchar2(2000);
v_TimeOut_Condition varchar2(2000);
v_Retry_Condition   varchar2(2000);
v_Statement         varchar2(2500);

v_Buffer   varchar2(32000);
v_Offset   integer := 1;
v_Amount   number(8);
v_lob_loc  CLOB;

v_log_i_sn  number;

v_dst_no   varchar2(1500);
v_posi     number(4);

accurate_list  varchar2(1500);
faint_list     varchar2(1500);
v_Temp_Clause  varchar2(1500); 
current_srcid  varchar2(21);

begin
  v_dst_no := p_dst_no;
  accurate_list := '';
  faint_list := '';
  loop
    v_posi := instrb(v_dst_no, ',', 1);
    if v_posi > 0 then
       current_srcid := substrb(v_dst_no, 1, v_posi-1);
       if instrb(current_srcid,'*') > 0 then
          faint_list := faint_list || ' dst_no like ' || ''''
                        || substrb(current_srcid, 1, lengthb(current_srcid)-1)
                        || '%' || '''' || ' or '; 
       else
          accurate_list:=accurate_list || '''' || current_srcid || '''' || ','; 
       end if;
       v_dst_no := substrb(v_dst_no, v_posi+1, lengthb(v_dst_no)-v_posi);
    else
       current_srcid := v_dst_no;
       if instrb(current_srcid,'*') > 0 then
          faint_list := faint_list || ' dst_no like ' || ''''
                        || substrb(current_srcid, 1, lengthb(current_srcid)-1)
                        || '%' || ''''; 
       else
          accurate_list := accurate_list || '''' || current_srcid || ''''; 
       end if;
       exit;
    end if;
  end loop;

  v_Select_Clause := 'select log_i_sn, src_no, dst_no, regdelivery,'
     || ' gw_o_sn, msglength, msgcontent, ifencode, retry_times, vsp_sn,'
     || ' mms_id' -- added by zhst
     || ' from msg_deliver';

  if substrb(accurate_list, -1, 1) = ',' then
     accurate_list := substrb(accurate_list, 1, lengthb(accurate_list)-1);
  end if;
  if ltrim(rtrim(substrb(faint_list, -4, 4))) = 'or' then
     faint_list := substrb(faint_list, 1, lengthb(faint_list)-4);
  end if;

  if lengthb(accurate_list) > 0 then
    if lengthb(faint_list) > 0 then
       faint_list := ' or ' || faint_list; 
    end if;
    v_Temp_Clause := ' and (dst_no in (' || accurate_list || ')' ||
                     faint_list || ')';
  else
    v_Temp_Clause := ' and (' || faint_list || ')';
  end if;

  v_TimeOut_Condition := ' where status in (' || p_timeout_list ||')'
      || ' and (sysdate-recv_time)*24*60*60 <' || to_char( p_time_interval)
      || v_Temp_Clause 
      || ' order by log_i_sn for update';

  v_Retry_Condition := ' where status in (' || p_retry_list ||')'
--      || ' and (sysdate-recv_time)*24*60*60 <' || to_char( p_time_interval)
      || ' and retry_times <' || to_char(p_retry_times)
      || v_Temp_Clause 
      || ' order by log_i_sn for update';

   v_Statement := v_Select_Clause || v_Retry_Condition;
   
   open v_Cursor for v_Statement;
   fetch v_Cursor into v_log_i_sn, rtn_src_no, rtn_dst_no,
         rtn_regdelivery, rtn_gw_o_sn, rtn_msglength, rtn_msgcontent,
         rtn_ifencode, rtn_retry_times, rtn_vsp_sn,
         rtn_mms_id;--added by zhst

   if v_Cursor%found then
      rtn_log_i_sn := v_log_i_sn;
      rtn_type := 1;
      rtn_code := '0';
      rtn_desc := 'OK';
      update msg_deliver set status = 9, try_time = sysdate,
             retry_times = retry_times+1
        where log_i_sn = v_log_i_sn;
      close v_Cursor;
      commit;
      return;
   else
      close v_Cursor;
      v_Statement := v_Select_Clause || v_TimeOut_Condition;
      open v_Cursor for v_Statement;
      fetch v_Cursor into v_log_i_sn, rtn_src_no, rtn_dst_no,
            rtn_regdelivery, rtn_gw_o_sn, rtn_msglength,rtn_msgcontent,
            rtn_ifencode, rtn_retry_times, rtn_vsp_sn,
            rtn_mms_id; -- added by zhst

      if v_Cursor%found then
         rtn_log_i_sn := v_log_i_sn;
         rtn_type := 0;
         rtn_code := '0';
         rtn_desc := 'OK';
         update msg_deliver set status = 9, try_time = sysdate,
                retry_times = retry_times+1
           where log_i_sn = v_log_i_sn;
         close v_Cursor;
         commit;
         return;
      else
         close v_Cursor;
         rtn_log_i_sn := 0;
         rtn_src_no   := '';
         rtn_regdelivery   := 0;
         rtn_gw_o_sn       := 0; 
         rtn_msglength     := 0; 
         rtn_ifencode      := 0; 
         rtn_retry_times   := 0; 
         rtn_type := 9;
         rtn_code := '9';
         rtn_desc := 'NO DATA FOUND';
         return;
      end if;   -- End of 2nd v_Cursor%found
   end if;      -- End of 1st v_Cursor%found
exception
  when others then
    rtn_code := '1';
    rtn_desc := sqlerrm;
    --dbms_output.put_line(sqlerrm);
    if v_Cursor%isopen then
       close v_Cursor;
    end if;
    rollback;
end;
/
show errors;

