-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
/*********************************************
*    SP_UPD_PROJBILL  审核完工清单
*    Created by: Walter  99.10.12
*    Modify  by: Walter  99.12.29
**********************************************/

create or replace procedure sp_upd_projbill (
	  i_billno 	in 	varchar2,
	  i_companyid 	in 	varchar2,
	  i_stationid   in 	varchar2,
	  i_hmanager 	in 	varchar2,
          i_hfinances 	in 	varchar2,
          i_verfyflg 	in 	varchar2,
          i_verfydate 	in 	varchar2,
          i_verify 	in 	varchar2,
          i_oper 	in 	varchar2 )
is

cursor c1 is	
       select equipno,frequency from projbillitem where billno=i_billno;
       
c_id	 	varchar2(11);
c_date 		varchar2(8);
c_freqseg	varchar2(3);
c_new_freq	varchar2(3);
c_name		varchar2(3);
c_spec		varchar2(6);
c_old_freq	varchar2(3);
c_old_com	varchar2(3);
c_old_sta	varchar2(12);
c_old_status	varchar2(3);
c_new_status	varchar2(3);

begin
   c_date := i_verfydate;
   if rtrim(i_verfydate) = '' then
     c_date := to_char(sysdate,'yyyymmdd');
   end if;
   update projbill set hmanager=i_hmanager,hfinances=i_hfinances,
   	verfyflg=i_verfyflg,verfydate=c_date,verify=i_verify
   where billno=i_billno;

   if i_verfyflg = '1' then
      open c1;
      loop
        fetch c1 into c_id,c_new_freq;
        exit when c1%notfound;
        update equipment set stationid=i_stationid,status='03',
     		changedate=c_date,equipfreq=c_new_freq
     	   where id=c_id;
        select equipname,equipspec,freqseg,equipfreq,companyid,stationid,status 
     	   into c_name,c_spec,c_freqseg,c_old_freq,c_old_com,c_old_sta,c_old_status 
     	      from equipment where id=c_id;
        insert into equiphstry values (equip_seq.nextval,c_id,c_name,c_spec,
     	   c_freqseg,c_old_freq,c_new_freq,c_old_com,i_companyid,c_old_sta,
     	   i_stationid,c_old_status,'03',i_billno,c_date,'审核完工清单',1,i_oper);
      end loop;
      close c1;
   end if;
   commit;
end;
/