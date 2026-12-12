# 变更日志

本仓库为历史代码归档。以下为归档整理与规范建设记录。

## 2026-12-12 — 安全脱敏、版权统一与中文文档补全

- 按 `SECURITY.md` 完成就地脱敏：两份 `sqlnet.log` 的内网 IP（26 处）改 `[REDACTED_IP]`，
  SID（85 处）/ HOST（91 处）/ USER（85 处）改 `[REDACTED_*]`；
  各 `ess.ini` 的 `ServerName` 数据库别名（30 处）改 `[REDACTED_HOST]`；
  `end.htm`/`notify.asp` 的内网地址改 `[REDACTED_IP]`；
  `compile_procdure.doc` 内 IP 与服务器名以 UTF-16LE 等长 `*` 掩码（3 处）。
- 补充脱敏（终检补漏）：`sqlnet.log` 中无 `@` 前缀的裸别名与 TNS `KEY=` 值（如 szdbs2/szdbs）、
  `web/minicorp/email.htm` 的联系人邮箱用户名，改 `[REDACTED_HOST]` / `[REDACTED_USER]`。
- 源码/脚本/网页统一版权行 `Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`（162 处）。
- 编制各级中文 `readme.md`（根目录 + Doc/Program/pbl/web/scripts/tracking/reports/dist），
  以列表逐文件说明功能、涉及系统、建立时间、建立者、修改者。
- 编制 `readme_memo.docx`：系统简介、总体架构图、业务流程图、技术框架图，
  三张图以原生矢量 SVG 嵌入（含高清 PNG 回退），字体放大、无损缩放。
- 新增 `VERIFY_REPORT.md` 记录最终复核：脱敏残留 0、版权缺失 0。
- 以当前文件重建仓库（单根空消息提交），远端归档、本地只读。

## 2026-12-07 — 生成 Git 仓库文件（bundle）

- 生成 `dist/CM_Ess.bundle`（6.1 MB），含全部 2 次提交与 `refs/heads/main`，
  `git bundle verify` 校验通过；`dist/CM_Ess.bundle.sha256` 同步生成。
- 将 `dist/` 纳入资产跟踪排除口径（同 `reports/`，视为仓库导出产物），
  避免 bundle 自引用造成漂移；README 补充克隆/恢复命令。

## 2026-12-07 — 归档基线建立

- 按 GitHub 规范建立仓库结构：LICENSE、NOTICE、SECURITY.md、CHANGELOG.md、
  CONTRIBUTING.md、CODE_OF_CONDUCT.md、README.md、.gitignore、.gitattributes、
  .editorconfig、Issue 模板、CI 工作流。
- 初始化 Git 仓库（分支 `main`），255 个原始资产全部跟踪，原始字节未改动。
- 编写 README.md：还原系统定位（无线设备和基站管理系统 ESS）、C/S + B/S 双形态、
  PB 模块地图、ASP 页面功能、数据库与存储过程、安全提示。
- 新增 `scripts/track_archive.py`（及 `.sh` 包装）与 `tracking/baseline.tsv`，
  CI 在 push/PR 与每周定时运行漂移校验。
