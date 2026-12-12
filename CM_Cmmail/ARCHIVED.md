# 归档声明

> 归档日期：2026-12-12
> 仓库：`conycheng/CM_Cmmail`（GitHub 已启用 Archive，远端只读）
> 本地路径：`C:\Code\01.06.CM.Cmmail`
> 归档状态：**已归档，不再接受业务变更、构建或部署**

## 1. 归档范围

润迅（China Motion IT Ltd.）CMMAIL 电子邮件系统（1999–2003，早期 UNIX + CGI/Web + 关系数据库栈）的运维与开发文档归档，
覆盖 `CMMAIL开发文档/`（WEBMAIL 方案、表结构、模块设计、安装）、`CMMAIL维护文档/`（管理员/操作员/用户手册、FAQ、数据库备份）、
`CMMAIL其他文档/`（系统评估、报价、白皮书、汇报）、`CMMAIL手机配送邮箱/`（网关协议、功能开发与测试）、
`CMMAIL收费可行性/`、`CMMAIL资源和优化/`（号码规划、机器状态、优化）、`CMMAIL邮件过滤/`（反垃圾报告与取证样本）、
`CMMAILl维护日志/`（2001–2003 周报），以及根目录说明、版权、安全、核验文件与 `readme_memo.docx` 架构说明。
各级 `readme.md` 以中文列表逐文件说明功能、涉及系统、建立时间、建立者与修改者。
`reports/`、`dist/` 按 `.gitignore` 规范不入库。

本仓库仅用于历史检索与取证：真实代码仅 `viewpost.c`（外源 BBS 参考代码，含栈溢出、格式化字符串、路径遍历、XSS 等高危缺陷）与 2 个 CALL 台 HTML 页面，
禁止编译、部署或复用；依赖 Webmail/CGI 与早期邮件协议，现代环境无法直接运行。

## 2. 归档状态

- Git 历史已清除，仓库仅保留一个空提交消息的根提交；旧提交不可从本仓库恢复。
  旧 `.git` 与含旧历史的 `dist/CM_Cmmail.bundle` 已移出工作树，不作为恢复源。
- 远端 GitHub 仓库已设为 archived；本地工作树文件已设为只读，`.git` 保留可读写以便读取历史与核验。
- 明文口令改为 `__SET_AT_DEPLOY__`，内网 IP 改为 `[REDACTED_IP]`，身份证号改为 `[REDACTED_ID]`；
  明细见 `SECURITY.md`。邮件样本中的个人邮箱/手机号作为反垃圾取证核心数据按保真保留，仅限授权范围内检索取证。
- 原始 Office 2003 文件（`.doc/.xls/.ppt`）已升级为 `.docx/.xlsx/.pptx`，旧格式移出工作树并删除隔离副本；
  唯一恢复来源为全量备份 `C:\Code\01.06.CM.Cmmail.backup-before-office-20261212`（含旧格式原件）。
- 版权声明统一为 `Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`（文本 27/27、OOXML 119/119）。
- 归档资产基线为 `tracking/baseline.tsv`，`reports/` 下报告按 `.gitignore` 不入库。
- 复核结论见 `VERIFY_REPORT.md`：脱敏残留 0、版权覆盖 100%、无重复、无旧格式。

## 3. 恢复方式

- 远端：在 GitHub 仓库设置中取消 Archive 后即可恢复写入。
- 本地：去除工作树文件的只读属性（Windows 可执行
  `Get-ChildItem -LiteralPath . -Recurse -Force -File | Where-Object { $_.FullName -notmatch '\\\.git\\' } | ForEach-Object { $_.IsReadOnly = $false }`），
  目录的只读属性一并移除；`.git` 无需处理。

## 4. 复核命令

```bash
bash scripts/track_archive.sh
```

> 注意：本地工作树已设为只读，而该脚本会重写 `reports/` 下的报告文件。
> 复核前需先临时解除 `reports/`（及 `tracking/`）目录及其文件的只读属性，或复制到可写目录运行。

归档结果：提交 `49f431c8bb9b778033bf32e3b49b97c05256b7b0`（树 `5a0479ba...`，175 文件，消息为空，0 父）。
复核：基线漂移 0；脱敏残留 0；版权文本 27/27 + OOXML 119/119；本地远端逐 blob 一致（175/175）。
