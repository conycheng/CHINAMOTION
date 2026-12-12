# 安全政策

## 支持范围

本仓库是历史归档，**不提供安全修复或版本支持**。源码依赖 WebLogic 8.x / EJB 2.x、
Oracle 与 GB2312 页面编码，不建议直接部署到生产环境。

## 凭据风险（已于 2026-12-08 完成脱敏）

> **本仓库的历史明文凭据已按本文件规则完成原地脱敏，并以单提交重建仓库，Git 历史中不再包含明文。**
> 核验脚本：`scripts/sanitize_credentials.py`（脚本故意不保存历史明文值，只核验占位符与脱敏状态；
> 不动变量名、方法名、DTD 报文字段与登录表单字段名）。

已完成的处置（仅路径与位置，不记录原明文值）：

| 文件 | 处置 |
|---|---|
| `CMS/source/etc/CMC.ini` | `DB_USER`、`DB_PSWD` 值 → `__SET_AT_DEPLOY__` |
| `CMS/source/src/ejbserver/CMCStartup.java` | `setUser` / `setPassword` 字面量 → `__SET_AT_DEPLOY__` |
| `CMS/source/src/ejbserver/DBParams.java` | `DB_USER`、`DB_PSWD` 字面量 → `__SET_AT_DEPLOY__` |
| `ebms_code/ebms_update/ebms/ebms_sale/DBParam.java` | `USER_ID`、`PASSWORD` 字面量 → `__SET_AT_DEPLOY__` |
| `CMS/smallClient/smallclient.exe` | ODBC 连接串 `UID` / `PWD` → 等长 `_` 掩码（二进制不可增长，属例外） |

复核结论：

- `ebms_code/sourcecode/javasource/ejbserver/PowerCheck.java`、`ejbGSMServiceEJB.java`
  中的 `password` / `passwd` / `Password` 均为**运行时变量赋值或数据库读取**，无硬编码明文，
  无需脱敏。
- `ebms_code/sourcecode/jsp/CMC.ini` 无口令字段。
- 348 个 `.dtd` 中的 `password` 为 XML 报文字段定义，登录表单字段名为界面控件，均非凭据。
- 公开推送前复核命令：`python scripts/sanitize_credentials.py`（应输出 `verified=5 problems=0`）。

部署回填规则不变：占位符 `__SET_AT_DEPLOY__` 仅允许在部署环境回填真实值，回填不得进入仓库。

## 内网地址（已于 2026-12-10 完成脱敏）

> 本轮按“仓库不得包含真实内网地址”的规则，对截至 2026-12-10 仍在源码、配置、
> 注释与被忽略的编译产物中残留的 **RFC1918 私有地址** 做了原地替换。下表只记录
> 路径与位置，不记录原地址值。

统一替换为独立占位符 `__SET_AT_DEPLOY_IP__`（与凭据占位符区分，便于分别核验与回填）：

| 文件 | 命中位置 | 说明 |
|---|---|---|
| `Cms/source/etc/CMC.ini` | L4 | `DB_HOST` 配置值 |
| `Cms/source/src/ejbserver/CMCStartup.java` | L355 | `setServerName` 字面量 |
| `Cms/source/src/ejbserver/CMObj.java` | L115–L116 | `REMOTE_IP` / `LOCAL_IP` 常量 |
| `Cms/source/src/ejbserver/DBParams.java` | L6 | `DB_HOST` 常量 |
| `Cms/source/web/news.jsp` | L29、L47 | 历史公告链接 |
| `Cms/source/web/cmc/ck/ck004/0402.jsp` | L67、L73、L78 | DTD 远程地址与 Servlet 注释 |
| `ebms_code/ebms_update/SERVERCLASS/CMObj.java` | L115–L116 | `REMOTE_IP` / `LOCAL_IP` 常量 |
| `ebms_code/ebms_update/ebms/ebms_sale/CMObj.java` | L85–L86 | `REMOTE_IP` / `LOCAL_IP` 常量 |
| `ebms_code/ebms_update/ebms/ebms_sale/DBParam.java` | L13、L20 | `HOST` / `ST_PortNumber` 常量 |
| `ebms_code/sourcecode/javasource/ejbserver/CMObj.java` | L115–L116 | `REMOTE_IP` / `LOCAL_IP` 常量 |
| `ebms_code/sourcecode/jsp/news.jsp` | L119、L137 | 历史公告链接 |
| `ebms_code/sourcecode/jsp/cmc/ck/ck004/0402.jsp` | L67、L73、L78 | DTD 远程地址与 Servlet 注释 |
| `ebms_code/ebms_update/ebms_sale/classes/ebms_sale.jar` | `com/cm/db/DBParam.class`、`com/cm/CMObj.class` | 被忽略的编译产物；同步重写常量池，未入库 |

处置结果：12 个文本文件 23 处 + 1 个被忽略 JAR 中 2 个类 3 处，共 26 处私有地址替换；
`127.0.0.1` 属回环地址，不构成真实内网地址，故 `ebms_code/ebms_update/ebms/ebms_sale.vep`
中的该项保留。公开推送前复核命令：

```bash
python scripts/sanitize_credentials.py          # verified=5 problems=0
python scripts/sanitize_internal_ips.py         # files=0 replacements=0 problems=0
python scripts/unify_copyright.py --dry-run     # changed=0 errors=0
```

## 报告安全问题

通过 GitHub Issue 报告，但**不要贴出明文凭据或真实内网地址**。涉及敏感内容时只给出文件
路径与行号，维护者会按上表约定处理。

## 已知风险（归档注记）

- 早期 J2EE 鉴权逻辑（`PowerCheck`、`ejbGSMServiceEJB`）依赖明文口令比较。
- 页面 `charset=gb2312`，输入校验缺失，存在注入与编码绕过风险。
- WebLogic `t3://` JNDI 连接与连接池 `ebmsPool` 缺少现代传输加密。

这些风险在归档阶段只登记、不修改源码；任何修复都需要完整回归验证。
