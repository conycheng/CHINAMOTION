# CM.mBSS 归档最终复核报告

复核时间：2026-12-12 ｜ 复核范围：当前工作树全部文件（不含 .git）

## 1. 脱敏复核

按 `SECURITY.md` 与 `docs/凭据复核清单.md` 复扫：明文口令、内网/外部主机、JDBC 连接串与硬编码凭据。

**结果：0 处明文凭据残留。** 口令统一为 `__SET_AT_DEPLOY__`，用户/主机/SID 为 `[REDACTED_*]`，内网/外部 IP 为 `[REDACTED_IP]`；Config.ini 的 GBK 口令以等长 `*` 掩码。JSP 中 `.do` 明文传口令等风险为历史代码缺陷，按保真保留并在 SECURITY.md 说明。

## 2. 版权复核

统一版权行：`Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`

| 指标 | 数值 |
|---|---:|
| 源码文件已含版权行（.java/.jsp/.sql/.properties 等） | 465 |
| 缺失 | 0 |

## 3. 结论

脱敏与版权复核均通过，可按当前文件重建归档仓库。
