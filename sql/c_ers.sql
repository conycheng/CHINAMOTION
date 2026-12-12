-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
/* ***************************************************
 *  设备维修 table  ERS
 *  CREATE BY KEVIN   99.02.02
 *  LAST MODIFY : kevin 99.5.21
 *                                                    */

CREATE TABLE ers_repair
 (work_no            varchar2(10)     not null,  //pk 工单号
  repair_type        varchar2(1)      not null,  //维修类型 M-gsm,P-bp,T-trunk O-others
  repair_style1       varchar2(1)      not null,  //方式 1-初次维修2--外部返修
  repair_style2      varchar2(1)       not null,  //1--正常维修，2-送修 3-上门维修
                                                  
  repair_status      varchar2(1)      not null,  //状态 R-repairing W-wait pay C-receipt
  serial_no          varchar2(30)     not null,  //机身码
  repair_ensure      varchar2(1)      not null,  //保修申明1-摩保2-润保3-不保
  model_code         varchar2(25)             ,  //机型
  repair_num         number(3)                ,  //维修次数
  repair_flag        varchar2(1)              ,  //维修保险标识
  safety_date        date                     ,  //维修保险有效期
  cust_name          varchar2(30)             ,  //客户姓名
  repair_class       varchar2(1)              ,  // 1-带机入台2-本台维修3-外台维修
  stn_id             varchar2(8)              ,
  page_no            varchar2(8)              ,
  lid_gsm_no             varchar2(15)             ,  //手机号，用户机号
  imei               varchar2(15)             ,  //gsm imei no
  fault_code1        varchar2(4)              ,  //故障码
  fault_code2        varchar2(4)              ,
  fault_descript     varchar2(100)             ,
  repair_code1	     varchar2(4)              ,   //维修码
  repair_code2       varchar2(4)              ,
  repair_descrit     varchar2(100)             ,
  repair_remain      varchar2(1)              ,  //1-及时维修2-留修
  remain_code1       varchar2(4)              ,  //留修方法
  remain_code2       varchar2(4),
  repair_again       varchar2(1)              ,  //2-正常 3-内部返修
  repair_site        varchar2(4)              ,  //
  orig_site          varchar2(4)              ,  //送修点
  out_site           varchar2(60)             ,  //上门维修点
  receipt_date       date                     ,  //接单日期
  repair_date        date                     ,
  return_date        date                     ,  //交还日期
  out_flag           varchar2(1)              ,  //I-没交 O--已交
  repair_check       varchar2(1)              ,  //品检  1--合格 2--不合格
  repair_result      varchar2(2)              ,  //不合格原因
  receipt_opr        varchar2(8)              ,
  repair_opr         varchar2(8)              ,
  remain_opr         varchar2(8)              ,
  memo               varchar2(60)
);
ALTER TABLE ers_repair
        ADD (CONSTRAINT ers_repair_pk
                PRIMARY KEY (work_no) USING INDEX TABLESPACE indexes2
                      STORAGE (INITIAL 11016K NEXT 1378K
                         MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0));
CREATE INDEX idx_ers_repair_date ON ers_repair(repair_date) TABLESPACE indexes2
      STORAGE (INITIAL 1000K  NEXT 100K
               MINEXTENTS 1   MAXEXTENTS 121 PCTINCREASE 0);
CREATE INDEX idx_ers_repair_class ON ers_repair(repair_class) TABLESPACE indexes2
      STORAGE (INITIAL 1000K  NEXT 100K
               MINEXTENTS 1   MAXEXTENTS 121 PCTINCREASE 0);
CREATE INDEX idx_ers_repair_flag ON ers_repair(repair_flag) TABLESPACE indexes2
      STORAGE (INITIAL 1000K  NEXT 100K
               MINEXTENTS 1   MAXEXTENTS 121 PCTINCREASE 0);
CREATE INDEX idx_ers_repair_ensure ON ers_repair(repair_ensure) TABLESPACE indexes2
      STORAGE (INITIAL 1000K  NEXT 100K
               MINEXTENTS 1   MAXEXTENTS 121 PCTINCREASE 0);
CREATE INDEX idx_ers_repair_style1 ON ers_repair(repair_style1) TABLESPACE indexes2
      STORAGE (INITIAL 1000K  NEXT 100K
               MINEXTENTS 1   MAXEXTENTS 121 PCTINCREASE 0);
CREATE INDEX idx_ers_repair_type ON ers_repair(repair_type) TABLESPACE indexes2
      STORAGE (INITIAL 1000K  NEXT 100K
               MINEXTENTS 1   MAXEXTENTS 121 PCTINCREASE 0);
CREATE INDEX idx_ers_repair_again ON ers_repair(repair_again) TABLESPACE indexes2
      STORAGE (INITIAL 1000K  NEXT 100K
               MINEXTENTS 1   MAXEXTENTS 121 PCTINCREASE 0);
CREATE INDEX idx_ers_repair_result ON ers_repair(repair_result) TABLESPACE indexes2
      STORAGE (INITIAL 1000K  NEXT 100K
               MINEXTENTS 1   MAXEXTENTS 121 PCTINCREASE 0);
               
CREATE INDEX idx_ers_stinpage ON ers_repair(stn_id,page_no) TABLESPACE indexes2
      STORAGE (INITIAL 1000K  NEXT 100K
               MINEXTENTS 1   MAXEXTENTS 121 PCTINCREASE 0);
CREATE INDEX idx_ers_lidgsmno ON ers_repair(lid_gsm_no) TABLESPACE indexes2
      STORAGE (INITIAL 1000K  NEXT 100K
               MINEXTENTS 1   MAXEXTENTS 121 PCTINCREASE 0);
CREATE INDEX idx_ers_serialno ON ers_repair(serial_no) TABLESPACE indexes2
      STORAGE (INITIAL 1000K  NEXT 100K
               MINEXTENTS 1   MAXEXTENTS 121 PCTINCREASE 0);
CREATE INDEX idx_ers_imei ON ers_repair(imei) TABLESPACE indexes2
     STORAGE (INITIAL 1000K  NEXT 100K
               MINEXTENTS 1   MAXEXTENTS 121 PCTINCREASE 0);
                                        
CREATE TABLE ers_receipt
(work_no         varchar2(10)        not null,
 pay_type        varchar2(1)         not null, //C-现金 Q-支票
 amount          number(7,2)         not null, 
 pay_no          varchar2(20)                ,  //支票号
 flag            varchar2(1)                 ,  //C-成功，V-作废,W-待收费
 tran_date       date          ,
 repair_site     varchar2(4)   ,
 opr             varchar2(8),
 memo            varchar2(30)
);
ALTER TABLE ers_receipt
        ADD (CONSTRAINT ers_receipt_pk
                PRIMARY KEY (work_no) USING INDEX TABLESPACE indexes2
                      STORAGE (INITIAL 11016K NEXT 1378K
                         MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0));
CREATE INDEX idx_ers_receipt_tran_date ON ers_receipt(tran_date) TABLESPACE indexes2
      STORAGE (INITIAL 1000K  NEXT 100K
               MINEXTENTS 1   MAXEXTENTS 121 PCTINCREASE 0);
                         
CREATE TABLE ers_receipt_det
( work_no      varchar2(10)   not null,
  fee_type     varchar2(2)    not null,
  unit_fee     number(5,2)  ,
  unit         varchar2(4)  ,
  qty          number(3)    ,
  fee          number(7,2),
  disc_fee     number(7,2),
  disc_man     varchar2(8),
  inv_no       varchar2(15),
  inv_date     date,
  inv_opr      varchar2(8),
  memo         varchar2(30)
);
alter table ers_receipt_det 
  ADD (CONSTRAINT ers_receipt_det_fk 
           FOREIGN KEY (work_no) REFERENCES ers_receipt(work_no));
CREATE INDEX idx_ers_fee_type ON ers_receipt_det(fee_type) TABLESPACE indexes2
      STORAGE (INITIAL 1000K  NEXT 100K
               MINEXTENTS 1   MAXEXTENTS 121 PCTINCREASE 0);

// ******* sto
CREATE TABLE ers_element
(serial_no        varchar2(20)   not null,
 descript         varchar2(60)   not null,
 order_type       varchar2(2)    , //10--科技公司采购 11--自采购 20-积压 21-摩代管 ...
 type             varchar2(1)    not null,  //P-BP,M-mobile ...
 is_outside       varchar2(1) ,              //进口，国产等
 code1             varchar2(3)    ,           //IC,LCD ...(ers_ele_code)
 code2            varchar2(5),               //加八IC ...
 code3            varchar2(10) );             //15915的晶体
ALTER TABLE ers_element
        ADD (CONSTRAINT ers_element_pk
                PRIMARY KEY (serial_no,type) USING INDEX TABLESPACE indexes2
                      STORAGE (INITIAL 11016K NEXT 1378K
                         MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0));


CREATE TABLE ers_sto
(serial_no        varchar2(20)   not null, //-- 货物编号 pk
 repair_site      varchar2(4)    not null,
 qty              number(4),
 orig_qty         number(4),        //-- 结存
 orig_price       number(7,2),      //结存单价
 orig_date        date ); 

ALTER TABLE ers_sto
        ADD (CONSTRAINT ers_sto_pk
                PRIMARY KEY (serial_no,repair_site) USING INDEX TABLESPACE indexes2
                      STORAGE (INITIAL 11016K NEXT 1378K
                         MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0));
CREATE INDEX idx_ers_sto_site ON ers_sto(repair_site) TABLESPACE indexes2
      STORAGE (INITIAL 1000K  NEXT 100K
               MINEXTENTS 1   MAXEXTENTS 121 PCTINCREASE 0);

CREATE TABLE ers_sto_tran
(sto_tran_id        varchar2(10)    not null, //pk
 tran_type          varchar2(2)     not null, //1A-科技公司领入,1B-自采购入
 // 1C -营业点调入 1D-其他入库 2A-维修出库 2B-调出库 2C-销售出库
 serial_no          varchar2(20)    not null,
 work_no            varchar2(10),
 qty                number(3),
 unit_price         number(7,2),    //成本单价
 sale_price         number(7,2),    //售卖价或维修价
 repair_site        varchar2(4),
 orig_site        varchar2(4)   ,   //从何处入
 tran_date          date,
 opr                varchar2(8),
 memo              varchar2(60)
);
ALTER TABLE ers_sto_tran
        ADD (CONSTRAINT ers_sto_tran_pk
                PRIMARY KEY (sto_tran_id) USING INDEX TABLESPACE indexes2
                      STORAGE (INITIAL 11016K NEXT 1378K
                         MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0));
CREATE INDEX idx_ers_sto_tran_site ON ers_sto_tran(repair_site) TABLESPACE indexes2
      STORAGE (INITIAL 1000K  NEXT 100K
               MINEXTENTS 1   MAXEXTENTS 121 PCTINCREASE 0);
CREATE INDEX idx_ers_sto_tran_workno ON ers_sto_tran(work_no) TABLESPACE indexes2
      STORAGE (INITIAL 1000K  NEXT 100K
               MINEXTENTS 1   MAXEXTENTS 121 PCTINCREASE 0);
//************ paramer
CREATE TABLE ers_model              //机型
(model_code       varchar2(20)   not null,
 model_type       varchar2(1)    not null,  //M-GSM P-PAGER T-TRUNK O-OTHERS A-ALL
 descript         varchar2(40)           ,
 flag             varchar2(4)            );
ALTER TABLE ers_model
        ADD (CONSTRAINT ers_model_pk
                PRIMARY KEY (model_code,model_type) USING INDEX TABLESPACE indexes2
                      STORAGE (INITIAL 11016K NEXT 1378K
                         MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0));

CREATE TABLE ers_fault_code      //故障码
(code        varchar2(4)       not null ,//pk
 descript    varchar2(30)      not null ,
 type        varchar2(1) );     //M-GSM P-PAGER T-TRUNK O-OTHERS A-ALL
ALTER TABLE ers_fault_code
        ADD (CONSTRAINT ers_fault_code_pk
                PRIMARY KEY (code,type) USING INDEX TABLESPACE indexes2
                      STORAGE (INITIAL 10K NEXT 10K
                         MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0));

CREATE TABLE ers_repair_code       //维修码
(code        varchar2(4)       not null ,//pk
 descript    varchar2(30)      not null ,
 type        varchar2(1));
ALTER TABLE ers_repair_code
        ADD (CONSTRAINT ers_repair_code_pk
                PRIMARY KEY (code,type) USING INDEX TABLESPACE indexes2
                      STORAGE (INITIAL 10K NEXT 10K
                         MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0));

CREATE TABLE ers_result_code          //品检不合格原因
(code        varchar2(2)       not null ,//pk
 descript    varchar2(30)      not null);
ALTER TABLE ers_result_code
        ADD (CONSTRAINT ers_result_code_pk
                PRIMARY KEY (code) USING INDEX TABLESPACE indexes2
                      STORAGE (INITIAL 10K NEXT 10K
                         MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0));

CREATE TABLE ers_fee_price
(fee_type       varchar2(2)       not null,
 descript       varchar2(30)      not null,
 fee            number(7,2)
);
ALTER TABLE ers_fee_price
        ADD (CONSTRAINT ers_fee_price_pk
                PRIMARY KEY (fee_type) USING INDEX TABLESPACE indexes2
                      STORAGE (INITIAL 10K NEXT 10K
                         MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0));
CREATE TABLE ers_ele_code1
(code      varchar2(3)    not null,
 descript  varchar2(30)   not null
 );
ALTER TABLE ers_ele_code1
        ADD (CONSTRAINT ers_ele_code1_pk
                PRIMARY KEY (code) USING INDEX TABLESPACE indexes2
                      STORAGE (INITIAL 5K NEXT 5K
                         MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0));
CREATE TABLE ers_ele_code2
(code      varchar2(5)    not null,
 descript  varchar2(30)   not null,
 belong_code    varchar2(3)    
 );
ALTER TABLE ers_ele_code2
        ADD (CONSTRAINT ers_ele_code2_pk
                PRIMARY KEY (code) USING INDEX TABLESPACE indexes2
                      STORAGE (INITIAL 5K NEXT 5K
                         MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0));
CREATE TABLE ers_ele_code3
(code      varchar2(6)    not null,
 descript  varchar2(30)   not null,
 belong_code varchar2(3)
 );
ALTER TABLE ers_ele_code3
        ADD (CONSTRAINT ers_ele_code3_pk
                PRIMARY KEY (code) USING INDEX TABLESPACE indexes2
                      STORAGE (INITIAL 5K NEXT 5K
                         MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0));
                          
CREATE TABLE ers_data_dict
(type      varchar2(20)       not null,
 code      varchar2(10)       not null,
 descript  varchar2(60),
 flag      varchar2(4)   );
ALTER TABLE ers_data_dict
        ADD (CONSTRAINT ers_data_dict_pk
                PRIMARY KEY (type,code) USING INDEX TABLESPACE indexes2
                      STORAGE (INITIAL 10K NEXT 10K
                         MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0));

CREATE TABLE ers_module (
	mod_id varchar2(4),
	mod_name varchar2(40),
	user_priv varchar2(100),
	up_mod_id varchar2(4));                         
ALTER TABLE ers_module
        ADD (CONSTRAINT ers_module_pk
                PRIMARY KEY (mod_id) USING INDEX TABLESPACE indexes2
                      STORAGE (INITIAL 5K NEXT 5K
                         MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0));
create table ers_element_temp   //存选取的配件
(serial_no       varchar2(20),
 order_type      varchar2(2),
 type            varchar2(1),
 repair_site     varchar2(3)
 );                         
ALTER TABLE ers_element_temp
        ADD (CONSTRAINT ers_element_temp_pk
                PRIMARY KEY (serial_no,repair_site) USING INDEX TABLESPACE indexes2
                      STORAGE (INITIAL 5K NEXT 5K
                         MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0));
//******** sequence
CREATE SEQUENCE ers_sto_tran_id_seq
    START WITH 1
    MAXVALUE 9999999999
    INCREMENT BY 1
    NOCYCLE
    CACHE 3;
CREATE SEQUENCE ers_work_no_seq
    START WITH 1
    MAXVALUE 99999999
    INCREMENT BY 1
    NOCYCLE
    CACHE 3;    
    
//  ************* report table 
CREATE TABLE ers_site_repair
(repair_type          varchar2(1),       //bp mobile etc
 item                 varchar2(60) ,
 num                  number(4)    ,
 amount               decimal(7,2),
 rate                 decimal(5,2),
 repair_site          varchar2(4),
 report_date          varchar2(10),
 flag                 varchar2(2),
 type                 varchar2(1)       //A--业务统计表 B--数据统计表
 );    
ALTER TABLE ers_site_repair
        ADD (CONSTRAINT ers_site_repair_pk
                PRIMARY KEY (repair_type,item,repair_site,report_date,type) USING INDEX TABLESPACE indexes2
                      STORAGE (INITIAL 10K NEXT 10K
                         MINEXTENTS 1  MAXEXTENTS 121 PCTINCREASE 0));











  