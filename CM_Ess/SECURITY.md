安全与敏感信息说明
===================

本仓库为历史代码归档，只读保存，不用于部署。

1. 敏感信息位置（仅记录路径与字段类型，不含明文值）
   - `ess.ini`、`Program/ess.ini`、`Doc/Ess.ini`、`web/minicorp/ess_pbd/ess.ini`：
     数据库连接参数（DBMS、ServerName、UserId、DatabasePassword、LogPassword 等，
     当前口令字段为空，但含数据库别名 `@szdbs2`）
   - `Program/sqlnet.log`（76KB）、`web/minicorp/ess_pbd/sqlnet.log`：
     历史 Oracle 连接日志，可能含主机、用户与连接串信息
   - `web/minicorp/login.asp`：以字符串拼接方式构造 SQL
     （`... where logname='" & userid & "' and company='" & corpname & "'`），
     存在 SQL 注入风险
   - `web/minicorp/*.asp`：大量表单处理页面，均为 1999–2000 年代码，无现代安全加固

   - 2026-12-12 补充脱敏：因需公开推送，已对以下明文就地占位：
     `Program/sqlnet.log` 与 `web/minicorp/ess_pbd/sqlnet.log` 中的内网 IP 改为 `[REDACTED_IP]`，
     SID / HOST / USER 分别改为 `[REDACTED_SID]` / `[REDACTED_HOST]` / `[REDACTED_USER]`
     （含 ORCL、KF_CONY、LAUHWA、HETIONG、cony、walter 等历史值）；
     各 `ess.ini` 的 `ServerName`（数据库别名 `@szdbs2`/`dwdbs`）改为 `[REDACTED_HOST]`；
     `web/minicorp/end.htm`、`notify.asp` 中的内网地址改为 `[REDACTED_IP]`；
     `web/minicorp/ess_pbd/compile_procdure.doc` 内的 IP 与服务器名以 UTF-16LE 等长 `*` 掩码。
     口令字段本就为空，无需占位；逐处审计（含原值）仅存本地受控目录，未纳入仓库。
     上述 `login.asp` 的字符串拼接 SQL 为历史代码缺陷，按保真原则保留，仅在此说明。

2. 归档状态
   - 本仓库完成上述脱敏后以当前文件重建归档仓库，仅保留一次空消息初始提交。
   - **不得将回填的真实值入库或外传**。

3. 运行风险
   - 系统依赖 PowerBuilder 6 运行库、Oracle 7.3 与 32 位 Windows（客户端 Windows 95），
     现代环境已基本无法直接编译/运行。
   - 归档以检索与取证为目的，不建议在任何真实环境部署。

4. 报告渠道
   - 通过 Issue 反馈敏感信息问题，只填路径与行号，不要粘贴任何明文值。
