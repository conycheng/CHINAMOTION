-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
/*
** 无线设备和基站管理系统 . 表 Trigger
*/
-- 给新入库的设备编号后,在"历史变动记录表中添加记录"
-- 因为在填入库单时没有编号

Create or Replace Trigger ess.af_Encode
  after Update of id ON ess.Equipment 
  Referencing New as new_row
  for each row
begin
  if :new_row.id is not null then
    insert into EquipHstry (Id,ChngDate,Status,ChngType,BillNo)
      values (:new_row.id,:new_row.ChangeDate,:new_row.Status,'01',:new_row.BillNo);  -- 新入库
  end if;
end;
/
alter Trigger ess.af_Encode compile;
alter Trigger ess.af_Encode enable;

/*  for test

insert into Equipment(EquipSeq,Id,EquipCode,EquipFreq,StationId,
   InDate,BillNo,Status,ChangeDate,Flag) values
(1,'','01002','280.157','1012','19981011','00000008','01','19981011','0');


insert into equipment (EquipSeq,EquipName,EquipSpec,EquipFreq,Unit,
    Price,InDate,BillNo) values 
   (1,'11','222','280','台',12345.67,'19980808','00008888');

insert into equipment (EquipSeq,EquipName,EquipSpec,EquipFreq,Unit,
    Price,InDate,BillNo) values 
   (4,'11','222','188','台',555.55,'19980922','00000011');

insert into equipment (EquipSeq,EquipName,EquipSpec,EquipFreq,Unit,
    Price,InDate,BillNo) values 
   (2,'22','111','150','台',145.67,'19980810','00008889');

insert into equipment (EquipSeq,id,EquipName,EquipSpec,EquipFreq,Unit,
    Price,InDate,BillNo) values 
   (3,'00000005','22','111','150','台',145.67,'19980810','00008889');

*/
