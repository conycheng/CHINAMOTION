# 归档声明

> 归档日期：2026-12-12  
> 仓库：`conycheng/CM_eBMS`（GitHub 已启用 Archive，远端只读）  
> 本地路径：`C:\Code\01.00.CM.eBMS`  
> 归档状态：**已归档，不再接受业务变更、构建或部署**

## 1. 归档范围

润讯（China Motion）eBMS 业务管理系统（J2EE / WebLogic / Oracle）历史源码归档，
包含 `Cms/`、`ebms_code/`、`ebms_gsm/` 三个源码与需求目录，以及根目录的说明、
版权、安全与核验文件。`reports/`、`snap/`、`dist/` 按既有规范不入库。

本仓库仅用于历史检索与取证，不代表可运行系统：依赖 jar 已隔离，页面编码为 GB2312，
鉴权与传输机制属于早期实现。

## 2. 归档状态

- Git 历史已清除，仓库仅保留一个空提交消息的根提交；旧提交不可从本仓库恢复。
- 远端 GitHub 仓库已设为 archived；本地工作树文件已设为只读，`.git` 保留可读写
  以便读取历史与核验。
- 明文口令已替换为 `__SET_AT_DEPLOY__`，内部地址已替换为 `__SET_AT_DEPLOY_IP__`；
  二进制例外使用等长掩码。具体处置路径见 `SECURITY.md`，不得在回填时将真实值入库。
- 版权声明统一为 `Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`。
- 上传包位于 `dist/`：`CM_eBMS.bundle`、`CM_eBMS_source.zip`、`CHECKSUMS.md`
  及对应 `.sha256` 清单，均不入库。

## 3. 恢复方式

- 远端：在 GitHub 仓库设置中取消 Archive 后即可恢复写入。
- 本地：去除工作树文件的只读属性（Windows 可执行
  `Get-ChildItem -LiteralPath . -Recurse -Force -File | Where-Object { $_.FullName -notmatch '\\\.git\\' } | ForEach-Object { $_.IsReadOnly = $false }`），
  目录的只读属性一并移除；`.git` 无需处理。

## 4. 复核命令

```bash
python scripts/sanitize_credentials.py
python scripts/sanitize_internal_ips.py
python scripts/unify_copyright.py --dry-run
bash scripts/track_archive.sh
```

复核基线：凭据 `verified=5 problems=0`；内网地址 `files=0 replacements=0 problems=0`；
版权 `changed=0 errors=0`；跟踪报告漂移 `added=0 modified=0 removed=0`。
