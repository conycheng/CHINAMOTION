-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
alter table ers_repair
   add (Hrepair_type varchar2(2)  null,     /*维修种类 01--主板，02--整机*/
        Hrepair_mode varchar2(10)  null,    /*保修方式*/
        Hrepair_msn  varchar2(18)  null,    /*msn号   */ 
        Hrepair_rela  varchar2(40)  null    /*联系方式*/     
);
alter table ers_repair
   add (Hreport_price number(10,2)  null,      /*报价价格*/
        Hrepair_price number(10,2)  null,      /*维修价格*/
        Hreport_resion  varchar2(10)  null,    /*报价原因   */ 
        Hquality_resion  varchar2(40)  null    /*质检未通过原因*/     
);

create sequence report_seq 
	start with 1
    	increment by 1
	maxvalue  9999999999
	nocycle
	cache 5;
drop table ers_reportprice;

create table ers_reportprice
  (id   	number(10) primary key,--顺序号
   company      varchar2(20) null,     --公司 
   rela         varchar2(20) null,     --联系人
   tele         varchar2(20) null,     --电话
   fax          varchar2(20) null,     --传真
   outdate      date null,             --寄出日期
   acceptdate   date null              --接收日期
   );
drop table ers_reportpricelist;

create table ers_reportpricelist
  (id   	number(10) ,            --主表顺序号
   work_no      varchar2(10),           --工单号
   imei         varchar2(15) null,      --IMEI号
   msn          varchar2(20) null,      --MSN号
   inbill       number(10,2) null,      --收费(RMB)
   resion       varchar2(100) null,     --报价原因
   remark       varchar2(100) null,     --备注
   choose       varchar2(10) null,      --是否维修(Y/N)
   reckon       varchar2(20) null       --预计修复日
  );


create sequence goods_seq 
	start with 1
    	increment by 1
	maxvalue  9999999999
	nocycle
	cache 5;
drop table ers_outbill;

create table ers_outbill
  (id   	number(10) primary key,--顺序号
   company      varchar2(20) null,     --接货分公司名称 
   addr         varchar2(60) null,     --分公司地址 
   rela         varchar2(20) null,     --联系人
   tele         varchar2(20) null,     --电话
   fax          varchar2(20) null,     --传真
   acceptdate   date null              --发生日期
   );
drop table ers_outbilllist;

create table ers_outbilllist
  (id   	number(10) ,            --主表顺序号
   work_no      varchar2(10),           --工单号
   imei         varchar2(15) null,      --IMEI号
   msn          varchar2(20) null,      --MSN号
   model_code   varchar2(25) null,      --手机型号
   Hrepair_type varchar2(2)  null       --维修种类
  );
rem 求工单号登录状态
create or replace function w1(no varchar2) return varchar2 
  is 
  is_true number;
begin 
  select count(1) into is_true from ers_repair where work_no = no;
  if is_true > 0 then 
      return '√'; 
  end if;
  if is_true = 0 then 
      return 'ⅹ';
  end if;
end; 
/
rem 求工单号维修状态
create or replace function w2(no varchar2) return varchar2 
  is 
  is_true varchar2(10);
begin 
  select nvl(repair_opr,'!')  into is_true from ers_repair where work_no = no;
  if is_true <> '!' then 
      return '√'; 
  end if;
  if is_true = '!' then 
      return 'ⅹ';
  end if;
end; 
/

rem 求工单号报价状态
create or replace function w3(no varchar2) return varchar2 
  is 
  is_true number;
begin 
  select count(1) into is_true from ERS_REPORTPRICELIST where work_no = no;
  if is_true > 0 then 
      return '√'; 
  end if;
  if is_true = 0 then 
      return 'ⅹ';
  end if;
end; 
/

rem 求工单号收费状态
create or replace function w4(no varchar2) return varchar2 
  is 
  is_true number;
begin 
  select count(1) into is_true from ers_receipt where work_no = no;
  if is_true > 0 then 
      return '√'; 
  end if;
  if is_true = 0 then 
      return 'ⅹ';
  end if;
end; 
/

rem 求工单号报价状态
create or replace function w5(no varchar2) return varchar2 
  is 
  is_true number;
begin 
  select count(1) into is_true from ERS_OUTBILLLIST where work_no = no;
  if is_true > 0 then 
      return '√'; 
  end if;
  if is_true = 0 then 
      return 'ⅹ';
  end if;
end; 
/
  SELECT ERS_REPAIR.WORK_NO,   
         w1(work_no),   
         w2(work_no),   
         w3(work_no),   
         w4(work_no),   
         w5(work_no)  
    FROM "ERS_REPAIR   
