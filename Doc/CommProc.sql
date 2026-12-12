-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
/*
**
**   无线设备和基站管理系统公用存储过程
**
*/
spool c:\temp\proc2.txt
-----------------------
-- 单据编号(字符串)定长
create or Replace Function ess.Fix_Str(In_Str in Varchar2,To_Len in integer,
       Fill_char in Char) return char is
   i integer;
   str_tmp varchar2(20);
begin
   str_tmp := '';
   i := 1;
   while i<= To_Len-Length(rtrim(In_Str)) loop
     str_tmp := Fill_char||str_tmp;
     i := i+1;
   end loop;
   return str_tmp||In_Str;
end;
/
-----------------------
-- 录入单据时,取得新单据即将使用的新编号
create or Replace function ess.get_NewBill_No(table_name in varchar2,
       field_name in varchar2) return varchar2 is

  table_cursor integer;
  sqlstr varchar2(100);
  ignore integer;
  max_no integer;
  return_no varchar2(20) := '@@##';
begin
  if table_name is null then 
    return 0;
  end if;
  sqlstr := 'select max(' || field_name || ') from ' || table_name;
  table_cursor:=dbms_sql.open_cursor;
  dbms_sql.parse(table_cursor,sqlstr,dbms_sql.v7);
  dbms_sql.define_column(table_cursor,1,return_no,20);
  ignore := dbms_sql.execute(table_cursor);
  if dbms_sql.fetch_rows(table_cursor)>0 then
     dbms_sql.column_value(table_cursor,1,return_no);     
  end if;
  dbms_sql.close_cursor(table_cursor);
--  return_num := Fix_Str(to_char(to_number(rtrim(return_no))+1),8,'0');
  return Fix_Str(to_char(to_number(rtrim(return_no))+1),8,'0');
end;
/
-----------------------
-- 检查单据重号
create or Replace Function ess.Chk_Dupl_No(table_name in varchar2,
       new_billno in varchar2) return varchar2 is
  field_name varchar2(20);
  table_cursor integer;
  sqlstr varchar2(100);
  ignore integer;
  temp_no varchar2(20);
begin
  field_name := 'billno';
  sqlstr := 'select '||field_name||' from '||table_name
            ||' where '||field_name||'='||new_billno;
  table_cursor:=dbms_sql.open_cursor;
  dbms_sql.parse(table_cursor,sqlstr,dbms_sql.v7);
  dbms_sql.define_column(table_cursor,1,temp_no,20);
  ignore := dbms_sql.execute(table_cursor);

  if dbms_sql.fetch_rows(table_cursor) > 0 then
     dbms_sql.column_value(table_cursor,1,temp_no);
     dbms_sql.close_cursor(table_cursor);
     return 'duplicate';
  else
     dbms_sql.close_cursor(table_cursor);
     return 'ok';
  end if;
end;
/
-----------------------
-- 作废单据
create or Replace procedure Cancel_Bill(table_name in varchar2,
       field_name in varchar2,billno in varchar2,opr_name in varchar2) 
       is
  table_cursor integer;
  sqlstr varchar2(100);
  ignore integer;
  Canceled char(1);
  c_date varchar2(8);
begin
  Canceled := '1';
  c_date := to_char(sysdate,'YYYYMMDD');
  sqlstr := 'update '||table_name||' set CancelFlag='''||Canceled||''','||
            'CancelDate='''||c_date||''','||
            'CancelName='''||opr_name||''' where '||
            field_name||'='''||billno||'''';

  table_cursor:=dbms_sql.open_cursor;
  dbms_sql.parse(table_cursor,sqlstr,dbms_sql.v7);
  ignore := dbms_sql.execute(table_cursor);
  dbms_sql.close_cursor(table_cursor);
  commit;
end;
/

spool off
