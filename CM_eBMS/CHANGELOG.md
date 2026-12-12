# 变更记录

本文件记录**归档仓库自身**的整理变更。业务系统演进依据见 `README.md`。

## [2026-12-10] — 内网地址脱敏、目录名统一与上传包重建

### Added

- 新增 `scripts/sanitize_internal_ips.py`：字节级替换 RFC1918 私有地址为
  `__SET_AT_DEPLOY_IP__`，支持 `--dry-run` / `--fix`，并能重写被忽略 JAR 内
  Java class 常量池，无需重新编译。
- `.github/workflows/archive-tracking.yml` 在生成跟踪报告前新增三项校验：
  凭据脱敏、内网地址脱敏、版权 dry-run。
- `scripts/unify_copyright.py` 增加 `.py` 文件支持，受检代码文件由 2655 增至 2658。
- `README.md` 新增第 15 节，记录本轮处置与最终上传包口径。

### Changed

- 目录名按当前磁盘统一为 `Cms/` 与 `ebms_gsm/`；`scripts/track_archive.sh`
  必需路径校验、README 结构说明与
  `tracking/baseline.tsv` 同步采用当前磁盘名称。
- `SECURITY.md` 新增“内网地址”章节，仅记录路径与行号，不记录原地址值；
  明确 `127.0.0.1` 为回环地址、予以保留。
- `scripts/track_archive.sh` 改为自动选择 `python3` / `python`，并移除“归档仍保留明文口令”的过时提示。

### Removed

- 旧 `.git` 与旧 `dist/` 整体外置备份至
  `C:\Users\conyy\AppData\Local\Temp\ebms_pre_reinit_20261210_111833\`；
  当前目录重新 `git init`，仅保留一个基线提交，不延续旧历史。

### Verified

- 内网地址：12 个文本文件 23 处 + 1 个被忽略 JAR 中 2 个类 3 处，共 26 处替换；
  复跑 `files=0 replacements=0 problems=0`。
- 凭据：`verified=5 problems=0`；版权：`scanned=2658 already_unified=2658 changed=0 errors=0`。
- 新仓库入库文件 2,940 个；`tracking/baseline.tsv` 资产 2,928 行；
  bundle 可克隆、zip 可解压，二者均通过脱敏与版权复核。

## [2026-12-08] — 生成完整 Git 上传文件包

### Added

- 重新生成 `dist/CM_eBMS.bundle`（11.5 MiB，单提交 `2280969`，完整历史）与
  `dist/CM_eBMS.bundle.sha256`。
- 新增 `dist/CM_eBMS_source.zip`（15.0 MiB，2,846 个入库文件，不含 .git / snap / dist / reports）
  与 `dist/CM_eBMS_source.zip.sha256`，供网页上传。
- 新增 `dist/CHECKSUMS.md` 汇总文件 SHA-256、提交号与文件数。

### Removed

- 旧 bundle（2026-12-07，含明文口令的历史）及其校验文件隔离至
  `E:\Code\.ebms_backup_20261208\*.STALE_20261207`。

### Verified

- `git bundle verify` 通过；克隆还原后 1 提交 / 2,846 文件 / 工作树干净；
  版权 2655/2655、凭据核验 `verified=5 problems=0`、明文 0。
- zip `testzip()` 无损坏，解压 2,846 文件，抽查 `CMC.ini` 为占位符。

## [2026-12-08] — 历史明文凭据脱敏

### Changed

- 按 `SECURITY.md` 完成全部历史明文口令脱敏，统一替换为 `__SET_AT_DEPLOY__`：
  `CMC.ini` 的 `DB_USER` / `DB_PSWD`、`CMCStartup.java` 的 `setUser` / `setPassword`、
  `DBParams.java` 与 `DBParam.java` 的用户名/口令字段，共 8 处。
- `CMS/smallClient/smallclient.exe` 中 ODBC 连接串的 `UID` / `PWD` 以等长 `_` 掩码脱敏
  （二进制文件不可插入更长占位符，属文档化例外）；文件字节数保持不变。
- 更新 `SECURITY.md` / `README.md` 的凭据状态说明；重新生成 `tracking/baseline.tsv`。

### Added

- 新增 `scripts/sanitize_credentials.py`（幂等、`--dry-run`；仅替换凭据字面量，
  保留变量名、方法名、DTD 报文字段与登录表单字段名）。

### Verified

- `git grep` 复核历史口令字面量为 0；脱敏脚本复跑改动 0；二进制文件字节数不变。
- 以单提交重建仓库，Git 历史中不含明文；备份见 `E:\Code\.ebms_backup_20261208\`。

## [2026-12-08] — 版权统一、清理旧历史与重建仓库

### 背景

工作树中源码为 2002 年原始字节（多数文件无目标版权声明），而旧 `.git` 历史保留了上一轮
处理结果，二者不一致。按用户要求以**当前目录文件为准**，重做版权统一并清空历史。

### Changed

- 对 2655 个代码文件统一版权声明 `Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`：
  481 个已符合，新增/替换 2174 个（JSP 1234、Java 615、DTD 258、SQL 50、其他 17）。
  字节级写入，GBK 编码与 CRLF/LF 原貌不变；幂等复跑改动 0，旧 China-Motion 声明残留 0。
- 目录名恢复历史大小写：`Cms/` → `CMS/`、`ebms-gsm/` → `Ebms-GSM/`。
- 更新 `.gitignore`：排除 `snap/`（WebLogic 运行时快照，约 8000 项非项目资产）与
  `dist/`（旧仓库 bundle，含被清理的历史）。

### Added

- 新增 `scripts/unify_copyright.py`：幂等、字节安全的版权统一工具，支持 `--dry-run`；
  第三方 BEA / WebLogic / Sun 声明不删除。
- 重建 `tracking/baseline.tsv`，与当前入库资产逐项对应。

### Removed

- 删除旧 `.git`（6 个历史提交），以 `main` 分支单提交重建仓库，不保留旧历史。
  旧 `.git` 与基线外置备份于 `E:\Code\.ebms_backup_20261208\`。
- 当前磁盘上不存在的 12 个历史二进制文档（6 个 `CMS/document/*.doc`、
  3 个 `Ebms-GSM/*.doc`、`ebms_code/vno.ppt` 及 2 个调查表 `.doc`）未从历史恢复，
  保持与当前目录一致。

### Verified

- 目标版权声明覆盖 2655/2655 代码文件；旧声明残留 0；脚本复跑改动 0。
- 新仓库仅 1 个提交；跟踪脚本结构校验通过。

## [2026-12-07] — 路径校正、规范补齐与 Git 仓库归档

### 复核

- 目录由 `01.04.CM.eBMS` 变为 `01.00.CM.eBMS`，原 `.git` 未随目录保留；
  基线中的 `.gitignore`、`.gitattributes` 磁盘缺失。
- 全树扫描 2362 个受检文件：空文件 0、垃圾/备份/日志 0、编译产物与依赖包 0、
  跨快照重复 0。本轮未删除或隔离任何文件。
- 同快照内 71 组 / 189 个重复文件（约 180 KiB）经引用核查为逐交易 DTD、模块本地
  JSP 模板与不同包同名类，具有独立业务路径语义，继续保留并登记。

### Added

- 重建 `.gitignore`、`.gitattributes`，新增 `NOTICE.md`、`.github/ISSUE_TEMPLATE/bug_report.md`、
  `.github/workflows/archive-tracking.yml`；`scripts/track_archive.sh` 排除 `dist/*`。
- 初始化 Git 仓库（分支 `main`），生成 `dist/CM_eBMS.bundle` 与 SHA256 文件。
- README 中当前路径统一为 `01.00.CM.eBMS`，旧路径保留为历史引用。
- 恢复 `Cms/` → `CMS/`、`ebms-Gsm/` → `Ebms-GSM/` 的历史大小写并同步 Git 索引；
  1006 + 3 个文件逐项哈希一致，避免跨平台路径大小写造成的约 1012 项虚假漂移。

### Git bundle

- 生成 `dist/CM_eBMS.bundle`（4.3 MiB，含完整历史至 `e98dcdf`）及 `dist/CM_eBMS.bundle.sha256`；
  SHA-256 `eb1698e540800d374ea1b7bc904f576a34df4b6faae54bbc836a9b9e5df84181`。
- `dist/` 不计入资产基线；bundle 无法包含记录它自身的后续提交，属预期。

### Verified

- `git bundle verify` 通过并完成克隆还原测试。
- 资产基线与磁盘一致，漂移 0；工作树干净。

## [Unreleased]

### Verified — 2026-11-21 重复请求后的独立复核

- 只读重扫：垃圾/编译产物/依赖包 0、空文件 0、跨快照重复 0、代码版权覆盖 100%
  （目标声明命中 2292 个文件）、旧声明源码残留 0、跟踪漂移 `added=0 modified=0 removed=0`。
- AST 结构梳理：563 个 Java 文件解析 561 个类型（类 533 / 接口 28）、27 个包、
  1887 个非构造器方法、1450 个构造器、4283 个字段。
- 2 个解析失败文件经 JDK 21 `javac` 复核为上游遗留语法（缺分号 / Java 5 前 `enum` 标识符），
  按归档「源码字节未改」原则保留，不删除、不修改。

### Changed — 2026-11-21 文档口径订正

- `README.md`：文件计数统一为「工作区 2370 / 跟踪 2366 / 归档资产 2362 / 基线 2363 行含表头」，
  空目录清单补全为 6 处，新增第 12 节复核记录。
- `tracking/baseline.tsv`：同步刷新以覆盖 README/CHANGELOG 字节变化，漂移保持为 0。

### Changed — 2026-11-19 版权统一 1992-2004 / 复核补漏

- 全量统一版权声明为 `Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`，
  覆盖 1882 个 Java/JSP 与 405 个其他代码文件（共 2287 个）。替换 1722 处 `ChinaMotion`、
  237 处 `2001 China-Motion`、31 处 `2000 SHENZHEN CHINA MOTION` 等旧声明，并移除对应中文版权行。
- 隔离 1 个跨快照重复图片 `ebms_code/sourcecode/jsp/photo.gif`（3541 字节），
  保留 `CMS/source/image/photo.gif`；清单与还原命令见隔离区 `ISOLATION_REPORT.md`。
- 更新 `LICENSE` / `README.md` / `reports/整理报告-2026-11-19.md`，使文档与当前声明一致。

### Verified — 2026-11-19 版权统一复核

- 旧版权声明残留 0；目标声明覆盖 2287 个代码文件；幂等复跑改动 0。
- 业务字节归一化对比差异 0；GBK/UTF-8 解码失败 0；换行风格保持。
- 零丢失对账：2370 = 2369（树内）+ 1（隔离区），`MOVE_ALL_OK=1`。
- 未改写 Git 历史；改动前完整备份（含 `.git`）位于
  `/media/HuaWei-Pk/Mobile Code/Code/.ebms_trash/EBMS_PRE_1992_BACKUP_20261119/`。

### Changed — 2026-11-19 去重与版权声明

- **重复文件去重**：扫描全树 md5，将 331 个「跨快照对应路径完全相同」的
  `ebms_code/` 副本与 1 个空文件（`jsp/quickey.js`）移入树外隔离区
  `/media/HuaWei-Pk/Mobile Code/Code/.ebms_trash/`，按原相对路径保存、逐条可还原，
  零丢失核验 `ALL_OK=1`。同快照内不同路径的模板化业务文件（如各模块 `indexout*.jsp`、
  不同日期版本 DTD）内容虽同但用途不同，**一律保留**。
- **ChinaMotion 版权头**：为全部 1882 个源码文件（Java / JSP）添加版权注释，声明版权归
  ChinaMotion（深圳润迅信息技术有限公司）。已有历史英文版权声明的 160 个文件跳过；
  字节级写入保持 GBK 编码与原始业务字节不变，仅前置注释块，脚本幂等。
- **跟踪设施修复**：`scripts/track_archive.sh` 的漂移明细由 `head -50` 改为 awk 内部限行，
  修复大批漂移时在 `pipefail` 下的 SIGPIPE(141) 中断；刷新 `tracking/baseline.tsv`
  至 2363 项资产，重跑漂移归零。

### Verified

- Git 跟踪完整性：归档源码在初始化仓库时全量纳入索引；`.gitignore` 仅排除缓存、日志与
  本地凭据回填文件，不排除任何归档资产。
- 版权覆盖：1882 / 1882 源码文件含版权声明，GBK 解码失败 0，幂等复跑新增 0。
- 凭据处置状态见 `SECURITY.md`：历史明文口令仍保留在归档字节中，公开发布前须先处置。

## [2026-11-19] — GitHub 规范与跟踪建立

### Added

- GitHub 标准元文件：`LICENSE`、`CONTRIBUTING.md`、`SECURITY.md`、`CODE_OF_CONDUCT.md`、
  `.editorconfig`、`.gitignore`、`.gitattributes`、`.github/ISSUE_TEMPLATE/`、
  `.github/workflows/archive-tracking.yml`。
- 归档跟踪：`scripts/track_archive.sh`（资产清单 / 基线漂移 / 结构校验 / 凭据计数）与
  `tracking/baseline.tsv`。
- 建立 Git 仓库基线：2687 个归档文件，提交信息 `chore: 建立 eBMS 业务管理系统代码基线`。

### Changed

- `README.md` 更新当前路径，并补充「GitHub 规范与跟踪」章节。

## [2026-11-15] — 统一整理

- 隔离归档产物、依赖、native、日志等 77 个文件（约 11 MB）至树外隔离区，逐条可还原，
  零丢失核验 `ALL_OK=1`。源码与文档字节未改。

## [2002-2007] — 上游业务基线

- 润迅 eBMS 业务管理系统：采购、库存、销售、财务报表与 GSM 手机业务扩展。
- 技术栈：J2EE / Servlet + EJB 2.x、WebLogic、Oracle、Ant、gb2312 页面。
