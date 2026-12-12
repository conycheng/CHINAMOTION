-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace procedure dao_maintain is
cursor c1 is
       select equipname,equipspec,freqseg,equipfreq,
	      qty,outno,seriesno,stationid 
       from maintain;
cursor c2 is
       select equip_seq.nextval from dual;
i_equipname varchar2(20);
i_equipspec varchar2(30);
i_freqseg   varchar2(20);
i_equipfreq varchar2(20);
i_qty       number(15);
i_outno     varchar2(20);
i_seriesno  varchar2(20);
i_stationid varchar2(15);
i_num       number(5);
i_type      varchar2(2);
i_equipseq  number(10);

begin
   open c1;
   loop
      fetch c1 into i_equipname,i_equipspec,i_freqseg,i_equipfreq,
                    i_qty,i_outno,i_seriesno,i_stationid;
      exit when c1%notfound;
      select type into i_type from equipname where id=i_equipname;
      if i_type='0' then
	 open c2;
	 fetch c2 into i_equipseq;
	 close c2;
         insert into equipment(equipname,equipspec,freqseg,equipfreq,
		     companyid,stationid,outno,seriesno,status,equipseq)
         values(i_equipname,i_equipspec,i_freqseg,i_equipfreq,
                '024',i_stationid,i_outno,i_seriesno,'01',i_equipseq);
      else
	 i_num:=0;
	 select count(*) into i_num from reserve_other
	 where equipspec=i_equipspec and companyid='024'
	       and stationid=i_stationid;
         if i_num=0 then
            insert into reserve_other_online values(i_equipname,i_equipspec,
                        '',1,'024',i_stationid,'02','');
         else
	    update reserve_other_online set qty=qty+1
	    where equipspec=i_equipspec and companyid='024'
		  and stationid=i_stationid;
         end if;
      end if;
   end loop;
   close c1;
   commit;
end;
/
show error
