# CMMAIL（cm.mail）目录代码分析报告
> 版权声明：Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.


> **状态说明**：本报告是 2026-11-18 的**整理前快照**（309 文件、含 `cmmail/` 重复树）。2026-11-19 已完成去重合并（309 → 158）、代码版权标注与 Git 初始化；当前结构以 `README.md`、`整理记录.md` 为准。报告中的路径与计数反映整理前状态。

> 分析对象（历史路径）：`/media/HuaWei-Pk/Mobile Code/Code/01.03.CM.Cmmail/`
> 当前路径：`E:\Code\01.06.CM.Cmmail`（目录更名后指向同一归档）
> 分析时间：2026-11-18
> 结论先行：这是一个**文档型归档**，不是可构建工程。真正可称"代码"的只有 1 个 C CGI 程序（含 1 份字节级副本）和 2 个静态 HTML 页面（各含 1 份副本）。核心 C 程序存在多处高危安全缺陷。

---

## 1. 目录与代码资产盘点

整棵目录共 308 个文件，按扩展名统计：

| 类型 | 数量 | 说明 |
|---|---:|---|
| `.xls` | 136 | 2001–2003 年维护日志、运营报表 |
| `.doc` | 106 | 手册、技术方案、接口协议、白皮书 |
| `.txt` | 44 | 用户资料、技术笔记 |
| `.ppt` / `.pdf` | 10 / 5 | 方案汇报、NetApp 硬件资料 |
| `.html` | 4 | CALL 台网页传呼页面（2 个页面 × 2 份副本） |
| `.c` | 2 | **唯一 C 源码 `viewpost.c`**（2 份字节级副本） |
| `.md` | 1 | 归档说明 `README.md` |

**源码清单（全部代码）：**

| 文件 | 大小 | 副本 | 编码 |
|---|---:|---|---|
| `CMMAIL维护文档/维护和功能/viewpost.c` | 8556 B / 371 行 | 与 `cmmail/` 下同名文件字节级完全一致 | GBK + CRLF |
| `CMMAIL资源和优化/CALL台号码.html` | 13442 B | 与 `cmmail/` 下同名文件一致 | GB2312 + CRLF |
| `CMMAIL资源和优化/CALL－修改.html` | 9313 B | 与 `cmmail/` 下同名文件一致 | GB2312 + CRLF |

整套顶层文档与 `cmmail/` 子目录是一份**重复树**（内容资产，归档时未去重）。没有 Java/JSP/EJB 目录、没有 `.sql` 脚本、没有 `web.xml` / `build.xml`。

**从文档名还原的系统全貌：** 润迅（China Motion）CMMAIL 邮件系统，1999–2003 年运营，包含 Webmail（模板/HTML、通用模块公共函数、系统模块设计、WEBMAIL 技术方案）、邮件网关接口协议、手机配送邮箱/邮件提醒、反垃圾邮件、数据库备份与表结构、区域管理员与系统管理员手册等。这是一套典型的**早期 CGI + 静态 HTML** 架构。

---

## 2. 核心源码分析：`viewpost.c`

### 2.1 定位与来源

这是一个 UNIX C / CGI 程序，标题为"阅读文章"，功能是**读取 BBS 版面文章并以 HTML 输出**。注意：它并非邮件业务代码，代码中 hardcoded 指向 `www.sti.jnu.edu.cn`（暨南大学），`BBSID "STI"`、`BBSHOME "/export/home/bbs/"`。它很可能是维护文档中作为"C CGI 范例"被收录的**外源 BBS 代码**（风格接近 90 年代火鸟 BBS），被放进 CMMAIL 维护文档目录供参考。

### 2.2 结构与关键函数

```
viewpost.c (371 行)
├─ 常量/类型定义 (L15–84)
│  ├─ HEADERSIZE 80, PATHLEN 80, NAMELEN 12, ADDRLEN 99, TITLELEN 63
│  ├─ 文件标志 FILE_UNREAD/MARKED/BINARY/LOCAL
│  ├─ 状态码 S_OK…S_TEMPFAIL (0–11)
│  ├─ HEADER / CFNODE 结构体（缓存文件节点）
│  └─ BBSHOME "/export/home/bbs/", BCACHE_DIR ".bcache"
├─ hex2SHORT()        L89   — 4 位十六进制转 SHORT
├─ get_cachefile()    L104  — 检查/创建 .bcache 并拼缓存路径（main 未调用）
├─ SHORTcpy()         L121  — 将 fileid 格式化为 4 位十六进制文件名
├─ fileid_to_fname()  L130  — 拼出 <dir>/<4位十六进制> 文件路径
├─ strip_trailing_space() L140 — 去尾部空白
├─ checkcolor()       L149  — 把 ANSI 转义 \x1B[3Xm 转成 <font color="...">
├─ checklink()        L245  — 把 http:// 与 ftp:// 文本转成 <A HREF>
└─ main()             L280  — CGI 入口
   ├─ 输出 HTML 头（背景图为硬编码外站 URL） L297–303
   ├─ 读 QUERY_STRING，按 '&' 拆成 boardname 与 numstring L305–320
   ├─ 拼接路径 /export/home/bbs/boards/<board>/<4hex> L322–326
   ├─ fopen 文章文件，失败输出"本文不存在!!!" L328–332
   ├─ 打印回复链接 postform?<board>&<postnum> L333
   ├─ 读前 3 行作为标题/作者等加粗输出 L334–345
   └─ 逐行：checkcolor → checklink(http) → checklink(ftp) → printf(buf) L348–355
```

**请求数据流向：**

```
浏览器 GET /cgi-bin/viewpost?版面&文章号
        │  QUERY_STRING 环境变量
        ▼
strcpy 到 QueryString[80] → 拆出 boardname、numstring → atoi 得 postnum
        ▼
路径拼接 /export/home/bbs/boards/ + boardname + "/" + 4位hex(postnum)
        ▼
fopen → fgets(每次 256 字节) → checkcolor/checklink → printf 输出 HTML
```

### 2.3 严重安全问题（按危害排序）

| # | 类型 | 位置 | 说明 |
|---|---|---|---|
| 1 | **栈缓冲区溢出** | `main` L290 `char buf[HEADERSIZE+20]` = **100 字节**，但 L334/338/342/348 用 `fgets(buf, 256, fp)` 读最多 **255 字节** | 只要文章某一行超过 99 字节即溢出栈。若攻击者能发帖即可远程利用，理论上可导致崩溃或代码执行。 |
| 2 | **格式化字符串漏洞** | L354 `printf(buf)` | `buf` 内容来自文件（可由用户发帖控制）。含 `%s`/`%n` 即可读取内存或任意地址写，造成信息泄露/崩溃/提权。 |
| 3 | **路径遍历 / 任意文件读取** | L316 `strcpy(boardname, inp)` 后 L322–323 直接 `strcat(pathname, boardname)` | `boardname` 未做任何过滤，`QUERY_STRING=../../../etc&xxxx` 可跳出 boards 目录，读取系统上具有 4 位十六进制文件名的任意文件。 |
| 4 | **QUERY_STRING 溢出** | L288 `char QueryString[80]` + L306 `strcpy(QueryString, getenv("QUERY_STRING"))` | 传入超过 79 字节的查询串即溢出；`boardname[80]`、`numstring[80]` 同样由 `strcpy` 无长度校验写入。 |
| 5 | **XSS（跨站脚本）** | L334–355 全部文章正文未经 HTML 实体转义直接输出 | 文章/标题中写入 `<script>` 即可在浏览者浏览器执行；`checkcolor()` 还直接拼接 `<font>` 标签。 |
| 6 | **checkcolor/checklink 越界** | L149–276 | `char tmp[256]` 配合多次 `strcat`，`strncpy(color, strp+1, 4)` 在转义序列位于行尾时越界读，`strp+12` 等指针推进无边界检查。 |
| 7 | **输入未校验** | L320 `atoi(numstring)` | 负数/超大值未处理；`SHORT` 截断；缺陷可被用于探测异常路径。 |
| 8 | **信息泄露 / 硬编码** | L80、L303、L333 | 暴露服务器内部路径 `/export/home/bbs/`、外站域名 `www.sti.jnu.edu.cn`、CGI 端点 `postform`。 |
| 9 | **变量遮蔽 / 维护缺陷** | 全局 `colorflag`(L87) 与 `main` 内局部 `colorflag`(L293) 同名 | 局部遮蔽全局，逻辑依赖全局默认 0 偶然正确，可读性差、易错。 |
| 10 | **过时/不可移植写法** | 全文 | K&R 隐式 int 返回（如 `checkcolor()`）、`malloc.h`、`//` 与老式风格混用，反映 90 年代中期代码；`typedef unsigned LONG` 的 16/32 位注释体现年代局限。 |

**综合评级：** 以现代标准看属于**高危遗留代码**。若该二进制仍在公网运行，仅第 1–4 项就足以构成严重入侵入口。它作为历史归档有价值，但**绝不应被直接部署或复用**。

### 2.4 正面/中性特征

- 功能划分清晰：颜色转换、链接转换、文件 ID 编码各自独立成函数。
- 使用固定长度结构体（HEADER/CFNODE）表达缓存文件元数据，思路符合当时 BBS 缓存设计。
- `strip_trailing_space()` 与状态码枚举体现了一定的健壮性/规范化意图。
- 以 `printf` 直接输出 CGI 响应是当时标准做法（无模板引擎）。

---

## 3. 两个 HTML 页面分析

`CALL台号码.html`（FrontPage 3.0 生成）与 `CALL－修改.html`（FrontPage 4.0 生成）是"**网页传呼**"表单页，功能几乎相同：

- **动作**：`POST http://message.com.cn/cgi-bin/ips/webpaging`，`hidden backurl=http://message.com.cn/webpage.htm`。
- **字段**：呼台下拉框 `stnid`（列出全国/港澳/广东/北京/上海/南京/杭州/大庆等数十个润迅传呼台编号）、呼机号码 `pageno`、机型 `pagertype`、自己姓氏 `firstname`、称谓 `title`、对方姓氏 `surname`、**传呼密码 `passwd`（type=password）**、留言 `msg`。
- **校验**：仅客户端 JavaScript `FrontPage_Form1_Validator()`——`pageno` 限 1–13 位且只允许 `0-9- ,`，`msg` 非空；**无任何服务端校验痕迹**（表单直接 POST 到外部域名）。
- **风险点**：`passwd` 字段通过 **HTTP 明文 POST** 提交（action 为 `http://`，非 HTTPS），传呼确认密码存在被嗅探风险；大量硬编码外站链接与 `mailto:cmmail@china-motion.com`；FrontPage 生成代码冗余、可维护性差。

> README 中登记的"凭据复核"即这两页的密码输入框（CALL台号码.html:71–72 / CALL－修改.html:81–82），属表单字段而非泄露的明文口令，风险较低。

---

## 4. 总体评价与建议

1. **资产定位**：本目录是 CMMAIL 邮件系统的**运维/开发文档归档**，代码只是佐证材料，不能作为软件工程产物看待。
2. **代码规模**：真实代码量约 371 行 C + 约 230 行 HTML（含大量重复标记），技术栈为 UNIX C CGI + 静态 HTML + JavaScript。
3. **架构特征**：无分层、无模板引擎、无 ORM、无框架；CGI 直连文件系统，输入直接进 `strcpy`/`sprintf`/`printf`，是 1999–2000 年典型的"脚本式 CGI"形态。
4. **安全结论**：`viewpost.c` 存在**栈溢出、格式化字符串、路径遍历、XSS** 等 4 类高危漏洞，具备教科书级反面案例价值；HTML 页面存在明文传输密码问题。
5. **处置建议**：
   - 保持归档状态，仅作检索/取证与历史研究，不编译、不部署、不接入网络。
   - 若要复用其思想，应重写为现代栈（参数化查询/路径白名单/HTML 转义/边界安全函数），切勿复制粘贴原码。
   - 可考虑将"重复文档树"合并、空目录清理、`CMMAILl维护日志` 拼写修正等列入人工整理清单（README 已记录）。

---

*附：本报告基于对整个目录的全量文件枚举、编码转换后逐行阅读源码、以及文档目录结构取证完成。原始文件字节未作任何修改。*
