# 归档声明

> 归档日期：2026-12-12
> 仓库：`conycheng/CM_mBSS`（GitHub 已启用 Archive，远端只读）
> 本地路径：`C:\Code\01.05.CM.mBSS`
> 归档状态：**已归档，不再接受业务变更、构建或部署**

## 1. 归档范围

润迅（China Motion）mBSS 移动综合业务管理系统（2001–2002，J2EE 早期栈 Servlet 2.3 + EJB 1.1 + WebLogic 6.1，自研 MVC，Oracle/Informix 双数据库）历史代码归档，
包含 `cm_mBSS/` 主源码树（`src/` 构建输入、`mbss/` 运行源、`clientTools/` 客户端工具、`propotype/` Java 客户端原型、`document/` 设计与需求文档）、
`docs/` 整理记录与凭据复核清单、`scripts/` 版权规范化与归档跟踪脚本、`tracking/` 资产基线，
以及根目录说明、版权、安全、变更、核验文件与 `readme_memo.docx` 架构说明（总体架构图、业务流程图、技术框架图，均为原生嵌入式 SVG）。
各级 `readme.md` 以中文列表逐文件说明功能、涉及系统、建立时间、建立者与修改者。
`reports/`、`dist/` 按 `.gitignore` 规范不入库。

本仓库仅用于历史检索与取证，不代表可运行系统：依赖 WebLogic 6.1 / Servlet 2.3 / EJB 1.1，现代环境已基本无法直接编译或运行。

## 2. 归档状态

- Git 历史已清除，仓库仅保留一个空提交消息的根提交；旧提交不可从本仓库恢复。
  旧 `.git` 与含旧历史的 `dist/CM_mBSS.bundle` 已移出工作树，不作为恢复源。
- 远端 GitHub 仓库已设为 archived；本地工作树文件已设为只读，`.git` 保留可读写
  以便读取历史与核验。
- 明文凭据按 `SECURITY.md` 与 `docs/凭据复核清单.md` 处置：口令统一改为 `__SET_AT_DEPLOY__`，
  用户 / 主机 / SID 改为 `[REDACTED_*]`，内外网 IP 改为 `[REDACTED_IP]`；
  `Config.ini` 中 GBK 口令以等长 `*` 掩码。
  JSP 中字符串拼接 SQL、口令以明文参数在 `.do` 请求中传递等为历史代码缺陷，按保真原则保留并在 `SECURITY.md` 说明。
  二进制资产（`.jar/.doc/.ppt/.vsd/.pdm/.cdm/.sws`）不在文本脱敏范围，内部可能仍含历史连接信息。
  具体处置见 `SECURITY.md`，不得回填真实值。
- 版权声明统一为 `Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`（源码/脚本/配置 465/465）。
- 归档资产基线为 `tracking/baseline.tsv`，`reports/` 下的跟踪报告按 `.gitignore` 不入库。
- 复核结论见 `VERIFY_REPORT.md`：脱敏明文残留 0 处、版权缺失 0 处。

## 3. 恢复方式

- 远端：在 GitHub 仓库设置中取消 Archive 后即可恢复写入。
- 本地：去除工作树文件的只读属性（Windows 可执行
  `Get-ChildItem -LiteralPath . -Recurse -Force -File | Where-Object { $_.FullName -notmatch '\\\.git\\' } | ForEach-Object { $_.IsReadOnly = $false }`），
  目录的只读属性一并移除；`.git` 无需处理。

## 4. 复核命令

```bash
bash scripts/track_archive.sh
```

> 注意：本地工作树已设为只读，而脚本会重写 `reports/` 下的报告文件。
> 复核前需先临时解除 `reports/`（及 `tracking/`）目录及其文件的只读属性，或复制到可写目录运行。

归档前复核基线：基线漂移 `新增 0 / 移除 0 / 变更 0`（`DRIFT_OK`）。
版权：源码 / 脚本 / 配置 465/465 含目标版权行；凭据复核明文残留 0 处；本地远端逐 blob 一致。
