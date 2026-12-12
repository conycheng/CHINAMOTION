# 安全政策

## 支持范围

本仓库是历史归档（2001-2002 年 J2EE / WebLogic 6.1 系统），**不提供安全修复或版本支持**。
不建议直接部署到生产环境。

## 凭据处理

归档中保留的历史凭据位置（仅登记路径与行号，不记录明文值）：

- `cm_mBSS/mbss/src/build.properties` — `appserverpasswd`（WebLogic 口令）
- `cm_mBSS/mbss/propotype/javaApp/BSS/Config.ini` — FTP 与 DB 用户/口令
- `cm_mBSS/mbss/propotype/javaApp/BSS/ecsFTP.java` — 硬编码 username/password
- `cm_mBSS/系统原型/mBSS/src/cm/mbss/dao/UserDAO.java`、`hk/mms_check_input.java` — DB 连接参数

2026-12-12 补充脱敏：因需公开归档，已按 `docs/凭据复核清单.md` 对上述位置就地脱敏：
口令统一为 `__SET_AT_DEPLOY__`（含 WebLogic `appserverpasswd`、ecsFTP 硬编码口令、
JSP/Java 中 JDBC 用户与口令），用户 / 主机 / SID 改为 `[REDACTED_*]`，
内网与外部 IP 改为 `[REDACTED_IP]`，`Config.ini` 的 GBK 口令以等长 `*` 掩码。
逐处审计（含原值）仅存本地受控目录，未纳入仓库。

口令所属环境的实际口令仍应在对应系统轮换；本仓库归档副本中的值已不可还原。

## 报告安全问题

通过 GitHub Issue 报告，但**不要贴出明文凭据或真实内网地址**。涉及敏感内容时只给出文件路径与行号，
维护者会按约定处理。

## 已知风险（归档注记）

- 口令以明文参数在 `.do` 请求中传递，存在传输安全风险。
- `Config.ini` 指向已失效的外部主机/FTP 路径，迁移后不可直接使用。
- Servlet 2.3 / EJB 1.1 / WebLogic 6.1 已停止支持，存在大量已知漏洞。
- JSP 中直接拼接 SQL 与用户输入，存在注入风险。

这些风险在归档阶段只登记、不修改源码；任何修复都需要完整回归验证。
