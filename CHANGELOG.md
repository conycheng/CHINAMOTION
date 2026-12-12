# 变更记录

## [2026-12-12] — 安全脱敏与归档收尾

- 按 `SECURITY.md` 与 `docs/凭据复核清单.md` 完成就地脱敏：WebLogic `appserverpasswd`、
  ecsFTP 硬编码口令、JDBC 用户/口令（UserDAO、mms_check_input、passwd.jsp）、
  Config.ini 的 FTP/DB 用户与 GBK 口令、外部主机、内外网 IP；
  口令统一 `__SET_AT_DEPLOY__`，用户/主机/SID `[REDACTED_*]`，IP `[REDACTED_IP]`。
- 版权复核：源码 465/465 含 `Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`（0 缺失）。
- 编制各级中文 `readme.md`；编制 `readme_memo.docx`（架构/业务流程/技术框架，原生嵌入式 SVG）。
- 新增 `VERIFY_REPORT.md`：脱敏明文残留 0、版权缺失 0。
- 以当前文件重建仓库（单根空消息提交），远端归档、本地只读。

本文件记录**归档仓库自身**的整理变更。业务系统演进（2001–2002）见 README 的定位章节。

## [2026-12-07] — 重复文件去重（覆盖 11-19 的“有意保留”结论）

### Changed

- 按 SHA-256 内容分组去重：同一内容只保留 1 个权威副本，隔离 236 个逐字节重复文件
  （跟踪范围 1093 → 857 文件，约 3.12 MiB）。隔离区 `E:\Code\.mBSS_trash\20261207_cleanup\`，
  含完整备份、逐项隔离副本、计划/清单/核验报告，全部保留相对路径，可反向还原。
- 权威副本规则：构建输入 `src/` > `mbss/WEB-INF/` > 专题目录 > `document/` > `images/` > 原型 >
  `src/wars/`（构建产物）> `src/jars/META-INF/` > 原型 `build/`；同级按路径字典序。
  `src/wars/` 由 `build-web.xml` 的 `prepare` 目标重建，判定为构建产物；
  `hk/prototype.css` 被 `hk/*.jsp` 相对引用，保留 hk 副本。
- 隔离分布：`wars/` 196、`document/` 12、`jars/META-INF/` 6、原型 `build/` 6、`web/` 5、
  原型其他 4、其余 7。被隔离的 `web/` 内重复项均为未被引用的占位 JSP/图片。
- `tracking/baseline.tsv` 刷新为 856 项（不含自身与 `dist/`），漂移 0；README 与整理记录同步更新。

### Verified

- 零丢失：清理前 1093 = 工作树剩余 857 + 隔离 236；逐项大小/SHA-256 比对全一致，`ALL_OK=1`。
- 前置校验：每个隔离文件的权威副本均存在且哈希一致；隔离后无残留重复组。
- 结构校验：`jar`/`class`/CVS/临时 WAR/备份文件均为 0；版权覆盖 520/520，校验结论 PASS。
- 未发现空文件、日志、临时文件或无效依赖包；重复文件是唯一可处置类别。

### Git bundle

- 去重后重建 `dist/CM_mBSS.bundle`（14 MiB），含完整历史至 `4c52b12`，
  `git bundle verify` 通过；SHA-256
  `774253611207caf537f34d0d47d671506110bcfd98d5b1615394ada2c52885bc`，
  同步更新 `dist/CM_mBSS.bundle.sha256`。旧 bundle 仅含 `2c25d00`，已过期。
- bundle 自引用限制：记录本次 bundle 的后续提交不在包内，属预期；`dist/` 已排除出资产跟踪口径。

### 保留事项

- `系统原型/mBSS/hk/WEB-INF/classes/` 的 Tomcat 示例 servlet 未删除：其 `WEB-INF/web.xml`
  仍声明/映射这些类，且 11-19 记录已列为待业务方确认，本次不做单方判定。

## [2026-12-07] — Git 仓库与 bundle 归档包

### Added

- 初始化 Git 仓库（分支 `main`），1093 个文件一次性纳入基线提交 `2c25d00`。
- 补齐 11-19 基线中记录但磁盘缺失的 5 个规范文件：`.gitignore`、`.gitattributes`、
  `.github/ISSUE_TEMPLATE/bug_report.md`、`.github/workflows/archive-tracking.yml`、
  `.github/workflows/validate.yml`；同步更新 `tracking/baseline.tsv` 中这 5 项的哈希。
- 生成 `dist/CM_mBSS.bundle` 与 `dist/CM_mBSS.bundle.sha256`，`git bundle verify` 校验通过。
- 将 `dist/` 纳入跟踪脚本排除口径（仓库导出产物，同 `reports/`），避免 bundle 自引用漂移。


## [2026-11-19] — 完整整理（隔离、版权、GitHub 规范化）

### Added

- Git 基线仓库（`git init`，原始源码 1088 文件一次性入库）。
- GitHub 标准设施：`.gitignore`、`.gitattributes`、`.editorconfig`、`.github/`（Issue 模板、
  `archive-tracking.yml`、`validate.yml` 工作流）、`CODE_OF_CONDUCT.md`、`CONTRIBUTING.md`、
  `SECURITY.md`、`LICENSE`、`NOTICE.md`。
- 归档跟踪设施：`scripts/normalize_copyright.py`、`scripts/track_archive.sh`、
  `tracking/baseline.tsv`（1092 项资产路径/字节数/SHA-256，已解除自引用哈希）。
- 导航文档：`docs/整理记录.md`（隔离清单与还原方法）、`docs/凭据复核清单.md`。

### Changed

- 隔离 706 个冗余文件至树外 `.mBSS_trash/20261119_0456/`，保留相对路径，零丢失 `ALL_OK=1`：
  - 3 份逐字节重复目录（`cm_mBSS/{src,clientTools,propotype/javaApp}`，577 文件）
  - WebLogic 临时 WAR 展开产物（126 文件）
  - 10 个空 CVS 元数据目录、4 个 `*.java~1~` 备份、2 个失效 `lib/README`
- 统一版权声明为 `Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`：
  19 个文件旧声明就地替换，701 个文件按类型字节级前置头部；覆盖 720 个源码文件（100%）。
- README 重写为归档基线导航，反映清理后目录结构与校验方式。

### Verified

- 残留检查全为 0：重复目录 / `_tmp_war_*` / `CVS/` / `*.java~1~` / `lib/README` / `*.jar` / `*.class`。
- 版权幂等：复跑 `normalize_copyright.py` 输出 `{'unchanged': 720}`。
- 编码保真：GBK 字节与 CRLF 换行抽样 100 个 Java 文件，100% CRLF、0 混合。
- 第三方声明保留：Sun 50 文件、Apache 20 文件、Apycom 2 文件原文未改。
- 223 组剩余同内容文件经甄别为部署快照 / 共享资源，按 GMSC 同类惯例有意保留，不删除。
- `bash scripts/track_archive.sh`：校验结论 PASS，版权 720/720。

### 待人工处置

- 凭据（路径+行号见 `docs/凭据复核清单.md`）：若公开仓库需先脱敏并轮换。
- `系统原型/mBSS/hk/WEB-INF/classes/` 混入 Tomcat 示例 servlet，建议业务方确认后处理。

## [2026-11-15] — 前轮整理

- 隔离 307 个非源码文件（依赖 jar 73、字节码 187、归档 7、VCS 30、日志 6 等），`ALL_OK=1`。
- 记录于原 README 第 7 节；本轮完整整理在此基础上继续。
