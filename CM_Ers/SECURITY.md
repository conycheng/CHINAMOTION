安全与敏感信息说明
===================

本仓库为历史代码归档，只读保存，不用于部署。

1. 明文信息位置（仅记录路径与字段类型，不含明文值）
   - `doc/维修系统交接事项.doc`：测试主机与工厂主机 IP、Oracle DBA 口令、
     业务用户口令与 SID、应用登录账号（UTF-16LE 文档）
   - `sql/adduser.sql`：建用户语句 `create user ... IDENTIFIED BY ...` 与
     `sp_get_bms_password` 存储过程（返回 BMS 口令）
   - `TNSNAMES.ORA`：Oracle 连接别名、主机与 SID
   - `sqlnet.log`、`sql/WS_FTP.LOG`：历史连接与传输日志，含主机/用户信息
   - `BMS.INI`：数据库连接参数与站点映射

   - 2026-12-12 补充脱敏：因需公开推送，已对以下明文就地占位/等长掩码：
     `sql/adduser.sql` 的建用户口令与 `sp_get_bms_password` 返回值、`program/TNSNAMES.ORA`
     的 20 个主机地址与 SID/HOST、`program/sqlnet.log` 的 SID/HOST/USER、
     `sql/WS_FTP.LOG` 的传输主机地址，以及 `doc/维修系统交接事项.doc` 中的
     Oracle DBA 口令 / 业务用户口令 / SID / 应用账号 / 主机 IP（UTF-16LE 等长 `*` 掩码）。
     口令统一为 `__SET_AT_DEPLOY__`，内网地址为 `[REDACTED_IP]`，
     主机名 / SID / 用户名 / 终端 ID 为 `[REDACTED_HOST/SID/USER/TERM]`。
     逐处审计（含原值）仅存本地受控目录，未纳入仓库。

2. 归档状态
   - 本仓库最初以保真为原则保留原始明文；2026-12-12 起按上述规则完成脱敏，
     以当前文件重建归档仓库，仅保留一次空消息初始提交。
   - **不得将回填的真实值入库或外传**。

3. 运行风险
   - 系统依赖 PowerBuilder 6 运行库（48 个 DLL）、Oracle 8i 与 32 位 Windows，
     现代环境已基本无法直接编译/运行。
   - 1999 年代码，无现代安全加固（明文口令、无访问控制等）。
   - 归档以检索与取证为目的，不建议在任何真实环境部署。

4. 报告渠道
   - 通过 Issue 反馈敏感信息问题，只填路径与行号，不要粘贴任何明文值。
