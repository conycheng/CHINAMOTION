-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace procedure dao_weixiu is
cursor c1 is 
       select equipname,equipspec,freqseg,seriesno,outno,stationid
       from weixiu;
i_name   varchar2(5);
i_spec   varchar2(8);
i_freqseg varchar2(5);
i_equipfreq varchar2(6);
i_seriesno  varchar2(15);
i_outno     varchar2(20);
i_station   varchar2(14);
i_type   varchar2(3);

begin
  open c1;
  loop
    fetch c1 into i_name,i_spec,i_freqseg,i_seriesno,i_outno,i_station;
    exit when c1%notfound;
    select type into i_type from equipname where id=i_name;
    if i_type='0' then
    	insert into equipment(equipname,equipspec,freqseg,companyid,
           	stationid,status,equipseq,seriesno,outno)
    	values(i_name,i_spec,i_freqseg,
               '024',i_station,'02',equip_seq.nextval,i_seriesno,i_outno);
    end if;
  end loop;
  close c1;
  commit;
end;
/
show error
