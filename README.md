# CHINAMOTION

China Motion 历史系统归档的顶层仓库。本仓库不重复保存各系统源码，而是通过 Git 子模块（submodules）把各个独立仓库汇总在同一个入口下。

## 归档系统

| 子模块 | 说明 | 可见性 |
| --- | --- | --- |
| [CM_eBMS](https://github.com/conycheng/CM_eBMS) | 润迅 eBMS 业务管理系统 J2EE 源码归档（版权统一、凭据脱敏） | 公开 |
| [CM_BMS](https://github.com/conycheng/CM_BMS) | BMS 业务管理系统归档仓库（1995-2003 China Motion） | 公开 |
| [CM_Dms](https://github.com/conycheng/CM_Dms) | DMS 视聆通代收费系统归档（1998-1999，脱敏重建） | 公开 |
| [CM_Ers](https://github.com/conycheng/CM_Ers) | ERS 维修业务综合管理系统归档（1999 China Motion，脱敏重建） | 公开 |
| [CM_Ess](https://github.com/conycheng/CM_Ess) | ESS 无线设备和基站管理系统归档（2000 China Motion，脱敏重建） | 公开 |
| [CM_Cmmail](https://github.com/conycheng/CM_Cmmail) | CMMAIL 邮件系统历史文档归档（1999-2003，Webmail/网关/反垃圾） | 公开 |
| [CM_mBSS](https://github.com/conycheng/CM_mBSS) | mBSS 移动综合业务管理系统历史代码归档（2001-2002，J2EE/WebLogic 6.1） | 公开 |
| [CM_mlogic](https://github.com/conycheng/CM_mlogic) | MLogic 移动逻辑系统历史代码归档（China Motion，脱敏重建） | 公开 |

## 克隆

```bash
git clone --recurse-submodules https://github.com/conycheng/CHINAMOTION.git
```

如果已经克隆过本仓库，只需初始化子模块：

```bash
git submodule update --init --recursive
```

所有子模块均为公开仓库；如后续新增私有子模块，克隆时需要对应账号的访问权限。

## 维护

新增子模块：

```bash
git submodule add https://github.com/conycheng/<repo>.git <path>
git commit -m "Add submodule: <repo>"
git push
```
