-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace procedure sp_slt_site_stat_daily_rpt
is
        CURSOR cur_daily_up is
        SELECT service_type,tran_site,count(*)
        FROM   dms_cust
        where  to_char(open_date,'yyyy-mm-dd') = to_char(sysdate,'yyyy-mm-dd')
        group by dms_cust.service_type,
                dms_cust.tran_site;
        cursor cur_month_up is
        SELECT service_type,tran_site,count(*)
        FROM   dms_cust
        where  to_char(open_date,'yyyy-mm-dd') >= to_char(sysdate,'yyyy-mm')||'-01'
        and    to_char(open_date,'yyyy-mm-dd') <= to_char(sysdate,'yyyy-mm-dd')
        group by dms_cust.service_type,
                dms_cust.tran_site;
        cursor cur_daily_stop_up is
        SELECT service_type,tran_site,count(*)
        FROM   dms_cust
        where  to_char(stop_date,'yyyy-mm-dd') = to_char(sysdate,'yyyy-mm-dd')
        and    (status = 'S' or status = 'L')
        group by dms_cust.service_type,
                dms_cust.tran_site;
        cursor cur_month_stop_up is
        SELECT service_type,tran_site,count(*)
        FROM   dms_cust
        where  to_char(stop_date,'yyyy-mm-dd') >= to_char(sysdate,'yyyy-mm')||'-01'
        and    to_char(stop_date,'yyyy-mm-dd') <= to_char(sysdate,'yyyy-mm-dd')
        and    status = 'S' or status = 'L'
        group by dms_cust.service_type,
                dms_cust.tran_site;
        cursor cur_daily_disc_up is
        select dms_cust.service_type,dms_cust.tran_site,count(*)
        from   dms_cust,dms_debit_note,dms_debit_note_det
        where  dms_cust.cust_id = dms_debit_note.cust_id
        and    dms_debit_note.dms_debit_id = dms_debit_note_det.dms_debit_id
        and    to_char(open_date,'yyyy-mm-dd') <= to_char(sysdate,'yyyy-mm-dd')
        and    (dms_debit_note_det.disc_fee is not null and
               dms_debit_note_det.disc_fee <> 0 )
        group by dms_cust.service_type,
                 dms_cust.tran_site;
        cursor cur_daily_allfree_up is
         select C.service_type,C.tran_site,count(*)
         from   dms_cust C,dms_debit_note A
         where  C.cust_id = A.cust_id
         and    to_char(C.open_date,'yyyy-mm-dd') <= to_char(sysdate,'yyyy-mm-dd')
         and    A.amount = (select sum(B.disc_fee)
                                from dms_debit_note_det B
                                where B.dms_debit_id = A.dms_debit_id)
         group by C.service_type,
                  C.tran_site;
        cursor cur_tran_site is
        select tran_site
        from tran_site
        where site_type = '11';
        cursor cur_service_type is
        select distinct(service_type)
        from   dms_cust ;
ls_tran_site    varchar2(3);
ls_service_type varchar2(1);
ln_daily_up     number(3);
begin
        delete from dms_slt_daily_rpt;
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
                        insert into dms_slt_daily_rpt (service_type,tran_site,increase_today,increase_month,stop_today,stop_month,free_today,disc_today)
                        values (ls_service_type,ls_tran_site,0,0,0,0,0,0);
                        commit;
                        fetch cur_service_type into ls_service_type;
                end loop;
                fetch cur_tran_site into ls_tran_site ;
        end loop;
        if cur_daily_up%isopen then
                null;
        else
            open cur_daily_up;
        end if;
        fetch cur_daily_up into ls_service_type,ls_tran_site,ln_daily_up;
        if ln_daily_up is null then
                ln_daily_up := 0 ;
        end if;
        while cur_daily_up%found loop
                update dms_slt_daily_rpt set increase_today = ln_daily_up
                where service_type = ls_service_type
                and   tran_site = ls_tran_site ;
                commit;
                fetch cur_daily_up into ls_service_type,ls_tran_site,ln_daily_up;
        end loop;
        if cur_month_up%isopen then
              null ;
        else
              open cur_month_up;
        end if;
        fetch cur_month_up into ls_service_type,ls_tran_site,ln_daily_up;
        if ln_daily_up is null then
           ln_daily_up := 0 ;
        end if;
        while cur_month_up%found loop
                update dms_slt_daily_rpt set increase_month = ln_daily_up
                where service_type = ls_service_type
                and   tran_site = ls_tran_site ;
                commit;
                fetch cur_month_up into ls_service_type,ls_tran_site,ln_daily_up;
        end loop;
        if cur_daily_stop_up%isopen then
           null ;
        else
           open cur_daily_stop_up;
        end if;
        fetch cur_daily_stop_up into ls_service_type,ls_tran_site,ln_daily_up;
        if ln_daily_up is null then
           ln_daily_up := 0 ;
        end if;
        while cur_daily_stop_up%found loop
                update dms_slt_daily_rpt set stop_today = ln_daily_up
                where service_type = ls_service_type
                and   tran_site = ls_tran_site ;
                commit;
                fetch cur_daily_stop_up into ls_service_type,ls_tran_site,ln_daily_up;
        end loop;
        if cur_month_stop_up%isopen then
                 null ;
        else
                open cur_month_stop_up;
        end if;
        fetch cur_month_stop_up into ls_service_type,ls_tran_site,ln_daily_up;
        if ln_daily_up is null then
           ln_daily_up := 0;
        end if;
        while cur_month_stop_up%found loop
                update dms_slt_daily_rpt set stop_month = ln_daily_up
                where service_type = ls_service_type
                and   tran_site = ls_tran_site ;
                commit;
                fetch cur_month_stop_up into ls_service_type,ls_tran_site,ln_daily_up;
        end loop;
        if cur_daily_disc_up%isopen then
             null ;
        else
             open cur_daily_disc_up;
        end if;
        fetch cur_daily_disc_up into ls_service_type,ls_tran_site,ln_daily_up;
        if ln_daily_up is null then
             ln_daily_up := 0;
        end if;
        while cur_daily_disc_up%found loop
                update dms_slt_daily_rpt set disc_today = ln_daily_up
                where service_type = ls_service_type
                and   tran_site = ls_tran_site ;
                commit;
                fetch cur_daily_disc_up into ls_service_type,ls_tran_site,ln_daily_up;
        end loop;
        if cur_daily_allfree_up%isopen then
              null ;
        else
              open cur_daily_allfree_up;
        end if;
        fetch cur_daily_allfree_up into ls_service_type,ls_tran_site,ln_daily_up;
        if ln_daily_up is null then
            ln_daily_up := 0;
        end if;
        while cur_daily_allfree_up%found loop
                update dms_slt_daily_rpt set free_today = ln_daily_up
                where service_type = ls_service_type
                and   tran_site = ls_tran_site ;
                commit;
                fetch cur_daily_allfree_up into ls_service_type,ls_tran_site,ln_daily_up;
        end loop;
        delete from dms_slt_daily_rpt
        where increase_today = 0
        and   increase_month = 0
        and   stop_today = 0
        and   stop_month = 0
        and   free_today = 0
        and   disc_today = 0;
        commit;
        close cur_tran_site;
        close cur_service_type;
        close cur_daily_up;
        close cur_month_up;
        close cur_daily_stop_up;
        close cur_month_stop_up;
        close cur_daily_allfree_up;
        close cur_daily_disc_up;
end;
/