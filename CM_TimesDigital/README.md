<!--
Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-->

# TimesDigital 短信增值业务平台归档说明

## 一、简介

TimesDigital 是基于自研 m.logic 短信协议的短信增值业务平台与互动游戏集合。核心网关位于 `src/mlogic/`，负责 MO 上行接收与 MT 下行提交；`src/BEAN/`、`src/CT/`、`src/Ghost/`、`src/Mazu/`、`src/Tarot/`、`src/penguin/`、`src/game/`、`src/bjysd/` 为各业务与游戏模块。`config/` 存放数据库配置与 mm.mysql JDBC 驱动源码，`doc/` 为类说明文档，`test/` 为单元测试。

本仓库为归档副本：按当前目录文件新建，清除旧 Git 历史，所有提交信息为空；提交前已完成版权统一与安全脱敏。文件时间以归档文件时间为准，原始建立时间不可考。

## 二、目录与文件清单

说明：涉及系统按模块推断；功能描述依据文件名、源码内容与归档文档归纳；建立者依据源码注释或版权归属判断；修改者在无原始提交历史的情况下记为“归档整理（无原始提交历史）”，本次有改动的文件另行标注。

### config

| 文件 | 涉及系统 | 功能描述 | 归档文件时间 | 建立者 | 修改者 |
| --- | --- | --- | --- | --- | --- |
| config/dbpool.properties | mm.mysql JDBC 驱动（第三方） | 归档文本资源 | 2026-11-21 | China Motion IT Ltd. | 归档整理（无原始提交历史） |

### config/mysqljdbc

| 文件 | 涉及系统 | 功能描述 | 归档文件时间 | 建立者 | 修改者 |
| --- | --- | --- | --- | --- | --- |
| config/mysqljdbc/CHANGES | mm.mysql JDBC 驱动（第三方） | 第三方驱动变更记录 | 1999-07-07 | Mark Matthews（第三方） | 归档整理（无原始提交历史） |
| config/mysqljdbc/COPYING | mm.mysql JDBC 驱动（第三方） | 第三方驱动许可协议原文 | 1999-06-04 | Mark Matthews（第三方） | 归档整理（无原始提交历史） |
| config/mysqljdbc/Makefile | mm.mysql JDBC 驱动（第三方） | 第三方驱动构建脚本 | 2000-02-22 | Mark Matthews（第三方） | 归档整理（无原始提交历史） |
| config/mysqljdbc/README | mm.mysql JDBC 驱动（第三方） | 第三方驱动使用说明 | 1999-06-04 | Mark Matthews（第三方） | 归档整理（无原始提交历史） |

### config/mysqljdbc/org/gjt/mm/mysql

| 文件 | 涉及系统 | 功能描述 | 归档文件时间 | 建立者 | 修改者 |
| --- | --- | --- | --- | --- | --- |
| config/mysqljdbc/org/gjt/mm/mysql/Buffer.java | mm.mysql JDBC 驱动（第三方） | 归档文本资源 | 1999-06-04 | Mark Matthews（第三方） | 归档整理（无原始提交历史） |
| config/mysqljdbc/org/gjt/mm/mysql/Connection.java | mm.mysql JDBC 驱动（第三方） | 归档文本资源 | 1999-07-08 | Mark Matthews（第三方） | 归档整理（无原始提交历史） |
| config/mysqljdbc/org/gjt/mm/mysql/DatabaseMetaData.java | mm.mysql JDBC 驱动（第三方） | 归档文本资源 | 1999-07-04 | Mark Matthews（第三方） | 归档整理（无原始提交历史） |
| config/mysqljdbc/org/gjt/mm/mysql/Debug.java | mm.mysql JDBC 驱动（第三方） | 归档文本资源 | 1999-06-04 | Mark Matthews（第三方） | 归档整理（无原始提交历史） |
| config/mysqljdbc/org/gjt/mm/mysql/Driver.java | mm.mysql JDBC 驱动（第三方） | 归档文本资源 | 1999-06-04 | Mark Matthews（第三方） | 归档整理（无原始提交历史） |
| config/mysqljdbc/org/gjt/mm/mysql/EscapeProcessor.java | mm.mysql JDBC 驱动（第三方） | 归档文本资源 | 1999-07-04 | Mark Matthews（第三方） | 归档整理（无原始提交历史） |
| config/mysqljdbc/org/gjt/mm/mysql/Field.java | mm.mysql JDBC 驱动（第三方） | 归档文本资源 | 1999-06-04 | Mark Matthews（第三方） | 归档整理（无原始提交历史） |
| config/mysqljdbc/org/gjt/mm/mysql/MysqlDefs.java | mm.mysql JDBC 驱动（第三方） | 归档文本资源 | 1999-06-04 | Mark Matthews（第三方） | 归档整理（无原始提交历史） |
| config/mysqljdbc/org/gjt/mm/mysql/MysqlIO.java | mm.mysql JDBC 驱动（第三方） | 归档文本资源 | 1999-07-08 | Mark Matthews（第三方） | 归档整理（无原始提交历史） |
| config/mysqljdbc/org/gjt/mm/mysql/PreparedStatement.java | mm.mysql JDBC 驱动（第三方） | 归档文本资源 | 1999-07-07 | Mark Matthews（第三方） | 归档整理（无原始提交历史） |
| config/mysqljdbc/org/gjt/mm/mysql/PushBackTokenizer.java | mm.mysql JDBC 驱动（第三方） | 归档文本资源 | 1999-06-04 | Mark Matthews（第三方） | 归档整理（无原始提交历史） |
| config/mysqljdbc/org/gjt/mm/mysql/ResultSet.java | mm.mysql JDBC 驱动（第三方） | 归档文本资源 | 1999-07-07 | Mark Matthews（第三方） | 归档整理（无原始提交历史） |
| config/mysqljdbc/org/gjt/mm/mysql/ResultSetMetaData.java | mm.mysql JDBC 驱动（第三方） | 归档文本资源 | 1999-06-04 | Mark Matthews（第三方） | 归档整理（无原始提交历史） |
| config/mysqljdbc/org/gjt/mm/mysql/SQLError.java | mm.mysql JDBC 驱动（第三方） | 归档文本资源 | 1999-06-04 | Mark Matthews（第三方） | 归档整理（无原始提交历史） |
| config/mysqljdbc/org/gjt/mm/mysql/Statement.java | mm.mysql JDBC 驱动（第三方） | 归档文本资源 | 1999-07-01 | Mark Matthews（第三方） | 归档整理（无原始提交历史） |
| config/mysqljdbc/org/gjt/mm/mysql/Token.java | mm.mysql JDBC 驱动（第三方） | 归档文本资源 | 1999-06-04 | Mark Matthews（第三方） | 归档整理（无原始提交历史） |
| config/mysqljdbc/org/gjt/mm/mysql/Util.java | mm.mysql JDBC 驱动（第三方） | 归档文本资源 | 2000-02-22 | Mark Matthews（第三方） | 归档整理（无原始提交历史） |

### doc

| 文件 | 涉及系统 | 功能描述 | 归档文件时间 | 建立者 | 修改者 |
| --- | --- | --- | --- | --- | --- |
| doc/BEAN.html | 类说明文档 | 归档文本资源 | 2026-11-21 | China Motion IT Ltd. | 归档整理（无原始提交历史） |

### doc/BEAN

| 文件 | 涉及系统 | 功能描述 | 归档文件时间 | 建立者 | 修改者 |
| --- | --- | --- | --- | --- | --- |
| doc/BEAN/ConnectionPool.html | 类说明文档 | 归档文本资源 | 2026-11-21 | China Motion IT Ltd. | 归档整理（无原始提交历史） |
| doc/BEAN/FETBean.html | 类说明文档 | 归档文本资源 | 2026-11-21 | China Motion IT Ltd. | 归档整理（无原始提交历史） |
| doc/BEAN/FETBeanFight.html | 类说明文档 | 归档文本资源 | 2026-11-21 | China Motion IT Ltd. | 归档整理（无原始提交历史） |
| doc/BEAN/FETBeanFightTools.html | 类说明文档 | 归档文本资源 | 2026-11-21 | China Motion IT Ltd. | 归档整理（无原始提交历史） |
| doc/BEAN/FETBeanGrow.html | 类说明文档 | 归档文本资源 | 2026-11-21 | China Motion IT Ltd. | 归档整理（无原始提交历史） |
| doc/BEAN/FETBeanSwitchQuestion.html | 类说明文档 | 归档文本资源 | 2026-11-21 | China Motion IT Ltd. | 归档整理（无原始提交历史） |
| doc/BEAN/FETBeanTools.html | 类说明文档 | 归档文本资源 | 2026-11-21 | China Motion IT Ltd. | 归档整理（无原始提交历史） |
| doc/BEAN/FETConnectionPool.html | 类说明文档 | 归档文本资源 | 2026-11-21 | China Motion IT Ltd. | 归档整理（无原始提交历史） |
| doc/BEAN/FETRegister.html | 类说明文档 | 归档文本资源 | 2026-11-21 | China Motion IT Ltd. | 归档整理（无原始提交历史） |
| doc/BEAN/FETTools.html | 类说明文档 | 归档文本资源 | 2026-11-21 | China Motion IT Ltd. | 归档整理（无原始提交历史） |
| doc/BEAN/beanSimulator.html | 类说明文档 | 归档文本资源 | 2026-11-21 | China Motion IT Ltd. | 归档整理（无原始提交历史） |

### src/BEAN

| 文件 | 涉及系统 | 功能描述 | 归档文件时间 | 建立者 | 修改者 |
| --- | --- | --- | --- | --- | --- |
| src/BEAN/ConnectionPool.java | Bean 短信互动游戏 | 数据库连接池：创建、复用与回收 JDBC 连接 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/BEAN/FETBean.java | Bean 短信互动游戏 | 游戏业务实体 Bean：封装业务数据与状态 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/BEAN/FETBeanFight.java | Bean 短信互动游戏 | 对战/竞猜类游戏业务逻辑 Bean | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/BEAN/FETBeanFightTools.java | Bean 短信互动游戏 | 对战游戏辅助工具类 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/BEAN/FETBeanGrow.java | Bean 短信互动游戏 | 养成/成长类游戏业务逻辑 Bean | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/BEAN/FETBeanSwitchQuestion.java | Bean 短信互动游戏 | 题目切换与出题逻辑 Bean | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/BEAN/FETBeanTools.java | Bean 短信互动游戏 | 游戏通用业务工具类 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/BEAN/FETConnectionPool.java | Bean 短信互动游戏 | 游戏模块数据库连接池：封装连接参数并管理连接生命周期（口令已脱敏） | 2026-12-12 | jacee（源码注释） | WorkBuddy（2026-12-12 脱敏） |
| src/BEAN/FETRegister.java | Bean 短信互动游戏 | 用户或业务注册处理逻辑 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/BEAN/FETTools.java | Bean 短信互动游戏 | 通用业务工具方法集合 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/BEAN/beanSimulator.java | Bean 短信互动游戏 | Bean 游戏本地模拟器入口 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |

### src/BEAN/sql

| 文件 | 涉及系统 | 功能描述 | 归档文件时间 | 建立者 | 修改者 |
| --- | --- | --- | --- | --- | --- |
| src/BEAN/sql/bean_1.sql | Bean 短信互动游戏 | 归档文本资源 | 2026-11-21 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/BEAN/sql/bean_2.sql | Bean 短信互动游戏 | 归档文本资源 | 2026-11-21 | jacee（源码注释） | 归档整理（无原始提交历史） |

### src/CT

| 文件 | 涉及系统 | 功能描述 | 归档文件时间 | 建立者 | 修改者 |
| --- | --- | --- | --- | --- | --- |
| src/CT/CitizenGameFlow.java | 公民竞猜短信游戏 | 公民竞猜游戏流程控制 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/CT/CitizenSimulator.java | 公民竞猜短信游戏 | 公民竞猜游戏本地模拟器入口 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/CT/CitizenTest.java | 公民竞猜短信游戏 | 公民竞猜游戏测试程序 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/CT/ConnectionPool.java | 公民竞猜短信游戏 | 数据库连接池：创建、复用与回收 JDBC 连接 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/CT/DAOConnection.java | 公民竞猜短信游戏 | 数据访问对象基类，封装数据库连接 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/CT/FETBean.java | 公民竞猜短信游戏 | 游戏业务实体 Bean：封装业务数据与状态 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/CT/FETConnectionPool.java | 公民竞猜短信游戏 | 游戏模块数据库连接池：封装连接参数并管理连接生命周期（口令已脱敏） | 2026-12-12 | jacee（源码注释） | WorkBuddy（2026-12-12 脱敏） |
| src/CT/FETRegister.java | 公民竞猜短信游戏 | 用户或业务注册处理逻辑 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/CT/FETTools.java | 公民竞猜短信游戏 | 通用业务工具方法集合 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/CT/MySQLDAOConnection.java | 公民竞猜短信游戏 | MySQL 数据访问对象实现 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/CT/ScoreRules.java | 公民竞猜短信游戏 | 竞猜计分规则定义与计算 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/CT/TestQuestions.java | 公民竞猜短信游戏 | 竞猜题库数据结构 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/CT/UserInfo.java | 公民竞猜短信游戏 | 用户信息实体 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/CT/db_config.ini | 公民竞猜短信游戏 | 归档文本资源 | 2026-11-21 | jacee（源码注释） | 归档整理（无原始提交历史） |

### src/CT/sql

| 文件 | 涉及系统 | 功能描述 | 归档文件时间 | 建立者 | 修改者 |
| --- | --- | --- | --- | --- | --- |
| src/CT/sql/CitizenDeploy.txt | 公民竞猜短信游戏 | 归档文本资源 | 2026-11-21 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/CT/sql/MySQL..doc | 公民竞猜短信游戏 | 归档文本资源 | 2002-12-31 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/CT/sql/ctGame.sql | 公民竞猜短信游戏 | 归档文本资源 | 2026-11-21 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/CT/sql/questions.txt | 公民竞猜短信游戏 | 归档文本资源 | 2026-11-21 | jacee（源码注释） | 归档整理（无原始提交历史） |

### src/Ghost

| 文件 | 涉及系统 | 功能描述 | 归档文件时间 | 建立者 | 修改者 |
| --- | --- | --- | --- | --- | --- |
| src/Ghost/ConnectionPool.java | 幽灵短信游戏 | 数据库连接池：创建、复用与回收 JDBC 连接 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Ghost/FETBean.java | 幽灵短信游戏 | 游戏业务实体 Bean：封装业务数据与状态 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Ghost/FETBeanFight.java | 幽灵短信游戏 | 对战/竞猜类游戏业务逻辑 Bean | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Ghost/FETBeanFightTools.java | 幽灵短信游戏 | 对战游戏辅助工具类 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Ghost/FETBeanGrow.java | 幽灵短信游戏 | 养成/成长类游戏业务逻辑 Bean | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Ghost/FETBeanTools.java | 幽灵短信游戏 | 游戏通用业务工具类 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Ghost/FETConnectionPool.java | 幽灵短信游戏 | 游戏模块数据库连接池：封装连接参数并管理连接生命周期 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Ghost/FETRegister.java | 幽灵短信游戏 | 用户或业务注册处理逻辑 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Ghost/FETTools.java | 幽灵短信游戏 | 通用业务工具方法集合 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Ghost/FetGhostData.java | 幽灵短信游戏 | 幽灵游戏数据访问对象 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Ghost/FetGhostMain.java | 幽灵短信游戏 | 幽灵游戏主流程入口 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Ghost/FetGhostTools.java | 幽灵短信游戏 | 幽灵游戏辅助工具 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Ghost/ghost.txt | 幽灵短信游戏 | 归档文本资源 | 2026-11-21 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Ghost/ghostSimulator.java | 幽灵短信游戏 | 幽灵游戏本地模拟器入口 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |

### src/Ghost/sql

| 文件 | 涉及系统 | 功能描述 | 归档文件时间 | 建立者 | 修改者 |
| --- | --- | --- | --- | --- | --- |
| src/Ghost/sql/ghost.sql | 幽灵短信游戏 | 归档文本资源 | 2026-11-21 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Ghost/sql/ghostDeploy.txt | 幽灵短信游戏 | 归档文本资源 | 2026-11-21 | jacee（源码注释） | 归档整理（无原始提交历史） |

### src/Mazu

| 文件 | 涉及系统 | 功能描述 | 归档文件时间 | 建立者 | 修改者 |
| --- | --- | --- | --- | --- | --- |
| src/Mazu/FETBean.java | 妈祖短信游戏 | 游戏业务实体 Bean：封装业务数据与状态 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Mazu/FETConnectionPool.java | 妈祖短信游戏 | 游戏模块数据库连接池：封装连接参数并管理连接生命周期 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Mazu/FETRegister.java | 妈祖短信游戏 | 用户或业务注册处理逻辑 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Mazu/FETTools.java | 妈祖短信游戏 | 通用业务工具方法集合 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Mazu/MaTznGame.sql | 妈祖短信游戏 | 归档文本资源 | 2026-11-21 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Mazu/Mazu.java | 妈祖短信游戏 | 妈祖游戏主流程入口 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Mazu/matzu.sql | 妈祖短信游戏 | 归档文本资源 | 2026-11-21 | jacee（源码注释） | 归档整理（无原始提交历史） |

### src/Tarot

| 文件 | 涉及系统 | 功能描述 | 归档文件时间 | 建立者 | 修改者 |
| --- | --- | --- | --- | --- | --- |
| src/Tarot/FETBean.java | 塔罗牌短信游戏 | 游戏业务实体 Bean：封装业务数据与状态 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Tarot/FETConnectionPool.java | 塔罗牌短信游戏 | 游戏模块数据库连接池：封装连接参数并管理连接生命周期 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Tarot/FETRegister.java | 塔罗牌短信游戏 | 用户或业务注册处理逻辑 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Tarot/FETTools.java | 塔罗牌短信游戏 | 通用业务工具方法集合 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Tarot/TaroGame.sql | 塔罗牌短信游戏 | 归档文本资源 | 2026-11-21 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Tarot/Tarot.java | 塔罗牌短信游戏 | 塔罗牌游戏主流程入口 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/Tarot/tmp.sql | 塔罗牌短信游戏 | 归档文本资源 | 2026-11-21 | jacee（源码注释） | 归档整理（无原始提交历史） |

### src/bjysd

| 文件 | 涉及系统 | 功能描述 | 归档文件时间 | 建立者 | 修改者 |
| --- | --- | --- | --- | --- | --- |
| src/bjysd/MT.java | 独立短信工具 | MT 短信发送独立工具 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/bjysd/test.java | 独立短信工具 | 独立工具测试与调用示例（示例手机号已脱敏） | 2026-12-12 | jacee（源码注释） | WorkBuddy（2026-12-12 脱敏） |

### src/game

| 文件 | 涉及系统 | 功能描述 | 归档文件时间 | 建立者 | 修改者 |
| --- | --- | --- | --- | --- | --- |
| src/game/Foresight.java | 通用短信业务流程 | 通用预判/ foresight 业务流程实现 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/game/flowMe.java | 通用短信业务流程 | 通用短信业务流程引擎 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/game/send.java | 通用短信业务流程 | 短信发送辅助程序 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/game/status.java | 通用短信业务流程 | 业务状态数据实体 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/game/statusManager.java | 通用短信业务流程 | 业务状态管理器 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/game/testFlowMe.java | 通用短信业务流程 | 通用流程引擎测试程序 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |

### src/mlogic

| 文件 | 涉及系统 | 功能描述 | 归档文件时间 | 建立者 | 修改者 |
| --- | --- | --- | --- | --- | --- |
| src/mlogic/CommandID.java | 短信增值业务网关（m.logic） | 协议命令字常量定义 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/mlogic/Common.java | 短信增值业务网关（m.logic） | 通用常量与公共方法 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/mlogic/Config.java | 短信增值业务网关（m.logic） | 运行配置读取与解析 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/mlogic/ErrSendMsg.java | 短信增值业务网关（m.logic） | 发送失败消息处理 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/mlogic/Error_Code.java | 短信增值业务网关（m.logic） | 系统错误码定义 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/mlogic/MOServer.java | 短信增值业务网关（m.logic） | 上行短信监听服务：基于 ServerSocket 接收 m.logic 协议连接 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/mlogic/MTMSG.java | 短信增值业务网关（m.logic） | MT 下行短信消息实体 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/mlogic/MainStart.java | 短信增值业务网关（m.logic） | 短信网关主入口：启动上行与下行处理线程（示例手机号已脱敏） | 2026-12-12 | jacee（源码注释） | WorkBuddy（2026-12-12 脱敏） |
| src/mlogic/SMSubAck.java | 短信增值业务网关（m.logic） | m.logic 协议：上行短信确认报文 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/mlogic/SuccessSendMsg.java | 短信增值业务网关（m.logic） | 发送成功消息处理 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/mlogic/mlogicHead.java | 短信增值业务网关（m.logic） | m.logic 协议报文头定义 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/mlogic/processMO.java | 短信增值业务网关（m.logic） | MO 上行短信业务处理 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/mlogic/processMT.java | 短信增值业务网关（m.logic） | MT 下行短信提交与发送处理 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/mlogic/propType.java | 短信增值业务网关（m.logic） | 属性类型定义 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/mlogic/sm_deliver.java | 短信增值业务网关（m.logic） | m.logic 协议：短信下发报文封装与解析 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/mlogic/sm_deliver_ack.java | 短信增值业务网关（m.logic） | m.logic 协议：短信下发应答报文 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/mlogic/sm_submit.java | 短信增值业务网关（m.logic） | m.logic 协议：短信提交报文封装与解析 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/mlogic/sm_submit_ack.java | 短信增值业务网关（m.logic） | m.logic 协议：短信提交应答报文 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/mlogic/sm_submit_recp.java | 短信增值业务网关（m.logic） | m.logic 协议：短信提交回执报文 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/mlogic/sm_submit_recp_ack.java | 短信增值业务网关（m.logic） | m.logic 协议：短信提交回执应答报文 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/mlogic/sm_submit_resp.java | 短信增值业务网关（m.logic） | m.logic 协议：短信提交响应报文 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/mlogic/sm_submit_resp_ack.java | 短信增值业务网关（m.logic） | m.logic 协议：短信提交响应应答报文 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |

### src/penguin

| 文件 | 涉及系统 | 功能描述 | 归档文件时间 | 建立者 | 修改者 |
| --- | --- | --- | --- | --- | --- |
| src/penguin/ConnectionPool.java | 企鹅短信游戏 | 数据库连接池：创建、复用与回收 JDBC 连接 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/penguin/FETBean.java | 企鹅短信游戏 | 游戏业务实体 Bean：封装业务数据与状态 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/penguin/FETBeanFight.java | 企鹅短信游戏 | 对战/竞猜类游戏业务逻辑 Bean | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/penguin/FETBeanFightTools.java | 企鹅短信游戏 | 对战游戏辅助工具类 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/penguin/FETBeanGrow.java | 企鹅短信游戏 | 养成/成长类游戏业务逻辑 Bean | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/penguin/FETBeanTools.java | 企鹅短信游戏 | 游戏通用业务工具类 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/penguin/FETConnectionPool.java | 企鹅短信游戏 | 游戏模块数据库连接池：封装连接参数并管理连接生命周期 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/penguin/FETPenguin.java | 企鹅短信游戏 | 企鹅游戏业务实体与状态管理 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/penguin/FETRegister.java | 企鹅短信游戏 | 用户或业务注册处理逻辑 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/penguin/FETTools.java | 企鹅短信游戏 | 通用业务工具方法集合 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/penguin/PenguinStart.java | 企鹅短信游戏 | 企鹅游戏启动入口 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/penguin/PenguinThread.java | 企鹅短信游戏 | 企鹅游戏并发处理线程 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/penguin/PenguinTools.java | 企鹅短信游戏 | 企鹅游戏辅助工具 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/penguin/penguinSimulator.java | 企鹅短信游戏 | 企鹅游戏本地模拟器入口 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |

### src/penguin/sql

| 文件 | 涉及系统 | 功能描述 | 归档文件时间 | 建立者 | 修改者 |
| --- | --- | --- | --- | --- | --- |
| src/penguin/sql/penguin.sql | 企鹅短信游戏 | 归档文本资源 | 2026-11-21 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/penguin/sql/penguinDeploy.txt | 企鹅短信游戏 | 归档文本资源 | 2026-11-21 | jacee（源码注释） | 归档整理（无原始提交历史） |
| src/penguin/sql/penguin_1.sql | 企鹅短信游戏 | 归档文本资源 | 2026-11-21 | jacee（源码注释） | 归档整理（无原始提交历史） |

### test/mlogic

| 文件 | 涉及系统 | 功能描述 | 归档文件时间 | 建立者 | 修改者 |
| --- | --- | --- | --- | --- | --- |
| test/mlogic/TestMTMSG.java | 单元测试 | MT 消息单元测试 | 2026-11-19 | jacee（源码注释） | 归档整理（无原始提交历史） |

### （根目录）

| 文件 | 涉及系统 | 功能描述 | 归档文件时间 | 建立者 | 修改者 |
| --- | --- | --- | --- | --- | --- |
| .gitattributes | 项目根/归档说明 | 归档文本资源 | 2026-12-12 | China Motion IT Ltd. | WorkBuddy（2026-12-12 建立） |
| .gitignore | 项目根/归档说明 | 归档文本资源 | 2026-12-12 | China Motion IT Ltd. | WorkBuddy（2026-12-12 建立） |
| LICENSE.txt | 项目根/归档说明 | 归档文本资源 | 2026-11-21 | China Motion IT Ltd. | 归档整理（无原始提交历史） |
| NOTICE.md | 项目根/归档说明 | 归档文本资源 | 2026-11-21 | China Motion IT Ltd. | 归档整理（无原始提交历史） |
| README.md | 项目根/归档说明 | 仓库总说明与全量文件清单（本文档） | 2026-12-12 | China Motion IT Ltd. | WorkBuddy（2026-12-12 重写） |
| readme_memo.docx | 项目根/归档说明 | 简介及架构 Word 说明文档（含嵌入式 SVG 总体架构图、业务流程图、技术框架图） | 2026-12-12 | China Motion IT Ltd. | WorkBuddy（2026-12-12 建立） |
| SECURITY.md | 项目根/归档说明 | 归档文本资源 | 2026-12-12 | China Motion IT Ltd. | WorkBuddy（2026-12-12 建立） |
| Servlet.library | 项目根/归档说明 | JBuilder Servlet 库引用配置 | 2026-11-21 | China Motion IT Ltd. | 归档整理（无原始提交历史） |
| mlogic.jpx | 项目根/归档说明 | JBuilder 工程配置（运行参数手机号已脱敏） | 2026-12-12 | China Motion IT Ltd. | WorkBuddy（2026-12-12 脱敏） |

## 三、归档约定

- 版权：Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
- 安全：口令与手机号已按 `SECURITY.md` 脱敏；`config/mysqljdbc/` 为 LGPL 第三方组件，保留原版权。
- 换行：`.gitattributes` 设置 `* -text`，保留归档文件原始字节。
- Git：旧历史已清除，提交信息为空。
