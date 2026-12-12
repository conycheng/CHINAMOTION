-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
create or replace procedure GenList
is
  ListDate   Date;
  from_date  varchar2(8);
  to_date    varchar2(8);
  ReturnRow  number(9);
  ReturnCode varchar2(1);
  errdesc    varchar2(200);
begin
  select sysdate-1 into ListDate from dual;
  from_date := to_char(ListDate, 'yyyymmdd');
  to_date   := to_char(ListDate, 'yyyymmdd');
  
  build_cdr(from_date, to_date, ReturnRow, ReturnCode);
  
  if ReturnCode = '0' then
    insert into listlog (listdate, listrow, status, errordesc)
      values (ListDate, ReturnRow, '0', '');
  else
    errdesc := sqlerrm;
    insert into listlog (listdate, listrow, status, errordesc)
      values (ListDate, ReturnRow, '1', errdesc);
  end if;
  commit;
  set transaction use rollback segment r_large;
  insert into smscdr@to_smsbill_link select * from smscdr;
  commit;
exception
  when others then
    rollback;
    errdesc := sqlerrm;
    insert into listerr (processtime, errordesc)
      values (sysdate, errdesc);
    commit;
end;
/
show errors;
