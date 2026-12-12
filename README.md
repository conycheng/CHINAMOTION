# DMS — 视聆通（SLT）数据业务 / C 类代理代收费管理系统（归档基线）

> 归档整理：2026-12-07 ｜ 原始代码形成于 1998–1999 年（部分 PBL 更新至 2000 年代初）
> 版权声明：Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
> Git 仓库：主分支 `main`，2026-12-08 清除旧历史后以当前文件重建，仅保留一次初始提交。
> 完整上传包（含 `.git`）与单次提交 bundle 见仓库外交付说明。

## 1. 定位

**DMS（数据业务管理系统）** 是润迅（China Motion）面向 **视聆通（SLT, Shenzhen Liaotong / 数据业务）** 的
**C 类代理代收费营业系统**，服务对象是代理网点（代收费点），负责客户开户、资料变更、收费/收据、
冲销/撤单、欠费停/销户，以及站点/代理经营情况统计报表。

它与同工作区的 `01.01.CM_BMS`（寻呼/GSM 营业支撑系统）同源：`BMS.INI` 指向 BMS 各分公司节点
（SZ/GZ/ST/HZ/DG/ZH 等），`BMSFUNC.PBL` / `DDDW.PBL` 是从 BMS 复用的公共函数库与下拉数据窗口库，
数据库实例名已掩码为 `[REDACTED_SID]`（Oracle 7/8 时代）。部署形态为 PowerBuilder 6 客户端 + Oracle 存储过程。

**归档目标**：保真归档、检索与取证。现代环境已基本无法直接编译运行（PB6、Oracle 7/8、exe 为 10KB 加载器），
敏感信息已按 SECURITY.md 就地脱敏，不建议部署。

## 2. 文件构成

| 类别 | 数量 | 说明 |
|---|---:|---|
| PowerBuilder 库 `.PBL` / `.PBD` | 12 | 6 个主库（DMS_1/2/3、DMS_ADM、BMSFUNC、DDDW）+ 对应编译分发库 |
| 可执行 `.EXE` | 2 | `DMS.EXE`（营业客户端）、`DMS_ADM.EXE`（管理端），均约 10 KB，为 PB 运行时加载器 |
| Oracle 存储过程 `.sql` | 17 | 16 个业务过程 + 1 份建表脚本 `c_dms.sql` |
| 配置 `.INI` | 1 | `BMS.INI`：终端 ID、BMS 节点列表、数据库连接参数 |
| 文档 `.DOC` | 1 | `DMS.DOC`：UTF-16LE 的《数据业务 BMS 系统测试报告》（需求反馈与缺陷清单） |
| 日志 `.log` | 1 | `sql/sqlnet.log`：1999-11-08 的 Oracle 连接排障日志 |

## 3. PowerBuilder 模块地图

从 PBL 中提取的对象（前缀：`w_` 窗口、`d_` 数据窗口、`uo_` 用户对象、`m_` 菜单、`s_` 结构、`f_` 函数）还原：

| 库 | 对象数 | 主要职责 |
|---|---:|---|
| `DMS_1.PBL` | ~79 | 开户、资料变更、收据/发票打印、交易冲销（`w_dms_modify_cust_info`、`d_dms_receipt_*`、`d_dms_voild_*`、`d_dms_inv_print_*`） |
| `DMS_2.PBL` | ~84 | 查询与交费（`d_dms_payfee`、`d_dms_slt_query_tran`、`d_dms_fee_type`、`w_dms_slt_query_*`） |
| `DMS_3.PBL` | ~33 | 报表：`w_dms_slt_fee_stat_rpt`、`w_dms_slt_manager_rpt`、`w_dms_slt_site_stat_daily/month_rpt`、`w_dms_slt_user_month_rpt`、`w_dms_slt_affirm_rpt`（收入确认单） |
| `DMS_ADM.PBL` | ~88 | **管理端**：`w_dig_agent_login` / `w_dig_agent_main`（代理管理登录与主界面）、菜单 `m_open_cust`/`m_receipt_fee`/`m_modify_date`/`m_recover_tran` 等，覆盖开户、收费、资料变更、冲销、打印、费用录入 |
| `BMSFUNC.PBL` | ~49 | 从 BMS 复用的公共用户对象（`uo_cs_branch`、`uo_feetype`、`uo_tran_type`、`uo_sites`、`uo_stnid`、`f_get_service_plan` 等） |
| `DDDW.PBL` | ~55 | 下拉数据窗口字典（`d_fee_type`、`d_tran_site`、`d_pager_model_code`、`d_area`、`d_user_level` 等） |

命名特征：`d_` 数据窗口大量带 `DAT`/`volid`（应为 `void` 的拼写）等历史命名；报表库 DMS_3 与 SQL 中的
`sp_slt_*_rpt` 过程一一对应。

## 4. 数据模型与业务链路

`c_dms.sql` 定义约 **25 张表**（`dms_` 前缀）、4 个序列，核心：

| 表 | 用途 |
|---|---|
| `dms_cust` | 客户主档：编号、名称、账号、密码、状态（A正常/S申停/L欠停/D删除/B黑户）、客户类型（单位/个人）、服务类型（A/B 类，含 AD/BD）、计费方式（包月 D / 计时段 I）、身份证/银行/接入方式（拨号/ISDN/ATM/DDN/ADSL/CableModem）等 |
| `dms_tran` / `dms_tran_value` / `dms_tran_type` | 交易流水与变更前后值（审计轨迹），标志 C有效/V无效/E未传输/T传输中 |
| `dms_debit_note` / `_det` | 应收账单及明细 |
| `dms_receipt` / `_det` | 实收收据及明细 |
| `dms_debit_receipt_rel` | 账单—收据核销关系 |
| `dms_fee_price` / `dms_month_price` | 一次性费用 / 月租价格表 |
| `dms_tmp_*` | 开户、变更、冲销的临时工作表 |
| `dms_data_dict` | 数据字典 |
| `SLT_POSTDATA` / `SLT_TOTAL_USER` | 与 BMS 对接的营业指令队列 / 用户总量（见 `01.01.CM_BMS` 的 POSTDATA 范式） |
| `dms_slt_*_rpt` | 日报、费用统计、站点统计、代理经营、收入确认、用户量月报 |

**核心业务过程（存储过程）**：

- 开户：`sp_dms_open` + `sp_dms_open_fee`（生成应收）
- 资料变更：`sp_dms_modi_info` + `sp_dms_modi_fee`
- 交费：`sp_dms_receipt` + `sp_dms_receipt_fee`（收据存盘与费用生成）
- 冲销/恢复：`sp_dms_voild`（过程名 `sp_dms_tran_back`，撤销交易并回退旧值）
- 传输：`sp_dms_post`（向 BMS 投递营业指令）
- 账号校验：`sp_check_account`（银行账号）、`sp_check_user_account`（用户账号查重）
- 停/销户：`sp_slt_del_user`（欠费停及销户）
- 报表：`sp_slt_fee_stat_rpt`、`sp_slt_free_fee_stat_rpt`、`sp_slt_manager_rpt`、
  `sp_slt_site_stat_daily_rpt`、`sp_slt_site_stat_month_rpt`、`sp_slt_user_month_rpt`

过程注释显示作者 `kevin`、`Walter`、`Robert`，创建时间 1998.03–1999.11。

## 5. 测试反馈文档（DMS.DOC）

UTF-16LE 编码的《数据业务 BMS 系统测试报告》，是 1998–1999 年业务方对系统的需求/缺陷反馈，要点：

- 录入交互：字段回退修改、中英文输入法自动切换诉求
- 开户后增加"润迅 Internet 俱乐部会员"功能；账号前缀由 `gz` 统一改为 `cm`
- 客户类型异动时月租费按"call 机转台"方式调整；服务期满未续费的自动转状态
- 手续费规则：异动收 10 元；一次性续缴多月打折（AD 类买六送一、BD 类买四送一）
- 退款、会员费、上门服务费处理；查询结果增加打印
- 查询条件增加 E(AD类)/F(BD类)；按姓名/账号、开通日期、到期日期、状态组合查询（OR 关系）
- 报表数据与实际不符、日报按钮/月报月份输入框等缺陷
- 提到"与电信局分权网管对接后才能进一步调试"——印证该系统是电信/润迅合作的代收费平台

## 6. 风险与保留说明

- `BMS.INI`、`sql/sqlnet.log`、`DMS.DOC` 中的终端 ID、TNS 别名、机器名、用户名、SID 与内部路径已就地脱敏，
  明细见 `脱敏清单.md`；`dms_cust.password` 为字段名而非口令值。二进制资产仍可能含历史信息，**不得外传或用于生产**。
- `sql/sqlnet.log` 是 1999 年的 Oracle 连接失败排障日志，机器名、用户名与 SID 已掩码，保留作取证。
- `.PBD` 为 PB 动态库（编译分发产物），`.EXE` 为 10KB 加载器，均无源码价值但属原始交付物，保留。
- `DMS_1.PBL` 与 `DMS_2.PBL` 中存在同名对象（如 `d_dms_slt_*`、`s_account`），是 PB 多库工程的常见分工，非误拷贝。

## 7. 变更日志

### 2026-12-08 — 脱敏、版权统一与仓库重建
- 按 SECURITY.md 就地脱敏 27 处：终端 ID、TNS 别名、连接串、机器名、用户名、SID 与内部路径。
- 为 18 份 SQL、2 份脚本与 1 份 CI 配置补充统一版权头。
- 清除旧 Git 历史与旧 bundle，以当前目录文件重建为单次初始提交；PBL 归入 `pbl/`。

### 2026-12-07 — 归档基线建立
- 按 GitHub 规范建立仓库结构，初始化 Git（分支 `main`）。
- 编写本 README；未改动任何原始文件字节。
- 建立 `scripts/track_archive.py` + `tracking/baseline.tsv` 资产跟踪与 CI 校验。
