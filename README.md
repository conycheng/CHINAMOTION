# 01.06.CM.Cmmail — CMMAIL 邮件系统归档

> 当前路径：`E:\Code\01.06.CM.Cmmail`（历史路径 `01.03.CM.Cmmail`，旧路径仅用于历史引用）
> 整理状态：完成第五轮整理；版权文案全量统一为 `Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`
> 历轮：去重合并、NetApp 外部资料移除跟踪、重复文件去重、Git 初始化、版权年份统一、补齐 GitHub 规范与跟踪设施、路径校正与 Git bundle 归档
> 当前规模：147 个归档文件（工作区，不含 `.git` 与跟踪设施；整理前 309 个）

## 1. 定位

China Motion IT Ltd.（润迅）的 CMMAIL 电子邮件系统的运维与开发文档归档，覆盖 Webmail、邮件网关、手机邮件配送、反垃圾邮件等主题。依据：`CMMAIL开发文档/cmmail表结构.doc`、`CMMAIL维护文档/cmmail系统管理员手册.doc`、`CMMAIL开发文档/WEBMAIL技术方案.doc`、`CMMAIL手机配送邮箱/CMMAIL和网关接口协议.doc`，以及 2001–2003 年的周维护日志。

这是一个**文档型归档**，不是可构建工程：没有 Java/JSP/EJB 目录，没有 `.sql` 脚本，也没有 `web.xml` / `build.xml`。

## 2. 文件构成（整理后）

| 类型 | 数量 | 说明 |
|---|---:|---|
| `.xls` | 68 | 维护日志、运营报表 |
| `.doc` | 48 | 手册、方案、协议、白皮书（含 2 组重复去重后） |
| `.txt` | 22 | 用户资料、技术笔记（21 `.txt` + 1 `.TXT`） |
| `.ppt` | 2 | 方案汇报（`介绍.ppt`、`新闻网.ppt`；NetApp 硬件资料已移除跟踪） |
| `.md` | 3 | 本说明、代码分析报告、整理记录 |
| `.html` | 2 | CALL 台页面（**唯一网页代码**） |
| `.c` | 1 | `viewpost.c`（**唯一 C 源码**） |
| 其他 | 1 | `LICENSE`（跟踪设施与 bundle 不计入归档资产） |

## 3. 目录结构

```
01.06.CM.Cmmail/
├── README.md                     # 本文件
├── 整理记录.md                    # 去重/版权/Git 操作与还原方法
├── LICENSE                       # China Motion IT Ltd. 版权声明（1992-2004）
├── .gitattributes                # 保留 GB18030/GB2312 + CRLF 原始字节
├── .gitignore                    # GitHub 规范忽略规则（含 reports/）
├── .github/
│   ├── ISSUE_TEMPLATE/bug_report.md
│   └── workflows/archive-tracking.yml  # 归档完整性 CI（push/PR/每周）
├── scripts/track_archive.sh      # 资产清单与跟踪报告生成器
├── tracking/baseline.tsv         # 资产基线（跟踪设施自身与 dist/ 不计入）
├── reports/                      # 运行生成的报告（gitignore，不入库）
├── cm.mail-代码分析报告.md         # 源码安全与结构分析
├── 顶层文档（手册/表结构/FAQ/硬件和软件...）
├── CMMAIL开发文档/                # 模板/模块设计/安装/表结构
├── CMMAIL其他文档/                # 现状、评估、白皮书、报价
├── CMMAIL收费可行性/
├── CMMAIL手机配送邮箱/            # 网关接口协议、手机提醒
├── CMMAIL维护文档/                # 手册/FAQ/数据库备份
├── CMMAIL邮件过滤/                # 反垃圾邮件报告 + 用户相关资料
├── CMMAIL资源和优化/              # 号码规划、机器状态、优化方案
├── CMMAILl维护日志/               # 2001 / 2002 / 2003 周报
```

> 原 `cmmail/` 重复树（159 文件）已消除：11 个独有 NetApp 文档曾并入顶层，第二轮整理中作为外部硬件资料从 Git 跟踪中移除（文件仍在历史 commit 与隔离区可查）；其余 148 个重复文件移入树外隔离区。

## 4. 源码入口

| 文件 | 说明 | 版权 |
|---|---|---|
| `CMMAIL维护文档/维护和功能/viewpost.c` | UNIX C / CGI 程序，`main()` 在 L280；外源 BBS 参考代码，含高危安全缺陷 | Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.（归档版权）；头部如实注明外源来源 |
| `CMMAIL资源和优化/CALL台号码.html` | FrontPage 3.0 生成的网页传呼表单 | Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. |
| `CMMAIL资源和优化/CALL－修改.html` | FrontPage 4.0 生成的网页传呼表单 | Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. |

三个代码文件均按原 GBK/GB2312 + CRLF 编码插入版权头，字节内容除头部外未改动。

## 5. 数据库线索

无 `.sql` 脚本。表结构线索在文档中：`CMMAIL开发文档/cmmail表结构.doc`、`CMMAIL收费可行性/CMMAIL记录用户资料的表.doc`、`CMMAIL资源和优化/数据库升级操作方案.doc`。

## 6. 整理与版本控制

**第一轮（2026-11-19 凌晨）**
- 去重合并：309 → 158 个文件；151 个文件（148 跨树重复 + 3 顶层散落副本）`mv` 到树外隔离区，**未使用 `rm`**。
- 零丢失核验：`158 + 151 = 309`，逐 MD5 分组无缺失，`ALL_OK=1`。
- 版权：3 个代码文件添加版权头；新增 `LICENSE`。
- Git：已初始化仓库并完成首次提交（含 `.gitignore`）。

**第二轮（2026-11-19）**
- NetApp：11 个外部硬件文档从 Git 跟踪中移除（`git rm --cached`，文件仍可从历史 commit 恢复）。
- 去重：2 组重复文件各保留一份，另一份 `mv` 到树外隔离区（保留相对路径）。
- 版权：全量统一为 `Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`——3 个代码文件头部（按 GB18030 + CRLF 字节级改写，删除冗余中文版权行）、`LICENSE`、`README.md`、`整理记录.md`；全树旧年份版权串残留为 0。
- 零丢失核验：`148（工作区）+ 2（本轮隔离）= 150（基线）`，`MOVE_ALL_OK=1`、`ENCODING_OK=1`、重复组为 0。
- 完整操作明细与还原命令见 [`整理记录.md`](./整理记录.md)。

**第三轮（版权年份）**
- 版权起始年份由 1995 提前至 1992，目标文案 `Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.` 覆盖 6 个文件、11 处；仅改工作区，未改写 Git 历史。

**第四轮（GitHub 规范与跟踪）**
- 新增 `.gitattributes`（`* -text`，保留 GB18030/GB2312 + CRLF 原始字节，二进制资源禁 diff/merge）。
- 新增 `scripts/track_archive.sh`：生成 `reports/archive-manifest.tsv`（路径/字节/SHA-256）与 `reports/tracking-report.md`，含结构校验、基线漂移、版权合规计数、资产策略检查。
- 新增 `.github/workflows/archive-tracking.yml`：push/PR/每周一 03:00 UTC/手动触发，上传报告 Artifact（保留 90 天），`contents: read`。
- 新增 `tracking/baseline.tsv`（149 项资产基线）；`.gitignore` 排除 `reports/`。
- 本地实测：149 资产 / 8.2 MiB，结构 13/13 OK，漂移 added=0 modified=0 removed=0，版权合规 6 文件，工作区干净。

**第五轮（2026-12-07：路径校正、规范补齐与 Git 仓库归档）**
- 全树扫描 149 个受检文件：空文件 0、重复组 0、垃圾/备份/日志 0、编译产物与依赖包 0；
  前四轮清理结论成立，本轮**未删除或隔离任何文件**。
- 基线核对发现 `.gitignore`、`.gitattributes` 仅被基线记录、磁盘缺失，已重建；
  另补齐 `NOTICE.md`、`SECURITY.md`、`CHANGELOG.md`、`CONTRIBUTING.md`、
  `CODE_OF_CONDUCT.md`、`.editorconfig`、Issue 模板与归档跟踪 CI。
- 初始化 Git 仓库（分支 `main`），归档资产与规范文件全部入库；
  `dist/` 纳入资产跟踪排除口径，规避 bundle 自引用漂移。
- README、整理记录、代码分析报告、LICENSE 与跟踪脚本中的当前路径统一为 `01.06.CM.Cmmail`。

### 跟踪脚本用法
```bash
bash scripts/track_archive.sh      # 生成本地报告到 reports/
# 资产变更后刷新基线：
cp reports/archive-manifest.tsv tracking/baseline.tsv && git add tracking/baseline.tsv
```

## Git 仓库与归档包（2026-12-07）

- 仓库分支 `main`，全部归档资产与规范文件纳入版本控制。
- 完整仓库归档包：`dist/CM_Cmmail.bundle` + `dist/CM_Cmmail.bundle.sha256`（3.7 MiB，含完整历史至 `131cf01`）；
  恢复：`git clone dist/CM_Cmmail.bundle <目录>`。
- SHA-256：`076f9a14e6462fb53f8ff7471f3005ff2c59885e5ca700e40bff6aed0a4ef501`；
  `git bundle verify` 通过并完成克隆还原测试。
- bundle 属仓库自身导出产物，已从资产跟踪口径中排除；bundle 无法包含生成它自身的后续提交，属预期。

## 7. 约定与安全提示

- 源码/配置保留原始 GBK 字节；Markdown 文档为 UTF-8。
- 本子系统以检索与取证为目的，**不承诺可编译或可部署**。
- `viewpost.c` 存在栈溢出、格式化字符串、路径遍历、XSS 等 4 类高危漏洞，禁止编译、部署或复用；详见 `cm.mail-代码分析报告.md`。
- `CALL台号码.html` / `CALL－修改.html` 的 `passwd` 为表单密码字段（非泄露明文），但通过 HTTP 明文提交，仅作历史研究。


## 8. 第六轮（2026-12-12）：Office 格式升级、去重复核与版权统一

> 当前实际路径：`C:\Code\01.06.CM.Cmmail`（历史文档中的 `E:\Code` 为当时路径，仅作引用）。

### 8.1 去重复核（解读 + 内容级判定）

- 全树 161 个文件按 SHA-256 分组：归档资产中**完全重复组为 0**；唯一同哈希组是
  `reports/archive-manifest.tsv` 与 `tracking/baseline.tsv`（前者为脚本生成报告，且 `reports/` 不入库，非资产重复）。
- 4 组"名称相近/同大小"的疑似重复，逐一抽取正文做内容级比对，**均判定为不同内容，未删除**：
  | 组 | 判定 | 依据 |
  |---|---|---|
  | `cmmail操作员手册.doc`（根 / `CMMAIL维护文档/`） | 不同版本 | 相似度 0.59；一份含"用户开户"章节，另一份按"功能/登录方法/主要操作"编排 |
  | `model.xls`（`CMMAILl维护日志/2001/` / `CMMAIL资源和优化/`） | 不同资料 | 相似度 0.45，单元格内容不同 |
  | `sztestmail.txt` / `sztestmail1.txt` | 不同邮件样本 | 相似度 0.20，特征码与收件人集合不同 |
  | `user_marshall.txt` / `user_marshall-1.txt` | 不同快照 | 相似度 0.13，邮件数量 230 vs 360、正文不同 |
- 118 个 Office 文件转新格式后再次逐份抽文本做两两相似度检测（阈值 0.88）：**近似重复对 0**。
  历史前五轮的彻底去重结论成立，本轮**未删除任何重复或疑似重复文件**。

### 8.2 Office 2003 及以下格式升级

- 将全部 118 个旧格式文件转换为最新 OOXML 格式：`.doc → .docx`（48）、`.xls → .xlsx`（68）、`.ppt → .pptx`（2）。
  使用 LibreOffice 7.x 无头批处理（明确指定过滤器），逐份校验主文档 part 存在；118/118 转换成功。
- 转换后在目标路径写入新文件，旧文件以 `mv` 方式移入树外隔离区
  `C:\Code\.cmmail_trash_20261212\office_old\`（保留原相对路径，可逐条还原），
  清单见 `C:\Code\.cmmail_trash_20261212\MANIFEST_office_old.tsv`（含原名/字节数/新名/字节数/SHA-256）。
  工作树中旧格式文件为 0，新格式文件为 118。
- 完整性复核：118/118 通过 ZIP CRC 与主 part 校验；118/118 可被 python-docx / openpyxl / python-pptx 正常解析。
- **2026-12-12 补充**：应用户要求，隔离区 `C:\Code\.cmmail_trash_20261212\office_old\` 中的 118 个旧格式副本已彻底删除；
  唯一恢复来源为全量备份 `C:\Code\01.06.CM.Cmmail.backup-before-office-20261212\`（删除前已逐字节核验 118/118 一致）。
  清单 `MANIFEST_office_old.tsv` 作为历史记录保留（记录旧名→新名映射与哈希，副本本身已不存在）。
- `.gitattributes` 增补 `*.docx/.xlsx/.pptx` 二进制规则（旧格式规则保留，便于历史检出）。

### 8.3 版权统一

- 目标文案：`Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`
- 4 个 Markdown 文档（`CODE_OF_CONDUCT.md`、`CONTRIBUTING.md`、`SECURITY.md`、`cm.mail-代码分析报告.md`）
  在标题下补入版权行；`viewpost.c`、2 个 HTML、`scripts/track_archive.sh`、`LICENSE`、`NOTICE.md`、
  `README.md`、`CHANGELOG.md`、`整理记录.md` 原已含目标串，保持不变。
- 118 个新格式 Office 文件在 OOXML 文档属性 `dc:description` 写入统一版权（**仅文档属性，不改正文、不改作者**）。
- 复核：文本类目标文件 12/12 含目标串；OOXML 118/118 含目标串；旧年份版权变体残留 0。
  页面内嵌的 `Copyright 1999-2000` 页脚、`cmmail需要修改的地方.txt` 的 `Copyright(c)2000` 属历史页面/资料原文，
  按保真原则保留（不构成仓库版权声明）。

## 9. 全目录逐文件清单（中文）

> 列表列：涉及系统 / 功能描述 / 建立时间 / 建立者 / 修改者；各子目录另有同名 `readme.md` 详表。

### 9.1 根目录文件

| 文件 | 涉及系统 | 功能描述 | 建立时间 | 建立者 | 修改者 |
|---|---|---|---|---|---|
| .editorconfig | 归档管理 | 编辑器统一配置 | 2026-12 | 归档整理者 | 归档整理者 |
| .gitattributes | 归档管理 | 保留 GB18030/GB2312+CRLF 原始字节，二进制资源禁 diff/merge | 2026-12-07 | 归档整理者 | 2026-12-12 增补新 Office 格式 |
| .gitignore | 归档管理 | 忽略跟踪报告与临时文件 | 2026-12-07 | 归档整理者 | 归档整理者 |
| CHANGELOG.md | 归档管理 | 归档仓库自身的整理变更记录 | 2026-11-19 | 归档整理者 | 2026-12-12 归档整理者 |
| cm.mail-代码分析报告.md | 代码 | 源码安全与结构分析报告（viewpost.c 高危缺陷与两个 HTML 页面） | 2026-11-18 | 归档整理者 | 2026-12-12 脱敏补记 |
| CMMAIL FAQ问题集.docx | 运维/开发文档 | 常见问题集（FAQ） | 2000 | China Motion 运维部 | 未记录 |
| cmmail操作员手册.docx | 运维/开发文档 | 操作员手册（登录/用户管理，结构化编排版本） | 2001 | China Motion 运维部 | 未记录 |
| CMMAIL硬件和软件.docx | 运维/开发文档 | CMMAIL 硬件与软件环境说明 | 2000 | China Motion 运维部 | 未记录 |
| CODE_OF_CONDUCT.md | 归档管理 | 归档协作行为准则 | 2026-12 | 归档整理者 | 归档整理者 |
| CONTRIBUTING.md | 归档管理 | 归档贡献指南（保真、可检索、可追溯） | 2026-12 | 归档整理者 | 归档整理者 |
| LICENSE | 归档管理 | China Motion IT Ltd. 版权与第三方内容声明 | 1992-2004 | China Motion IT Ltd. | 归档整理者 |
| NOTICE.md | 归档管理 | 归档范围、主体与版权声明说明 | 2026-11-19 | 归档整理者 | 归档整理者 |
| README.md | 归档管理 | 项目总览：系统定位、目录结构、整理状态与校验结论 | 2026-11-19 | 归档整理者 | 2026-12-12 归档整理者 |
| SECURITY.md | 归档管理 | 安全政策、已知高危内容与脱敏规则 | 2026-11-19 | 归档整理者 | 2026-12-12 补充脱敏规则 |
| 整理记录.md | 归档管理 | 历轮去重、版权、格式升级与还原方法的操作记录 | 2026-11-19 | 归档整理者 | 2026-12-12 归档整理者 |

### 9.2 各子目录

- [`CMMAIL开发文档/readme.md`](./CMMAIL开发文档/readme.md) — WEBMAIL 技术方案、表结构、模块设计与安装文档
- [`CMMAIL其他文档/readme.md`](./CMMAIL其他文档/readme.md) — 系统现状评估、设备报价与方案汇报
- [`CMMAIL收费可行性/readme.md`](./CMMAIL收费可行性/readme.md) — 邮件系统收费可行性与资费分析
- [`CMMAIL手机配送邮箱/readme.md`](./CMMAIL手机配送邮箱/readme.md) — 手机配送邮箱与网关接口协议、功能开发与测试
- [`CMMAIL维护文档/readme.md`](./CMMAIL维护文档/readme.md) — 管理员/操作员/用户手册、FAQ、数据库备份与功能说明
- [`CMMAIL资源和优化/readme.md`](./CMMAIL资源和优化/readme.md) — 号码规划、机器状态、资源统计与系统优化方案
- [`CMMAIL邮件过滤/readme.md`](./CMMAIL邮件过滤/readme.md) — 反垃圾邮件报告、检查表与用户邮件样本
- [`CMMAILl维护日志/readme.md`](./CMMAILl维护日志/readme.md) — 周维护日志（2001–2003），按年度归档
- [`scripts/readme.md`](./scripts/readme.md) — 归档完整性跟踪脚本
- [`tracking/readme.md`](./tracking/readme.md) — 归档资产基线清单
