# CM_MLogic 短信／彩信中间件归档

> China Motion IT Ltd.（润迅）1992–2004 年短消息／彩信中间件系统的历史源码保真归档。
> 本仓库仅用于内部技术检索、审计与研究，**不授予任何开源许可证**。

## 快速导航

| 文档 | 说明 |
|---|---|
| [`README.md`](README.md) | 本文件：全库中文清单与快速导航 |
| [`readme_memo.docx`](readme_memo.docx) | 简介、架构、技术框架与业务流程备忘录（含 3 张嵌入式 SVG） |
| [`archive_management/reports/STORAGE_INDEX.md`](archive_management/reports/STORAGE_INDEX.md) | 存储索引与完整性报告 |
| [`archive_management/tracking/baseline.tsv`](archive_management/tracking/baseline.tsv) | 逐文件 SHA-256 基线 |
| [`archive_management/repo_meta/NOTICE`](archive_management/repo_meta/NOTICE) | 版权与第三方声明 |
| [`archive_management/reports/copyright_normalization_20261212.md`](archive_management/reports/copyright_normalization_20261212.md) | 2026-12-12 版权头统一记录 |

每个一级子目录另有 `Readme.md`，合计 340 条中文条目。

## 目录结构

| 目录 | 内容 |
|---|---|
| `archive_management/` | 归档元数据、索引、基线、脱敏与删除记录 |
| `billing/` | BOSS 计费、Oracle 建库／表结构／存储过程与详单 |
| `designer/` | 业务设计器 SCE、GO 图形库、手册与安装包 |
| `gateway/` | 短信网关、SGIP/SMGP/CMPP/SMPP/SMIA 协议接口与配置 |
| `info_platform/` | 信息平台 API、CGI 与客户端示例 |
| `messaging/` | 短信中间件核心：流程引擎、SMP/SME、脚本与服务 |
| `mms/` | 彩信网关、MMS SCE 与 SMG 公共库 |
| `omc/` | 运行监控与管理控制台、巡检脚本与通信组件 |
| `others/` | 历史 Shell 环境、安装程序与测试代码 |
| `platform/` | 平台基础库、第三方组件、部署与 API |
| `terminal/` | Palm 终端代码、铃声与图片素材 |

## 技术体系

- 语言：C/C++、Pro*C、Java、VC++/MFC、Shell、smpXML。
- 数据库：Oracle8i R2（8.1.6）。
- 协议：SGIP、SMGP、CMPP、SMPP、SMIA。
- 平台：Red Hat Linux 6.2+，POSIX 线程与信号，TCP/IP。
- 业务表达：图形化 SCE 设计器 → `.svc` / `.smp` / `.msf` 脚本 → SME 元素解释器。

## 版权与许可

项目自有源码的统一版权行为：

`Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`

第三方组件（Vovida、Apache、IBM、libxml2、TinyXML、GO 库等）保留其原始版权声明，未添加 China Motion 版权头。详见 [`LICENSE`](LICENSE) 与 [`NOTICE`](archive_management/repo_meta/NOTICE)。

## 归档说明

- 这是保真归档，不是可直接编译运行的现代工程；编译产物与运行库仅为历史留存。
- 配置文件中的口令已做脱敏处理。
- `.gitattributes` 设置 `* -text`，禁止 Git 改写历史文件的字节与换行。
- 当前仓库于 2026-12-12 重建，仅保留一个初始提交；旧提交历史已清除并另行备份。

---

# 01.09.CM.mlogic 文件与代码解读清单

> 本文件用中文列表说明本目录下各文件、目录的功能，以及可考的建立时间、建立者和修改者。
> 编制日期：2026-12-11。

## 一、总体说明

- 项目性质：China Motion IT Ltd.（润迅）短消息／彩信业务中间件的历史源码保真归档，版权声明为 `Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`，不授予开源许可证。
- 技术体系：以 Linux／Unix 下的 C／C++ 为主，配合 Oracle Pro*C 存储过程、Java 彩信网关、VC++／MFC 业务设计器与图形库、XML／smpXML 业务脚本，以及 SGIP、SMGP、CMPP、SMPP、SMIA 等短信协议接口；配套 Shell 安装、启停、监控脚本。
- 归档规模：共跟踪 4717 个文件，约 124.80 MiB；顶层目录 11 个。逐文件清单见 `archive_management/tracking/storage_index.tsv`，完整性基线见 `archive_management/tracking/baseline.tsv`，索引报告见 `archive_management/reports/STORAGE_INDEX.md`。
- 使用限制：本目录是审查与研究用的归档，不是可直接编译运行的现代工程；编译产物与运行库仅为历史留存；配置文件中的口令已做脱敏处理。第三方组件目录保留其原始版权声明。

### 字段取值口径

| 字段 | 取值来源 |
|---|---|
| 建立时间 | 优先取源码文件头注释中的 `Date:` 字段；无此字段时取文件系统保留的原始修改时间（早于 2026 年的时间戳），并在表中标注“约”；归档管理类文件取归档整理日期 |
| 建立者 | 优先取源码文件头 `Code:`／`Author:`、SQL 注释 `Created by`、协议文件署名；无原始记载的标为“未记载” |
| 修改者 | 取源码头 `Modify:` 注释、CVS 版本标记 `$Id$`、`CHANGES` 变更记录中的署名；无记录的标为“未记载” |
| 归档整理者 | 全部文件于 2026-11-21 建立归档基线、2026-12-11 完成去重清理并建立索引，归档提交者为 Cony Chen；此信息为归档行为，不等同于原始开发者 |

## 二、文件与功能列表

### 1. 归档管理（archive_management，17 个文件）

| 序号 | 涉及系统 | 文件／目录 | 功能描述 | 建立时间 | 建立者 | 修改者 |
|---|---|---|---|---|---|---|
| 1 | 归档管理 | `repo_meta/README.md` | 归档仓库总说明：定位、整理结果、目录结构、第三方声明 | 2026-11-21 | Cony Chen | Cony Chen（2026-12-11） |
| 2 | 归档管理 | `repo_meta/CHANGELOG.md` | 归档变更记录：脱敏、隔离、版权头、清理与提交 | 2026-11-21 | Cony Chen | Cony Chen（2026-12-11） |
| 3 | 归档管理 | `repo_meta/LICENSE`、`NOTICE` | 版权与授权声明，明确不授予开源许可证 | 2026-11-21 | Cony Chen | Cony Chen |
| 4 | 归档管理 | `repo_meta/CONTRIBUTING.md`、`CODE_OF_CONDUCT.md`、`SECURITY.md`、`.editorconfig` | 归档协作、安全与编辑规范 | 2026-11-21 | Cony Chen | Cony Chen |
| 5 | 归档管理 | `reports/STORAGE_INDEX.md` | 存储索引报告：文件数、体积、全库摘要与目录分布 | 2026-12-11 | Cony Chen | Cony Chen |
| 6 | 归档管理 | `tracking/baseline.tsv` | 完整性基线，逐文件记录路径、字节数与 SHA-256 | 2026-12-11 | Cony Chen | Cony Chen |
| 7 | 归档管理 | `tracking/storage_index.tsv` | 逐文件存储清单，含扩展名与顶层目录分类 | 2026-12-11 | Cony Chen | Cony Chen |
| 8 | 归档管理 | `tracking/dedup_removed.tsv`、`history_removed.tsv` | 去重文件与历史版本文件的删除清单 | 2026-12-11 | Cony Chen | Cony Chen |
| 9 | 归档管理 | `tracking/deleted_packages.tsv`、`extraction_gap_fill.tsv`、`recursive_extraction_log.tsv` | 归档包删除与递归解包记录 | 2026-12-11 | Cony Chen | Cony Chen |
| 10 | 归档管理 | `tracking/redaction_log.tsv` | 配置型口令脱敏记录，仅保存路径与行号，不含明文 | 2026-11-21 | Cony Chen | Cony Chen |

### 2. 计费与数据库（billing，107 个文件）

| 序号 | 涉及系统 | 文件／目录 | 功能描述 | 建立时间 | 建立者 | 修改者 |
|---|---|---|---|---|---|---|
| 11 | 计费系统／运营支撑 | `boss/smsBoss/Doc/润迅SMS-BOSS设计方案.doc` 等 9 份设计文档 | BOSS 移植方案、系统架构、接口协议、表结构与计费功能需求 | 约 2003-06～2003-09 | 未记载 | 未记载 |
| 12 | 计费系统／运营支撑 | `boss/smsBoss/Doc/sms-BOSS开发时间表.doc`、`任务变更.doc` | 开发计划与任务变更记录 | 约 2003 | 未记载 | 未记载 |
| 13 | 计费系统／运营支撑 | `boss/smsBoss/Doc/BOSS.html`、`BOSS.mpp`、`smsboss.cdb/.cdm/.pdm`、`smsBOSS1/2.vsd` | BOSS 项目计划、数据模型与流程图源文件 | 约 2003 | 未记载 | 未记载 |
| 14 | 计费系统 | `boss/smsBoss/SQL/check_user_orders.sql` | 检查用户是否定制某项包月服务的存储过程 | 2003-07-21 | lauhwa | 未记载 |
| 15 | 计费系统 | `boss/smsBoss/SQL/mt_get_fee_code.sql` | 取下行短信计费代码 | 约 2003-07 | lauhwa | 未记载 |
| 16 | 计费系统 | `boss/smsBoss/SQL/write_mo_msg.sql`、`write_mt_msg_status.sql`、`write_delivery_msg.sql`、`write_smc_resp_code.sql` | 上行消息入库、下行状态更新、送达报告与短信中心响应码写入 | 约 2003-07 | lauhwa | 未记载 |
| 17 | 计费系统 | `boss/smsBoss/SQL/get_telecomid.sql`、`crtab1.sql`、`inittab.sql`、`sequence.sql`、`bsp.sql` | 运营商标识查询、建表、初始化数据与序列，以及过程汇总入口 | 约 2003-07 | lauhwa | 未记载 |
| 18 | 计费系统 | `boss/smsBoss/Temp.txt`、`test.sql`～`test2.sql` | 计费接口临时记录与测试脚本 | 约 2003 | 未记载 | 未记载 |
| 19 | 数据库平台 | `database/oracle_init/install_db.txt` | Oracle8i 建库与运行环境说明：硬件、字符集、实例参数 | 约 2002-11 | 未记载 | 未记载 |
| 20 | 数据库平台 | `database/oracle_init/smsdbs*.sh`、`run.sh` | 建库、表空间、用户、Java、空间／时间序列等数据库初始化脚本集 | 约 2002-11～2003-12 | 未记载 | 未记载 |
| 21 | 数据库平台 | `database/schema/crtab.sql`、`schema/database/CRTAB.SQL`、`cr1.sql`、`cr2.sql` | 短信网关核心表结构创建脚本 | 约 2002-11 | 未记载 | 未记载 |
| 22 | 数据库平台 | `database/schema/database/init*.ora`、`spcsc.txt`、`profile.txt`、`DB/*.htm` | 数据库初始化参数与表结构说明网页 | 约 2002-11 | 未记载 | 未记载 |
| 23 | 数据库平台 | `database/sql_scripts/SendSms.svc`、`addtab.sql`、`系统升级文档.doc` | 数据库取数发送业务脚本、加表脚本与升级说明 | 约 2003 | 未记载 | 未记载 |

### 3. 业务设计器（designer，485 个文件）

| 序号 | 涉及系统 | 文件／目录 | 功能描述 | 建立时间 | 建立者 | 修改者 |
|---|---|---|---|---|---|---|
| 24 | 短信业务中间件／SCE | `ide/CellStart.cpp`、`CellEnd.cpp`、`CellIf.cpp`、`CellAssign.cpp` | 业务流程元素：开始、结束、条件分支、变量赋值 | 2002-11-08 | curber | curber（2003-01～2004-03） |
| 25 | 短信业务中间件／SCE | `ide/CellRecvMsg.cpp`、`CellSendMsg.cpp`、`CellSmp.cpp` | 接收消息、发送消息与 SMP 流程控制元素 | 2002-11-08 | curber | curber |
| 26 | 短信业务中间件／SCE | `ide/CellSQL.cpp`、`CellProc.cpp`、`CellDS.cpp` | 数据库查询、存储过程调用与数据源配置元素 | 2002-11-08 | curber | curber |
| 27 | 短信业务中间件／SCE | `ide/CellDllCall.cpp`、`CellDllLib.cpp`、`CellFile.cpp`、`CellLog.cpp`、`CellSleep.cpp`、`CellAlgorithm.cpp` | 动态库调用、文件操作、日志、延时与算法元素 | 2002-11-08 | curber | curber |
| 28 | 短信业务中间件／SCE | `ide/Dlg*.cpp/.h` | 各流程元素对应的属性配置对话框 | 2002-11-08 | curber | curber |
| 29 | 短信业务中间件／SCE | `ide/CompileXML.cpp`、`CompileDlg.cpp`、`PrjCreate.cpp`、`MainFrm.cpp`、`ChildFrm.cpp` | 工程创建、业务流程编译为 XML／SVC 与主界面框架 | 2002-11-08 | curber | curber |
| 30 | 短信业务中间件／SCE | `ide/ReadMe.txt`、`ide/Release/*.obj` | 设计器说明与历史编译中间产物 | 约 2003-01～2004-03 | 未记载 | 未记载 |
| 31 | 图形库（第三方） | `go_lib_new/include/`、`lib/`、`source/` | 流程图绘制用 GO 图形库头文件、源码、工程与编译产物 | 1997-10～2003-07 | Gregor 等 | 未记载 |
| 32 | 图形库（第三方） | `go_lib/GoFull31.exe`、`passwd.txt` | 旧版 GO 库可执行文件与口令文件（口令已脱敏） | 约 2002-03～2002-10 | 未记载 | 未记载 |
| 33 | 计费系统／详单 | `cdr_docs/cdrtab.sql`、`buildcdr.sql`、`GenList.sql`、`smsbilljob.txt`、`mLogic_bill表（张建坤）.sql` | 话单表结构、详单生成、账单作业与计费表定义 | 约 2002-11～2003-09 | 张建坤（文件名署名，待核） | 未记载 |
| 34 | 文档体系 | `manuals/m.Logic业务设计器用户手册.doc`、`业务运行器用户手册.doc`、`服务管理器用户手册.doc` | 设计器、业务运行器与服务管理器操作手册 | 约 2002-12～2003-07 | 未记载 | 未记载 |
| 35 | 文档体系 | `manuals/m.Logic短信网关开放接口规范.doc`、`业务中间件和短信网关接口用户手册.doc` | 网关开放接口与中间件对接规范 | 约 2003 | 未记载 | 未记载 |
| 36 | 文档体系 | `manuals/m.Logic向OMC系统报警用户手册.doc`、`短信收发状态监视器用户手册.doc`、`手机模拟器用户手册.doc` | OMC 报警、状态监视与手机模拟器使用说明 | 约 2003 | 未记载 | 未记载 |
| 37 | 文档体系 | `manuals/m.Logic统计计费系统用户手册.doc`、`配置文件管理器用户手册.doc`、`smpXML2与smpXML语法对照.doc`、`元素属性和用法对照.doc` | 统计计费、配置管理文档及业务脚本语法对照 | 约 2003 | 未记载 | 未记载 |
| 38 | 文档体系 | `manuals/短信中间件支持“接收状态报告包”系统改进.doc`、`6月4日／6月5日中间件版本升级安排.doc`、`中间件服务升级计划.doc` | 状态报告包改进方案与版本升级计划 | 约 2003-06 | 未记载 | 未记载 |
| 39 | 设计器资源 | `assets/Gs.psd`、`Splash.psd`、`README.txt` | 产品图形素材与版本说明（2003-09-22 版） | 约 2003-07～2003-10 | 未记载 | 未记载 |
| 40 | 安装部署 | `setup/` | 设计器安装包相关文件 | 约 2003-07 | 未记载 | 未记载 |

### 4. 短信网关（gateway，191 个文件）

| 序号 | 涉及系统 | 文件／目录 | 功能描述 | 建立时间 | 建立者 | 修改者 |
|---|---|---|---|---|---|---|
| 41 | 短信网关 | `config/cmims.xml`、`server.xml`、`routesets.xml`、`proc.conf`、`test*.xml` | 网关主配置：服务商标识、服务进程、路由集与测试用上下行配置 | 约 2002-11 | 未记载 | 未记载 |
| 42 | 短信网关前端 | `config/smgfe-1.0-bin/conf/cmims_uplink.xml`、`cmims_downlink.xml`、`server.xml` | 前端服务上下行路由与服务器配置 | 约 2002-11 | 未记载 | 未记载 |
| 43 | 短信网关前端 | `config/smgfe-1.0-bin/install.sh`、`cleaner`、`ltest`、`vspomon`、`vsptmon` | 前端安装脚本、清理器与上行／下行监控工具 | 约 2002-11 | 未记载 | 未记载 |
| 44 | 短信网关后端 | `config/smsgw/sms-mo`、`sms-mt`、`start_mo`、`start_mt`、`task_timer`、`check_task` | 上行／下行进程与定时任务、进程检查脚本 | 约 2002-11 | 未记载 | 未记载 |
| 45 | 短信网关后端 | `config/smsgw/gw.ini`、`check_task.ini`、`readme` | 网关运行参数与进程启动命令说明 | 约 2002-11 | 未记载 | 未记载 |
| 46 | 短信网关测试 | `config/smsgw/log/test/*.otb`、`cmpptest`、`sgiptest` 等 | 历史协议测试消息与日志样例 | 约 2002-11 | 未记载 | 未记载 |
| 47 | 短信网关／SGIP | `engine/spsms.c` | SGIP 网关主程序，负责协议包收发处理 | 约 2003-07-15 | 郑建兵 | 郑建兵 |
| 48 | 短信网关 | `engine/cp`、`engine/gw.ini` | 网关配置处理程序与参数文件 | 约 2003-07 | 未记载 | 未记载 |
| 49 | 短信网关／SMGP | `pipes/SMGPacket.cpp/.h`、`msgs.cpp`、`SMGPacket` 等 | SMGP 报文封装、消息管道与处理示例 | 2002-07-02 | curber | 2003-07-15 |
| 50 | SGIP 协议库 | `protocols/sgip/sgip/package*`、`pkg_busi*`、`pkg_comm*`、`pkg_ext*`、`tcpip*`、`sp.cc` | SGIP 协议编解码、业务／扩展包、TCP 通信与序号处理 | 约 2002-02～2003-07 | 郑建兵 | 郑建兵（2003-07-19 修正序列号生成） |
| 51 | 短信协议 API | `protocols/sms_api/cmpp_api.c`、`sgip_api.c`、`smgp_api.c`、`smpp_api.c`、`smia_api.c` | CMPP／SGIP／SMGP／SMPP／SMIA 多协议接入接口 | 约 2003-06 | 未记载 | 未记载 |
| 52 | 短信协议 API | `protocols/sms_api/gbk_uni.c`、`big5_uni.c`、`mime64.c`、`md5.c`、`sock_tools.c` | 中文编码转换、Base64、MD5 与套接字工具 | 约 2003-06 | 未记载 | 未记载 |
| 53 | 短信配置管理 | `sm_config/Conf.xml`、`attributes.xml`、`sm`、`run.sh` | 短信服务配置管理程序、配置文件与启动脚本 | 约 2002-11 | 未记载 | 未记载 |
| 54 | 短信网关发布包 | `smgp_release/szsmgp1128.tar/.../szsmgp/` | SMGP 1.1.28 版本发布源码包及数据库测试程序 | 约 2002-09～2002-11 | 未记载 | 未记载 |

### 5. 信息平台（info_platform，25 个文件）

| 序号 | 涉及系统 | 文件／目录 | 功能描述 | 建立时间 | 建立者 | 修改者 |
|---|---|---|---|---|---|---|
| 55 | 信息平台接口 | `api/ClientTest/CMsmAPI.dll`、`CMsmAPI.lib`、`CMsmAPIexport.h` | 信息平台短信服务动态库、导入库与导出接口声明 | 约 2002-03 | 未记载 | 未记载 |
| 56 | 信息平台接口 | `api/ClientTest/ClientTest.cpp/.h`、`ClientTestDlg.cpp/.h`、`ReadMe.txt` | MFC 客户端调用示例工程，演示接口使用方式 | 约 2002-03 | 未记载 | 未记载 |
| 57 | 信息平台接口 | `api/ClientTest/ClientTest.dsp/.dsw/.rc`、`res/` | 示例工程文件、资源与图标 | 约 2002-03 | 未记载 | 未记载 |
| 58 | 信息平台文档 | `docs/CGI方式接入润迅信息平台方案.doc`、`润迅信息平台dll接入接口说明.doc`、`信息平台介绍.ppt` | CGI 与动态库两种接入方案及平台介绍 | 约 2002-12～2003-02 | 未记载 | 未记载 |

### 6. 短信业务中间件（messaging，257 个文件，核心代码）

| 序号 | 涉及系统 | 文件／目录 | 功能描述 | 建立时间 | 建立者 | 修改者 |
|---|---|---|---|---|---|---|
| 59 | 短信中间件 | `engine/include/SME*.h`、`SMP*.h`、`Service*.h` | 短信执行环境、业务模型、服务描述与管理类的头文件 | 2002-06-27 | curber | curber、zhst |
| 60 | 短信中间件 | `engine/include/Var*.h`、`Assign.h`、`Algorithm.h`、`DS.h`、`If.h` | 变量、变量仓库、赋值、算法、数据源与条件判断元素定义 | 2002-06-27 | curber | curber |
| 61 | 短信中间件 | `engine/include/SQL.h`、`Proc.h`、`DllCall.h`、`File.h`、`smspipe.h` | 数据库查询、存储过程、动态库调用、文件与消息管道接口 | 2002-06-27 | curber | curber |
| 62 | 短信中间件 | `engine/include/TcpClient.h`、`TcpServer.h`、`SendMsg.h`、`RecvMsg.h`、`SendMMS.h` | TCP 通信、短信收发与彩信发送接口 | 2002-06-27 | curber | zhst（彩信支持） |
| 63 | 短信中间件 | `engine/include/Date.h`、`DbgLog.h`、`FlowLog.h`、`Log.h`、`utility.h`、`xmlparser.h` | 日期、日志、流程日志、工具函数与 XML 解析接口 | 2002-06-27 | curber | curber（2003-04-14 日志接入 OMC） |
| 64 | 短信中间件 | `engine/common/Date.cpp`、`DirInfo.cpp`、`utility.cpp`、`VarHouse.cpp`、`ServiceKey.cpp` | 日期、目录、通用工具、变量仓库与服务键公共实现 | 2002-06-27 | curber | curber |
| 65 | 短信中间件 | `engine/common/DbgLog.cpp`、`FlowLog.cpp` | 调试日志与业务流程日志实现 | 2002-06-27 | curber | curber（2003-04-14 增加 OMC 日志） |
| 66 | 短信中间件 | `engine/common/SMGPacket.cpp`、`smspipe.cpp` | 报文解析与消息管道公共实现 | 2002-07-02 | curber | 未记载 |
| 67 | 短信中间件 | `engine/runtime/smmain.cpp`、`Arguments.cpp`、`CommMonitor.cpp` | 业务中间件主程序：加载业务脚本、参数解析、信号与通信监控 | 2002-06-27 | curber | curber（2002-08-15 增加信号处理；2002-10-15 增加 Default.svc） |
| 68 | 短信中间件 | `engine/sme/SME.cpp`、`SMEFlow.cpp`、`SMESet.cpp` | 短信执行环境主体、流程驱动与实例集合管理 | 2002-06-27 | curber | curber |
| 69 | 短信中间件 | `engine/sme/SQL.cpp`、`Proc.cpp`、`DS.cpp` | Oracle 数据查询、存储过程调用与数据源访问 | 2002-06-27 | curber | curber（2003-10-10 存储过程名支持变量） |
| 70 | 短信中间件 | `engine/sme/RecvMsg.cpp`、`SendMsg.cpp`、`SendMMS.cpp` | 上行消息接收、下行短信与彩信发送元素实现 | 2002-06-27 | curber | curber（2002-07-08 类型支持）；zhst（2003-11-18 彩信支持） |
| 71 | 短信中间件 | `engine/sme/DllCall.cpp`、`DllLib.cpp`、`TcpClient.cpp`、`TcpServer.cpp` | 动态库扩展调用、库管理与 TCP 客户端／服务端元素 | 2002-06-27 | curber | curber（DLL_RETRY 出口） |
| 72 | 短信中间件 | `engine/sme/Var.cpp`、`Assign.cpp`、`Algorithm.cpp`、`If.cpp`、`File.cpp`、`Exit.cpp`、`Sleep.cpp`、`Log.cpp` | 变量、赋值、算法、条件、文件、退出、延时与日志元素实现 | 2002-06-27 | curber | curber（2002-07-16 SQL 类型调整等） |
| 73 | 短信中间件 | `engine/smp/Service.cpp`、`ServiceManager.cpp`、`SMP.cpp`、`SMPOnline.cpp`、`SMPSet.cpp` | 服务实例创建、业务管理、业务在线管理与集合维护 | 2002-06-27 | curber | curber（2003-04-03 线程属性调整）；zhst（2003-11-19 增加 CSendMMS） |
| 74 | 短信中间件 | `engine/smp/CommBridge.cpp` | 通信桥接组件 | 2002-06-27 | curber | curber（2002-08-29 增加 freeCommZone） |
| 75 | 短信中间件 | `engine/console/tui.cpp`、`common/SHMConsole.cpp`、`clipc.cpp` | 文本控制台、共享内存控制台与进程间通信组件 | 约 2002-07 | 未记载 | 未记载 |
| 76 | 短信中间件 | `engine/extmod/dllfunc.c`、`multilevel.c`、`smsqq.c`、`tcpserver.c` 及 `readme.txt` | 动态库扩展示例：函数转发、多级菜单、QQ 短信与 TCP 服务；附编译说明 | 约 2002-07-19 | 未记载 | 未记载 |
| 77 | 短信中间件 | `engine/momt/src/moth.cpp`、`robot.cpp`、`server.cpp`、`smslave.cpp`、`smsmt.cpp` | 上行测试路径服务与模拟机器人 | 约 2002-07 | 未记载 | 未记载 |
| 78 | 短信中间件 | `engine/momt/momt.sh`、`make_install.sh`、`momt.xml` 等 | 上行测试服务安装、启动与配置脚本 | 约 2002-07 | 未记载 | 未记载 |
| 79 | 短信中间件 | `engine/getsbinfo/run.sh`、`smonitor.sh` | 业务信息获取与服务监控脚本 | 约 2003 | 未记载 | 未记载 |
| 80 | 短信中间件 | `engine/r4_runtime/`、`r4_test/testcode.c` | Release 4 运行时打包脚本与测试代码 | 约 2003 | 未记载 | 未记载 |
| 81 | 短信中间件 | `engine/smmain/smmain`、`lib/libclntsh.so.8.0`、`libxerces-c1_6_0.so` 等 | 已安装运行版本的主程序与依赖动态库 | 约 2002～2003 | 未记载 | 未记载 |
| 82 | 短信中间件 | `engine/smmain/smmid-install.sh`、`runtime/run.sh`、`vslink/Conf.xml` 等 | 中间件安装、运行与网关接口配置 | 约 2002～2003 | 未记载 | 未记载 |
| 83 | 短信业务脚本 | `scripts/mlogic_svc/SENDINFO/` 下的 `.scf/.smp/.msf/.svc` 文件 | 发送信息业务的流程、消息模板与服务脚本 | 约 2002-09～2003 | 未记载 | 未记载 |
| 84 | 短信业务脚本 | `scripts/mlogic_svc/db2mob.svc`、`default.svc`、`service.svc`、`service_cancel.svc`、`service_help.svc` | 数据库取数发送、默认服务、订制与退订、帮助等通用业务脚本 | 约 2002-09～2003-12 | 未记载 | 未记载 |
| 85 | 短信业务脚本 | `scripts/mlogic_svc/ztgame*.svc`、`testbbq.svc`、`ZQ.svc`、`sendinfotozh.svc` | 游戏类、测试类与资讯类增值业务脚本 | 约 2003 | 未记载 | 未记载 |
| 86 | 短信业务脚本 | `scripts/services/charge.svc`、`cancel_*.svc`、`MMS.svc`、`TQ*.svc`、`ZQ*.svc` | 计费、退订、彩信、天气与资讯等增值业务脚本集 | 约 2003-07～2004 | 未记载 | 未记载 |
| 87 | 短信业务脚本 | `scripts/services/default.svc`、`echo.svc`、`ping.svc`、`test*.svc`、`smpxml.dtd` | 默认与测试业务脚本及 smpXML 语法定义文件 | 约 2003 | 未记载 | 未记载 |
| 88 | 短信业务脚本 | `scripts/r4_svc/smsfree.svc` | Release 4 版本的免费短信业务脚本 | 约 2003 | 未记载 | 未记载 |

### 7. 彩信与短信网关（mms，334 个文件）

| 序号 | 涉及系统 | 文件／目录 | 功能描述 | 建立时间 | 建立者 | 修改者 |
|---|---|---|---|---|---|---|
| 89 | 彩信网关 | `mms_gw/com/cm/mms/MmsMo.java`、`MmsMt.java` | 彩信上行与下行消息处理主体 | 约 2003-02～2003-12 | 未记载 | 未记载 |
| 90 | 彩信网关 | `mms_gw/com/cm/mms/RecvSmcData.java`、`SendSmcData.java`、`SMGPacket.java` | 与短信中心收发数据及 SMGP 报文处理 | 约 2003 | 未记载 | 未记载 |
| 91 | 彩信网关 | `mms_gw/com/cm/mms/MessageDAO.java`、`MsgOriginalDB.java`、`FileManager.java` | 彩信消息数据访问、原始消息入库与文件管理 | 约 2003 | 未记载 | 未记载 |
| 92 | 彩信网关 | `mms_gw/com/cm/mms/ATTR_CODE.java`、`ATTR_TYPE.java`、`MsgHeader.java`、`Log.java`、`TOOL.java`、`Profile.java` | 属性码与类型常量、消息头、日志、工具与配置类 | 约 2003 | 未记载 | 未记载 |
| 93 | 彩信网关 | `mms_gw/com/cm/mms/新建文件夹/SenderTest.java`、`SmilTest.java`、`NormalReceiverTest.java`、`WebReceiverTest.java` | 华为 VAS API 1.01 的发送、SMIL 与两类接收示例 | 约 2003 | 华为技术有限公司（示例来源） | 未记载 |
| 94 | 彩信网关 | `mms_gw/proc/save_vsp_original_msg.sql`、`write_send_sequence.sql`、`get_one_vsp_deliver.sql`、`addtab.sql` | 彩信原始消息保存、发送序号、投递查询与建表存储过程 | 约 2003 | 未记载 | 未记载 |
| 95 | 彩信网关 | `mms_gw/mms.prop`、`run.bat`、`mo.bat`、`ta.bat`、`build.bat` | 网关属性配置与 Windows 环境启动／测试脚本 | 约 2003 | 未记载 | 未记载 |
| 96 | 彩信业务设计器 | `sce11/CellSendMMS.cpp`、`CellFileMMSSend.cpp`、`CellFileMMSRecv.cpp` | SCE 1.1 中彩信发送与文件形式收发的流程元素 | 2002-11-08 | curber | 增加 MMS 标志与彩信编号支持（修改者未记载） |
| 97 | 彩信业务设计器 | `sce11/Cell*.cpp/.h`（算法、赋值、条件、SQL、日志、SMP 等） | 与短信设计器对应的流程元素实现，支持彩信扩展 | 2002-11-08 | curber | curber |
| 98 | 彩信业务设计器 | `sce11/scbarg.cpp`、`sizecbar.cpp`、`res/`、`resource.h` | MFC 界面控件、工具栏与图标资源 | 约 2003-01～2004-03 | 未记载 | 未记载 |
| 99 | 彩信／短信网关公共库 | `smg/common/Message*.cpp/.h`、`MessageDefs.h` | 消息对象、消息头、消息体、消息队列与消息源抽象 | 2002-05-20 | Linux Lin | chwzh（CVS 2003-10-16） |
| 100 | 彩信／短信网关公共库 | `smg/common/SMGAttr*.cpp/.h`、`SMGRoute*.cpp/.h`、`SMGTextFilter.cpp` | 属性字典、属性值、路由配置与文本过滤 | 2002-05-20 | Linux Lin | chwzh |
| 101 | 彩信／短信网关公共库 | `smg/common/DetailLogger.cpp`、`FilterLogger.cpp`、`RouteLogger.cpp`、`Logger.cpp` | 详单、过滤、路由与通用日志记录 | 2002-05-20 | Linux Lin | chwzh |
| 102 | 彩信／短信网关公共库 | `smg/common/MessageDAO*.cpp/.h`、`ServerConf.cpp`、`MonitorConf.cpp`、`SocketSourceConf.cpp` | 数据访问对象与服务器、监控、socket 源配置 | 2002-05-20 | Linux Lin | chwzh |
| 103 | 彩信／短信网关公共库 | `smg/common/SIG*.cpp/.h`、`SignalHandler.cpp`、`ThreadWorker.cpp` | 各类 Unix 信号处理与工作线程封装 | 2002-05-20 | Linux Lin | chwzh |
| 104 | 彩信／短信网关配置 | `smg/conf/attributes.xml`、`attributevalues.xml`、`cmims*.xml`、`routesets.xml`、`server.xml`、`proc.conf` | 网关属性、上下行路由集、服务器与进程配置 | 约 2002-11 | 未记载 | 未记载 |
| 105 | 彩信／短信网关数据库 | `smg/db/db_access.c/.h/.pc`、`ora_proc.mk`、`README` | Oracle Pro*C 数据访问层与编译配置 | 2002-06-18 | Linux Lin | Linux Lin（2003-05-22 增加 VSP 序列号属性） |
| 106 | 彩信／短信网关调度 | `smg/scheduler/MessageScheduler.cpp`、`MessageCleaner.cpp`、`Cleaner.cpp`、`VSPOSch.cpp` | 消息调度、过期清理与服务商定时调度 | 约 2003-10-16 | chwzh（CVS 标记） | chwzh |
| 107 | 彩信／短信网关工具 | `smg/util/XMLParseHelper.cpp`、`DOMTreeErrorReporter.cpp` | XML 解析辅助与解析错误报告 | 2002-05-20 | 未记载 | 未记载 |
| 108 | 彩信／短信网关上行监控 | `smg/vspomon/MessageConsumer.cpp`、`MessageFilter.cpp`、`MessageSpliter.cpp`、`MessageRouter.cpp`、`MessageSaver.cpp`、`MessageDeliver.cpp` | 上行消息消费、过滤、拆分、路由、入库与投递 | 约 2003-10-16 | chwzh（CVS 标记） | chwzh（2003-05-22 增加无路由日志） |
| 109 | 彩信／短信网关下行监控 | `smg/vsptmon/MessageReceiver.cpp`、`MessageAck.cpp`、`MessageResponse.cpp`、`MessageSender.cpp`、`MessageDeliver.cpp` | 下行消息接收、应答、响应与发送投递 | 约 2003-10-16 | chwzh（CVS 标记） | chwzh（2003-05-22 合并固网与移动上行处理） |
| 110 | 彩信／短信网关 | `smg/CHANGES`、`install.sh`、`Makefile*` | 变更历史（2003-03～2003-06）与安装编译脚本 | 2003-03-21 | Linux Lin | Linux Lin（至 2003-06-04） |

### 8. 运行监控与管理（omc，214 个文件）

| 序号 | 涉及系统 | 文件／目录 | 功能描述 | 建立时间 | 建立者 | 修改者 |
|---|---|---|---|---|---|---|
| 111 | 运维监控 | `console/tui.cpp`、`common/SHMConsole.cpp`、`slave/slave.cpp` | 文本控制台、共享内存控制台与从属进程 | 约 2002-07 | 未记载 | 未记载 |
| 112 | 运维监控 | `console/clear_log`、`load`、`load_all`、`unload`、`unload_all`、`fstop` | 日志清理与业务装载、卸载、停止脚本 | 约 2003-07 | 未记载 | 未记载 |
| 113 | 运维监控 | `gui/gui.cpp`、`listen.cpp`、`server.cpp`、`rload.cpp`、`um.cpp`、`tcplink.cpp` | 图形客户端、监听服务、配置重载与 TCP 通信 | 约 2002-08～2003-01 | 未记载 | 未记载 |
| 114 | 运维监控 | `gui2/gui.cpp`、`make-gui.sh`、`install-gui/`、`install-rload/` | 第二版图形客户端及安装编译脚本 | 约 2003 | 未记载 | 未记载 |
| 115 | 运维监控 | `gw_reader/gui/SHM.cpp`、`cfg-tools.cpp`、`rload.cpp`、`TinyXML/` | 网关数据读取器图形工具、配置工具与 XML 解析库 | 2002-09-18 | 未记载 | 未记载 |
| 116 | 运维监控 | `smsomc/src/OMC.cpp/.h`、`InsertQueue.cpp`、`ReadQueue.cpp`、`DeleteQueue.cpp` | 短信运维中心服务与消息队列操作 | 约 2003-05-28 | 未记载 | 未记载 |
| 117 | 运维监控 | `smsomc/src/TUdp.cpp`、`smsomc_check.cpp`、`smsomc_files.cpp`、`smsomc_timer.cpp` | UDP 通信、服务检查、文件管理与定时任务 | 约 2003-05-28 | 未记载 | 未记载 |
| 118 | 运维监控 | `smsomc/install/`、`make_install.sh`、`run.sh`、`stop.sh`、`omc.xml` | 运维中心安装、启停与配置文件 | 约 2003-05-28 | 未记载 | 未记载 |
| 119 | 运维监控 | `vs2/common/ErrorHandle.cpp/.h`、`PunPack.cpp/.h`、`Message.cpp/.h` | OMC 2.0 公共错误处理、报文打包解包与消息对象 | 约 2002-07 | Zhao Shutao | Linux Lin（2002-07 CVS 标记） |
| 120 | 运维监控 | `vs2/task/check_task.cpp`、`task_timer.cpp`、`vs2/omclog/` | 进程检查、定时任务与共享内存运维日志组件 | 约 2003-04～2003-06 | Zhao Shutao | Linux Lin |
| 121 | 运维监控 | `vslink/` | 短信网关与业务中间件之间的通信接口及安装脚本 | 约 2003-04～2003-05 | 未记载 | 未记载 |
| 122 | 运维监控 | `log/smeflow/*.svc` | 短信执行流程日志样例业务脚本（含彩信、退订、计费、话务等） | 约 2003-07～2004-06 | 未记载 | 未记载 |

### 9. 其他留存（others，37 个文件）

| 序号 | 涉及系统 | 文件／目录 | 功能描述 | 建立时间 | 建立者 | 修改者 |
|---|---|---|---|---|---|---|
| 123 | 安装部署 | `binaries/exe/exe/setup.exe`、`gui-setup.exe`、`conf-setup.exe`、`gw-setup.exe` | 系统、图形界面、配置与网关安装程序 | 约 2002-12～2003-08 | 未记载 | 未记载 |
| 124 | 运维shell | `legacy_shell_dotfiles/.bashrc`、`backup.sh`、`killprocess`、`startprocess`、`signal.txt` | 历史 shell 环境配置、备份与进程启停、信号说明 | 约 2002-05～2004-06 | 未记载 | 未记载 |
| 125 | 运维shell | `legacy_shell_dotfiles/backup/smmid/`、`ORACLE create database manual.doc`、`middleware.txt`、`改进建议.txt` | 旧环境备份、Oracle 建库手册、中间件说明与改进建议 | 约 2002～2004 | 未记载 | 未记载 |
| 126 | 测试代码 | `test_code/dllfunc.c`、`test.c`、`testdll.c`、`testmap.cpp`、`testthread.cpp`、`zst/MyTest.cpp` | 动态库、映射、线程与综合测试程序 | 约 2002-07-19 | 未记载 | 未记载 |

### 10. 平台与第三方组件（platform，3019 个文件）

| 序号 | 涉及系统 | 文件／目录 | 功能描述 | 建立时间 | 建立者 | 修改者 |
|---|---|---|---|---|---|---|
| 127 | 短信协议接口 | `api/linux_api/include/`、`package/` | Linux 侧 SGIP 协议头文件与实现（消息包、业务、通信、查询） | 约 2002-07～2002-08 | 未记载 | 未记载 |
| 128 | 短信协议接口 | `api/linux_api/demo/submit.cc`、`makefile` | 短信提交接口调用示例与编译文件 | 约 2002-07 | 未记载 | 未记载 |
| 129 | 安装部署 | `deployment/installer/README`、`backup.sh` | 安装包清单说明：建库、SQL、前端、中间件、网关与接口 | 2002-11-20 | 未记载 | 未记载 |
| 130 | 数据库平台 | `deployment/update/sp_get_longnb_info_gunicom.sql` | 联通号码信息查询存储过程更新脚本 | 约 2003 | 未记载 | 未记载 |
| 131 | 认证计费（第三方） | `third_party/freeradius/freeradius-0.5/`、`0.7.1/`、`0.8/` | FreeRADIUS 认证计费服务器三个历史版本及管理界面 | 约 2001-11～2003 | FreeRADIUS 项目 | 各版本原始维护者 |
| 132 | 协议栈（第三方） | `third_party/rtp_vovida/rtp/`、`util/`、`tools/` | Vovida RTP／VoIP 协议栈、工具类与测试程序 | 约 2002～2004-05 | Vovida Networks, Inc. | 原始维护者 |
| 133 | XML 解析（第三方） | `third_party/rtp_vovida/contrib/libxml-2.x/`、`libxml2.Linux.i686/` | libxml2 XML 解析库及文档 | 约 2002～2004 | libxml2 项目 | 原始维护者 |
| 134 | XML 解析（第三方） | `third_party/xml_engine/` | Xerces XML 解析器源码、头文件、工具与文档 | 约 2001～2002 | Apache 软件基金会／IBM | 原始维护者 |
| 135 | XML 解析（第三方） | `third_party/xmlparser_apache/release4/xmlparser/` | Release 4 使用的 Apache XML 解析器 | 约 2002 | Apache 软件基金会 | 原始维护者 |
| 136 | XML 解析（第三方） | `third_party/tinyxml/` | TinyXML 轻量解析器源码、工程与测试界面 | 约 2002～2003 | Lee Thomason | 原始维护者 |

### 11. 终端侧代码与素材（terminal，39 个文件）

| 序号 | 涉及系统 | 文件／目录 | 功能描述 | 建立时间 | 建立者 | 修改者 |
|---|---|---|---|---|---|---|
| 137 | 终端／PDA | `palm/PalmGame.c`、`newPalmGame.c`、`test.c`、`printinfo.h` | Palm 终端游戏与打印测试程序 | 约 2003 | 未记载 | 未记载 |
| 138 | 终端／PDA | `palm_legacy/palm/Palm9581.c`、`insurance.c`、`PalmGame.c`、`9581.sh`、`pg.sh` 等 | 旧版 Palm 终端业务程序与配套 shell 脚本 | 2003-05-15 | 未记载 | 未记载 |
| 139 | 终端素材 | `ringtone_assets/smmid/pic/*.otb`、`smmid/ring/*.ott` | 短信 magic 图片与铃声参数素材 | 约 2002-12～2003-06 | 未记载 | 未记载 |
| 140 | 终端素材 | `ringtone_assets/8000.otb`、`ring.ota`、`ring01.rtx`、`t1～t3.otb` | OTA 铃声与图片素材样例 | 约 2003 | 未记载 | 未记载 |
| 141 | 终端素材 | `ringtone_assets/test/test.msf`、`test.smp`、`test.svc` | 终端素材测试用业务脚本与流程文件 | 约 2003 | 未记载 | 未记载 |

## 三、可考的开发者与时间线

| 署名 | 主要贡献 | 可考时间 |
|---|---|---|
| curber | 短信业务中间件核心、业务设计器／SCE 流程元素、SMGP 报文组件 | 2002-06～2003-11 |
| 郑建兵 | SGIP 网关程序与协议库，序列号生成逻辑修正 | 2003-07 |
| lauhwa | BOSS 计费存储过程 | 2003-07 |
| zhst | 彩信发送支持、SMP／SME 的 CSendMMS 扩展 | 2003-11 |
| Zhao Shutao | OMC 2.0 公共组件 | 2002-07 |
| Linux Lin | 彩信／短信网关公共库、数据库访问层与变更记录 | 2002-05～2003-06 |
| chwzh | 彩信网关调度与上下行监控模块的 CVS 提交者 | 2003-10 |
| Gregor | GO 图形库头文件署名 | 约 1997～1999 |
| Cony Chen | 归档基线、脱敏、去重清理与存储索引整理 | 2026-11～2026-12 |

- 1997-10：GO 图形库中最早留存的文件时间。
- 2002-03：信息平台接口与客户端示例。
- 2002-05～2002-06：彩信／短信网关公共库、短信业务中间件主体。
- 2002-11：业务设计器 SCE 与 SCE 1.1。
- 2003-02～2003-12：彩信网关 Java 实现与业务脚本。
- 2003-07：SGIP 网关与协议库、BOSS 计费存储过程。
- 2004-05～2004-06：归档中最后的自研文件时间。
- 2026-11-21：归档基线、口令脱敏与版权头整理；2026-12-11：去重清理并完成存储索引。

## 四、核查建议

- 需要逐文件路径、大小与哈希时，直接查阅 `archive_management/tracking/storage_index.tsv`；完整性基线为 `baseline.tsv`。
- 原始 `.doc` 设计文档为旧格式二进制文件，需使用兼容软件打开；本清单依据文件名与同目录资料归纳其功能。
- 源码中大量文件仅带归档版权头而无原始作者信息，表中“未记载”即表示仓库内无可核实署名；归档提交者 Cony Chen 不代表原始开发者。
- 第三方目录的版权归各自权利人所有，详见 `archive_management/repo_meta/NOTICE` 与原目录声明。
