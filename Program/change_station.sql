-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace procedure change_station is
cursor c1 is
       select id,name,companyid from station;
i_id varchar2(20);
i_name varchar2(30);
i_companyid varchar2(5);
i_num number(5);

begin
   open c1; 
   loop
   	fetch c1 into i_id,i_name,i_companyid;
  	exit when c1%notfound;
  	select count(*) into i_num from ess_sto_outbill where station=i_name and companyid=i_companyid;
  	if i_num<>0 then
           update ess_sto_outbill set station=i_id where station=i_name and companyid=i_companyid;
        end if;
   end loop;
   close c1;
   commit;
end;
/