# 变更日志

本仓库为历史代码归档。以下为归档整理与规范建设记录。

## 2026-12-08 — 脱敏、版权统一与仓库重建

- 按 SECURITY.md 完成敏感信息就地脱敏：终端 ID、10 个 TNS 节点别名、
  数据库连接串、机器名、用户名、Oracle SID、内部 UNC 路径主机名与作者名，
  共 27 处；`DMS.DOC` 采用 UTF-16LE 等长替换，文档结构不变。
- 为 18 份 SQL、2 份跟踪脚本与 1 份 CI 配置补充统一版权头
  `Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`；修正脚本 shebang 位置。
- 将根目录散落的 6 个 PBL 归入 `pbl/`；清除旧 Git 历史与
  `dist/CM_Dms.bundle`，以当前目录文件重建为单次初始提交。
- 更新 SECURITY.md、NOTICE、README.md，新增 `脱敏清单.md`。


## 2026-12-07 — 生成 Git 仓库文件（bundle）

- 生成 `dist/CM_Dms.bundle`（906 KB），含全部 2 次提交与 `refs/heads/main`，
  `git bundle verify` 校验通过；`dist/CM_Dms.bundle.sha256` 同步生成。
- 将 `dist/` 纳入资产跟踪排除口径（同 `reports/`，视为仓库导出产物），
  避免 bundle 自引用造成漂移；README 补充克隆/恢复命令。

## 2026-12-07 — 归档基线建立

- 按 GitHub 规范建立仓库结构：LICENSE、NOTICE、SECURITY.md、CHANGELOG.md、
  CONTRIBUTING.md、CODE_OF_CONDUCT.md、README.md、.gitignore、.gitattributes、
  .editorconfig、Issue 模板、CI 工作流。
- 初始化 Git 仓库（分支 `main`），35 个原始资产全部跟踪，原始字节未改动。
- 编写 README.md：还原系统定位（视聆通 SLT C 类代理代收费系统）、PB 模块地图、
  数据模型与业务链路、DMS.DOC 测试反馈要点、风险说明。
- 新增 `scripts/track_archive.py`（及 `.sh` 包装）与 `tracking/baseline.tsv`，
  CI 在 push/PR 与每周定时运行漂移校验。
