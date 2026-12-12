-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
/*
**
** 无线设备和基站管理系统 . 数据处理存储过程
**
*/
spool c:\temp\proc1.txt
----------------
----------------
-- 库存增加
create or Replace Procedure ess.Inc_Reserve(i_equipname in varchar2,i_equipspec in varchar2,
         i_unit in varchar2,i_qty in number) is
cursor c1(name varchar2,spec varchar2) is	
       select equipname from reserve where 
         (equipname=name and equipspec=spec);
this_name c1%rowtype;
begin
   open c1(i_equipname,i_equipspec);
   fetch c1 into this_name;
   if c1%notfound then
      insert into Reserve (EquipName,EquipSpec,Unit,Quantity,ActQty,remain) values
         (i_equipname,i_equipspec,i_unit,i_qty,i_qty,i_qty);
   else
      update Reserve set quantity=quantity+i_qty,actqty=actqty+i_qty,remain=remain+i_qty
         Where equipname=i_equipname and equipspec=i_equipspec;
   end if;
   close c1;
   commit;
end;
/
--------------
-- 设备清单增加 (未编码)
create or Replace Procedure ess.Inc_Equipment_List(i_equipname in varchar2,i_equipspec in varchar2,
       i_freqseg in varchar2,i_equipfreq in varchar2,i_unit in varchar2,i_price in number,
       i_indate in varchar2,i_fcode in varchar2,i_billno in varchar2)
     is

c_date varchar2(8);
c_Sequence number(10);

begin
   Select Seq_equip_id.NextVal into c_Sequence from dual;
   c_date := i_indate;
   if rtrim(i_indate) = '' then
     c_date := to_char(sysdate,'YYYYMMDD');
   end if;
   Insert into Equipment(EquipSeq,EquipName,EquipSpec,freqseg,equipfreq,Unit,Price,
      InDate,BillNo,Status,ChangeDate,Fcode,Flag) Values (c_Sequence,i_equipname,
      i_equipspec,i_freqseg,i_equipfreq,i_unit,i_price,c_date,i_billno,'01',
      to_char(sysdate,'YYYYMMDD'),i_fcode,'');
   commit;
end;
/
--------------
-- 设备清单状态变动记录
create or Replace Procedure ess.Upd_Equipment_List(e_id in varchar2,newStationId in varchar2,
          newStatus in varchar2,newChngDate in varchar2) is
c_changedate varchar2(8);

begin
   c_changedate := newChngDate;
   if rtrim(newChngDate) = '' then
      c_changedate := to_char(sysdate,'YYYYMMDD');
   end if;
   if (newStationId <> '') or (newStationId is not null) then
      Update Equipment set StationId=newStationId,Status=newStatus,
         ChangeDate=c_changedate where id=e_id;
   else
      Update Equipment set Status = newStatus,ChangeDate = c_changedate where id=e_id;
   end if;
   commit;
end;
/
--------------
-- 设备变动历史记录增加
create or Replace Procedure ess.Inc_Equipment_Hstry(e_id in varchar2,e_chngdate in varchar2,
         e_status in varchar2,e_chngtype in varchar2,e_billno in varchar2)
         is
begin
   insert into EquipHstry (id,chngdate,status,chngtype,billno)
     values (e_id,e_chngdate,e_status,e_chngtype,e_billno);
   commit;
end;
/
--------------
--  新增设备报损清单
create or Replace Procedure ess.Inc_Equipment_Scrap(i_equipno in varchar2) is

cursor c1(c_id varchar2) is
    select EquipName,EquipSpec,EquipFreq,StationId,Price,InDate
        from Equipment where (id=c_id);

c_EquipName Varchar2(3);
c_EquipSpec Varchar2(6);
c_EquipFreq Varchar2(8);
c_StationId Varchar2(11);
c_Price     Number(15,2);
c_InDate    Varchar2(8);

begin
  open c1(i_equipno);
  fetch c1 into c_EquipName,c_EquipSpec,c_EquipFreq,c_StationId,c_Price,c_InDate;
  insert into EquipScrap (Id,EquipName,EquipSpec,EquipFreq,StationId,
         Price,InDate,ScrapDate) values
      (i_equipno,c_EquipName,c_EquipSpec,c_EquipFreq,c_StationId,
       c_Price,c_InDate,to_char(sysdate,'YYYYMMDD'));
  commit;
  close c1;
end;
/
--------------
-- 设备报损后从清单中删除记录
create or Replace Procedure ess.Del_Equipment_List(i_equipno in varchar2) is
begin
   Delete from Equipment where id=i_equipno;
   commit;
end;
/
--------------
-- 判断设备类别(true-主要设备,false-辅材)
create or Replace Function ess.is_main(i_equipname in varchar2)
    return boolean is
cursor c1(c_id varchar2) is	
       select type from EquipName where (id=c_id);
c_type varchar2(1);
begin
   open c1(i_equipname);
   fetch c1 into c_type;
   close c1;
   if c_type = '0' then
     return true;
   else
     return false;
   end if;
end;
/
--------------
-- 记录入库单
create or Replace Procedure ess.New_InBill(i_billno in varchar2,i_indate in varchar2,i_inclass in varchar2,
         i_companyid in varchar2,i_stationid in varchar2,i_boxbillno in varchar2,
         i_dealwith in varchar2,i_warehouse in varchar2,i_handle in varchar2) is
begin
   Insert Into inbill (BillNo,InDate,InClass,CompanyId,
          StationId,BoxBillNo,Dealwith,Warehoust,Handle) Values
      (i_billno,i_indate,i_inclass,i_companyid,i_stationid,i_boxbillno,
       i_dealwith,i_warehouse,i_handle);
   commit;
end;
/
--------------
-- 记录入库单项目
create or Replace Procedure ess.New_InBillItem(i_billno in varchar2,i_indate in varchar2,
         i_contractno in varchar2,i_equipname in varchar2,i_equipspec in varchar2,
         i_freqseg in varchar2,i_equipfreq in varchar2,
         i_unit in varchar2,i_amount in number,i_price in number,i_moneykind in varchar2,
         i_remarks in varchar2,i_inclass in varchar2,i_stationid in varchar2,
         i_equipno in varchar2,i_sign in varchar2,i_rmbprice in number)
         is
i integer;
begin
   Insert Into InbillItem (BillNo,ContractNo,EquipName,EquipSpec,freqseg,equipfreq,
          Unit,Amount,Price,MoneyKind,Remarks,sign,rmbprice) Values
        (i_billno,i_contractno,i_equipname,i_equipspec,i_freqseg,i_equipfreq,i_unit,
         i_amount,i_price,i_moneykind,i_remarks,i_sign,i_rmbprice);

   Inc_Reserve(i_equipname,i_equipspec,i_unit,i_amount);  -- Add 库存

   i := 1;
   while i <= i_amount loop
      if i_inclass = '1' then  -- 新设备入库
         if is_main(i_equipname) then
            Inc_Equipment_List(i_equipname,i_equipspec,i_freqseg,i_equipfreq,i_unit,i_price,i_indate,'',i_billno);  -- 主要设备清单增加
         end if;
      else  -- 维修好入库或退库,已有设备唯一编号
         Upd_Equipment_List(i_equipno,i_stationid,'01',i_indate);  -- 状态改变
         Inc_Equipment_Hstry(i_equipno,i_indate,'01',i_inclass,i_billno);  -- 变动历史
      end if;
      i := i+1;
   end loop;
   commit;
end;
/
--------------
--**********--
--------------

----------
--- 记录出库单
create or Replace Procedure ess.New_OutBill(i_billno in varchar2,i_outdate in varchar2,i_appealno in varchar2,
      i_inclass in varchar2,i_companyid in varchar2,i_stationid in varchar2,i_projectno in varchar2,
      i_itemno in varchar2,i_planflag in varchar2,i_depincharge in varchar2,i_handle in varchar2,
      i_warehoust in varchar2, i_dealwith in varchar2,i_memo in varchar2)
      is
begin
   Insert into Outbill (BillNo,OutDate,AppealNo,InClass,CompanyId,StationId,ProjectNo,
                       ItemNo,PlanFlag, DepIncharge,Handle,Warehoust,Dealwith,memo)
   Values (i_billno,i_outdate,i_appealno,i_inclass,i_companyid,i_stationid,i_projectno,
           i_itemno,i_planflag,i_depincharge,i_handle,i_warehoust,i_dealwith,i_memo);
   commit;
end;
/
--------------
-- 记录出库单项目
create or Replace Procedure ess.New_OutBillItem(i_billno in varchar2,i_equipno in varchar2,
         i_equipname in varchar2,i_equipspec in varchar2,i_freqseg in varchar2,i_freq in varchar2,i_unit in varchar2,
         i_amount in number,i_ischange in varchar2,i_coststyle in varchar2,i_remarks in varchar2,
         i_stationid in varchar2,i_outdate in varchar2,i_seriesno in varchar2,i_sign in varchar2,i_memo in varchar2,
         i_price in number,i_moneykind in varchar2)
         is
begin
   Insert into OutBillItem (BillNo,EquipNo,EquipName,EquipSpec,Unit,Amount,IsChange,
                  CostStyle,Remarks,freqseg,equipfreq,stationid,SeriesNo,sign,price,moneykind)
          Values (i_billno,i_equipno,i_equipname,i_equipspec,i_unit,i_amount,i_ischange,
                  i_coststyle,i_remarks,i_freqseg,i_freq,i_stationid,i_seriesno,i_sign,i_price,i_moneykind);
   
   Inc_Reserve(i_equipname,i_equipspec,i_unit,i_amount*(-1));  -- 减库存

   if (i_equipno <> '') or (i_equipno is not null) then   -- 非低值易耗品
      if i_memo = '1' then
         Upd_Equipment_List(i_equipno,i_stationid,'07',i_outdate);  -- 状态置为 '备用'
         Inc_Equipment_Hstry(i_equipno,i_outdate,'07','07',i_billno);
      else   
         Upd_Equipment_List(i_equipno,i_stationid,'04',i_outdate); -- 状态置为 '出库'
         Inc_Equipment_Hstry(i_equipno,i_outdate,'04','04',i_billno);  -- 变动历史
      end if;
   end if;

   commit;
end;
/
--------------
--**********--
--------------

--------------
--  新增设备申领表
create or Replace Procedure ess.New_Apply(i_billno in varchar2,i_infodeptno in varchar2,i_appdate in varchar2,
         i_companyid in varchar2,i_stationid in varchar2,i_itemno in varchar2,
         i_reporter in varchar2,i_subssign in varchar2,i_verify in varchar2,
         i_headsign in varchar2,i_verfyflg in varchar2,i_verfydate in varchar2)
         is
begin
   insert into EquipApp (AppealNo,InfoDeptNo,AppDate,CompanyId,StationId,
          ItemNo,Reporter,SubsSign,Verify,HeadSign,VerfyFlg,VerfyDate)
      values (i_billno,i_infodeptno,i_appdate,i_companyid,i_stationid,i_itemno,
              i_reporter,i_subssign,i_verify,i_headsign,i_verfyflg,i_verfydate);
   commit;
end;
/
--------------
--  新增设备申领项目
create or Replace Procedure ess.New_ApplyItem(i_appealno in varchar2,i_equipname in varchar2,i_equipspec in varchar2,
         i_equipfreq in varchar2,i_unit in varchar2,i_amount in number,i_stationid in varchar2,
         i_schemeflag in varchar2,i_coststyle in varchar2,i_remarks in varchar2)
         is
begin
   insert into EquipAppItem (AppealNo,EquipName,EquipSpec,EquipFreq,Unit,
          Amount,StationId,SchemeFlag,CostStyle,Remarks)
      values(i_appealno,i_equipname,i_equipspec,i_equipfreq,i_unit,
          i_amount,i_stationid,i_schemeflag,i_coststyle,i_remarks);
   commit;
end;
/
--------------
-- 审核设备申领表
create or Replace Procedure ess.Upd_Apply(i_billno in varchar2,i_verify in varchar2,i_headsign in varchar2,
         i_verfyflg in varchar2,i_verfydate in varchar2) is

c_date varchar2(8);

begin
   c_date := i_verfydate;
   if rtrim(i_verfydate) = '' then
     c_date := to_char(sysdate,'YYYYMMDD');
   end if;
   Update EquipApp set Verify=i_verify,HeadSign=i_headsign,VerfyFlg=i_verfyflg,
       VerfyDate=c_date where AppealNo=i_billno;
   commit;
end;
/
--------------
--**********--
--------------

--------------
-- 新增辅材表
create or Replace Procedure ess.New_StuffList(i_billno in varchar2,
       i_code in varchar2) is
begin
   insert into StuffList (BillNo,Code) values (i_billno,i_code);
   commit;
end;
/
--------------
-- 新增低值易耗品表
create or Replace Procedure ess.New_LowVleList(i_billno in varchar2,
       i_code in varchar2) is
begin
   insert into LowVleList (BillNo,Code) values (i_billno,i_code);
   commit;
end;
/
--------------
-- 新增完工清单
create or Replace Procedure ess.New_ProjBill(i_billno in varchar2,i_infodeptno in varchar2,i_companyid in varchar2,i_stationid in varchar2,
      i_overdate in varchar2,i_filldate in varchar2,i_frequency in varchar2,i_longitude in varchar2,i_latitude in varchar2,
      i_address in varchar2,i_stuffcost in number,i_lwvalecost in number,i_smanager in varchar2,i_incharge in varchar2,
      i_sfinances in varchar2,i_dealwith in varchar2,i_hmanager in varchar2,i_hfinances in varchar2,i_handle in varchar2,
      i_verfyflg in varchar2,i_verfydate in varchar2) is
begin
   insert into ProjBill (BillNo,InfoDeptNo,CompanyId,StationId,OverDate,FillDate,
      Frequency,Longitude,Latitude,Address,StuffCost,LwValeCost,SManager,Incharge,
      SFinances,Dealwith,HManager,HFinances,Handle,VerfyFlg,VerfyDate)
   values (i_billno,i_infodeptno,i_companyid,i_stationid,i_overdate,i_filldate,
      i_frequency,i_longitude,i_latitude,i_address,i_stuffcost,i_lwvalecost,i_smanager,i_incharge,
      i_sfinances,i_dealwith,i_hmanager,i_hfinances,i_handle,i_verfyflg,i_verfydate);
end;
/
--------------
-- 新增完工单项目
create or Replace Procedure ess.New_ProjBillItem(i_billno in varchar2,i_equipno in varchar2,i_outbillno in varchar2,
     i_otherindex in varchar2,i_price in number,i_amntmoney in number,i_remarks in varchar2)
     is
begin
   insert into ProjBillItem (BillNo,EquipNo,OutBillNo,OtherIndex,Price,AmntMoney,Remarks)
     values (i_billno,i_equipno,i_outbillno,i_otherindex,i_price,i_amntmoney,i_remarks);
   commit;
end;
/
--------------
-- 审核完工清单
create or Replace Procedure ess.Upd_ProjBill(i_billno in varchar2,i_stationid in varchar2,i_hmanager in varchar2,
         i_hfinances in varchar2,i_handle in varchar2,i_verfyflg in varchar2,i_verfydate in varchar2,
         i_verify in varchar2) is

cursor c1(bill_id varchar2) is	
       select EquipNo from ProjBillItem where (BillNo=bill_id);
item_rec c1%rowtype;
c_date varchar2(8);
begin
   c_date := i_verfydate;
   if rtrim(i_verfydate) = '' then
     c_date := to_char(sysdate,'YYYYMMDD');
   end if;
   Update ProjBill set HManager=i_hmanager,HFinances=i_hfinances,Handle=i_handle,
       VerfyFlg=i_verfyflg,VerfyDate=c_date,Verify=i_verify
   where BillNo=i_billno;

   open c1(i_billno);
   loop
     fetch c1 into item_rec;
     exit when c1%notfound;
     Upd_Equipment_List(item_rec.equipno,i_stationid,'03',c_date);  -- 在网
     Inc_Equipment_Hstry(item_rec.equipno,c_date,'03','04',i_billno);  -- 变动记录,安装
   end loop;
   close c1;
   commit;
end;
/
--------------
--**********--
--------------

--------------
-- 新增设备调拨单
create or Replace Procedure ess.New_Allot(i_billno in varchar2,i_infodeptno in varchar2,
      i_prestationid in varchar2,i_plnstationid in varchar2,i_fixdate in varchar2,
      i_reason in varchar2,i_headmangr in varchar2,i_incharge in varchar2,
      i_verfyflg in varchar2,i_verfydate in varchar2) is
begin
   insert into Allot(BillNo,InfoDeptNo,PreStationId,PlnStationId,FixDate,
      Reason,HeadMangr,InCharge,VerfyFlg,VerfyDate) 
   values (i_billno,i_infodeptno,i_prestationid,i_plnstationid,i_fixdate,
      i_reason,i_headmangr,i_incharge,i_verfyflg,i_verfydate);
   commit;
end;
/
--------------
-- 新增设备调拨单项目
create or Replace Procedure ess.New_AllotItem(i_billNo in varchar2,i_equipno in varchar2,
         i_equipname in varchar2,i_equipspec in varchar2,i_amount in number,
         i_remarks in varchar2,i_plnstationid in varchar2) is
begin
   insert into AllotItem (BillNo,EquipNo,EquipName,EquipSpec,Amount,Remarks)
      values (i_billNo,i_equipno,i_equipname,i_equipspec,i_amount,i_remarks);
   commit;
end;
/
--------------
-- 审核调拨单
create or Replace Procedure ess.Upd_Allot(i_billno in varchar2,i_plnstationid in varchar2,
         i_headmangr in varchar2,i_incharge in varchar2,i_verfyflg in varchar2,
         i_verfydate in varchar2,i_verify in varchar2) is

cursor c1(bill_id varchar2) is	
       select EquipNo from AllotItem where (BillNo=bill_id);
item_rec c1%rowtype;
c_date varchar2(8);

begin
   c_date := i_verfydate;
   if rtrim(i_verfydate) = '' then
     c_date := to_char(sysdate,'YYYYMMDD');
   end if;
   Update Allot set HeadMangr=i_headmangr,InCharge=i_incharge,
       VerfyFlg=i_verfyflg,VerfyDate=c_date,Verify=i_verify
   where BillNo=i_billno;

   open c1(i_billno);
   loop
     fetch c1 into item_rec;
     exit when c1%notfound;
     if (rtrim(item_rec.equipno) <> '') or (rtrim(item_rec.equipno) is not null) then
        Upd_Equipment_List(item_rec.equipno,i_plnstationid,'03',c_date);  -- 在网
        Inc_Equipment_Hstry(item_rec.equipno,c_date,'03','06',i_billno);  -- 变动记录,调拨
     end if;
   end loop;
   commit;
   close c1;
end;
/
--------------
--**********--
--------------

--------------
-- 新增设备变更登记表
create or Replace Procedure ess.New_EquipChng(i_billno in varchar2,i_companyid in varchar2,i_stationid in varchar2,
      i_workdate in varchar2,i_equipno in varchar2,i_address in varchar2,i_chngdate in varchar2,
      i_producer in varchar2,i_reason in varchar2,i_preequipno in varchar2,i_dealtype in varchar2,
      i_billcode in varchar2,i_remark in varchar2,i_incharge in varchar2,i_dealwith in varchar2,
      i_manager in varchar2,i_appendix in varchar2,i_target in varchar2,i_verfyflg in varchar2,
      i_verfydate in varchar2) is
begin
   insert into EquipChng (BillNo,CompanyId,StationId,WorkDate,EquipNo,
      Address,ChngDate,Producer,Reason,PreEquipNo,DealType,BillCode,
      Remark,InCharge,Dealwith,Manager,Appendix,Target,VerfyFlg,VerfyDate)
   values
     (i_billno,i_companyid,i_stationid,i_workdate,i_equipno,i_address,i_chngdate,
      i_producer,i_reason,i_preequipno,i_dealtype,i_billcode,i_remark,i_incharge,
      i_dealwith,i_manager,i_appendix,i_target,i_verfyflg,i_verfydate);
   commit;
end;
/
--------------
-- 设备变更审核

create or Replace Procedure ess.Upd_EquipChng(i_billno in varchar2,i_equipno in varchar2,i_stationid in varchar2,
      i_manager in varchar2,i_verfyflg in varchar2,i_verfydate in varchar2,i_verify in varchar2)
    is
c_date varchar2(8);
begin
   c_date := i_verfydate;
   if rtrim(i_verfydate) = '' then
     c_date := to_char(sysdate,'YYYYMMDD');
   end if; 
   Update EquipChng set Manager=i_manager,VerfyFlg=i_verfyflg,
     VerfyDate=c_date,Verify=i_verify Where BillNo=i_billno;

   Upd_Equipment_List(i_equipno,i_stationid,'03',c_date);  -- 在网
   Inc_Equipment_Hstry(i_equipno,c_date,'05','06',i_billno);  -- 变动记录,变更

   commit;
end;
/
--------------
--**********--
--------------

--------------
-- 新增设备撤消单
create or Replace Procedure ess.New_Repeal(i_billno in varchar2,i_infodeptno in varchar2,i_stationid in varchar2,
         i_dealdate in varchar2,i_reason in varchar2,i_incharge in varchar2,
         i_headmang in varchar2,i_verfyflg in varchar2,i_verfydate in varchar2)
         is
begin
   insert into Repeal(BillNo,InfoDeptNo,StationId,DealDate,Reason,Incharge,HeadMang,
          VerfyFlg,VerfyDate)
   values (i_billno,i_infodeptno,i_stationid,i_dealdate,i_reason,i_incharge,i_headmang,
          i_verfyflg,i_verfydate);
   commit;
end;
/
--------------
-- 新增设备撤消项目
create or Replace Procedure ess.New_RepealItem(i_billno in varchar2,i_equipno in varchar2,
      i_equipname in varchar2,i_equipspec in varchar2,i_amount in number,
      i_remarks in varchar2) is
begin
   insert into RepealItem (BillNo,EquipNo,EquipName,EquipSpec,Amount,Remarks)
     values (i_billno,i_equipno,i_equipname,i_equipspec,i_amount,i_remarks);
   commit;
end New_RepealItem;
/
--------------
-- 审核撤消单
create or Replace Procedure ess.Upd_Repeal(i_billno in varchar2,i_equipno in varchar2,i_stationid in varchar2,
      i_headmang in varchar2,i_verfyflg in varchar2,i_verfydate in varchar2,i_verify in varchar2) is
cursor c1(bill_id varchar2) is	
       select EquipNo from RepealItem where (BillNo=bill_id);
item_rec c1%rowtype;
c_date varchar2(8);
begin
   c_date := i_verfydate;
   if i_verfydate = '' then
     c_date := to_char(sysdate,'YYYYMMDD');
   end if;
   Update Repeal set HeadMang=i_headmang,VerfyFlg=i_verfyflg,VerfyDate=c_date,
       Verify=i_verify Where BillNo=i_billno;

   open c1(i_billno);
   loop
     fetch c1 into item_rec;
     exit when c1%notfound;
     if (rtrim(item_rec.equipno) <> '') or (rtrim(item_rec.equipno) is not null)then
        Upd_Equipment_List(item_rec.equipno,i_stationid,'03',c_date);  -- 在网
        Inc_Equipment_Hstry(item_rec.equipno,c_date,'03','07',i_billno);  -- 变动记录,撤消
     end if;
   end loop;
   commit;
   close c1;
end;
/
--------------
--**********--
--------------

--------------
-- 新增报损单
create or Replace Procedure ess.New_Scrap(i_billno in varchar2,i_infodeptno in varchar2,i_companyid in varchar2,
          i_repdate in varchar2,i_equipno in varchar2,i_equipvalue in number,i_depreciation in number,
          i_netvalue in number,i_producer in varchar2,i_usedyear in number,i_outdate in varchar2,
          i_estiValue in number,i_describe in varchar2,i_handle in varchar2,i_smanager in varchar2,
          i_sgrlmang in varchar2,i_dealview in varchar2,i_hmanager in varchar2,i_manmang in varchar2,
          i_finances in varchar2,i_generalman in varchar2,i_remarks in varchar2,i_verfyflg in varchar2,
          i_verfydate in varchar2) is
begin
   insert into scrap (BillNo,InfoDeptNo,CompanyId,RepDate,EquipNo,
          EquipValue,Depreciation,NetValue,Producer,UsedYear,OutDate,
          EstiValue,Describe,Handle,SManager,SgrlMang,DealView,HManager,
          ManMang,Finances,GeneralMan,Remarks,VerfyFlg,VerfyDate)
   values (i_billno,i_infodeptno,i_companyid,i_repdate,i_equipno,
          i_equipvalue,i_depreciation,i_netvalue,i_producer,i_usedyear,i_outdate,
          i_estiValue,i_describe,i_handle,i_smanager,i_sgrlmang,i_dealview,i_hmanager,
          i_manmang,i_finances,i_generalman,i_remarks,i_verfyflg,i_verfydate);
   commit;
end;
/
--------------
-- 审核报损单
create or Replace Procedure ess.Upd_Scrap(i_billno in varchar2,i_equipno in varchar2,i_hmanager in varchar2,
         i_manmang in varchar2,i_finances in varchar2,i_generalman in varchar2,
         i_verfyflg in varchar2,i_verfydate in varchar2,i_verify in varchar2) is
c_date varchar2(8);
begin
   c_date := i_verfydate;
   if i_verfydate = '' then
     c_date := to_char(sysdate,'YYYYMMDD');
   end if;
   Update Scrap set HManager=i_hmanager,ManMang=i_manmang,Finances=i_finances,
      GeneralMan=i_generalman,VerfyFlg=i_verfyflg,VerfyDate=i_verfydate,Verify=i_verify
   Where BillNo=i_billno;

   Inc_Equipment_Scrap(i_equipno);  -- 记录转入“报损设备表”
   Del_Equipment_List(i_equipno);  -- 报损删除
   Inc_Equipment_Hstry(i_equipno,c_date,'05','11',i_billno);  -- 变动记录,报损
  
   commit;
end;
/
--------------
-- 新增设备报修单(分公司填写)
create or Replace Procedure ess.New_Maintain(i_billno in varchar2,i_companyid in varchar2,i_reporter in varchar2,
      i_repdate in varchar2,i_equipno in varchar2,i_equipname in varchar2,i_equipspec in varchar2,
      i_freqseg in varchar2,i_fo in varchar2,i_sn in varchar2,i_usedate in varchar2,
      i_baddate in varchar2,i_badaddr in varchar2,i_describe in varchar2) is
begin
   insert into Maintain(BillNo,CompanyId,Reporter,RepDate,EquipNo,
      EquipName,EquipSpec,FreqSeg,Fo,Sn,UseDate,BadDate,BadAddr,Describe)
   values (i_billno,i_companyid,i_reporter,i_repdate,i_equipno,
      i_equipname,i_equipspec,i_freqseg,i_fo,i_sn,i_usedate,i_baddate,i_badaddr,i_describe);
   commit;
end;
/
--------------
-- 填写设备报修单(维修部门填写)
create or Replace procedure ess.Upd_Maintain(i_billno in varchar2,i_reparedate in varchar2,i_prechecker in varchar2,
          i_preresult in varchar2,i_result in varchar2,i_repareman in varchar2,i_recommend in varchar2,
          i_amtmoney in number,i_sincharge in varchar2,i_hincharge in varchar2,i_filldate in varchar2,
          i_seriesno in varchar2,i_doposit in varchar2,i_status in varchar2,i_remarks in varchar2)
        is
r_date varchar2(8);
f_date varchar2(8);
begin
   r_date := i_reparedate;
   f_date := i_filldate;
   if rtrim(i_reparedate)='' then
      r_date := to_char(sysdate,'YYYYMMDD');
   end if;
   if rtrim(i_filldate)='' then
      f_date := to_char(sysdate,'YYYYMMDD');
   end if;
   update MainTain set RepareDate=r_date,PreChecker=i_prechecker, PreResult=i_preresult,
          Result=i_result,RepareMan=i_repareman,Recommend=i_recommend,AmtMoney=i_amtmoney,
          SInCharge=i_sincharge,HInCharge=i_hincharge,FillDate=f_date,SeriesNo=i_seriesno,
          Deposit=i_doposit,Status=i_status,Remarks=i_remarks
   where Billno=i_billno;
   commit;
end;
/
-------------
-- 填写设备报修单(厂家填写)
create or Replace procedure ess.Upd_Maintain2(i_billno in varchar2,i_recdate in varchar2,
       i_content in varchar2,i_fixtarg in varchar2) is
begin

-- 前台必须保证i_recdate不为空 

   Update Maintain set RecDate=i_recdate,Content=i_content,
      FixTarg=i_fixtarg,FFdate=to_char(sysdate,'YYYYMMDD')
      where BillNo=i_billno;
   commit;
end;
/
-------------
-- 作废单据
-- 参数：table_name - 当前单据表名，field_name - 单据编号列名，
--       billno - 需要作废的单据编号，operator - 操作员Login名

create or Replace Procedure ess.Cancel_Bill(table_name in varchar2,field_name in varchar2,
       i_billno in varchar2,operator in varchar2) is
  table_cursor integer;
  sqlstr varchar2(100);
  ignore integer;

  cursor c1(bill_no varchar2) is
    select EquipId,EquipName,EquipSpec,Unit,Amount
      from InbillItem where (BillNo=bill_no);
  in_rec c1%rowtype;

  cursor c2(bill_no varchar2) is
    select EquipNo,EquipName,EquipSpec,Unit,Amount
      from OutbillItem where (BillNo=bill_no);
  out_rec c2%rowtype;

  cursor get_last_change(equip_no varchar2) is
    select Id,ChngDate,Status,ChngType,BillNo
      from EquipHstry where (id=equip_no);
  last_rec get_last_change%rowtype;


begin
  sqlstr := 'Update '||table_name||' Set CancelFlag='||'''1'','||'CancelDate='''||
      to_char(sysdate,'YYYYMMDD')||''','||'CancelName='''||operator||''''||
      ' Where '||field_name||'='''||i_billno||'''';
  table_cursor:=dbms_sql.open_cursor;
  dbms_sql.parse(table_cursor,sqlstr,dbms_sql.v7);
  ignore := dbms_sql.execute(table_cursor);
  dbms_sql.close_cursor(table_cursor);

  if upper(table_name)='INBILL' then  -- 入库单 (减库存,删清单)
     open c1(i_billno);
     loop
       fetch c1 into in_rec;
       exit when c1%notfound;
       Inc_Reserve(in_rec.EquipName,in_rec.EquipSpec,in_rec.Unit,in_rec.Amount*(-1));
       delete from Equipment where billno=i_billno and equipname=in_rec.EquipName
          and equipspec=in_rec.EquipSpec;
       delete from equiphstry where billno=i_billno;  -- 减设备历史清单
     end loop;
     close c1;
  elsif upper(table_name)='OUTBILL' then  -- 出库单 (加库存)
     open c2(i_billno);
     loop
       fetch c2 into out_rec;
       exit when c2%notfound;
       Inc_Reserve(out_rec.EquipName,out_rec.EquipSpec,out_rec.Unit,out_rec.Amount);

       open get_last_change(out_rec.EquipName);
       fetch get_last_change into last_rec;     
       if (last_rec.chngtype <> '') or (last_rec.chngtype is not null) then
          Upd_Equipment_List(out_rec.EquipNo,'',last_rec.ChngType,last_rec.ChngDate); -- 将状态'出库'去掉
       else
          Upd_Equipment_List(out_rec.EquipNo,'','01',last_rec.ChngDate);
       end if;
       close get_last_change;

     end loop;
     close c2;
  end if;
  commit;
end;
/

-- *** OVER *** ---

alter Function ess.Fix_Str compile;
alter Function ess.get_NewBill_No compile;
alter Function ess.Chk_Dupl_No compile;
alter Procedure ess.Cancel_Bill compile;
----------------
alter Procedure ess.Inc_Reserve compile;
alter Procedure ess.Inc_Equipment_List compile;
alter Procedure ess.Upd_Equipment_List compile;
alter Procedure ess.Inc_Equipment_Hstry compile;
alter Procedure ess.Inc_Equipment_Scrap compile;
alter Procedure ess.Del_Equipment_List compile;
----------------
alter function  ess.is_main compile;
alter Procedure ess.New_InBill compile;
alter Procedure ess.New_InBillItem compile;
alter Procedure ess.New_OutBill compile;
alter Procedure ess.New_OutBillItem compile;
alter Procedure ess.Upd_Apply compile;
alter Procedure ess.Upd_ProjBill compile;
alter Procedure ess.Upd_Allot compile;
alter Procedure ess.Upd_EquipChng compile;
alter Procedure ess.Upd_Repeal compile;
alter Procedure ess.Upd_Scrap compile;
alter procedure ess.Upd_Maintain compile;
----------------
alter Procedure ess.New_Apply compile;
alter Procedure ess.New_ApplyItem compile;
alter Procedure ess.New_StuffList compile;
alter Procedure ess.New_LowVleList compile;
alter Procedure ess.New_ProjBill compile;
alter Procedure ess.New_ProjBillItem compile;
alter Procedure ess.New_Allot compile;
alter Procedure ess.New_AllotItem compile;
alter Procedure ess.New_EquipChng compile;
alter Procedure ess.New_Repeal compile;
alter Procedure ess.New_RepealItem compile;
alter Procedure ess.New_Scrap compile;
alter Procedure ess.New_Maintain compile;
--------------
alter procedure ess.Upd_Maintain2 compile;
alter procedure ess.Cancel_Bill compile;

--------------------
spool off
