#!/usr/bin/env bash
# 01.06.CM.Cmmail 归档跟踪脚本（历史路径 01.03.CM.Cmmail）
# ---------------------------------------------------------------------------
# 为 CMMAIL 邮件系统文档归档仓库生成可复核的资产清单与跟踪报告。
# 只读归档资产（仅向 reports/ 写出结果），不改动任何原始文件。
#
# 输出：
#   reports/archive-manifest.tsv  当前资产清单（路径 / 字节数 / SHA-256）
#   reports/tracking-report.md    人类可读的跟踪报告
#   $GITHUB_STEP_SUMMARY          若运行在 GitHub Actions，同步写入作业摘要
#
# 退出码：必需归档结构缺失时为 1，其余情况为 0（漂移仅告警，不阻断）。
# ---------------------------------------------------------------------------
set -euo pipefail

REPORT_DIR="reports"
MANIFEST="$REPORT_DIR/archive-manifest.tsv"
REPORT="$REPORT_DIR/tracking-report.md"
BASELINE="tracking/baseline.tsv"
SUMMARY_FILE="${GITHUB_STEP_SUMMARY:-}"

mkdir -p "$REPORT_DIR"

# ---------------------------- 提交元信息 -----------------------------------
sha_full=$(git rev-parse HEAD)
sha_short=$(git rev-parse --short HEAD)
subject=$(git log -1 --pretty=%s)
author=$(git log -1 --pretty=%an)
date_iso=$(git log -1 --pretty=%cd --date=iso-strict)
if [ -n "${GITHUB_SERVER_URL:-}" ] && [ -n "${GITHUB_REPOSITORY:-}" ]; then
  run_url="${GITHUB_SERVER_URL}/${GITHUB_REPOSITORY}/actions/runs/${GITHUB_RUN_ID:-}"
else
  run_url="本地运行"
fi

# ---------------------------- 生成当前清单 ---------------------------------
# 仅统计归档资产；跟踪系统自身的文件（.github / scripts / tracking / reports）
# 不计入，避免跟踪系统把自身变更误报为资产漂移。
printf 'path\tsize_bytes\tsha256\n' > "$MANIFEST"
while IFS= read -r -d '' f; do
  case "$f" in
    .github/*|scripts/*|tracking/*|reports/*|dist/*) continue ;;
  esac
  [ -f "$f" ] || continue
  size=$(wc -c < "$f" | tr -d '[:space:]')
  hash=$(sha256sum "$f" | awk '{print $1}')
  printf '%s\t%s\t%s\n' "$f" "$size" "$hash" >> "$MANIFEST"
done < <(git ls-files -z)

stats=$(awk -F'\t' 'NR>1 { n++; s+=$2; if ($2==0) e++ } END { printf "%d\t%d\t%d", n, s, e+0 }' "$MANIFEST")
IFS=$'\t' read -r file_count total_bytes empty_count <<< "$stats"
human_size=$(awk -v b="$total_bytes" 'BEGIN {
  split("B KiB MiB GiB", u, " ");
  i = 1;
  while (b >= 1024 && i < 4) { b /= 1024; i++ }
  printf "%.1f %s", b, u[i]
}')

dir_breakdown=$(awk -F'\t' 'NR>1 { d = index($1, "/") ? substr($1, 1, index($1, "/") - 1) : "(仓库根目录)"; c[d]++ } END { for (d in c) printf "| `%s` | %d |\n", d, c[d] }' "$MANIFEST" | sort)
ext_breakdown=$(awk -F'\t' 'NR>1 { n=split($1, a, "."); e=(n>1 ? tolower(a[n]) : "(无扩展名)"); c[e]++ } END { for (x in c) printf "| `%s` | %d |\n", x, c[x] }' "$MANIFEST" | sort -t'|' -k3 -nr | head -20)

# ---------------------------- 结构校验 -------------------------------------
# 说明：CMMAIL收费可行性、CMMAILl维护日志 为历史空目录，Git 不跟踪空目录，
# 故结构校验以有文件的主题目录与三个代码文件为准。
required_paths=(
  "README.md"
  "LICENSE"
  "整理记录.md"
  "CMMAIL维护文档/维护和功能/viewpost.c"
  "CMMAIL资源和优化/CALL台号码.html"
  "CMMAIL资源和优化/CALL－修改.html"
  "CMMAIL开发文档"
  "CMMAIL其他文档"
  "CMMAIL手机配送邮箱"
  "CMMAIL维护文档"
  "CMMAIL邮件过滤"
  "CMMAIL资源和优化"
  "CMMAILl维护日志"
)
structure_rows=""
missing=0
for p in "${required_paths[@]}"; do
  if [ -e "$p" ]; then
    structure_rows+="| \`$p\` | OK |"$'\n'
  else
    structure_rows+="| \`$p\` | **缺失** |"$'\n'
    missing=$((missing + 1))
  fi
done

# ---------------------------- 版本间变更 -----------------------------------
if git rev-parse --verify -q HEAD~1 >/dev/null 2>&1; then
  change_rows=$(git diff --name-status HEAD~1 HEAD | awk -F'\t' '{ printf "| %s | `%s` |\n", $1, $2 }' | head -40)
  [ -n "$change_rows" ] || change_rows="| — | 与上一版本无文件差异 |"
else
  change_rows="| — | 仓库仅一个基线提交，暂无前序版本可比 |"
fi

# ---------------------------- 基线漂移 -------------------------------------
drift_summary="未配置基线（运行 scripts/track_archive.sh 时请一并提交 tracking/baseline.tsv）。"
drift_rows=""
drift_flag=0
if [ -f "$BASELINE" ]; then
  drift=$(awk -F'\t' '
    FNR == NR { if (FNR > 1) base[$1] = $3; next }
    FNR > 1 {
      if (!($1 in base)) add[$1] = 1
      else if (base[$1] != $3) mod[$1] = 1
      seen[$1] = 1
    }
    END {
      for (p in base) if (!(p in seen)) del[p] = 1
      na = nm = nd = 0
      for (p in add) na++
      for (p in mod) nm++
      for (p in del) nd++
      printf "added=%d modified=%d removed=%d\n", na, nm, nd
      for (p in add) print "A\t" p
      for (p in mod) print "M\t" p
      for (p in del) print "D\t" p
    }
  ' "$BASELINE" "$MANIFEST")
  drift_summary=$(printf '%s' "$drift" | head -1)
  drift_rows=$(printf '%s' "$drift" | tail -n +2 | head -50 | awk -F'\t' '{ printf "| %s | `%s` |\n", $1, $2 }')
  [ -n "$drift_rows" ] || drift_rows="| — | 与基线一致，无漂移 |"
  added_n=$(printf '%s\n' "$drift_summary" | sed -n 's/.*added=\([0-9]*\).*/\1/p')
  modified_n=$(printf '%s\n' "$drift_summary" | sed -n 's/.*modified=\([0-9]*\).*/\1/p')
  removed_n=$(printf '%s\n' "$drift_summary" | sed -n 's/.*removed=\([0-9]*\).*/\1/p')
  if [ "${added_n:-0}" -gt 0 ] || [ "${modified_n:-0}" -gt 0 ] || [ "${removed_n:-0}" -gt 0 ]; then
    drift_flag=1
  fi
fi

# ---------------------------- 资产策略检查 ---------------------------------
policy_rows=$(awk -F'\t' 'NR>1 { low=tolower($1); if (low ~ /\.(exe|dll|ocx|class|jar|war|log|tmp|bak)$/) printf "| `%s` |\n", $1 }' "$MANIFEST" | head -30)
[ -n "$policy_rows" ] || policy_rows="| — | 未发现编译产物/运行日志被误跟踪 |"

# 版权合规计数（仅计数，不输出内容）
# 注意：排除 scripts/ 等跟踪设施自身，否则脚本内的检测正则会被 git grep 自匹配。
COUNT_PATHS=(. ':(exclude)scripts/*' ':(exclude).github/*' ':(exclude)tracking/*' ':(exclude)reports/*' ':(exclude)dist/*')
copyright_n=$( (git grep -Il -F 'Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.' HEAD -- "${COUNT_PATHS[@]}" 2>/dev/null || true) | wc -l | tr -d '[:space:]')
old_copyright_n=$( (git grep -Il -E '1995-200[34]|1995-2003' HEAD -- "${COUNT_PATHS[@]}" 2>/dev/null || true) | wc -l | tr -d '[:space:]')

# 疑似明文凭据的文件数量，绝不输出匹配内容或密码值。
# 注：CALL台号码.html / CALL－修改.html 中的 passwd 为表单字段名，非泄露明文。
cred_count=$( (git grep -Il -i -E '(password|passwd|pwd|secret|token)[[:space:]]*[:=]' HEAD -- '*.c' '*.html' '*.md' '*.txt' 2>/dev/null || true) | wc -l | tr -d '[:space:]')

# ---------------------------- 组装报告 -------------------------------------
{
  echo "# 01.06.CM.Cmmail 归档跟踪报告"
  echo
  echo "> 本仓库为 China Motion IT Ltd. CMMAIL 邮件系统的文档归档，非可构建工程。以下结果由 \`scripts/track_archive.sh\` 自动生成，用于持续跟踪归档资产的完整性与变更。"
  echo
  echo "## 运行信息"
  echo
  echo "| 项目 | 值 |"
  echo "|---|---|"
  echo "| 提交 | \`$sha_short\` ($sha_full) |"
  echo "| 提交信息 | $subject |"
  echo "| 作者 / 时间 | $author / $date_iso |"
  echo "| 跟踪资产数 | $file_count |"
  echo "| 归档体积 | $human_size ($total_bytes bytes) |"
  echo "| 空文件数 | $empty_count |"
  echo "| 版权合规文件数 | $copyright_n |"
  echo "| 旧版权串残留文件数 | $old_copyright_n |"
  echo "| 运行地址 | $run_url |"
  echo
  echo "## 目录分布"
  echo
  echo "| 顶层目录 | 文件数 |"
  echo "|---|---:|"
  printf '%s\n' "$dir_breakdown"
  echo
  echo "## 扩展名分布（前 20）"
  echo
  echo "| 扩展名 | 文件数 |"
  echo "|---|---:|"
  printf '%s\n' "$ext_breakdown"
  echo
  echo "## 归档结构校验"
  echo
  echo "| 必需路径 | 状态 |"
  echo "|---|---|"
  printf '%b' "$structure_rows"
  echo
  echo "## 基线漂移跟踪"
  echo
  echo "$drift_summary"
  echo
  echo "| 变更 | 路径 |"
  echo "|---|---|"
  printf '%s\n' "$drift_rows"
  echo
  echo "## 上一版本变更"
  echo
  echo "| 状态 | 路径 |"
  echo "|---|---|"
  printf '%s\n' "$change_rows"
  echo
  echo "## 资产策略检查"
  echo
  echo "被跟踪的二进制产物/日志（归档资产可能有意保留，此处仅列出供核查，非阻断项）："
  echo
  echo "| 路径 |"
  echo "|---|"
  printf '%s\n' "$policy_rows"
  echo
  echo "疑似含明文凭据的文本文件数量（仅计数，不输出内容）：**$cred_count**"
  echo
  echo "## 产物说明"
  echo
  echo "- \`reports/archive-manifest.tsv\`：当前全部归档资产的路径、字节数与 SHA-256，可用于逐文件比对。"
  echo "- \`tracking/baseline.tsv\`：提交到仓库的基线清单；资产更新后请同步刷新它。"
  echo "- 每次运行均上传报告产物，可跨时间点对比归档是否发生非预期变更。"
} > "$REPORT"

if [ -n "$SUMMARY_FILE" ]; then
  cat "$REPORT" >> "$SUMMARY_FILE"
fi

echo "跟踪报告: $REPORT"
echo "资产清单: $MANIFEST"

if [ "$drift_flag" -eq 1 ]; then
  echo "::warning::检测到归档资产相对基线发生漂移：$drift_summary"
fi
if [ "$missing" -gt 0 ]; then
  echo "::error::归档结构校验失败：$missing 个必需路径缺失"
  exit 1
fi
