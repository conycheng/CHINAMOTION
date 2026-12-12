-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
/******************************************************
*
*	数据业务管理系统Table  Descript
*	CREATE BY:	Robert	1998.08.05
*	MODIFY BY:	Kevin   1998.08.07
*	LAST MODIFY:	Walter  1999.11.09
*
*******************************************************/
/*			客户资料			*/
--DROP TABLE dms_cust CASCADE CONSTRAINTS;
CREATE TABLE dms_cust
(	cust_id			VARCHAR2(12)		NOT NULL,	--客户编号   PK(用SZ + sequence)
	user_name		VARCHAR2(60)		NOT NULL,	--用户名称
	user_ename		VARCHAR2(60)		NOT NULL,	--用户英文名
	user_account		VARCHAR2(16),				--用户帐号
	password		VARCHAR2(10)		NOT NULL,	--密码
	status			VARCHAR2(2)		NOT NULL,	--状态：A正常 S申停 L欠停 D删除 B黑户
	cust_type		VARCHAR2(1)		NOT NULL,	--单位(1)，个人(2)
	service_type		VARCHAR2(1)		NOT NULL,	--A类、B类
	debit_type		VARCHAR2(2)		NOT NULL,	--D包月客户 I计时段客户
	cert_no			VARCHAR2(30),				--身份证号
	cert_add		VARCHAR2(60),				--身份证地址
	tel_no			VARCHAR2(20),				--电话
	fax_no			VARCHAR2(15),				--传真
	career			VARCHAR2(10),				--职业(data_dict type='INTERNETJ')
	unit_class		VARCHAR2(3),           		   	--单位性质 (data_dict type='INTERNETU')         
	contact			VARCHAR2(60),				--联系人
	address			VARCHAR2(60),	        		--联系地址
	zipcode			VARCHAR2(6),				--邮编
	bank			VARCHAR2(3),				--开户银行
	bank_add		VARCHAR2(30),				--开户银行地址
	bank_account		VARCHAR2(25),				--银行帐号
	bank_name		VARCHAR2(30),	        		--开户名称
	dial_type		VARCHAR2(2),				--接入方式 1-电话拨号 2-ISDN拨号 3-ATM接入 4-DDN 5-ADSL 6-CABLEMODEM
	net_machine		VARCHAR2(20),				--入网机器
	buy_modem		VARCHAR2(1),				--购买modem M-购买 B-自备
	buy_software		VARCHAR2(1),				--购买联网软件 Y-需要 N-不需要
	online_help		VARCHAR2(1),				--上门安装 Y-需要 N-不需要
	modern_type		VARCHAR2(15),				--调制解调器型号
	modern_site		VARCHAR2(1),				--调制解调器位置 I-插卡 O-外置
	hight_speed		NUMBER(10,2),				--MODEM最高速率
	is_flag			VARCHAR2(1),				--标志 C-成功(暂无用)
	due_date		DATE,				        --月费有效期
	ext_day			NUMBER(3),				--停止服务宽限天数
	stop_date		DATE,					--停止服务日期
	cust_balance		NUMBER(10,2),				--
	tran_site		VARCHAR2(3),
	opr			VARCHAR2(8),
	open_date		DATE,					--开户时间
	join_date		DATE,					--开通时间
	memo			VARCHAR2(60)           
);
ALTER TABLE DMS_CUST
        ADD (CONSTRAINT dms_cust_pk
                PRIMARY KEY (cust_id) USING INDEX TABLESPACE indexes);

--DROP TABLE DMS_TMP_ACCOUNT CASCADE CONSTRAINTS;
CREATE TABLE dms_tmp_account
(	cust_id			VARCHAR2(12)		NOT NULL,	--客户编号;
	account1		VARCHAR2(16),				--
	account2		VARCHAR2(16),				--
	account3		VARCHAR2(16)				
);

/*			客户交易资料			*/
--DROP TABLE dms_tran CASCADE CONSTRAINTS;
CREATE TABLE dms_tran
(	dms_tran_id		VARCHAR2(10)		NOT NULL,		--交易序列号
	cust_id			VARCHAR2(12)		NOT NULL,		--客户编号
	tran_type		VARCHAR2(2)		NOT NULL,		--交易类型
	flag			VARCHAR2(1)		NOT NULL,		--标志 C有效 V无效 E未传输 T传输中
	descript		VARCHAR2(30)		NOT NULL,		--描述
	tran_site		VARCHAR2(3)		NOT NULL,		--交易点
	opr			VARCHAR2(8)		NOT NULL,		--
	tran_date		DATE			NOT NULL,		--
	dms_debit_id		VARCHAR2(10),					--refer to dms_debit_note
	dms_receipt_id		VARCHAR2(10)					--refer to dms_receipt
);
ALTER TABLE DMS_TRAN
        ADD (CONSTRAINT dms_tran_pk
                PRIMARY KEY (dms_tran_id) USING INDEX TABLESPACE indexes);

--DROP TABLE dms_tran_value CASCADE CONSTRAINTS;
CREATE TABLE dms_tran_value
(	dms_tran_id		VARCHAR2(10)		NOT NULL,		--FK, refer to dms_tran
	table_name		VARCHAR2(20)		NOT NULL,
	field_name		VARCHAR2(20)		NOT NULL,
	old_value		VARCHAR2(40),
	new_value		VARCHAR2(40)	
);
ALTER TABLE dms_tran_value
        ADD (CONSTRAINT dms_dms_tran_value_fk
                FOREIGN KEY (dms_tran_id) REFERENCES dms_tran);


--DROP TABLE dms_tran_type CASCADE CONSTRAINTS;
CREATE TABLE dms_tran_type
(	dms_tran_type		VARCHAR2(2)		NOT NULL,	--PK
	descript		VARCHAR2(30)		NOT NULL
);
ALTER TABLE DMS_TRAN_TYPE
        ADD (CONSTRAINT dms_tran_type_pk
                PRIMARY KEY (dms_tran_type) USING INDEX TABLESPACE indexes);
INSERT INTO dms_tran_type VALUES ('01', '开户');
INSERT INTO dms_tran_type VALUES ('11', '修改用户其他信息');
INSERT INTO dms_tran_type VALUES ('12', '修改密码');
INSERT INTO dms_tran_type VALUES ('13', '销户');
INSERT INTO dms_tran_type VALUES ('21', '收费');
INSERT INTO dms_tran_type VALUES ('14', '修改状态');
INSERT INTO dms_tran_type VALUES ('15', '重开');
Commit;

/*			客户费用资料			*/
--DROP TABLE dms_debit_note CASCADE CONSTRAINTS;
CREATE TABLE dms_debit_note
(	dms_debit_id		VARCHAR2(10)		NOT NULL,	--序列号 sequence
	cust_id			VARCHAR2(12)		NOT NULL,	--客户编号;
	debit_type		VARCHAR2(1)		NOT NULL,	--用D, I
	settle_flag		VARCHAR2(1)		NOT NULL,
	settle_date		DATE,
	amount			NUMBER(10,2),
	debit_date		DATE,
	opr			VARCHAR2(8),
	tran_site		VARCHAR2(3),
	tran_date		DATE,
	memo			VARCHAR2(40)
);
ALTER TABLE DMS_DEBIT_NOTE
        ADD (CONSTRAINT dms_debit_note_pk
                PRIMARY KEY (dms_debit_id) USING INDEX TABLESPACE indexes);

--DROP TABLE dms_debit_note_det CASCADE CONSTRAINTS;
CREATE TABLE dms_debit_note_det
(	dms_debit_id		VARCHAR2(10)		NOT NULL,	--FK refer dms_debit_note;
	fee_type		VARCHAR2(2)		NOT NULL,	--费用类型('01',开户费;'02',包月月费;'11',增值服务费)
	unit_fee		NUMBER(10,2),				--单价
	unit			VARCHAR2(4),				--单位
	qty			NUMBER(4),				--数量
	fee			NUMBER(10,2),				--金额
	disc_fee		NUMBER(10,2),				--折扣金额
	disc_man		VARCHAR2(8),				--折扣人
	memo			VARCHAR2(40)				--备注
);
ALTER TABLE dms_debit_note_det
        ADD (CONSTRAINT dms_debit_note_det_fk
                FOREIGN KEY (dms_debit_id) REFERENCES dms_debit_note);

--DROP TABLE dms_receipt CASCADE CONSTRAINTS;
CREATE TABLE dms_receipt
(	dms_receipt_id		VARCHAR2(10)		NOT NULL,	--交易号 sequence
	cust_id			VARCHAR2(12)		NOT NULL,	--客户编号
	pay_type		VARCHAR2(1)		NOT NULL,
	amount			NUMBER(10,2),				--金额
	pay_no			VARCHAR2(20),
	bank			VARCHAR2(3),
	bank_account		VARCHAR2(25),
	flag			VARCHAR2(1),
	tran_site		VARCHAR2(3),
	tran_date		DATE,
	opr			VARCHAR2(8),
	memo			VARCHAR2(40)
);
ALTER TABLE DMS_RECEIPT
        ADD (CONSTRAINT dms_receipt_pk
                PRIMARY KEY (dms_receipt_id) USING INDEX TABLESPACE indexes);

--DROP TABLE dms_receipt_det CASCADE CONSTRAINTS; 
CREATE TABLE dms_receipt_det
(	dms_receipt_id		VARCHAR2(10)		NOT NULL,	--FK, refer to dms_receipt;
	fee_type		14VARCHAR2(2)		NOT NULL,
	unit_fee		NUMBER(10,2),
	unit			VARCHAR2(4),
	qty			NUMBER(4),
	fee			NUMBER(10,2),
	disc_fee		NUMBER(10,2),
	inv_no			VARCHAR2(12),
	receipt_date		DATE,
	inv_opr			VARCHAR2(8),
	inv_date		DATE,
	memo			VARCHAR2(40)
);
ALTER TABLE dms_receipt_det
        ADD (CONSTRAINT dms_receipt_det_fk
                FOREIGN KEY (dms_receipt_id) REFERENCES dms_receipt);

--DROP TABLE dms_debit_receipt_rel CASCADE CONSTRAINTS;
CREATE TABLE dms_debit_receipt_rel
(	dms_debit_id		VARCHAR2(10)		NOT NULL,
	dms_receipt_id		VARCHAR2(10)		NOT NULL
);

--DROP TABLE dms_fee_price CASCADE CONSTRAINTS;
CREATE TABLE dms_fee_price
(	fee_type		VARCHAR2(2)		NOT NULL,	--费用类型;
	descript		VARCHAR2(40)		NOT NULL,	--描述
	price			NUMBER(10,2),				--单价
	memo			VARCHAR2(80)
);
ALTER TABLE DMS_FEE_PRICE
        ADD (CONSTRAINT dms_fee_price_pk
                PRIMARY KEY (fee_type) USING INDEX TABLESPACE indexes);
INSERT INTO dms_fee_price VALUES ('01', '开户费', 50, '' );
INSERT INTO dms_fee_price VALUES ('02', '包月月费', null, '用dms_month_price' );
INSERT INTO dms_fee_price VALUES ('11', '增值服务费', null, '' );
Commit;

--DROP TABLE dms_month_price CASCADE CONSTRAINTS;
CREATE TABLE dms_month_price
(	fee_type		VARCHAR2(2)		NOT NULL,	--费用类型;
	service_type		VARCHAR2(8),				--类型，如AB类用户
	price			NUMBER(10,2)				--单价
);
INSERT INTO dms_month_price VALUES ('02', 'A', 50 );
INSERT INTO dms_month_price VALUES ('02', 'B', 150 );
Commit;

/*			SP 用 TEMP table				*/
--DROP TABLE dms_tmp_cust CASCADE CONSTRAINTS;
CREATE TABLE dms_tmp_cust
(	cust_id			VARCHAR2(12)		NOT NULL,	--客户编号   PK(用SZ + sequence)
	user_name		VARCHAR2(60)		NOT NULL,	--用户名称
	user_ename		VARCHAR2(60)		NOT NULL,	--用户英文名
	user_account		VARCHAR2(16),				--用户帐号
	password		VARCHAR2(10)		NOT NULL,	--密码
	status			VARCHAR2(2)		NOT NULL,	--状态：A正常 S申停 L欠停 D删除 B黑户
	cust_type		VARCHAR2(1)		NOT NULL,	--单位(1)，个人(2)
	service_type		VARCHAR2(1)		NOT NULL,	--A类、B类
	debit_type		VARCHAR2(2)		NOT NULL,	--D包月客户 I计时段客户
	cert_no			VARCHAR2(30),				--身份证号
	cert_add		VARCHAR2(60),				--身份证地址
	tel_no			VARCHAR2(20),				--电话
	fax_no			VARCHAR2(15),				--传真
	career			VARCHAR2(10),				--职业(data_dict type='INTERNETJ')
	unit_class		VARCHAR2(3),           		   	--单位性质 (data_dict type='INTERNETU')         
	contact			VARCHAR2(60),				--联系人
	address			VARCHAR2(60),	        		--联系地址
	zipcode			VARCHAR2(6),				--邮编
	bank			VARCHAR2(3),				--开户银行
	bank_add		VARCHAR2(30),				--开户银行地址
	bank_account		VARCHAR2(25),				--银行帐号
	bank_name		VARCHAR2(30),	        		--开户名称
	dial_type		VARCHAR2(2),				--接入方式 1-电话拨号 2-ISDN拨号 3-ATM接入 4-DDN 5-ADSL 6-CABLEMODEM
	net_machine		VARCHAR2(20),				--入网机器
	buy_modem		VARCHAR2(1),				--购买modem M-购买 B-自备
	buy_software		VARCHAR2(1),				--购买联网软件 Y-需要 N-不需要
	online_help		VARCHAR2(1),				--上门安装 Y-需要 N-不需要
	modern_type		VARCHAR2(15),				--调制解调器型号
	modern_site		VARCHAR2(1),				--调制解调器位置 I-插卡 O-外置
	hight_speed		NUMBER(10,2),				--MODEM最高速率
	is_flag			VARCHAR2(1),				--标志 C-成功(暂无用)
	due_date		DATE,					--月费有效期
	ext_day			NUMBER(3),				--停止服务宽限天数
	stop_date		DATE,					--停止服务日期
	cust_balance		NUMBER(10,2),				--
	tran_site		VARCHAR2(3),
	opr			VARCHAR2(8),
	open_date		DATE,					--开户时间
	join_date		DATE,					--开通时间
	memo			VARCHAR2(60)           
);
ALTER TABLE DMS_TMP_CUST
        ADD (CONSTRAINT dms_tmp_cust_pk
                PRIMARY KEY (cust_id) USING INDEX TABLESPACE indexes);

--DROP TABLE dms_tmp_debit_note_det CASCADE CONSTRAINTS;
CREATE TABLE dms_tmp_debit_note_det
(	dms_debit_id		VARCHAR2(10)		NOT NULL,	--FK refer dms_debit_note;
	fee_type		VARCHAR2(2)		NOT NULL,	--
	unit_fee		NUMBER(10,2),				
	unit			VARCHAR2(4),				
	qty			NUMBER(4),
	fee			NUMBER(10,2),
	disc_fee		NUMBER(10,2),
	disc_man		VARCHAR2(8),
	memo			VARCHAR2(40)
);

--DROP TABLE dms_tmp_receipt CASCADE CONSTRAINTS;
CREATE TABLE dms_tmp_receipt
(	dms_receipt_id		VARCHAR2(10)		NOT NULL,	--交易号	sequence
	cust_id			VARCHAR2(12)		NOT NULL,	--客户编号;
	pay_type		VARCHAR2(1)		NOT NULL,
	amount			NUMBER(10,2),
	pay_no			VARCHAR2(20),
	bank			VARCHAR2(3),
	bank_account		VARCHAR2(25),
	flag			VARCHAR2(1),
	tran_site		VARCHAR2(3),
	tran_date		DATE,
	opr			VARCHAR2(8),
	memo			VARCHAR2(40)
);
ALTER TABLE DMS_TMP_RECEIPT
        ADD (CONSTRAINT dms_tmp_receipt_pk
                PRIMARY KEY (dms_receipt_id) USING INDEX TABLESPACE indexes);

--DROP TABLE dms_tmp_debit_receipt
CREATE TABLE dms_tmp_debit_receipt
(dms_receipt_id     VARCHAR2(10),
 dms_debit_id       VARCHAR2(10)
);

/*			POST TABLE			*/
DROP TABLE SLT_POSTDATA CASCADE CONSTRAINTS;
CREATE TABLE SLT_POSTDATA
(	user_account		VARCHAR2(16)	NOT NULL,
	action_code		VARCHAR2(2)	NOT NULL,	--类型;
	content			VARCHAR2(200),			--内容
	bms_user		VARCHAR2(8),			--
	deli_date		DATE,				--提交时间
	read_flag		VARCAHR2(1),			--读标志 Y,N
	tran_date		DATE,				--传输日期
	resp_code		NUMBER,				--返回标志(返回正确则删除)
	resp_text		VARCHAR2(80)			--错误信息
);

/*                     CHECK USER_ACCOUNT		*/      --只在GZDBS中建 !!!
CREATE TABLE SLT_TOTAL_USER
(	USER_ACCOUNT            VARCHAR2(20)	NOT NULL );


/*			DATA_DICT			*/
--DROP TABLE dms_data_dict CASCADE CONSTRAINTS;
CREATE TABLE dms_data_dict
(	type			VARCHAR2(20)		NOT NULL,	-- 类型;
	code			VARCHAR2(20)		NOT NULL,	-- 类型，如AB类用户
	descript		VARCHAR2(40)	
);

/*  		        视灵通收入分成比例维护          */
CREATE TABLE dms_modify_divide
(	qty			number(3)		NOT NULL	-- 收入分成比例
);
ALTER TABLE dms_modify_divide
        ADD (CONSTRAINT dms_modify_divide_pk
                PRIMARY KEY (qty) USING INDEX TABLESPACE indexes);


/*                    REPORT TABLE                      */
CREATE TABLE dms_slt_daily_rpt
(       SERVICE_TYPE            VARCHAR2(1)	NOT NULL,
 	TRAN_SITE               VARCHAR2(3)	NOT NULL,
 	INCREASE_TODAY          NUMBER(3)	NOT NULL,
 	INCREASE_MONTH          NUMBER(5)	NOT NULL,
 	STOP_TODAY              NUMBER(3)	NOT NULL, 
 	STOP_MONTH              NUMBER(5)	NOT NULL,
 	FREE_TODAY              NUMBER(3)	NOT NULL,
 	DISC_TODAY              NUMBER(3)	NOT NULL
);

CREATE TABLE dms_slt_fee_stat_rpt
(	FEE_TYPE                VARCHAR2(2)	NOT NULL,
 	UNIT_FEE                NUMBER(10,2)	NOT NULL,
 	QTY_NORMAL              NUMBER(4)	NOT NULL,
 	FEE_NORMAL              NUMBER(10,2)	NOT NULL,
 	QTY_DISC                NUMBER(4),
 	FEE_DISC                NUMBER(10,2),
 	QTY_FREE                NUMBER(4),
 	FEE_FREE                NUMBER(10,2)
);

CREATE TABLE dms_slt_site_stat_rpt
(	SERVICE_TYPE            VARCHAR2(1)	NOT NULL,
 	TRAN_SITE               VARCHAR2(3)	NOT NULL,
 	NORM_TOTAL              NUMBER(5)	NOT NULL,
 	NORM_MONTH              NUMBER(5)	NOT NULL,
 	STOP_TOTAL              NUMBER(5)	NOT NULL,
 	STOP_MONTH              NUMBER(5)	NOT NULL,
 	STOP_L_TOTAL            NUMBER(5)	NOT NULL,
 	FREE_TOTAL              NUMBER(5)	NOT NULL,
 	FREE_MONTH              NUMBER(5)	NOT NULL,
 	DISC_TOTAL              NUMBER(5)	NOT NULL,
 	DISC_MONTH              NUMBER(5)	NOT NULL
);

CREATE TABLE dms_slt_manager_rpt                		--视聆通C类代理经营情况统计表
(	ID            		NUMBER(2)	NOT NULL,
 	AREA              	VARCHAR2(15)	NOT NULL,
 	A_MONTH              	NUMBER(5),			--本月新增A类用户量
 	A_YEAR              	NUMBER(6),			--本年新增A类用户量
 	A_ALL              	NUMBER(6),			--累计A类用户量
 	B_MONTH              	NUMBER(5),			--本月新增B类用户量
 	B_YEARL            	NUMBER(6),			--本年新增B类用户量
 	B_ALL              	NUMBER(6),			--累计B类用户量
 	IN_MONTH              	NUMBER(10,2),			--本月新增开户收入
 	IN_YEAR              	NUMBER(10,2),			--本年新增开户收入
 	IN_ALL              	NUMBER(12,2),			--累计开户收入
 	USE_MONTH		NUMBER(10,2),			--本月新增网络使用费
 	USE_YEAR		NUMBER(10,2),			--本年新增网络使用费
 	USE_ALL			NUMBER(12,2)			--累计网络使用费
);

CREATE TABLE dms_slt_affirm_rpt                 		--视聆通C类代理收入确认单
(	A_OPEN                  NUMBER(6),	
 	B_OPEN                  NUMBER(6),
 	A_CLOSE                 NUMBER(6),
 	B_CLOSE                 NUMBER(6),
 	A_ONLINE                NUMBER(6),
 	B_ONLINE                NUMBER(6),
 	OPEN_FEE                NUMBER(10,2),
 	USE_FEE                 NUMBER(10,2),
 	OTHER_FEE               NUMBER(10,2)
);


CREATE TABLE dms_slt_user_month_rpt             		--视聆通用户量月报表用
(	SERVICE_TYPE            VARCHAR2(1)	NOT NULL,	
 	TRAN_SITE               VARCHAR2(3)	NOT NULL,	
 	COM_USER                NUMBER(6),			--当月增加普通用户量
 	FAV_USER                NUMBER(6),			--当月增加优惠用户量
 	ALL_USER                NUMBER(8),			--累积用户量
 	MONTH_STOP              NUMBER(6),			--当月暂停用户量
 	ALL_STOP                NUMBER(8),			--累积暂停量
 	MONTH_OPEN              NUMBER(6),			--当月复通量
 	ALL_OPEN                NUMBER(8),			--累积复通量
 	ONLINE_USER             NUMBER(8),			--在线用户量
 	REMARK                  VARCHAR2(30)			--备注
);


/*			SEQUENCE			*/
--DROP SEQUENCE dms_cust_id_seq;
CREATE SEQUENCE dms_cust_id_seq 
	START WITH 1000000000
    	INCREMENT BY 1
	MAXVALUE  9999999999
	NOCYCLE
	CACHE 5;

--DROP SEQUENCE dms_tran_id_seq;
CREATE SEQUENCE dms_tran_id_seq 
	START WITH 1000000000
    	INCREMENT BY 1
	MAXVALUE  9999999999
	NOCYCLE
	CACHE 5;

--DROP SEQUENCE dms_debit_id_seq;
CREATE SEQUENCE dms_debit_id_seq 
	START WITH 1000000000
    	INCREMENT BY 1
	MAXVALUE  9999999999
	NOCYCLE
	CACHE 5;

--DROP SEQUENCE dms_receipt_id_seq;
CREATE SEQUENCE dms_receipt_id_seq 
	START WITH 1000000000
    	INCREMENT BY 1
	MAXVALUE  9999999999
	NOCYCLE
	CACHE 5;

--CREATE TABLE DMS_DATA_DICT (
--	type char(20),
--	code char(20),
--	descript char(40),
--	report_sort char(5));
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETJ',
	'1',
	'干部');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETJ',
	'10',
	'其它');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETJ',
	'2',
	'工人');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETJ',
	'3',
	'科研人员');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETJ',
	'4',
	'教师');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETJ',
	'5',
	'学生');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETJ',
	'6',
	'农民');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETJ',
	'7',
	'医务人员');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETJ',
	'8',
	'职员');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETJ',
	'9',
	'个体');

--CREATE TABLE DMS_DATA_DICT (
--	type char(20),
--	code char(20),
--	descript char(40),
--	report_sort char(5));
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETU',
	'1',
	'社团');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETU',
	'10',
	'新闻单位');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETU',
	'11',
	'外国商社');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETU',
	'12',
	'金融');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETU',
	'13',
	'政府机关');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETU',
	'14',
	'军事');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETU',
	'15',
	'其他');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETU',
	'2',
	'部委');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETU',
	'3',
	'教育');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETU',
	'4',
	'科研');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETU',
	'5',
	'驻华机构');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETU',
	'6',
	'国内公司');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETU',
	'7',
	'三资公司');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETU',
	'8',
	'医疗卫生');
INSERT INTO DMS_DATA_DICT VALUES (
	'INTERNETU',
	'9',
	'信息服务');

INSERT INTO DMS_DATA_DICT VALUES (
	'SERVICE_TYPE',
	'A',
	'A类');
INSERT INTO DMS_DATA_DICT VALUES (
	'SERVICE_TYPE',
	'B',
	'B类');

COMMIT;
