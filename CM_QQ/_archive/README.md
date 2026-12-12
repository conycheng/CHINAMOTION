# 09.QQ 归档说明

本目录由「整理」步骤生成，用于把**与源码无关**的文件从工作区里分离出去。
所有内容均为**移动**（同一磁盘内重命名），没有删除任何文件。

## 目录结构

| 子目录 | 内容 | 说明 |
|---|---|---|
| `build-artifacts/` | 78 个文件 | 编译中间产物：`.obj .pdb .ncb .pch .ilk .suo .opt .plg .aps .res .idb .o .scc .clw .exe .log .decls .i` |
| `packages/` | 28 个文件 | 源码压缩包与离线文档：20 个 `.zip`、4 个 `.gz`、1 个 `.rar`、2 个 `.chm`（vckbase28/29，合计 6.9 MB） |
| `web-capture/` | 8 个目录 | 2004 年抓取的网页快照目录（`CodeGuru *.files`、`Forum MSDN.files`、`The Code Project *.files`），约 423 个 `.htm/.gif`，不是代码 |
| `vcs-metadata/` | 23 个 CVS 目录 + 1 个 `.cvsignore` | 早已失效的版本控制元数据（`Entries/Repository/Root`） |
| `归档清单.csv` | — | 前 114 项的逐条映射：类别、原路径、归档路径、字节数 |

## 容量对比

| | 文件数 | 体积 |
|---|---|---|
| 整理前（09.QQ 全量） | 1074 | 41.3 MB |
| `_archive/` | 600 | 38.8 MB |
| 整理后工作区（源码 + 工程文件） | 476 | 2.6 MB |

工作区里剩下的 309 个代码文件（`.cpp/.h/.c/.java/.asm`）才是真正的代码资产。

## 如何还原

任意单项恢复，按 `归档清单.csv` 的「原路径 / 归档路径」两列反向移动即可。整体回滚：

```powershell
$root = "C:\Code\china motion\09.QQ"
foreach ($c in 'build-artifacts','packages','web-capture','vcs-metadata') {
  $src = Join-Path $root "_archive\$c"
  if (Test-Path -LiteralPath $src) {
    Get-ChildItem -LiteralPath $src -Recurse -Force -Container:$false |
      ForEach-Object {
        $rel = $_.FullName.Substring($src.Length + 1)
        $dst = Join-Path $root $rel
        New-Item -ItemType Directory -Path (Split-Path -Parent $dst) -Force | Out-Null
        Move-Item -LiteralPath $_.FullName -Destination $dst
      }
  }
}
```

## 未移动的内容与原因

- **重复拷贝未合并**：`Winsockiocp\Winsockiocp` 与 `chatserver\WinsockIOCP_demo` 是同一套 IOCP 示例的两份拷贝，24 个文件逐字节相同，但两者代码量分别为 3605 行与 3501 行，**已经分叉**（并非纯重复）。删除任何一份都会丢失差异，因此两份都保留，由你决定哪份是正本。
- **根目录的孤儿源文件**：`debriefingeditordlg.cpp` / `.h`（452 行）是一个「述职编辑器对话框」，与 QQ/IM 主题无关，也不属于任何现有工程。属于源码，保留原位。
- **只读/隐藏属性未改动**：工作区源码带有 `readonly + hidden` 属性（2004 年归档时设置），本次未修改任何属性。
