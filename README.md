<!--
Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-->

# CHINAMOTION

China Motion IT Ltd.（润迅）历史系统与源码的统一归档仓库。仓库以“单仓库 + 独立目录”的方式保存各业务系统的当前归档文件，并保留各源系统合并进本仓库时的提交历史。

本仓库仅用于内部技术检索、审计、取证与历史研究，**不授予任何开源许可证**，不用于生产部署。版权与第三方组件例外见 [`LICENSE`](LICENSE)、[`COPYRIGHT`](COPYRIGHT) 与 [`NOTICE.md`](NOTICE.md)；安全与脱敏约定见 [`SECURITY.md`](SECURITY.md)。

## 归档目录

| 目录 | 系统 / 年代 | 主要技术 | 文件数 | 说明 |
| --- | --- | --- | ---: | --- |
| [CM_eBMS](CM_eBMS/) | 润迅 eBMS 业务管理系统 | Java / J2EE | 2936 | 业务管理系统源码归档，已完成版权统一、内网地址脱敏与目录规范整理 |
| [CM_BMS](CM_BMS/) | 传呼 / GSM 营业支撑系统（1995–2003） | PowerBuilder / PLSQL | 2284 | 完整遗留资产归档，含各子目录中文说明，以检索与架构还原为目的 |
| [CM_Dms](CM_Dms/) | 视聆通数据业务 / C 类代理代收费系统（1998–1999） | PowerBuilder / PLSQL | 51 | 1998–1999 年代系统归档，版权统一、凭据脱敏 |
| [CM_Ers](CM_Ers/) | 维修业务综合管理系统（1999） | PowerBuilder 6 / Oracle 8i | 171 | 深圳润讯维修业务系统归档，以检索与取证为目的 |
| [CM_Ess](CM_Ess/) | 无线设备和基站管理系统（2000 年前后） | PowerBuilder 6 / Oracle 7.3 / ASP | 252 | 润迅总公司开发部无线与基站系统归档 |
| [CM_Cmmail](CM_Cmmail/) | CMMAIL 邮件系统（1999–2003） | HTML / Webmail / 网关 | 175 | 邮件系统历史文档归档，含 Webmail、网关与反垃圾资料 |
| [CM_mBSS](CM_mBSS/) | mBSS 移动综合业务管理系统（2001–2002） | Java / J2EE / WebLogic 6.1 | 965 | 润迅移动业务支撑系统归档，已完成脱敏收尾 |
| [CM_mlogic](CM_mlogic/) | 短信 / 彩信中间件（1992–2004） | Java / 自定义 m.logic 协议 | 2738 | 短信与彩信中间件源码保真归档，不授予开源许可证 |
| [CM_TimesDigital](CM_TimesDigital/) | 短信增值业务与互动游戏平台（2002–2003） | Java SE / JDBC / mm.mysql | 152 | m.logic 短信网关与 BEAN、竞猜、幽灵、妈祖、塔罗、企鹅等游戏模块归档 |
| [CM_QQ](CM_QQ/) | QQ / IM 早期源码（2004 年前后） | C / C++ / Winsock / IOCP / MFC | 1021 | ChatServer、DtLibrary、IOCP 实验、MFC 界面实验及第三方 FOicq、ariannexp、marauroa 等归档 |

文件数按当前 `main` 分支各目录跟踪文件统计；根目录另有说明与许可文件。

## 目录说明

每个归档目录都保留其自身的中文 `README.md`、版权/许可说明以及（部分目录）`SECURITY.md`、`readme_memo.docx`。子目录 README 以列表方式说明涉及系统、功能描述、建立时间、建立者、修改者及文件功能；`readme_memo.docx` 含简介、架构图、业务流程与技术框架。

## 克隆

```bash
git clone https://github.com/conycheng/CHINAMOTION.git
```

本仓库为普通单仓库，不需要 `--recurse-submodules`。各历史系统以普通目录形式提供，提交历史通过子树合并保留。

## 合规说明

- 第一方文件版权统一为 `Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`
- 第三方组件保留其原始许可证与署名，详见 [`NOTICE.md`](NOTICE.md) 与各子目录说明。
- 明文口令、测试手机号等疑似凭据已按 [`SECURITY.md`](SECURITY.md) 脱敏。
- 归档提交信息为空，旧的历史提交已清除；本仓库不用于部署或再分发。
