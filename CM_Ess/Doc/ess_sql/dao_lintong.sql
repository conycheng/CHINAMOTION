-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace procedure dao_lintong is
cursor c1 is 
       select equipname,equipspec,freqseg,equipfreq,seriesno,outno,
              stationid,companyid,unit,qty
       from lintong;
cursor c2 is
       select equip_seq.nextval from dual;
i_name   varchar2(5);
i_spec   varchar2(8);
i_freqseg varchar2(5);
i_equipfreq varchar2(6);
i_seriesno  varchar2(15);
i_outno     varchar2(20);
i_station   varchar2(14);
i_com       varchar2(5);
i_unit      varchar2(8);
i_qty       number(5);
i_num  number(5);
i_seq  number(8);
i_type   varchar2(3);

begin
  open c1;
  loop
    fetch c1 into i_name,i_spec,i_freqseg,i_equipfreq,i_seriesno,i_outno,
             i_station,i_com,i_unit,i_qty;
    exit when c1%notfound;
    i_num:=1;
    select type into i_type from equipname where id=i_name;
    if i_type='0' then
       loop
         open c2;
         fetch c2 into i_seq;
         close c2;
         insert into equipment(equipname,equipspec,freqseg,equipfreq,
                companyid,stationid,status,equipseq,seriesno,outno,
                unit,remark)
         values(i_name,i_spec,i_freqseg,i_equipfreq,
                i_com,i_station,'03',i_seq,i_seriesno,
                i_outno,i_unit,'ÁéÍ¨Éè±¸');
         i_num:=i_num+1;
         exit when i_num>i_qty;
       end loop; 
    else
       select count(*) into i_num from reserve_other_online
       where equipname=i_name and equipspec=i_spec and status='03'
             and companyid=i_com and stationid=i_station;
       if i_num=1 then
          update reserve_other_online set qty=qty+i_qty
          where equipname=i_name and equipspec=i_spec and status='03'
                and companyid=i_com and stationid=i_station;
       else
          insert into reserve_other_online
          values (i_name,i_spec,i_unit,i_qty,i_com,i_station,'03',0);
       end if;
    end if;
  end loop;
  close c1;
  commit;
end;
/
show error
