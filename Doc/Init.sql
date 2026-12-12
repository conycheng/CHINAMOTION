-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
/*
*
*  Initial Base data
*
*/

/*
**  公司
*/
insert into Company (id,name) values ('001','总公司');

-------------------------------------------------------
/*
** 设备状态
*/
insert into EquipStatus values ('01','库存');
insert into EquipStatus values ('02','维修');
insert into EquipStatus values ('03','在网');
insert into EquipStatus values ('04','出库');
insert into EquipStatus values ('05','报废');
/*
库存
insert into EquipStatus values ('01','新入库');
insert into EquipStatus values ('02','维修好');
insert into EquipStatus values ('03','退库');
待修
insert into EquipStatus values ('10','工程部待修');
insert into EquipStatus values ('11','厂家待修');
在网
insert into EquipStatus values ('20','新安装');
insert into EquipStatus values ('21','替换');
insert into EquipStatus values ('22','调拨');
报废
insert into EquipStatus values ('40','报废');
*/

------------------------------------------------------
/*
** 入库类别
*/
insert into Inclass values ('1','设备新进');
insert into Inclass values ('2','分公司退库');
insert into Inclass values ('3','维修好退库');
insert into Inclass values ('4','坏设备退库');
------------------------------------------------------
/*
** 出库类别
*/
insert into Outclass values ('1','安装');
insert into Outclass values ('2','维修');
insert into Outclass values ('3','报废');
-- insert into Outclass values ('4','借用');
------------------------------------------------------
/*
** 状态变动类别
*/
/*
insert into Chngclass values ('01','入库');  -- 入库单(包含退库单)
insert into Chngclass values ('02','安装');  -- 完工清单(出库单)
insert into Chngclass values ('03','调拨');  -- 物资调拨单
insert into Chngclass values ('04','变更');  -- 变更登记表
insert into Chngclass values ('05','维修');  -- 设备维修单
insert into Chngclass values ('06','报废');  -- 报损申请表
*/
insert into Chngclass values ('01','新入库');
insert into Chngclass values ('02','维修好入库');
insert into Chngclass values ('03','退库');
insert into Chngclass values ('04','安装');
insert into Chngclass values ('05','变更');
insert into Chngclass values ('06','调拨');
insert into Chngclass values ('07','撤消');
insert into Chngclass values ('08','借用');
insert into Chngclass values ('09','工程部待修');
insert into Chngclass values ('10','厂家待修');
insert into Chngclass values ('11','报废');

commit;

-------------------------------------------------------
/*
** 设备故障现象
*/
insert into TrouScene values ('01','MODEM 失锁');
insert into TrouScene values ('02','RSL < -90db');
insert into TrouScene values ('03','Eb/N0 < 10db');
insert into TrouScene values ('11','输出口坏');
insert into TrouScene values ('12','输入口坏');
insert into TrouScene values ('20','无法匹配');
insert into TrouScene values ('21','反射功率大');
insert into TrouScene values ('30','无输出');
insert into TrouScene values ('31','输出电压不正常');
-------------------------------------------------------------
/*
** 设备故障部位
*/
/*
insert into TrouPart values ('01','功放');
insert into TrouPart values ('02','激励');
insert into TrouPart values ('03','电源');
insert into TrouPart values ('04','SCM');
insert into TrouPart values ('05','NAC');
insert into TrouPart values ('06','NIU');
insert into TrouPart values ('07','参考源');
insert into TrouPart values ('08','主板');
insert into TrouPart values ('09','PSLIB');
insert into TrouPart values ('10','射频槽');
insert into TrouPart values ('11','主机');
insert into TrouPart values ('12','DBS');
insert into TrouPart values ('13','数据输出口');
insert into TrouPart values ('14','监控口');
insert into TrouPart values ('15','AGC');
insert into TrouPart values ('16','混频电路');
insert into TrouPart values ('17','滤波电路');
insert into TrouPart values ('18','解码器');
insert into TrouPart values ('19','其他电路');
*/
-------------------------------------------------------------
/*
** 设备维修部位
*/
/*
insert into FixPart values ('01','电源');
insert into FixPart values ('02','功率放大模块');
insert into FixPart values ('03','功放其他部分电路');
insert into FixPart values ('04','信号输入电平调整电路');
insert into FixPart values ('05','锁相环');
insert into FixPart values ('06','VCO');
insert into FixPart values ('07','中放电路');
insert into FixPart values ('08','滤波电路');
*/
-------------------------------------------------------------
/*
** 设备(部件)存放地点
*/
insert into WareHouse values ('1','分公司');
insert into WareHouse values ('2','维修仓库');
insert into WareHouse values ('3','厂家');
insert into WareHouse values ('4','裕华仓库');
insert into WareHouse values ('5','发射机上');
-------------------------------------------------------------
/*
** 设备变更处理方式
*/
insert into DealType values ('01','退库');
insert into DealType values ('02','维修');
insert into DealType values ('03','报损');
-------------------------------------------------------------
/*
** 维修结果类别
*/
insert into RepResult values ('001','额定功率(W)');
insert into RepResult values ('002','正频偏KHZ');
insert into RepResult values ('003','负频偏KHZ');
insert into RepResult values ('004','中心频率偏差');
insert into RepResult values ('005','邻道抑制');
-------------------------------------------------------------
/*
** (更换)部件/模块
*/
/*
insert into Module values ('01','主机');
insert into Module values ('02','功放');
insert into Module values ('03','激励');
insert into Module values ('04','电源');
insert into Module values ('05','参考源');
insert into Module values ('06','ACB');
insert into Module values ('07','中放');
insert into Module values ('08','VCO');
insert into Module values ('09','锁相环');
insert into Module values ('10','PSLIB');
insert into Module values ('11','合成器板');
insert into Module values ('12','HSO');
insert into Module values ('13','HSO电源板');
insert into Module values ('14','NAC');
insert into Module values ('15','LIB板');
insert into Module values ('16','NIU');
insert into Module values ('17','激励/SCM');
insert into Module values ('18','GPS接收机');
insert into Module values ('19','GPS接收天线');
*/
commit;
