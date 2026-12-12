# 版权与权利声明

## 统一声明

本归档仓库中由 China Motion IT Ltd. 编写或维护的代码、脚本与资源文件，统一使用以下版权声明：

> Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.

该声明以字节级方式写入源码头部，按文件类型使用对应注释语法：

| 类型 | 头部写法 |
|---|---|
| `.java` / `.js` / `.css` | `/* ... */` |
| `.jsp` | `<%-- ... --%>` |
| `.xml` / `.tld` / `.schema` | `<!-- ... -->`（置于 XML 声明之后） |
| `.html` / `.htm` / `.inc` | `<!-- ... -->` |
| `.properties` / `.ini` | `# ...` |
| `.bat` | `@REM ...` |

写入过程保留原始 GBK 编码、CRLF/LF 换行与全部业务字节。原 `Copyright 2002-2003 China Motion Telecom, Inc.` 声明已全部替换（19 个文件）；`@author`、`<p>Company:` 等历史元数据按保真原则保留原文，不属版权声明。

## 第三方声明（保留原文，不覆盖）

以下文件含有第三方权利声明，按原样保留，不套用上述统一声明，以免误述著作权归属：

| 声明来源 | 涉及文件（数量） | 说明 |
|---|---:|---|
| Sun Microsystems, Inc. (2000-2001) | 50 | 来自 Java Pet Store / Tomcat 示例的 JSP、taglib 与 properties，随 WebLogic 示例分发 |
| The Apache Software Foundation (1999-2001) | 20 | Xerces / xml-commons / Struts 示例头部 |
| Apycom Software | 2 | 菜单组件 JS 的 `Copyright` 属性 |

这些第三方声明与本次新增的 China Motion 声明并存，两者均为事实陈述，不构成权利冲突判断。

## 覆盖范围与例外

- 覆盖：`*.java`、`*.jsp`、`*.xml`、`*.tld`、`*.schema`、`*.js`、`*.css`、`*.inc`、`*.html`、`*.htm`、`*.properties`、`*.ini`、`*.bat`（共 720 个文件，覆盖率 100%）。
- 不改写：`.doc` / `.pdf` / `.vsd` / `.pdm` / `.mdl` / `.mpp` 等二进制设计文档，`.gif` / `.jpg` / `.bmp` / `.psd` 等图片资源。
- 不授予开源许可；详见 [LICENSE](LICENSE)。

## 校验

统一声明写入后可幂等复跑，不会产生新增差异：

```bash
python3 scripts/normalize_copyright.py          # 预期输出 {'unchanged': 720}
bash scripts/track_archive.sh                    # 生成资产清单与漂移报告
```

全仓声明计数：

```bash
git grep -l -F "Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved." -- '*.java' '*.jsp' '*.xml' | wc -l
```
