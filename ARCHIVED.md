# 归档声明

> 归档日期：2026-12-12  
> 仓库：`conycheng/CM_Dms`（GitHub 已启用 Archive，远端只读）  
> 本地路径：`C:\Code\01.02.CM_Dms`  
> 归档状态：**已归档，不再接受业务变更、构建或部署**

## 1. 归档范围

润讯（China Motion）DMS 视聆通代收费系统（1998–1999，PowerBuilder 6 + Oracle 7/8）历史代码归档，
包含 `sql/` 存储过程、`pbl/` 与 `program/` 下的 PowerBuilder 源码库与运行产物、`docs/` 文档，
以及根目录的说明、版权、安全、脱敏清单与核验文件。
`reports/`、`dist/` 按既有 `.gitignore` 规范不入库。

本仓库仅用于历史检索与取证，不代表可运行系统：依赖 32 位 Windows、PB6 运行时与 Oracle 客户端，
现代环境已基本无法直接编译或运行。

## 2. 归档状态

- Git 历史已清除，仓库仅保留一个空提交消息的根提交；旧提交不可从本仓库恢复。
  最近一次根提交基于当前工作树重建，并已删除 `.github/`（含归档跟踪 CI）。
- 远端 GitHub 仓库已设为 archived；本地工作树文件已设为只读，`.git` 保留可读写
  以便读取历史与核验。
- 明文口令 / 连接串已替换为 `__SET_AT_DEPLOY__`，终端 ID / TNS 节点 / 机器名 / 用户名 /
  Oracle SID 分别替换为 `[REDACTED_*]` 占位符；`docs/DMS.docx` 元数据中的历史作者名以
  等长 `*` 掩码替换。二进制资产（`.PBL/.PBD/.EXE`）不在脱敏范围，内部可能仍含历史连接信息。
  具体处置见 `SECURITY.md` 与 `脱敏清单.md`，不得在回填时将真实值入库。
- 版权声明统一为 `Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`。
- 归档资产基线为 `tracking/baseline.tsv`（38 项），`reports/` 下的跟踪报告按 `.gitignore` 不入库。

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
> 复核前需先临时解除 `reports/` 目录及其文件的只读属性，或复制到可写目录运行。

归档前复核基线：归档资产 38 项，基线漂移 `新增 0 / 移除 0 / 变更 0`（`DRIFT_OK`）。
版权：源码 / 脚本 20/20 精确含目标行 1 次；凭据复核明文残留 0 处。
