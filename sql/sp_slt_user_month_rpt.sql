-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
/***********************************************    
*    SP_SLT_USER_MONTH_RPT
*    Created by: Walter  99.09.02
*    Modify  by: Walter  99.09.24
*    Last Updated:
**********************************************/

CREATE OR REPLACE PROCEDURE sp_slt_user_month_rpt
is
-- 当月增加普通用户量
	cursor com_month_add is
	select A.service_type,A.tran_site,count(*)
        from   dms_cust A,dms_debit_note B,dms_debit_note_det C
        where  A.cust_id = B.cust_id
        and    B.dms_debit_id = C.dms_debit_id
        and    to_char(open_date,'yyyymmdd') >= to_char(add_months(sysdate,-1),'yyyymm')||'21'
        and    to_char(open_date,'yyyymmdd') <= to_char(sysdate,'yyyymm')||'20'
        and    (C.disc_fee is null or
                C.disc_fee = 0 )
        group by A.service_type,
                 A.tran_site;
-- 当月增加优惠用户量
        cursor fav_month_add is
        select A.service_type,A.tran_site,count(*)
        from   dms_cust A,dms_debit_note B,dms_debit_note_det C
        where  A.cust_id = B.cust_id
        and    B.dms_debit_id = C.dms_debit_id
        and    to_char(open_date,'yyyymmdd') >= to_char(add_months(sysdate,-1),'yyyymm')||'21'
        and    to_char(open_date,'yyyymmdd') <= to_char(sysdate,'yyyymm')||'20'
        and    (C.disc_fee is not null and
                C.disc_fee <> 0 )
        group by A.service_type,
                 A.tran_site;
-- 累积用户量
	cursor all_user_add is
	select service_type,tran_site,count(*)
	from   dms_cust
	group by dms_cust.service_type,
                 dms_cust.tran_site;
-- 当月暂停用户量
	cursor user_month_stop is
        select service_type,tran_site,count(*)
        from   dms_cust
        where  to_char(stop_date,'yyyymmdd') >= to_char(add_months(sysdate,-1),'yyyymm')||'21'
        and    to_char(stop_date,'yyyymmdd') <= to_char(sysdate,'yyyymm')||'20'
        and    status = 'S' or status = 'L'
        group by dms_cust.service_type,
                 dms_cust.tran_site;
-- 累积暂停量
	cursor all_user_stop is
	select service_type,tran_site,count(*)
	from   dms_cust
	where  status = 'S' or status = 'L'
	group by dms_cust.service_type,
                 dms_cust.tran_site;
-- 当月复通量
	cursor user_month_up is
        select service_type,tran_site,count(*)
        from   dms_cust
        where  to_char(stop_date,'yyyymmdd') >= to_char(add_months(sysdate,-1),'yyyymm')||'21'
        and    to_char(stop_date,'yyyymmdd') <= to_char(sysdate,'yyyymm')||'20'
        and    to_char(join_date,'yyyymmdd') >= to_char(add_months(sysdate,-1),'yyyymm')||'21'
        and    to_char(join_date,'yyyymmdd') <= to_char(sysdate,'yyyymm')||'20'
        and    join_date > stop_date
        group by dms_cust.service_type,
                 dms_cust.tran_site;
-- 累积复通量
	cursor all_user_up is
        select service_type,tran_site,count(*)
        from   dms_cust
        where  join_date > stop_date
        group by dms_cust.service_type,
                 dms_cust.tran_site;
-- 在线用户量
	cursor all_user_online is
        select service_type,tran_site,count(*)
        from   dms_cust
        where  status='A'
        group by dms_cust.service_type,
                 dms_cust.tran_site;
-- 营业点        
        cursor cur_tran_site is
        select tran_site
        from tran_site
        where site_type = '11';
-- A类、B类        
        cursor cur_service_type is
        select distinct(service_type)
        from   dms_cust;
ls_tran_site    varchar2(3);
ls_service_type varchar2(1);
li_num		number(3);
begin
      delete from dms_slt_user_month_rpt;
      if cur_tran_site%isopen then
         null;
      else
         open cur_tran_site;
      end if;
      fetch cur_tran_site into ls_tran_site ;
      while cur_tran_site%found loop
            if cur_service_type%isopen then
               close cur_service_type;
               open cur_service_type;
            else
               open cur_service_type;
            end if;
            fetch cur_service_type into ls_service_type;
            while cur_service_type%found loop
                  insert into dms_slt_user_month_rpt
                  values (ls_service_type,ls_tran_site,0,0,0,0,0,0,0,0,null);
                  commit;
                  fetch cur_service_type into ls_service_type;
            end loop;
            fetch cur_tran_site into ls_tran_site ;
      end loop;
      if com_month_add%isopen then
         null;
      else
         open com_month_add;
      end if;
      fetch com_month_add into ls_service_type,ls_tran_site,li_num;
      if li_num is null then
         li_num := 0 ;
      end if;
      while com_month_add%found loop
            update  dms_slt_user_month_rpt set com_user = li_num
            where service_type = ls_service_type
            and   tran_site = ls_tran_site ;
            commit;
            fetch com_month_add into ls_service_type,ls_tran_site,li_num;
      end loop;
      if fav_month_add%isopen then
         null;
      else
         open fav_month_add;
      end if;
      fetch fav_month_add into ls_service_type,ls_tran_site,li_num;
      if li_num is null then
         li_num := 0 ;
      end if;
      while fav_month_add%found loop
            update  dms_slt_user_month_rpt set fav_user = li_num
            where service_type = ls_service_type
            and   tran_site = ls_tran_site ;
            commit;
            fetch fav_month_add into ls_service_type,ls_tran_site,li_num;
      end loop;
      if all_user_add%isopen then
         null;
      else
         open all_user_add;
      end if;
      fetch all_user_add into ls_service_type,ls_tran_site,li_num;
      if li_num is null then
         li_num := 0 ;
      end if;
      while all_user_add%found loop
            update  dms_slt_user_month_rpt set all_user = li_num
            where service_type = ls_service_type
            and   tran_site = ls_tran_site ;
            commit;
            fetch all_user_add into ls_service_type,ls_tran_site,li_num;
      end loop;
      if user_month_stop%isopen then
         null;
      else
         open user_month_stop;
      end if;
      fetch user_month_stop into ls_service_type,ls_tran_site,li_num;
      if li_num is null then
         li_num := 0 ;
      end if;
      while user_month_stop%found loop
            update  dms_slt_user_month_rpt set month_stop = li_num
            where service_type = ls_service_type
            and   tran_site = ls_tran_site ;
            commit;
            fetch user_month_stop into ls_service_type,ls_tran_site,li_num;
      end loop;
      if all_user_stop%isopen then
         null;
      else
         open all_user_stop;
      end if;
      fetch all_user_stop into ls_service_type,ls_tran_site,li_num;
      if li_num is null then
         li_num := 0 ;
      end if;
      while all_user_stop%found loop
            update  dms_slt_user_month_rpt set all_stop = li_num
            where service_type = ls_service_type
            and   tran_site = ls_tran_site ;
            commit;
            fetch all_user_stop into ls_service_type,ls_tran_site,li_num;
      end loop;
      if user_month_up%isopen then
         null;
      else
         open user_month_up;
      end if;
      fetch user_month_up into ls_service_type,ls_tran_site,li_num;
      if li_num is null then
         li_num := 0 ;
      end if;
      while user_month_up%found loop
            update  dms_slt_user_month_rpt set month_open = li_num
            where service_type = ls_service_type
            and   tran_site = ls_tran_site ;
            commit;
            fetch user_month_up into ls_service_type,ls_tran_site,li_num;
      end loop;
      if all_user_up%isopen then
         null;
      else
         open all_user_up;
      end if;
      fetch all_user_up into ls_service_type,ls_tran_site,li_num;
      if li_num is null then
         li_num := 0 ;
      end if;
      while all_user_up%found loop
            update  dms_slt_user_month_rpt set all_open = li_num
            where service_type = ls_service_type
            and   tran_site = ls_tran_site ;
            commit;
            fetch all_user_up into ls_service_type,ls_tran_site,li_num;
      end loop;
      if all_user_online%isopen then
         null;
      else
         open all_user_online;
      end if;
      fetch all_user_online into ls_service_type,ls_tran_site,li_num;
      if li_num is null then
         li_num := 0 ;
      end if;
      while all_user_online%found loop
            update  dms_slt_user_month_rpt set online_user = li_num
            where service_type = ls_service_type
            and   tran_site = ls_tran_site ;
            commit;
            fetch all_user_online into ls_service_type,ls_tran_site,li_num;
      end loop;
      delete from dms_slt_user_month_rpt
      where com_user = 0
      and   fav_user = 0
      and   all_user = 0
      and   month_stop = 0
      and   all_stop = 0
      and   month_open = 0
      and   all_open = 0
      and   online_user = 0;
      commit;
      close cur_tran_site;
      close cur_service_type;
      close com_month_add;
      close fav_month_add;
      close all_user_add;
      close user_month_stop;
      close all_user_stop;
      close user_month_up;
      close all_user_up;
      close all_user_online;
end;
/