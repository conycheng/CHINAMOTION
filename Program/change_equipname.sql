-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace procedure change_equipname is
cursor c1 is
       select id,name from equipname;
i_id varchar2(6);
i_name varchar2(30);
i_num number(5);

begin
   open c1; 
   loop
   	fetch c1 into i_id,i_name;
  	exit when c1%notfound;
  	select count(*) into i_num from ess_sto_outbill where equipname=i_name;
  	if i_num<>0 then
           update ess_sto_outbill set equipname=i_id where equipname=i_name;
        end if;
   end loop;
   close c1;
   commit;
end;
/