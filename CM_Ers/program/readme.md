# program 目录 · 编译分发库、运行库与配置

program 目录 · 编译分发库、运行库与配置

本目录保存 ERS 前台的编译分发库（PBD）、PowerBuilder 6 / Oracle 运行库（DLL）、
可执行加载器（EXE）、数据库连接配置（INI/ORA）、批处理与维修/故障代码字典文本。


## 文件清单

| 文件 | 涉及系统 | 功能描述 | 建立时间 | 建立者 | 修改者 |
|---|---|---|---|---|---|
| BMS.INI | 系统配置与部署 | 终端 ID、BMS 各分公司节点映射、Oracle 数据库连接参数与 PB 窗口布局 | 1999 | China Motion | 2026-12-12 版权 |
| DOSPRMPT.BAT | 系统配置与部署 | DOS 提示符/环境批处理脚本 | 1999 | 未记录 | 2026-12-12 版权 |
| TNSNAMES.ORA | 系统配置与部署 | Oracle TNS 连接别名、主机与 SID（已脱敏） | 1999 | 未记录 | 2026-12-12 脱敏 |
| admin.pbd | PowerBuilder 6 前台 | 管理模块编译库 | 1999 | 未记录 | 未记录 |
| bms_ers.exe | PowerBuilder 6 前台 | PB 运行时加载器（约 10 KB，需配套 PBD 运行） | 1999 | 未记录 | 未记录 |
| bp.txt | 系统配置与部署 | 维修代码字典 R 系列（文本版，与 ers_repair.sql 对应） | 1999 | 未记录 | 2026-12-12 版权 |
| cpfnd60.dll | PB6 运行库 | Oracle OCI 查找库 | 1999 | 未记录 | 未记录 |
| cphst60.dll | PB6 运行库 | Oracle OCI 主机库 | 1999 | 未记录 | 未记录 |
| cporc60.dll | PB6 运行库 | Oracle OCI 核心库 | 1999 | 未记录 | 未记录 |
| ddehlp.dll | PB6 运行库 | DDE 帮助库 | 1999 | 未记录 | 未记录 |
| ers_1.pbd | PowerBuilder 6 前台 | 维修登录单与收据编译库 | 1999 | 未记录 | 未记录 |
| ers_2.pbd | PowerBuilder 6 前台 | 维修数据录入与费用编译库 | 1999 | 未记录 | 未记录 |
| ers_3.pbd | PowerBuilder 6 前台 | 配件查询与出库编译库 | 1999 | 未记录 | 未记录 |
| ers_4.pbd | PowerBuilder 6 前台 | 参数维护编译库 | 1999 | 未记录 | 未记录 |
| ers_5.pbd | PowerBuilder 6 前台 | 查询模块编译库 | 1999 | 未记录 | 未记录 |
| ers_6.pbd | PowerBuilder 6 前台 | 报表与结算编译库 | 1999 | 未记录 | 未记录 |
| ers_7.pbd | PowerBuilder 6 前台 | BMS 资料查询与试机编译库 | 1999 | 未记录 | 未记录 |
| ers_dddw.pbd | PowerBuilder 6 前台 | 下拉数据窗口编译库 | 1999 | 未记录 | 未记录 |
| ers_func.pbd | PowerBuilder 6 前台 | 公共对象与消息编译库 | 1999 | 未记录 | 未记录 |
| ers_main.pbd | PowerBuilder 6 前台 | 主程序编译库 | 1999 | 未记录 | 未记录 |
| ers_modify.txt | 系统配置与部署 | ERS 系统修改记录（版本变更说明） | 1999 | 未记录 | 2026-12-12 版权 |
| fbp.txt | 系统配置与部署 | 寻呼机故障代码字典 B 系列（文本版） | 1999 | 未记录 | 2026-12-12 版权 |
| fmo.txt | 系统配置与部署 | 手机故障代码字典 S 系列（文本版） | 1999 | 未记录 | 2026-12-12 版权 |
| mo.txt | 系统配置与部署 | 手机维修代码字典 M 系列（文本版） | 1999 | 未记录 | 2026-12-12 版权 |
| modi.pbd | PowerBuilder 6 前台 | 工厂流程增强编译库 | 1999 | 未记录 | 未记录 |
| pbdwe60.dll | PB6 运行库 | PB6 DataWindow 引擎 | 1999 | 未记录 | 未记录 |
| pbo7360.dll | PB6 运行库 | PowerBuilder/Oracle 运行时 DLL | 1999 | 未记录 | 未记录 |
| pbodb60.dll | PB6 运行库 | PB6 ODBC 接口 | 1999 | 未记录 | 未记录 |
| pbrtc60.dll | PB6 运行库 | PB6 富文本控件 | 1999 | 未记录 | 未记录 |
| pbtra60.dll | PB6 运行库 | PB6 事务处理 | 1999 | 未记录 | 未记录 |
| pbvm60.dll | PB6 运行库 | PB6 虚拟机核心运行时 | 1999 | 未记录 | 未记录 |
| readme.md | PowerBuilder 6 前台 | 程序资源文件（.md） | 1999 | 未记录 | 未记录 |
| sqlnet.log | 系统配置与部署 | Oracle 连接排障日志（SID/HOST/USER 已脱敏） | 2000-03 | 未记录 | 2026-12-12 脱敏 |
| tmp.txt | 系统配置与部署 | 维修代码字典临时副本（与 bp.txt 同构） | 1999 | 未记录 | 2026-12-12 版权 |
