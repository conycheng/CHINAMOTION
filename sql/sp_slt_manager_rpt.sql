-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
/***********************************************    
*    SP_SLT_MANAGER_RPT
*    Created by: Walter  99.09.03
*    Modify  by: Walter  99.10.07
*    Last Updated:
**********************************************/

create or replace procedure sp_slt_manager_rpt
(	
	i_code  	in	varchar2
)
is
-- 本月新增A类用户量
	cursor add_a_month is
	select count(cust_id) 
	from   dms_cust
	where  to_char(open_date,'yyyymmdd') >= to_char(add_months(sysdate,-1),'yyyymm')||'21'
        and    to_char(open_date,'yyyymmdd') <= to_char(sysdate,'yyyymm')||'20'
        and    service_type = 'A';
	
-- 本年新增A类用户量
	cursor add_a_year is
	select count(cust_id) 
	from   dms_cust
	where  to_char(open_date,'yyyymmdd') >= '19990101'
        and    to_char(open_date,'yyyymmdd') <= '19991231'
        and    service_type = 'A';
	
-- 累计A类用户量
	cursor all_a_user is
	select count(cust_id) 
	from   dms_cust
	where  service_type = 'A'
        and    status = 'A'
        or     status = 'S';
	
-- 本月新增B类用户量
	cursor add_b_month is
	select count(cust_id) 
	from   dms_cust
	where  to_char(open_date,'yyyymmdd') >= to_char(add_months(sysdate,-1),'yyyymm')||'21'
        and    to_char(open_date,'yyyymmdd') <= to_char(sysdate,'yyyymm')||'20'
        and    service_type = 'B';
-- 本年新增B类用户量
	cursor add_b_year is
	select count(cust_id) 
	from   dms_cust
	where  to_char(open_date,'yyyymmdd') >= '19990101'
        and    to_char(open_date,'yyyymmdd') <= '19991231'
        and    service_type = 'B';
	
-- 累计B类用户量
	cursor all_b_user is
	select count(cust_id) 
	from   dms_cust
	where  service_type = 'B'
        and    status = 'A'
        or     status = 'S';

-- 本月新增开户收入
	cursor open_month is
	select sum(fee)
	from   dms_receipt_det d,dms_receipt r
        where  d.dms_receipt_id = r.dms_receipt_id
	and    to_char(r.tran_date,'yyyymmdd') >= to_char(add_months(sysdate,-1),'yyyymm')||'21'
        and    to_char(r.tran_date,'yyyymmdd') <= to_char(sysdate,'yyyymm')||'20'
	and    d.fee_type = '01';
		 
-- 本年新增开户收入
	cursor open_year is
	select sum(fee)
	from   dms_receipt_det d,dms_receipt r
        where  d.dms_receipt_id = r.dms_receipt_id
	and    to_char(r.tran_date,'yyyymmdd') >= '19990101'
        and    to_char(r.tran_date,'yyyymmdd') <= '19991231'
	and    d.fee_type = '01';
	
-- 累计开户收入
	cursor open_all is
	select sum(fee)
	from   dms_receipt_det d,dms_receipt r
        where  d.dms_receipt_id = r.dms_receipt_id
	and    d.fee_type = '01';
	
-- 本月新增网络使用费
	cursor user_month is
	select sum(fee)
	from   dms_receipt_det d,dms_receipt r
        where  d.dms_receipt_id = r.dms_receipt_id
	and    to_char(r.tran_date,'yyyymmdd') >= to_char(add_months(sysdate,-1),'yyyymm')||'21'
        and    to_char(r.tran_date,'yyyymmdd') <= to_char(sysdate,'yyyymm')||'20'
	and    d.fee_type = '02';
	
-- 本年新增网络使用费
	cursor user_year is
	select sum(fee)
	from   dms_receipt_det d,dms_receipt r
        where  d.dms_receipt_id = r.dms_receipt_id
	and    to_char(r.tran_date,'yyyymmdd') >= '19990101'
        and    to_char(r.tran_date,'yyyymmdd') <= '19991231'
	and    d.fee_type = '02';
	
-- 累计网络使用费
	cursor user_all is
	select sum(fee)
	from   dms_receipt_det d,dms_receipt r
        where  d.dms_receipt_id = r.dms_receipt_id
	and    d.fee_type = '02';
	
i_fee		number(10,2);
i_num		number(8);
i_area		varchar2(10);
begin	
	select descript into i_area from bms_code where bms_code = i_code;
	update dms_slt_manager_rpt
	set    a_month=0,a_year=0,a_all=0,b_month=0,b_year=0,b_all=0,
	       in_month=0,in_year=0,in_all=0,use_month=0,use_year=0,use_all=0
	where  area = i_area;
	if add_a_month%isopen then
	   null;
        else
           open add_a_month;
        end if;
        fetch add_a_month into i_num;
        if i_num is null then
           i_num := 0 ;
        end if;
        while add_a_month%found loop
              update  dms_slt_manager_rpt set a_month = i_num
              where area = i_area;
              commit;
              fetch add_a_month into i_num;
        end loop;
        if add_a_year%isopen then
	   null;
        else
           open add_a_year;
        end if;
        fetch add_a_year into i_num;
        if i_num is null then
           i_num := 0 ;
        end if;
        while add_a_year%found loop
              update  dms_slt_manager_rpt set a_year = i_num
              where area = i_area;
              commit;
              fetch add_a_year into i_num;
        end loop;
        if all_a_user%isopen then
	   null;
        else
           open all_a_user;
        end if;
        fetch all_a_user into i_num;
        if i_num is null then
           i_num := 0 ;
        end if;
        while all_a_user%found loop
              update  dms_slt_manager_rpt set a_all = i_num
              where area = i_area;
              commit;
              fetch all_a_user into i_num;
        end loop;
        if add_b_month%isopen then
	   null;
        else
           open add_b_month;
        end if;
        fetch add_b_month into i_num;
        if i_num is null then
           i_num := 0 ;
        end if;
        while add_b_month%found loop
              update  dms_slt_manager_rpt set b_month = i_num
              where area = i_area;
              commit;
              fetch add_b_month into i_num;
        end loop;
        if add_b_year%isopen then
	   null;
        else
           open add_b_year;
        end if;
        fetch add_b_year into i_num;
        if i_num is null then
           i_num := 0 ;
        end if;
        while add_b_year%found loop
              update  dms_slt_manager_rpt set b_year = i_num
              where area = i_area;
              commit;
              fetch add_b_year into i_num;
        end loop;
        if all_b_user%isopen then
	   null;
        else
           open all_b_user;
        end if;
        fetch all_b_user into i_num;
        if i_num is null then
           i_num := 0 ;
        end if;
        while all_b_user%found loop
              update  dms_slt_manager_rpt set b_all = i_num
              where area = i_area;
              commit;
              fetch all_b_user into i_num;
        end loop;
        if open_month%isopen then
	   null;
        else
           open open_month;
        end if;
        fetch open_month into i_fee;
        if i_fee is null then
           i_fee := 0 ;
        end if;
        while open_month%found loop
              update  dms_slt_manager_rpt set in_month = i_fee
              where area = i_area;
              commit;
              fetch open_month into i_fee;
        end loop;
        if open_year%isopen then
	   null;
        else
           open open_year;
        end if;
        fetch open_year into i_fee;
        if i_fee is null then
           i_fee := 0 ;
        end if;
        while open_year%found loop
              update  dms_slt_manager_rpt set in_year = i_fee
              where area = i_area;
              commit;
              fetch open_year into i_fee;
        end loop;
        if open_all%isopen then
	   null;
        else
           open open_all;
        end if;
        fetch open_all into i_fee;
        if i_fee is null then
           i_fee := 0 ;
        end if;
        while open_all%found loop
              update  dms_slt_manager_rpt set in_all = i_fee
              where area = i_area;
              commit;
              fetch open_all into i_fee;
        end loop;
        if user_month%isopen then
	   null;
        else
           open user_month;
        end if;
        fetch user_month into i_fee;
        if i_fee is null then
           i_fee := 0 ;
        end if;
        while user_month%found loop
              update  dms_slt_manager_rpt set use_month = i_fee
              where area = i_area;
              commit;
              fetch user_month into i_fee;
        end loop;
        if user_year%isopen then
	   null;
        else
           open user_year;
        end if;
        fetch user_year into i_fee;
        if i_fee is null then
           i_fee := 0 ;
        end if;
        while user_year%found loop
              update dms_slt_manager_rpt set use_year = i_fee
              where  area = i_area;
              commit;
              fetch user_year into i_fee;
        end loop;
        if user_all%isopen then
	   null;
        else
           open user_all;
        end if;
        fetch user_all into i_fee;
        if i_fee is null then
           i_fee := 0 ;
        end if;
        while user_all%found loop
              update dms_slt_manager_rpt set use_all = i_fee
              where  area = i_area;
              commit;
              fetch user_all into i_fee;
        end loop;
        close add_a_month;
        close add_a_year;
        close all_a_user;
        close add_b_month;
        close add_b_year;
        close all_b_user;
        close open_month;
        close open_year;
        close open_all;
        close user_month;
        close user_year;
        close user_all;
end;
/