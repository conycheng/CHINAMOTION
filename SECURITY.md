<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->

# 安全脱敏规范

## 1. 适用范围

本规范适用于本仓库内所有第一方文本代码与配置文件。`config/mysqljdbc/` 为 LGPL 第三方驱动源码，保留其原始版权与内容，不作为本规范脱敏对象（其中出现的 `Passwd` 等为驱动方法参数名，非实际凭据）。

## 2. 脱敏规则

| 类型 | 判定 | 替换值 |
| --- | --- | --- |
| 明文口令 | `password` / `passwd` / `pwd` 赋值或配置项中的非空字面量 | `<REDACTED>` |
| 疑似凭据字符串 | 与数据库账号相邻、且以字符串字面量出现的非空口令 | `<REDACTED>` |
| 手机号 | 连续 11 位中国大陆手机号 | `<REDACTED_PHONE>` |
| API Key / Token / Secret | 赋值中的非空字面量 | `<REDACTED>` |
| 空口令 | 值为空字符串或空配置项 | 保持原样，不写入占位符 |

## 3. 已脱敏位置（仅记录路径，不记录原值）

- `src/BEAN/FETConnectionPool.java`：注释中的历史口令字面量、当前口令字面量
- `src/Ghost/FETConnectionPool.java`：口令字面量
- `src/penguin/FETConnectionPool.java`：口令字面量
- `src/CT/FETConnectionPool.java`：口令字面量
- `src/CT/db_config.ini`：口令配置项（原值为空，保持空值）
- `config/dbpool.properties`：口令配置项（原值为空，保持空值）
- `mlogic.jpx`：运行参数中的测试手机号（全部配置项）
- `src/bjysd/test.java`：注释中的测试手机号
- `src/mlogic/MainStart.java`：示例代码中的测试手机号

## 4. 复核方式

脱敏后重新搜索以下关键字，确认无非空明文口令：

```bash
grep -RniE '(password|passwd|pwd)[[:space:]]*[=:][[:space:]]*[^[:space:]]' --exclude-dir=mysqljdbc .
```

## 5. 说明

脱敏仅替换字面量内容，保留代码结构与编译语义。空口令保持为空，避免改变原始运行配置含义。归档版本不提供可用于连接生产环境的凭据。
