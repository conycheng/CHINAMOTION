#!/usr/bin/env bash
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# 归档跟踪：资产清单（路径 / 字节数 / SHA-256）、与基线漂移比对、结构与版权校验。
# 报告写入 reports/（被 .gitignore 排除）；基线为 tracking/baseline.tsv。
set -uo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$ROOT"

BASELINE="tracking/baseline.tsv"
CURRENT="$(mktemp)"
REPORT="reports/archive-tracking-$(date +%Y%m%d_%H%M%S).md"
mkdir -p reports

CANON="Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved."

# ---- 1. 生成资产清单（排除 .git / 报告 / 工作区数据；按字节读取，不解码）----
find . -type f \
  -not -path './.git/*' \
  -not -path './reports/*' \
  -not -path './dist/*' \
  -not -path './tracking/baseline.tsv' \
  -not -path './.workbuddy/*' \
  -not -path './__pycache__/*' \
  -print0 | sort -z | while IFS= read -r -d '' f; do
  rel="${f#./}"
  bytes=$(stat -c%s "$f" 2>/dev/null || echo 0)
  sha=$(sha256sum "$f" 2>/dev/null | cut -d' ' -f1)
  printf '%s\t%s\t%s\n' "$rel" "$bytes" "$sha"
done > "$CURRENT"

total=$(wc -l < "$CURRENT" | tr -d '[:space:]')
bytes_total=$(awk -F'\t' '{s+=$2} END{printf "%.2f", s/1024/1024}' "$CURRENT")

# ---- 2. 与基线比对 ----
if [ -f "$BASELINE" ]; then
  added=$(comm -13 <(cut -f1 "$BASELINE" | sort) <(cut -f1 "$CURRENT" | sort) | wc -l | tr -d '[:space:]')
  removed=$(comm -23 <(cut -f1 "$BASELINE" | sort) <(cut -f1 "$CURRENT" | sort) | wc -l | tr -d '[:space:]')
  modified=$(join -t$'\t' <(sort "$BASELINE") <(sort "$CURRENT") | awk -F'\t' '$3!=$5 {n++} END{print n+0}')
else
  added=0; removed=0; modified=0
fi

# ---- 3. 结构与版权校验 ----
jar=$(find . -name '*.jar' -not -path './.git/*' | wc -l | tr -d '[:space:]')
class=$(find . -name '*.class' -not -path './.git/*' | wc -l | tr -d '[:space:]')
cvs=$(find . -type d -name CVS -not -path './.git/*' | wc -l | tr -d '[:space:]')
tmpwar=$(find . -type d -name '_tmp_war_*' -not -path './.git/*' | wc -l | tr -d '[:space:]')
backups=$(find . -type f \( -name '*~' -o -name '*.bak' -o -name '*.java~1~' \) -not -path './.git/*' | wc -l | tr -d '[:space:]')
copyright=$(grep -rIl -F "$CANON" . \
  --include='*.java' --include='*.jsp' --include='*.xml' --include='*.tld' \
  --include='*.schema' --include='*.js' --include='*.css' --include='*.inc' \
  --include='*.html' --include='*.htm' --include='*.properties' --include='*.ini' \
  --include='*.bat' --include='*.BAT' --exclude-dir=.git --exclude-dir=reports 2>/dev/null | wc -l | tr -d '[:space:]')
src_total=$(find . -type f \( -iname '*.java' -o -iname '*.jsp' -o -iname '*.xml' -o -iname '*.tld' \
  -o -iname '*.schema' -o -iname '*.js' -o -iname '*.css' -o -iname '*.inc' -o -iname '*.html' \
  -o -iname '*.htm' -o -iname '*.properties' -o -iname '*.ini' -o -iname '*.bat' \) \
  -not -path './.git/*' -not -path './reports/*' | wc -l | tr -d '[:space:]')
old_copyright=$(grep -rIl -E 'Copyright[^\n]*2002-2003 China Motion|Copyright \(c\) 1995-2004' . \
  --include='*.java' --include='*.jsp' --include='*.xml' --include='*.bat' \
  --exclude-dir=.git --exclude-dir=reports 2>/dev/null | wc -l | tr -d '[:space:]')

# ---- 4. 输出报告 ----
{
  echo "# mBSS 归档跟踪报告"
  echo
  echo "生成时间：$(date '+%Y-%m-%d %H:%M:%S %z')"
  echo
  echo "## 资产总览"
  echo
  echo "| 指标 | 值 |"
  echo "|---|---:|"
  echo "| 跟踪文件数 | $total |"
  echo "| 逻辑大小 (MiB) | $bytes_total |"
  echo "| 相对基线新增 | $added |"
  echo "| 相对基线删除 | $removed |"
  echo "| 相对基线修改 | $modified |"
  echo
  echo "## 结构校验（应全为 0）"
  echo
  echo "| 项目 | 计数 |"
  echo "|---|---:|"
  echo "| jar | $jar |"
  echo "| class | $class |"
  echo "| CVS 目录 | $cvs |"
  echo "| WebLogic 临时目录 | $tmpwar |"
  echo "| 备份/临时文件 | $backups |"
  echo
  echo "## 版权校验"
  echo
  echo "| 项目 | 值 |"
  echo "|---|---:|"
  echo "| 含统一声明的源码文件 | $copyright |"
  echo "| 受覆盖源码文件总数 | $src_total |"
  echo "| 旧 China Motion 声明残留 | $old_copyright |"
  echo
  if [ "$copyright" -eq "$src_total" ] && [ "$old_copyright" -eq 0 ] && \
     [ "$jar" -eq 0 ] && [ "$class" -eq 0 ] && [ "$cvs" -eq 0 ] && \
     [ "$tmpwar" -eq 0 ] && [ "$backups" -eq 0 ]; then
    echo "**校验结论：PASS**"
  else
    echo "**校验结论：FAIL — 请检查上述非零项**"
  fi
} > "$REPORT"

echo "报告已生成：$REPORT"
echo "文件数=$total 新增=$added 删除=$removed 修改=$modified 版权=$copyright/$src_total"
grep '校验结论' "$REPORT"

# 用 --update 刷新基线：bash scripts/track_archive.sh --update
if [ "${1:-}" = "--update" ]; then
  cp "$CURRENT" "$BASELINE"
  echo "基线已更新：$BASELINE ($total 项)"
fi

rm -f "$CURRENT"
