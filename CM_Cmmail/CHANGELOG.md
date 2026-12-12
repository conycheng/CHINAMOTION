# 变更记录 — CMMAIL 归档仓库

本文件记录**归档仓库自身**的整理变更。业务系统演进（1999–2003）见 README 的定位章节。
历史路径 `01.03.CM.Cmmail` 现已变更为 `01.06.CM.Cmmail`，文档中的旧路径仅作历史引用。

## [2026-12-07] — 路径校正、规范补齐与 Git 仓库归档

### 复核

- 全树只读扫描（149 个受检文件，含跟踪脚本与基线）：空文件 0、重复组 0、
  垃圾/备份/日志 0、编译产物与依赖包 0。前四轮清理结论成立，本轮**无需删除或隔离任何文件**。
- 归档资产 147 个（68 xls / 48 doc / 22 txt / 3 md / 2 ppt / 2 html / 1 c / 1 无扩展名），
  约 8.2 MiB；与基线核对发现 `.gitignore`、`.gitattributes` 仅被基线记录、磁盘缺失。

### Added

- 补齐磁盘缺失的 `.gitignore`、`.gitattributes`，并按兄弟项目口径补齐
  `NOTICE.md`、`SECURITY.md`、`CHANGELOG.md`、`CONTRIBUTING.md`、`CODE_OF_CONDUCT.md`、
  `.editorconfig`、`.github/ISSUE_TEMPLATE/bug_report.md`、`.github/workflows/archive-tracking.yml`。
- 初始化 Git 仓库（分支 `main`）并纳入全部归档资产与规范文件。
- 生成完整仓库归档包 `dist/CM_Cmmail.bundle` 与 `dist/CM_Cmmail.bundle.sha256`；
  `dist/` 纳入资产跟踪排除口径，规避 bundle 自引用漂移。
- 将 README、整理记录、代码分析报告、LICENSE 及跟踪脚本中的当前路径统一校正为 `01.06.CM.Cmmail`。

### Git bundle

- 生成 `dist/CM_Cmmail.bundle`（3.7 MiB，含完整历史至 `131cf01`）与 `dist/CM_Cmmail.bundle.sha256`；
  SHA-256 `076f9a14e6462fb53f8ff7471f3005ff2c59885e5ca700e40bff6aed0a4ef501`。
- `dist/` 排除出资产跟踪口径，避免 bundle 自引用漂移；bundle 无法包含记录它自身的后续提交，属预期。

### Verified

- `git bundle verify` 通过并完成克隆还原测试。
- 资产基线与磁盘一致，漂移 0；工作树干净。

## [2026-11-19] — 第四轮：GitHub 规范与跟踪设施

- 新增 `.gitattributes`（`* -text`，保留 GB18030/GB2312 + CRLF 原始字节）、
  `scripts/track_archive.sh`、`.github/workflows/archive-tracking.yml`、`tracking/baseline.tsv`（149 项）。
- 本地实测：149 资产 / 8.2 MiB，结构 13/13 OK，漂移 0，版权合规 6 文件。

## [2026-11-19] — 第三轮：版权年份统一

- 版权起始年份 1995 → 1992，目标文案 `Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`
  覆盖 6 个文件、11 处；未改写 Git 历史。

## [2026-11-19] — 第二轮：NetApp 移除与重复去重

- 11 个 NetApp 外部硬件文档从 Git 跟踪移除（内容仍在历史提交与隔离区）。
- 2 组重复文件各保留一份，另一份树外隔离；148 + 2 = 150，`MOVE_ALL_OK=1`、`ENCODING_OK=1`。

## [2026-11-19] — 第一轮：重复树合并

- 309 → 158 文件；151 个文件树外隔离（148 跨树重复 + 3 顶层散落副本），`ALL_OK=1`。
- 3 个代码文件按 GB18030 + CRLF 字节级插入版权头，保留原始编码与换行。

## 待人工确认

- 目录拼写 `CMMAILl维护日志` 多一个 `l`，为保持历史路径一致未重命名。
- `viewpost.c` 高危缺陷仅作归档研究，禁止编译、部署或复用。
- 仓库未配置远端；如需推送，需提供仓库 URL 与凭据。


## [2026-12-12] — 第六轮：Office 格式升级、去重复核与版权统一

- 解读全树并做 SHA-256 + 内容级双重去重复核；完全重复组 0、近似重复对 0，
  4 组疑似重复均判定为不同内容，**未删除任何文件**。
- 将 118 个 Office 2003 及以下文件升级为最新格式：48 `.doc`→`.docx`、68 `.xls`→`.xlsx`、2 `.ppt`→`.pptx`；
  旧文件 `mv` 到树外隔离区 `C:\Code\.cmmail_trash_20261212\office_old\`（保留相对路径，可还原）。
  118/118 通过 OOXML 结构与解析校验。
- 版权统一：4 个 Markdown 文档补版权行，118 个 OOXML 写入 `dc:description` 版权属性；
  文本 12/12、OOXML 118/118 覆盖，旧年份变体残留 0。
- `.gitattributes` 增补新格式二进制规则；基线 `tracking/baseline.tsv` 按当前资产刷新。

## [2026-12-12] — 补充：删除隔离区旧格式副本

- 应用户要求，彻底删除隔离区 `C:/Code/.cmmail_trash_20261212/office_old/` 中的 118 个 Office 2003 旧格式文件。
- 删除前已逐字节核验全量备份 `C:/Code/01.06.CM.Cmmail.backup-before-office-20261212/` 与隔离区 118/118 完全一致（路径集合与 SHA-256 均相同），作为唯一恢复来源保留。
- 工作树中旧格式文件为 0，新格式 118 个保持不变；`MANIFEST_office_old.tsv` 作为历史映射记录保留。


## [2026-12-12 下午] — 第九项治理：Git 规范、中文文档、脱敏、归档重建准备

- 解读目录与代码：文档型归档（真实代码 viewpost.c + 2 HTML），确认无重复、无旧格式残留。
- 安全脱敏：按 SECURITY.md 新增脱敏规则，处置 18 处（口令 2 / 内网 IP 14 / 身份证 2），残留 0。
- 编制 16 个中文 readme.md（根目录 + 15 子目录），142 行逐文件清单，含涉及系统/功能描述/建立时间/建立者/修改者。
- 编制 readme_memo.docx：架构图、业务流程图、技术框架图 3 张矢量高清 SVG（字体放大）原生嵌入 Word，附 PNG 回退。
- 版权统一：文本 27/27 + OOXML 119/119；最终复核 ALL_OK，见 VERIFY_REPORT.md。
