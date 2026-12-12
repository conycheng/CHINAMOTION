# 变更日志

本仓库为历史代码归档。以下为归档整理与规范建设记录。

## 2026-12-12 — 安全脱敏、版权统一与中文文档补全

- 按 `SECURITY.md` 完成就地脱敏：`sql/adduser.sql` 口令改 `__SET_AT_DEPLOY__`；
  `program/TNSNAMES.ORA`、`program/sqlnet.log`、`sql/WS_FTP.LOG` 的 IP/SID/HOST/USER
  改 `[REDACTED_*]`；`doc/维修系统交接事项.doc` 敏感串 UTF-16LE 等长掩码。
- 源码/脚本统一版权行 `Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`（24/24）。
- 编制各级中文 `readme.md`（根目录 + bmp/doc/pbl/program/reports/scripts/sql/tracking/dist），
  以列表逐文件说明功能、涉及系统、建立时间、建立者、修改者。
- 编制 `readme_memo.docx`：系统简介、总体架构图、业务流程图、技术框架图，
  三张图以原生矢量 SVG 嵌入（含高清 PNG 回退），字体放大、无损缩放。
- 新增 `VERIFY_REPORT.md` 记录最终复核：明文残留 0、版权缺失 0。
- 以当前文件重建仓库（单根空消息提交），远端归档、本地只读。

## 2026-12-07 — 生成 Git 仓库文件（bundle）

- 生成 `dist/CM_Ers.bundle`（11 MB），含全部 2 次提交与 `refs/heads/main`，
  `git bundle verify` 校验通过；`dist/CM_Ers.bundle.sha256` 同步生成。
- 将 `dist/` 纳入资产跟踪排除口径（同 `reports/`，视为仓库导出产物），
  避免 bundle 自引用造成漂移；README 补充克隆/恢复命令。

## 2026-12-07 — 归档基线建立

- 按 GitHub 规范建立仓库结构：LICENSE、NOTICE、SECURITY.md、CHANGELOG.md、
  CONTRIBUTING.md、CODE_OF_CONDUCT.md、README.md、.gitignore、.gitattributes、
  .editorconfig、Issue 模板、CI 工作流。
- 初始化 Git 仓库（分支 `main`），188 个原始资产全部跟踪，原始字节未改动。
- 编写 README.md：还原系统定位（深圳润迅科技公司维修业务综合管理系统 ERS）、
  PB 模块地图、数据模型、与 BMS 的关系、安全提示。
- 新增 `scripts/track_archive.py`（及 `.sh` 包装）与 `tracking/baseline.tsv`，
  CI 在 push/PR 与每周定时运行漂移校验。
