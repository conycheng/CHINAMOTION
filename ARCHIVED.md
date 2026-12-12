# 归档声明

> 归档日期：2026-12-12  
> 仓库：`conycheng/CM_Ess`（GitHub 已启用 Archive，远端只读）  
> 本地路径：`C:\Code\01.04.CM_Ess`  
> 归档状态：**已归档，不再接受业务变更、构建或部署**

## 1. 归档范围

润讯（China Motion）ESS 无线设备和基站管理系统（2000 年前后，PowerBuilder 6 + Oracle 7.3 + ASP）历史代码归档，
包含 `Doc/` 的建表/过程/触发器 SQL 与业务设计文档、`pbl/` 的 11 个 PowerBuilder 源码库、
`Program/` 的编译分发库与运行配置、`web/minicorp/` 的 ASP 网页端与 PBD 部署副本，
以及根目录说明、版权、安全、核验文件与 `readme_memo.docx` 架构说明。
各级 `readme.md` 以中文列表逐文件说明功能、涉及系统、建立时间、建立者与修改者。
`reports/`、`dist/` 按 `.gitignore` 规范不入库。

本仓库仅用于历史检索与取证，不代表可运行系统：依赖 32 位 Windows（客户端 Windows 95）、
PB6 运行时与 Oracle 7.3，现代环境已基本无法直接编译或运行。

## 2. 归档状态

- Git 历史已清除，仓库仅保留一个空提交消息的根提交；旧提交不可从本仓库恢复。
  旧 `.git` 与含旧历史的 bundle 已移出工作树，不作为恢复源。
- 远端 GitHub 仓库已设为 archived；本地工作树文件已设为只读，`.git` 保留可读写
  以便读取历史与核验。
- 内网 IP / TNS 主机 / SID / 用户名 / 数据库别名分别替换为 `[REDACTED_*]` 占位符；
  `web/minicorp/ess_pbd/compile_procdure.doc` 中的 IP 与服务器名以 UTF-16LE 等长 `*` 掩码替换。
  口令字段本就为空；`login.asp` 的字符串拼接 SQL 为历史代码缺陷，按保真原则保留并在 `SECURITY.md` 说明。
  二进制资产（`.PBL/.PBD/.EXE/.DLL`）不在文本脱敏范围，内部可能仍含历史连接信息。
  具体处置见 `SECURITY.md`，不得回填真实值。
- 版权声明统一为 `Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`（源码/脚本/网页 162/162）。
- 归档资产基线为 `tracking/baseline.tsv`，`reports/` 下的跟踪报告按 `.gitignore` 不入库。
- 复核结论见 `VERIFY_REPORT.md`：脱敏明文残留 0 处、版权缺失 0 处。

## 3. 恢复方式

- 远端：在 GitHub 仓库设置中取消 Archive 后即可恢复写入。
- 本地：去除工作树文件的只读属性（Windows 可执行
  `Get-ChildItem -LiteralPath . -Recurse -Force -File | Where-Object { $_.FullName -notmatch '\\\.git\\' } | ForEach-Object { $_.IsReadOnly = $false }`），
  目录的只读属性一并移除；`.git` 无需处理。

## 4. 复核命令

```bash
python scripts/track_archive.py
```

> 注意：本地工作树已设为只读，而该脚本会重写 `reports/` 下的报告文件。
> 复核前需先临时解除 `reports/`（及 `tracking/`）目录及其文件的只读属性，或复制到可写目录运行。

归档前复核基线：基线漂移 `新增 0 / 移除 0 / 变更 0`（`DRIFT_OK`）。
版权：源码 / 脚本 / 网页 162/162 含目标版权行；凭据复核明文残留 0 处；本地远端逐 blob 一致。
