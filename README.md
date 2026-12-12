# ERS 维修业务综合管理系统 · 历史代码归档

> 归档对象：1999 年深圳润讯科技公司维修业务综合管理系统（PowerBuilder 6 + Oracle 8i）。
> 归档整理：2026-12-07 ｜ 全部列表均为中文 ｜ 以检索与取证为目的，不用于部署。
> 版权声明：Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
> 仓库恢复：以远端单次提交仓库 `conycheng/CM_Ers` 为准；本地 `dist/` 产物按 `.gitignore` 不入库。

## 1. 项目简介

ERS（Equipment Repair System）覆盖寻呼机（BP 机）与手机两类设备的收机登录、维修报价、
质检、发货交机、配件仓库管理、查询、报表与领导汇总。系统由两大产品线 × 六大模块构成，
与 BMS 营业系统共用硬件网络平台与公共库（见 `doc/维修业务综合管理系统.doc`）。

主链路：

```text
PB6 前台 → Oracle 8i（ers_* 表） → 维修/配件/报表数据 → 打印收据/发货单
```

工厂流程（见 `doc/维修系统操作说明.doc`）：主界面 7 部分——维修登录单、维修数据录入、
维修报价单、维修质检、维修发货单、库存、管理；前五个为工厂维修流程，库存与管理为独立模块。
质检含 4 项统计：按机型、按维修、维修质量、维修状态表（工单状态：登录/维修/报价/质检/发货）。

## 2. 定位与功能模块

| 模块 | 职责 |
|---|---|
| 前台营业 | 维修登录单（收机）、交费处理、打印发票、交机处理 |
| 后台维修 | 维修数据录入、费用生成 |
| 仓库管理 | 配件入库、出库、结存处理 |
| 查询 | 按工单/类型/序列号/时间段组合查询、零配件库存查询、出入库交易、收费查询 |
| 领导系统 | 分公司报表汇总（日报、维修状态、质量统计） |
| 系统管理 | 故障/维修代码维护、模块管理、数据字典、品检结果表维护、用户与权限 |

## 3. 归档统计

| 指标 | 数值 |
|---|---:|
| 顶层子目录 | 9 个 |
| 文件总数 | 165（不含 .git） |
| 归档体积 | 约 52 MB |
| 版权声明 | Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. |

## 4. 顶层目录概览

| 目录 | 涉及系统 | 功能描述 | 建立时间 | 建立者 | 修改者 |
|---|---|---|---|---|---|
| `bmp/` | ERS 维修业务综合管理系统 | 界面图标与位图资源 | 1999（归档 2026-12） | China Motion 开发团队 | 归档整理者 |
| `doc/` | ERS 维修业务综合管理系统 | 设计与业务文档（含脱敏后的交接事项） | 1999（归档 2026-12） | China Motion 开发团队 | 归档整理者 |
| `pbl/` | ERS 维修业务综合管理系统 | PowerBuilder 源码库 | 1999（归档 2026-12） | China Motion 开发团队 | 归档整理者 |
| `program/` | ERS 维修业务综合管理系统 | 编译分发库、运行库、配置与代码字典 | 1999（归档 2026-12） | China Motion 开发团队 | 归档整理者 |
| `reports/` | ERS 维修业务综合管理系统 | 归档跟踪报告（运行时生成，不入库） | 1999（归档 2026-12） | China Motion 开发团队 | 归档整理者 |
| `scripts/` | ERS 维修业务综合管理系统 | 归档跟踪脚本 | 1999（归档 2026-12） | China Motion 开发团队 | 归档整理者 |
| `sql/` | ERS 维修业务综合管理系统 | Oracle 建表/字典/索引/变更脚本 | 1999（归档 2026-12） | China Motion 开发团队 | 归档整理者 |
| `tracking/` | ERS 维修业务综合管理系统 | 资产基线清单 | 1999（归档 2026-12） | China Motion 开发团队 | 归档整理者 |
| `dist/` | ERS 维修业务综合管理系统 | Git 仓库导出产物（本地保留，不入库） | 1999（归档 2026-12） | China Motion 开发团队 | 归档整理者 |

## 5. PowerBuilder 模块地图

从 PBL（类 ini 文本格式）提取 `w_`（窗口）/`d_`（数据窗口）/`uo_`（用户对象）/`m_`（菜单）对象还原：

| 库 | 对象数 | 主要职责 |
|---|---|---|
| `ers_main.pbl` | 213 | 主程序：W_ERS_MAIN、W_ers_login、菜单树 m_*、核心数据窗口 |
| `ers_1.pbl` | 15 | 维修登录单、收据打印（d_ers_print_work_sheet、w_ers_receipt_fee） |
| `ers_2.pbl` | 15 | 维修数据录入与费用生成（w_ers_repair_data_input、w_ers_repair_fee_create） |
| `ers_3.pbl` | 30 | 配件查询与出库（w_ers_search_element、w_sales_element） |
| `ers_4.pbl` | 24 | 参数维护：w_code_fault/repair/model/result、w_module_right、配件代码 |
| `ers_5.pbl` | 53 | 查询模块：库存查询、收费查询、维修历史、返修/延期/拒修、组合查询 |
| `ers_6.pbl` | 41 | 报表与结算：w_ers_bp_daily_report、w_ers_repair_count、w_ers_settle_tran |
| `ers_7.pbl` | 52 | BMS 客户/寻呼/GSM 资料查询与试机（w_inquire_cust_inform_*、w_post_paging） |
| `admin.pbl` | 27 | 用户/角色/站点/营业点管理（w_user_group_mgr、w_tran_site_mgr） |
| `ers_func.pbl` | 15 | 公共用户对象与消息（uo_element_code、uo_repair_type、w_ers_message） |
| `ers_dddw.pbl` | 1 | 下拉数据窗口 d_ers_ensure |
| `modi.pbl` | 14 | 工厂流程增强：报价单 w_reportprice、发货单 w_outbill、按模式/质量/状态查询 |
| `TEMP.PBL` | 0 | 空库（历史残留） |

## 6. 数据模型

`c_ers.sql`（作者 kevin，1999-02 创建 / 99-05 修改）定义约 20 张 `ers_` 表：

| 表 | 用途 |
|---|---|
| `ers_repair` | 维修工单主表：工单号 work_no、序列号、机型、故障/维修代码、状态、机主资料 |
| `ers_receipt` / `ers_receipt_det` | 收据主表与明细 |
| `ers_element` | 配件/零元件主档（含库存） |
| `ers_sto` / `ers_sto_tran` | 仓库库存与出入库交易 |
| `ers_model` | 机型字典（P=寻呼机，M=手机） |
| `ers_fault_code` / `ers_repair_code` | 故障代码（F 系列）与维修代码（R 系列） |
| `ers_result_code` | 品检不合格原因 |
| `ers_fee_price` / `ers_ele_code1~3` | 费率与配件分类代码 |
| `ers_data_dict` | 数据字典（BMS_ITEM 站点映射） |
| `ers_module` | 模块权限 |
| `ers_element_temp` | 选取配件的临时表 |
| `ers_site_repair` | 站点维修汇总 |

`adduser.sql` 创建 `ers` 用户并含 `sp_get_bms_password` 存储过程（口令已脱敏）；
`index.sql` 为工单号/序列号/站点建索引；`modi_ers.sql` 为后续字段变更（保修方式、MSN、联系方式、报价）；
基础数据脚本 `ers_Fault.sql`/`ers_repair.sql`/`ers_model.sql`/`ers_element.sql` 分别装载故障码、维修码、机型与配件目录。

## 7. 与 BMS 的关系

- `BMS.INI` 与 `01.01.CM_BMS` 同构：`TERM_ID`、`BMS_ITEM1~10`（各地分公司节点），数据库 `dbms=OR7 ORACLE v7.x`。
- `ers_7.pbl` 直接复用 BMS 的客户/寻呼/GSM 查询对象（`d_gsm_cust_info`、`w_post_paging` 等）。
- `doc/admin.txt`、`doc/bms_sales.txt` 记录 BMS 销售系统 PBL 库清单（`n:\bms\sales\*.pbl`），说明两套系统共用开发目录与公共库。
- `sql/adduser.sql` 的 `sp_get_bms_password` 表明 ERS 需要读取 BMS 用户密码。

## 8. 安全与脱敏说明

- 本归档已按 `SECURITY.md` 完成脱敏：`sql/adduser.sql` 口令改为 `__SET_AT_DEPLOY__`；
  `program/TNSNAMES.ORA`、`program/sqlnet.log` 中的 IP/SID/HOST/USER 改为 `[REDACTED_*]`；
  `doc/维修系统交接事项.doc` 内敏感串以 UTF-16LE 等长 `*` 掩码处理。
- 系统为 1999 年代码，无现代安全加固；归档以保真为原则，敏感值不再保留原文，不得用于生产。


## 9. 根目录文件清单

| 文件 | 涉及系统 | 功能描述 | 建立时间 | 建立者 | 修改者 |
|---|---|---|---|---|---|
| `COPYRIGHT` 相关见 `LICENSE`/`NOTICE` | 归档管理 | 版权声明与第三方许可说明（统一版权行） | 2004 | China Motion IT Ltd. | 归档整理者 |
| `README.md` | 归档管理 | 项目总览：系统定位、模块地图、数据模型、与 BMS 关系、安全提示 | 2026-12-07 | 归档整理者 | 归档整理者 |
| `SECURITY.md` | 归档管理 | 安全与敏感情报说明、脱敏规则与归档状态 | 2026-12-07 | 归档整理者 | 2026-12-12 归档整理者 |
| `CHANGELOG.md` | 归档管理 | 归档整理与规范建设变更日志 | 2026-12-07 | 归档整理者 | 归档整理者 |
| `NOTICE` | 归档管理 | 版权与第三方组件声明 | 2004 | China Motion IT Ltd. | 归档整理者 |
| `LICENSE` | 归档管理 | 归档许可说明（只读历史归档，保留所有权利） | 2004 | China Motion IT Ltd. | 归档整理者 |
| `CODE_OF_CONDUCT.md` / `CONTRIBUTING.md` | 归档管理 | 社区行为准则与贡献指南（归档规范） | 2026-12-07 | 归档整理者 | 归档整理者 |
| .editorconfig / .gitattributes / .gitignore | 归档管理 | 编辑器、Git 属性与忽略规则配置 | 2026-12-07 | 归档整理者 | 归档整理者 |
| `readme_memo.docx` | 设计与业务文档 | 系统简介及架构 Word：架构图、业务流程、技术框架（嵌入式 SVG） | 2026-12-12 | 归档整理者 | 归档整理者 |
| `VERIFY_REPORT.md` | 归档管理 | 最终复核报告：脱敏残留 0、版权缺失 0 的结论记录 | 2026-12-12 | 归档整理者 | 归档整理者 |
