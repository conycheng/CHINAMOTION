# 贡献指南 — CMMAIL 归档
> 版权声明：Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.


本仓库的目标是**保真、可检索、可追溯**，不是继续开发 CMMAIL 系统。

## 可以贡献

- 补充文献、目录说明与考证结果，注明来源与年代。
- 修正 README / 整理记录 / 分析报告中的事实性错误。
- 改进归档跟踪脚本与 CI，但不得改变任何归档资产的字节。
- 发现敏感信息时，通过 Issue 报告路径与类型，不要粘贴明文值。

## 不允许

- 修改、重排、格式化任何历史 `.doc` / `.xls` / `.txt` / `.html` / `.c` 文件。
- 编译、修复或复用 `viewpost.c`（高危遗留代码）。
- 删除归档资产。若确需移出，必须先完整备份、生成哈希清单并记录相对路径与理由。
- 使用会转换编码或换行符的编辑器批量保存历史文件（仓库已用 `.gitattributes` 锁定 `* -text`）。

## 资产变更流程

1. 用 `bash scripts/track_archive.sh` 生成当前清单与报告。
2. 说明变更原因、影响文件与还原方式。
3. 同步刷新 `tracking/baseline.tsv`。
4. 提交信息以 `chore:` / `docs:` 开头，并写清归档口径变化。

## 校验

```bash
bash scripts/track_archive.sh     # 生成 reports/ 下的清单与报告
cp reports/archive-manifest.tsv tracking/baseline.tsv   # 仅在资产变更后刷新
git bundle verify dist/CM_Cmmail.bundle                  # 校验归档包
```
