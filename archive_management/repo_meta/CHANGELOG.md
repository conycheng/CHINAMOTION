# 变更记录

## 2026-11-21 — 归档基线与源码纯化

- 对 `.svc` / `gw.ini` / `mms.prop` 中 78 处配置型口令赋值做行级脱敏，占位符 `<REDACTED:DB_PASSWORD>`；零残留校验通过，清单见 `00_doc/凭据脱敏清单.md`（不含明文值）。脱敏后重建单一干净提交，历史中不留明文。

- 隔离 2,082 个非源码/重复文件（408.5 MiB）到仓库外 `.mlogic_trash/20261121_212016/`；逐文件路径与 MD5 多重集核验通过（ALL_OK=1）。
- 类别：重复文件 850、编译产物及垃圾文件 628、无扩展名 ELF 二进制 86、旧 VCS/编辑器缓存 416、发布归档包 46、废弃目录 30、运行日志/core 25。
- 清理 279 个空目录；源树保留 2,757 个文件（36.9 MiB）。
- 第二轮复核补隔离残留编辑器备份 `Makefile~` 1 项。
- 为 1,134 个非第三方源码文件统一版权头：`Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`（新增 967、规范旧表述 167）。
- 第三方组件目录保留原始版权声明，未添加本仓库版权头。
- 补齐 GitHub 规范文件：README、LICENSE、NOTICE、CONTRIBUTING、SECURITY、CODE_OF_CONDUCT、.gitignore、.gitattributes、.editorconfig、.github 工作流与 Issue 模板。
- 建立归档跟踪：`scripts/track_archive.sh`、`tracking/baseline.tsv`、`reports/`（不入库）。
- 初始化 Git 仓库并提交基线。

> 逐文件明细与还原命令见 `00_doc/整理记录.md` 与 `00_doc/隔离清单.tsv`。
