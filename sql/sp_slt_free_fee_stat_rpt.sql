-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace procedure sp_slt_free_fee_stat_rpt
(
        in_start_date   in      date,
        in_end_date     in      date
)
is
        CURSOR cur_fee_normal is
        SELECT fee_type,unit_fee,sum(qty),sum(fee)
        FROM   dms_receipt_det d,dms_receipt r
        where  d.dms_receipt_id = r.dms_receipt_id
        --and    r.tran_site = any (select distinct(tran_site) from dms_receipt)
        and    to_char(r.tran_date,'yyyy-mm-dd') >= to_char(in_start_date,'yyyy-mm-dd')
        and    to_char(r.tran_date,'yyyy-mm-dd') < to_char(in_end_date,'yyyy-mm-dd')
        group by d.fee_type,
                 d.unit_fee;
        cursor cur_fee_disc is
        SELECT fee_type,unit_fee,sum(qty),sum(disc_fee)
        FROM   dms_receipt_det d,dms_receipt r
        where  d.dms_receipt_id = r.dms_receipt_id
        --and    r.tran_site = any (select distinct(tran_site) from dms_receipt)
        and    (d.disc_fee <> 0 and d.disc_fee is not null)
        and    to_char(r.tran_date,'yyyy-mm-dd') >= to_char(in_start_date,'yyyy-mm-dd')
        and    to_char(r.tran_date,'yyyy-mm-dd') < to_char(in_end_date,'yyyy-mm-dd')
        group by d.fee_type,
                 d.unit_fee;
        cursor cur_fee_free is
        SELECT fee_type,unit_fee,sum(qty),sum(disc_fee)
        FROM   dms_receipt_det d,dms_receipt r
        where  d.dms_receipt_id = r.dms_receipt_id
        --and    r.tran_site = any (select distinct(tran_site) from dms_receipt)
        and    to_char(r.tran_date,'yyyy-mm-dd') >= to_char(in_start_date,'yyyy-mm-dd')
        and    to_char(r.tran_date,'yyyy-mm-dd') < to_char(in_end_date,'yyyy-mm-dd')
        and    r.amount = (select sum(d.disc_fee)
                                from dms_receipt_det d1
                                where r.dms_receipt_id = d1.dms_receipt_id)
        group by d.fee_type,
                 d.unit_fee;
        cursor cur_fee_type is
        select fee_type,unit_fee
        from dms_receipt_det
        group by fee_type,unit_fee;
ls_fee_type     varchar2(2);
ln_unit_fee     number(10,2);
ln_qty          number(4);
ln_fee          number(10,2);
begin
        delete from dms_slt_fee_stat_rpt;
        if cur_fee_type%isopen then
                null;
        else
                open cur_fee_type;
        end if;
        fetch cur_fee_type into ls_fee_type,ln_unit_fee ;
        if ln_unit_fee is null then
                ln_unit_fee := 0 ;
        end if;
        while cur_fee_type%found loop
                insert into dms_slt_fee_stat_rpt (fee_type,unit_fee,qty_normal,fee_normal,qty_disc,fee_disc,qty_free,fee_free)
                values (ls_fee_type,ln_unit_fee,0,0,0,0,0,0);
                commit;
                fetch cur_fee_type into ls_fee_type,ln_unit_fee ;
        end loop;
        if cur_fee_normal%isopen then
            null;
        else
            open cur_fee_normal;
        end if;
        fetch cur_fee_normal into ls_fee_type,ln_unit_fee,ln_qty,ln_fee;
        if ln_unit_fee is null then
                ln_unit_fee := 0 ;
        end if;
        while cur_fee_normal%found loop
                update  dms_slt_fee_stat_rpt
                set     qty_normal = ln_qty,
                        fee_normal = ln_fee
                where   fee_type = ls_fee_type
                and     unit_fee = ln_unit_fee ;
                fetch cur_fee_normal into ls_fee_type,ln_unit_fee,ln_qty,ln_fee;
        end loop;
        commit;
        if cur_fee_disc%isopen then
              null ;
        else
              open cur_fee_disc;
        end if;
        fetch cur_fee_disc into ls_fee_type,ln_unit_fee,ln_qty,ln_fee;
        if ln_unit_fee is null then
                   ln_unit_fee := 0 ;
        end if;
        while cur_fee_disc%found loop
                update dms_slt_fee_stat_rpt set qty_disc = ln_qty,
                                                fee_disc = ln_fee
                where fee_type = ls_fee_type
                and   unit_fee = ln_unit_fee ;
                fetch cur_fee_disc into ls_fee_type,ln_unit_fee,ln_qty,ln_fee;
        end loop;
        commit;
        if cur_fee_free%isopen then
           null ;
        else
           open cur_fee_free;
        end if;
        fetch cur_fee_free into ls_fee_type,ln_unit_fee,ln_qty,ln_fee;
        if ln_unit_fee is null then
           ln_unit_fee := 0 ;
        end if;
        while cur_fee_free%found loop
                update dms_slt_fee_stat_rpt set qty_free = ln_qty,
                                                fee_free = ln_fee
                where fee_type = ls_fee_type
                and   unit_fee = ln_unit_fee ;
                fetch cur_fee_free into ls_fee_type,ln_unit_fee,ln_qty,ln_fee;
        end loop;
        commit;
        /*
        delete from dms_slt_fee_stat_rpt
        where qty_normal = 0
        and   fee_normal = 0
        and   qty_disc = 0
        and   fee_disc = 0
        and   qty_free = 0
        and   fee_free = 0 ;
        commit;*/
        close cur_fee_normal;
        close cur_fee_type;
        close cur_fee_disc;
        close cur_fee_free;
end;
/