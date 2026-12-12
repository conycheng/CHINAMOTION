# 贡献指南

本仓库以**保真归档**为第一目标，遵循与其他 China Motion 历史仓库一致的 GitHub 规范。

## 提交前检查

1. **不要转码源码**：`中间件linux环境备份文件/`、`中间件_RELEASE彩信版本/` 中的文件保留原始 GBK/GB18030 字节与换行风格；只有 `.md` 使用 UTF-8。
   版权头为纯 ASCII，按文件原换行插入。
2. **保留版权头**：非第三方文本源码文件头必须有
   `Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.`；
   新增文件运行 `python3 scripts/add_copyright.py` 补齐，CI 用 `--check` 校验。
3. **第三方组件**：`rtp-1.5.0/`、`xmlparser/`、`libxml-2.x/`、`TinyXML/` 等目录的原始声明必须原样保留，不添加本仓库版权头。
4. **不要提交明文凭据**：口令、密钥、连接串使用部署时回填的占位符，不写入仓库。
5. **不要提交构建产物与日志**：`*.o`、`*.so`、`*.a`、`*.exe`、`*.log`、`*.tar`、`*.zip`、`*.rar` 等已由 `.gitignore` 排除。
6. 提交信息用中文简述目的，例如 `docs: 整理 smmid 模块目录说明`。

## 报告问题

使用 GitHub Issue，按模板给出文件路径与行号。涉及敏感信息时不要贴明文，按 `SECURITY.md` 处理。

## 基线完整性

`tracking/baseline.tsv` 记录归档资产的 SHA-256 基线。若改动了受基线覆盖的文件，
请运行 `bash scripts/track_archive.sh` 生成报告，刷新基线并在 `CHANGELOG.md` 注明原因。
