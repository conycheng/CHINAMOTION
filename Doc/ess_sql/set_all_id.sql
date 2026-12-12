-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace procedure set_all_id is  
cursor c1 is
       select equipseq,equipspec from equipment where id is null and equipspec
              = '004001';
i_equipseq  number(10);
i_equipspec varchar2(6);
i_id        varchar2(11);
i_num       number(11);
i_setid     varchar2(11);
begin
   open c1;
   loop
      fetch c1 into i_equipseq,i_equipspec;
      exit when c1%notfound;
      select to_number(max(id)) into i_num from equipment 
      where equipspec=i_equipspec;
      if i_num is null then
	 i_id:=i_equipspec||'00001';
      else
	 i_id:=lpad(to_char(i_num+1),11,'0');
      end if;
      update equipment set id=i_id where equipseq=i_equipseq;
      commit;
   end loop;
   close c1;
end;
/
