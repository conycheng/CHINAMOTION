-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace procedure change_company is
cursor c1 is
       select id,name from company;
i_id varchar2(6);
i_name varchar2(30);
i_num number(5);

begin
   open c1; 
   loop
   	fetch c1 into i_id,i_name;
  	exit when c1%notfound;
  	select count(*) into i_num from ess_sto_outbill where companyid=i_name;
  	if i_num<>0 then
           update ess_sto_outbill set companyid=i_id where companyid=i_name;
        end if;
   end loop;
   close c1;
   commit;
end;
/