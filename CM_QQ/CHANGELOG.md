# CHANGELOG

## 2026-11-22 — 复核与补全

- 复核确认：工作区 417 个文件，无垃圾/构建产物残留；剩余逐字节重复组仅为各工程标准 `resource.ico` 模板与第三方 `COPYING/LICENSE`，属合理保留。
- 为 8 个第一方资源脚本（`.rc/.rc2`）补充统一版权头；此前 83 个 C/C++ 源码的版权头格式全部一致，无需改动。
- 移除 `Winsockiocp/Winsockiocp/IOCP_Server/IOCP_Server.dsp` 与 `TestClient/TestClient.dsp` 中指向不存在 `ReadMe.txt` 的失效源码引用。
- `.gitattributes` 增加 `.rc/.rc2` 的 CRLF 固定规则，避免旧版 VC 资源脚本换行被 Git 归一化。
- 第三方 `demos/ariannexp-0.12-src` 的工程文件仍有 7 处失效引用（4 处 `ReadMe.txt`、3 处 SWIG 生成文件 `config.h`/`arianne.i`/`arianne_wrap.cxx`）；因其属第三方上游工程且与版权无关，保留原样。
- 本轮共修改 11 个文件，均为第一方资源脚本/工程文件或项目文档。

## 2026-11-22 — Git 基线与保守清理

### 清理与隔离

所有清理均通过移动到同级隔离区完成，未物理删除。

- 隔离区：`/media/HuaWei-Pk/Mobile Code/Code/.Zjj_trash/01.09.CM.QQ`
- 逐项清单：`/media/HuaWei-Pk/Mobile Code/Code/.Zjj_trash/CM_QQ_move_manifest.tsv`
- 工作区非归档文件：477 → 411
- 移动文件：66
  - `build/`：1 个 FreeBSD ELF 可执行文件
  - `duplicates/`：1 个 `.bak` 逐字节副本 + 6 个 `MessageMapSimulation` 逐字节副本 + 45 个非正本 IOCP 拷贝
  - `web-capture/`：13 个网页快照/图片文档
- 对账：`BEFORE=477 MOVED=66 AFTER=411 TRASH_FILES=66 ALL_OK=1`

### 版权

- 新增 `COPYRIGHT`、`LICENSE`、`NOTICE`。
- 83 个第一方 `.c/.cpp/.h/.hpp/.cc/.cxx` 源码文件添加统一版权头：
  `Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`
- 第三方源码（Volition、Zhaohui Xing、FOicq、ariannexp、marauroa）保留原版权/许可证，未添加统一版权头。

### Git 规范

- 初始化 Git 仓库，分支 `main`。
- 新增 `.gitignore`：忽略 `_archive/`、构建产物、压缩包、遗留 VCS 元数据与临时文件。
- 新增 `.gitattributes`：旧版 VC 工程文件固定 CRLF，源码由 Git 自动识别，二进制资源不做换行转换。
- 更新 `README.md`，补充目录结构、版权范围、清理结果与还原方式。

### 待人工确认

- FOicq 的开源许可证类型仍未从归档内文件确认；如需对外分发，应先核实其原始许可证。
- `_archive/` 与同级隔离区均保留在磁盘上，确认无需回滚后可另行处理；本次不做物理删除。
