# CM_Ers 归档最终复核报告

复核时间：2026-12-12 ｜ 复核范围：当前工作树全部文件（不含 .git）

## 1. 脱敏复核

按 `SECURITY.md` 规则复扫：明文口令、内网 IP、SID/HOST/USER、OLE 文档 UTF-16LE 敏感串。

**结果：0 处明文残留。** 口令占位为 `__SET_AT_DEPLOY__`，IP/SID/HOST/USER/TERM 均为 `[REDACTED_*]`，OLE 文档敏感串为等长 `*` 掩码。

## 2. 版权复核

统一版权行：`Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`

| 指标 | 数值 |
|---|---:|
| 源码/脚本文件已含版权行 | 24 |
| 缺失 | 0 |

> 说明：`doc/*.txt`、`reports/`、`tracking/`、`dist/` 下的文件按文档/运行时产物/归档口径不插入源码版权行；各级 `readme.md`、`README.md`、`SECURITY.md` 等为归档说明文档，非源码脚本。

## 3. 结论

脱敏与版权复核均通过，可按当前文件重建归档仓库。
