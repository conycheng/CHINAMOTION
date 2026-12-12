-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
/*********************************************
*    SET_ID  对设备进行编号
*    Created by: Walter  99.10.12
*    Modify  by: Walter  99.12.29
**********************************************/

create or replace procedure set_id (i_seq in number,o_id out varchar2) is  
cursor c1(seq number) is
       select equipseq,equipspec from equipment where equipseq=seq;
i_equipseq  number(10);
i_equipspec varchar2(6);
i_id        varchar2(11);
i_num       varchar2(11);
i_setid     varchar2(11);
begin
   open c1(i_seq);
   loop
      fetch c1 into i_equipseq,i_equipspec;
      exit when c1%notfound;
      select id into i_setid from equipment where equipseq=i_equipseq;
      if i_setid is not null then
         exit;
      end if;
      select max(id) into i_num from equipment 
      where equipspec=i_equipspec;
      if i_num is null then
	 i_id:=i_equipspec||'00001';
      else
	 i_id:=lpad(to_char((i_num+1)),11,'0');
      end if;
      o_id:=i_id;
      update equipment set id=i_id where equipseq=i_equipseq;
      commit;
   end loop;
   close c1;
end;
/
