-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
/*********************************************
*    SP_DEL_EQUIPAPP  作废设备申领表
*    Created by: Walter  99.11.02
*    Modify  by: Walter  99.11.29
**********************************************/

create or replace procedure sp_del_equipapp 
(i_appealno in varchar2,err out varchar2) is
cursor c1 is
       select equipname,equipspec,freqseg,equipfreq,amount
       from equipappitem 
       where appealno = i_appealno;
i_name      varchar2(3);
i_spec      varchar2(6);
i_freqseg   varchar2(3);
i_equipfreq varchar2(3);
i_amount    number(8);
i_type      varchar2(1);
o_freqseg   varchar2(3);
o_equipfreq varchar2(3);

begin
    open c1;
    loop
       fetch c1 into i_name,i_spec,i_freqseg,i_equipfreq,i_amount;
       exit when c1%notfound;
       select type into i_type from equipname where id=i_name;
       if i_type='0' then
          if i_freqseg is null and i_equipfreq is null then
             update reserve set remain=remain+i_amount
             where equipspec=i_spec and stationid='100000000006';
          elsif i_freqseg is not null and i_equipfreq is null then
             update reserve set remain=remain+i_amount
             where equipspec=i_spec and freqseg=i_freqseg and 
                   stationid='100000000006';
          elsif i_freqseg is null and i_equipfreq is not null then
             update reserve set remain=remain+i_amount
             where equipspec=i_spec and equipfreq=i_equipfreq and
                   stationid='100000000006';
          else
             select freqseg,equipfreq into o_freqseg,o_equipfreq
             from reserve
             where equipspec=i_spec and rownum=1 and stationid='100000000006';
             if o_freqseg is not null and o_equipfreq is null then
                update reserve set remain=remain+i_amount
                where equipspec=i_spec and freqseg=i_freqseg and 
                      stationid='100000000006';
             elsif o_freqseg is null and o_equipfreq is not null then
                update reserve set remain=remain+i_amount
                where equipspec=i_spec and equipfreq=i_equipfreq and
                      stationid='100000000006';
             elsif o_freqseg is null and o_equipfreq is null then
                update reserve set remain=remain+i_amount
                where equipspec=i_spec and stationid='100000000006';
             else
                err:='freqseg and equipfreq is wrong !';
                rollback;
                close c1;
                return;
             end if;
          end if;
       else
          update reserve_other set remain=remain+i_amount
          where equipspec=i_spec and stationid='100000000006';
       end if;
    end loop;
    close c1;
    update equipapp set cancelflag = '1', 
       canceldate = to_char(sysdate,'yyyymmdd'),cancelname = 'ess'
    where appealno=i_appealno;
    commit;
    err:='Update and Delete both successful !';
end;
/ 
