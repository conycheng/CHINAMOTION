# CM.Cmmail 归档最终复核报告

> 版权声明：Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
> 复核时间：2026-12-12 ｜ 范围：当前工作树全部文件（不含 .git / reports / dist）

## 1. 脱敏复核

按 `SECURITY.md` 的脱敏规则复扫明文口令、内网 IP 与身份证号（含 OOXML 内部 XML）：

| 项目 | 结果 |
|---|---:|
| 明文口令残留 | 0 |
| 内网/私有 IP 残留 | 0 |
| 身份证号残留 | 0 |

本轮共处置 18 处：明文口令 2 处 → `__SET_AT_DEPLOY__`，内网 IP 14 处 → `[REDACTED_IP]`，身份证号 2 处 → `[REDACTED_ID]`。
审计明细保存在工作树外（含原值，不入库）。邮件样本中的个人邮箱/手机号作为反垃圾取证核心数据按保真保留，见 `SECURITY.md`。

## 2. 版权复核

统一版权行：`Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`

| 指标 | 数值 |
|---|---:|
| 文本类文件含目标版权行（.md/.c/.html/.sh） | 27 / 27 |
| OOXML 文档属性含目标版权行（.docx/.xlsx/.pptx） | 119 / 119 |
| 旧年份版权变体残留 | 0 |

## 3. 结构与内容复核

| 项目 | 结果 |
|---|---:|
| 完全重复组（SHA-256） | 0 |
| 旧格式 Office（.doc/.xls/.ppt）残留 | 0 |
| 新格式 Office（.docx/.xlsx/.pptx） | 119（含 readme_memo.docx） |
| 中文 readme.md（根目录 + 15 子目录） | 16 |
| readme_memo.docx | 已生成，含 3 张原生嵌入式 SVG，字体放大 |
| 逐文件中文清单行数 | 142 |

## 4. 结论

九项治理要求全部满足：脱敏残留 0、版权覆盖 100%、无重复、无旧格式、中文 readme 与架构 Word 齐备，
可按当前文件重建归档仓库并归档。
