-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace procedure change_equipspec is
cursor c1 is
       select id,name,nameid from equipspec;
i_id varchar2(20);
i_name varchar2(30);
i_nameid varchar2(5);
i_num number(5);

begin
   open c1; 
   loop
   	fetch c1 into i_id,i_name,i_nameid;
  	exit when c1%notfound;
  	select count(*) into i_num from ess_sto_outbill where equipspec=i_name and equipname=i_nameid;
  	if i_num<>0 then
           update ess_sto_outbill set equipspec=i_id where equipspec=i_name and equipname=i_nameid;
        end if;
   end loop;
   close c1;
   commit;
end;
/