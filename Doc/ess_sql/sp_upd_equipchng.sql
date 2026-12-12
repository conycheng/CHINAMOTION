-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
/*********************************************
*    SP_UPD_EQUIPCHNG  审核变更登记表
*    Created by: Walter  1999.10.12
*    Modify  by: Walter  2000.03.27
**********************************************/

create or replace procedure sp_upd_equipchng (
	  i_billno 	in 	varchar2,
	  i_manager 	in 	varchar2,
	  i_verify	in 	varchar2,
	  i_verfyflg 	in 	varchar2,
          i_verfydate 	in 	varchar2,
          i_oper 	in 	varchar2 )
is

cursor c1 is	
       select equipno,preequipno from equipchng where billno=i_billno;
       
c_id	 	varchar2(11);
c_preid		varchar2(11);
c_name		varchar2(3);
c_spec		varchar2(6);
c_com		varchar2(3);
c_sta		varchar2(12);
c_status	varchar2(3);
c_date 		varchar2(8);

begin
   c_date := i_verfydate;
   if rtrim(i_verfydate) = '' then
     c_date := to_char(sysdate,'yyyymmdd');
   end if;
   update equipchng set manager=i_manager,verfyflg=i_verfyflg,
   	  verfydate=c_date,verify=i_verify
   where billno=i_billno;

   if i_verfyflg = '1' then
      open c1;
      loop
        fetch c1 into c_id,c_preid;
        exit when c1%notfound;
        update equipment set status='03',changedate=c_date
     	   where id=c_id;
     	update equipment set status='04',changedate=c_date
     	   where id=c_preid;
        select equipname,equipspec,companyid,stationid,status 
     	   into c_name,c_spec,c_com,c_sta,c_status 
     	      from equipment where id=c_id;
        insert into equiphstry values (equip_seq.nextval,c_id,c_name,c_spec,
     	   null,null,null,c_com,c_com,c_sta,c_sta,c_status,'03',i_billno,c_date,'审核变更登记表',1,i_oper);
     	select equipname,equipspec,companyid,stationid,status 
     	   into c_name,c_spec,c_com,c_sta,c_status 
     	      from equipment where id=c_preid;
     	insert into equiphstry values (equip_seq.nextval,c_preid,c_name,c_spec,
     	   null,null,null,c_com,c_com,c_sta,c_sta,c_status,'04',i_billno,c_date,'审核变更登记表',1,i_oper);
      end loop;
      close c1;
   end if;
   commit;
end;
/