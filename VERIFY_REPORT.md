# CM_Ess 归档最终复核报告

复核时间：2026-12-12 ｜ 复核范围：当前工作树全部文件（不含 .git）

## 1. 脱敏复核

按 `SECURITY.md` 规则复扫：明文口令、内网 IP、SID/HOST/USER、数据库别名、OLE 文档 UTF-16LE 敏感串。

**结果：0 处明文残留。** 内网 IP 为 `[REDACTED_IP]`，SID/HOST/USER/数据库别名均为 `[REDACTED_*]`，OLE 文档敏感串为等长 `*` 掩码。口令字段本就为空；`login.asp` 的 SQL 拼接为历史代码缺陷，按保真保留并在 SECURITY.md 说明。

## 2. 版权复核

统一版权行：`Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`

| 指标 | 数值 |
|---|---:|
| 源码/脚本/网页已含版权行 | 162 |
| 缺失 | 0 |

> 说明：`reports/`、`tracking/`、`dist/` 与根目录归档说明文档按文档/运行时产物口径不插入源码版权行。

## 3. 结论

脱敏与版权复核均通过，可按当前文件重建归档仓库。
