# sql 目录 · Oracle 数据库脚本

sql 目录 · Oracle 数据库脚本

本目录保存建表基线、基础数据装载、索引、字段变更与历史传输日志。
`adduser.sql` 中的建用户口令与 BMS 口令返回值已脱敏为 `__SET_AT_DEPLOY__`。


## 文件清单

| 文件 | 涉及系统 | 功能描述 | 建立时间 | 建立者 | 修改者 |
|---|---|---|---|---|---|
| WS_FTP.LOG | Oracle 8i 数据库 | 历史 FTP 传输日志（主机地址已脱敏） | 1999-02~06 | 未记录 | 2026-12-12 脱敏 |
| adduser.sql | Oracle 8i 数据库 | 创建 ers 数据库用户并授权；含 sp_get_bms_password 存储过程（口令已脱敏） | 1999 | 未记录 | 2026-12-12 脱敏 |
| c_ers.sql | Oracle 8i 数据库 | 建表基线：约 20 张 ers_* 表（工单/收据/配件/库存/代码字典/权限等） | 1999-02-02 | kevin | 1999-05-21 kevin |
| ers_Fault.sql | Oracle 8i 数据库 | 装载寻呼机故障代码字典 ers_fault_code（F 系列） | 1999 | kevin | 未记录 |
| ers_data_dict.sql | Oracle 8i 数据库 | 装载数据字典 ers_data_dict（BMS_ITEM 站点映射等） | 1999 | kevin | 未记录 |
| ers_element.sql | Oracle 8i 数据库 | 装载配件/零元件主档 ers_element | 1999 | kevin | 未记录 |
| ers_model.sql | Oracle 8i 数据库 | 装载机型字典 ers_model（P=寻呼机 / M=手机） | 1999 | kevin | 未记录 |
| ers_repair.sql | Oracle 8i 数据库 | 装载维修代码字典 ers_repair_code（R 系列） | 1999 | kevin | 未记录 |
| index.sql | Oracle 8i 数据库 | 为工单号、序列号、站点、IMEI 等字段建立索引 | 1999 | kevin | 未记录 |
| log.sql | Oracle 8i 数据库 | BMS 用户下 ers_data_dict 表DDL与主键约束 | 1999 | 未记录 | 未记录 |
| modi_ers.sql | Oracle 8i 数据库 | ers_repair 表字段变更：保修方式、MSN、联系方式、报价与质检原因 | 1999 | 未记录 | 未记录 |
| readme.md | Oracle 8i 数据库 | SQL 脚本（.md） | 1999 | 未记录 | 未记录 |
| walter_del.sql | Oracle 8i 数据库 | 异常报价工单数据核对/清理脚本（作者 walter） | 1999 | walter | 未记录 |
