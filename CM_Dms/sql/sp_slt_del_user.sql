-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
/******************************************************
*
*	数据业务管理系统 欠费停及销户执行过程
*	CREATE BY:	Walter	1999.09.15
*	LAST MODIFY:	Walter  1999.11.09
*
*******************************************************/
create or replace procedure sp_slt_del_user
is
	cursor get_user is 
	select cust_id
	from dms_cust
	where to_char(sysdate,'yyyymmdd') > to_char(due_date,'yyyymmdd');
	
ls_cust_id    varchar2(12);
begin
	if get_user%isopen then
           null;
        else
           open get_user;
        end if;
        fetch get_user into ls_cust_id;
        while get_user%found loop
              update dms_cust
              set status = 'L',stop_date = sysdate
              where cust_id = ls_cust_id;
              fetch get_user into ls_cust_id;
        end loop;
        commit;
        close get_user;
end;
/