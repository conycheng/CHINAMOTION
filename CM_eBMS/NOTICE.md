# NOTICES — eBMS 业务管理系统归档

归档主体：China Motion IT Ltd.（润迅）eBMS 业务管理系统（采购、库存、销售、财务与 GSM 手机业务扩展）。
当前路径：`E:\Code\01.00.CM.eBMS`（历史路径 `01.04.CM.eBMS`）。

统一版权声明：

```text
Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
```

## 归档范围

- `CMS/`：产品化版本快照（J2EE 源码、JSP、构建脚本、文档）。
- `ebms_code/`：更完整的源码快照（Java、JSP、DTD 报文定义、存储过程 SQL）。
- `ebms-Gsm/`：GSM 业务需求与设计文档。

完整技术栈、目录结构与源码入口见 [README.md](README.md)。

## 第三方与外源内容

- 依赖 jar、归档与运行时日志已在历轮整理中隔离，仅保留说明，不含第三方二进制。
- DTD 中的 `user_name` / `password` 是 XML 报文**字段定义**，不是凭据；
  真实配置风险见 [SECURITY.md](SECURITY.md)。
- 归档保留历史配置中的明文口令，仅限授权范围内检索与取证，不得对外披露。

## 使用限制

本仓库用于保真归档、检索与取证，不承诺可编译、可部署。源码字节按历史原貌保留，
仅统一了版权声明头部。未经权利人书面许可，不得复制、修改、分发或用于商业用途。
