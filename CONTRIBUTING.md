# 贡献指南

本仓库以**保真归档**为第一目标。任何改动都应保持历史字节码与可追溯性。

## 提交前检查

1. **不要转码源码**：`cm_mBSS/` 中的 `.java` / `.jsp` / `.properties` 保留原始 GBK 字节与 CRLF 换行；
   只新增或修改 `.md` / `.py` / `.yml` 时使用 UTF-8 + LF。
2. **不要提交明文凭据**：口令、密钥、连接串统一使用占位符，参照 `docs/凭据复核清单.md`。
3. **不要提交构建产物与日志**：`*.class` / `*.jar` / `*.war` / `*.log` / `CVS/` / `_tmp_war_*/` 已被 `.gitignore` 排除。
4. **不要提交隔离区**：树外 `.mBSS_trash/` 中的文件仅供取证还原，不纳入版本控制。
5. **版权头**：新增源码文件请按 `NOTICE.md` 的约定写入统一声明，并运行
   `python3 scripts/normalize_copyright.py` 校验幂等性。
6. 新增文件请放到对应目录；提交信息使用中文简述改动目的，例如 `docs: 补充开户流程说明`。

## 报告问题

用 GitHub Issue 反馈，附上文件路径与行号。若涉及敏感信息，不要贴明文，按 `SECURITY.md` 的方式报告。

## 基线完整性

`tracking/baseline.tsv` 记录归档资产的路径、字节数与 SHA-256。若改动了受基线覆盖的文件，
请运行 `bash scripts/track_archive.sh` 更新基线，并在 `CHANGELOG.md` 注明原因。
