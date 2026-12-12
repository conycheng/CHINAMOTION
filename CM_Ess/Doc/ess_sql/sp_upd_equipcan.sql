-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
/*********************************************
*    SP_UPD_EQUIPCAN  …Û∫ÀÕÀø‚…Í«Îµ•
*    Created by: Walter  2000.01.03
*    Modify  by: Walter  2000.01.14
**********************************************/

create or replace procedure sp_upd_equipcan (
	  i_billno 	in 	varchar2,
	  i_inclass	in	varchar2,
	  i_companyid 	in 	varchar2,
	  i_stationid   in      varchar2,
	  i_headsign 	in 	varchar2,
          i_verify 	in 	varchar2,
          i_verfyflg 	in 	varchar2,
          i_verfydate 	in 	varchar2,
          i_oper 	in 	varchar2 )
is

cursor c1 is	
       select id,stationid from equipcanitem where billno=i_billno;
       
c_id	 	varchar2(11);
c_date 		varchar2(8);
c_freqseg	varchar2(3);
c_name		varchar2(3);
c_spec		varchar2(6);
c_old_sta	varchar2(12);
c_old_status	varchar2(3);
c_new_status	varchar2(3);

begin 
   c_date := i_verfydate;
   if rtrim(i_verfydate) = '' then
     c_date := to_char(sysdate,'yyyymmdd');
   end if;
   update equipcan set headsign=i_headsign,verify=i_verify,
   	verfyflag=i_verfyflg,verfydate=c_date
   where billno=i_billno;

   if i_inclass='4' then
   	open c1;
   	loop
     	fetch c1 into c_id,c_old_sta;
     	exit when c1%notfound;
     	update equipment set companyid='024',stationid=i_stationid,status='02',changedate=c_date
     	where id=c_id;
    	select equipname,equipspec,freqseg,stationid,status
     		into c_name,c_spec,c_freqseg,c_old_sta,c_old_status 
     	from equipment where id=c_id;
     	insert into equiphstry values (equip_seq.nextval,c_id,c_name,c_spec,c_freqseg,'','',
     		i_companyid,'024',c_old_sta,i_stationid,c_old_status,'02',i_billno,c_date,'…Û∫À…Ë±∏ÕÀø‚µ•(Œ¨–ﬁ…Ë±∏ÕÀ)',1,i_oper);
   	end loop;
   	close c1;   	
   end if;
   commit;
end;
/
show error