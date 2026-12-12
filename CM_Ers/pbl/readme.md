# pbl 目录 · PowerBuilder 源码库

pbl 目录 · PowerBuilder 源码库

本目录保存 13 个 PowerBuilder 6 源码库（PBL），按业务模块划分。
PowerScript 源码封装于 PBL 内，未导出为文本。对象前缀：`w_` 窗口、`d_` 数据窗口、
`uo_` 用户对象、`m_` 菜单。


## 文件清单

| 文件 | 涉及系统 | 功能描述 | 建立时间 | 建立者 | 修改者 |
|---|---|---|---|---|---|
| TEMP.PBL | PowerBuilder 6 前台 | 空库（历史残留，无对象） | 1999 | 未记录 | 未记录 |
| admin.pbl | PowerBuilder 6 前台 | 用户/角色/站点/营业点管理（w_user_group_mgr、w_tran_site_mgr） | 1999 | kevin | kevin |
| ers_1.pbl | PowerBuilder 6 前台 | 维修登录单与收据打印（d_ers_print_work_sheet、w_ers_receipt_fee） | 1999 | kevin | kevin |
| ers_2.pbl | PowerBuilder 6 前台 | 维修数据录入与费用生成（w_ers_repair_data_input、w_ers_repair_fee_create） | 1999 | kevin | kevin |
| ers_3.pbl | PowerBuilder 6 前台 | 配件查询与出库（w_ers_search_element、w_sales_element） | 1999 | kevin | kevin |
| ers_4.pbl | PowerBuilder 6 前台 | 参数维护：故障/维修/机型/品检代码、模块权限、配件代码 | 1999 | kevin | kevin |
| ers_5.pbl | PowerBuilder 6 前台 | 查询模块：库存、收费、维修历史、返修/延期/拒修、组合查询 | 1999 | kevin | kevin |
| ers_6.pbl | PowerBuilder 6 前台 | 报表与结算：日报、维修统计、结算交易 | 1999 | kevin | kevin |
| ers_7.pbl | PowerBuilder 6 前台 | BMS 客户/寻呼/GSM 资料查询与试机（复用 BMS 查询对象） | 1999 | kevin | kevin |
| ers_dddw.pbl | PowerBuilder 6 前台 | 下拉数据窗口 d_ers_ensure | 1999 | kevin | kevin |
| ers_func.pbl | PowerBuilder 6 前台 | 公共用户对象与消息（uo_element_code、uo_repair_type、w_ers_message） | 1999 | kevin | kevin |
| ers_main.pbl | PowerBuilder 6 前台 | 主程序与核心界面：W_ERS_MAIN、W_ers_login、菜单树 m_* 与核心数据窗口 | 1999 | kevin | kevin |
| modi.pbl | PowerBuilder 6 前台 | 工厂流程增强：报价单 w_reportprice、发货单 w_outbill、按模式/质量/状态查询 | 1999 | kevin | walter |
