#!/usr/bin/env bash
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# eBMS 归档跟踪脚本
# ---------------------------------------------------------------------------
# 为润迅 eBMS 业务管理系统（J2EE / WebLogic / Oracle）归档仓库生成可复核的
# 资产清单与跟踪报告。只读归档资产（仅向 reports/ 写出结果），不改动任何原始文件。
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
# 单次 Python 遍历完成读取与哈希；避免每文件启动 wc/sha256sum/awk 三个进程
# （在 2000+ 文件的 Windows 环境会超时）。清单格式与排除口径保持不变。
PY_BIN=$(command -v python3 || command -v python)
"$PY_BIN" - "$MANIFEST" <<'PY'
import hashlib
import subprocess
import sys

out_path = sys.argv[1]
sys.stdout.reconfigure(encoding="utf-8", errors="surrogateescape")
raw = subprocess.check_output(["git", "ls-files", "-z"])
paths = raw.decode("utf-8", "surrogateescape").split("\0")
EXCLUDE = (".github/", "scripts/", "tracking/", "reports/", "dist/")
with open(out_path, "w", encoding="utf-8", errors="surrogateescape") as out:
    out.write("path\tsize_bytes\tsha256\n")
    for p in paths:
        if not p or p.startswith(EXCLUDE):
            continue
        try:
            with open(p, "rb") as f:
                data = f.read()
        except OSError:
            continue
        out.write(f"{p}\t{len(data)}\t{hashlib.sha256(data).hexdigest()}\n")
PY

stats=$(awk -F'\t' 'NR>1 { n++; s+=$2; if ($2==0) e++ } END { printf "%d\t%d\t%d", n, s, e+0 }' "$MANIFEST")
IFS=$'\t' read -r file_count total_bytes empty_count <<< "$stats"
human_size=$(awk -v b="$total_bytes" 'BEGIN {
  split("B KiB MiB GiB", u, " ");
  i = 1;
  while (b >= 1024 && i < 4) { b /= 1024; i++ }
  printf "%.1f %s", b, u[i]
}')

dir_breakdown=$(awk -F'\t' 'NR>1 { d = index($1, "/") ? substr($1, 1, index($1, "/") - 1) : "(仓库根目录)"; c[d]++ } END { for (d in c) printf "| `%s` | %d |\n", d, c[d] }' "$MANIFEST" | sort)
# awk 内部计数限 20，避免 head 管道在 pipefail 下触发 SIGPIPE
ext_breakdown=$(awk -F'\t' 'NR>1 { n=split($1, a, "."); e=(n>1 ? tolower(a[n]) : "(无扩展名)"); c[e]++ } END { for (x in c) printf "%d\t| `%s` | %d |\n", c[x], x, c[x] }' "$MANIFEST" | sort -k1,1nr | awk -F'\t' 'n<20 { print $2; n++ }')

# ---------------------------- 结构校验 -------------------------------------
required_paths=(
  "Cms/"
  "Cms/source/etc/web.xml"
  "Cms/source/src/"
  "Cms/source/web/"
  "ebms_code/"
  "ebms_code/sourcecode/dtd/"
  "ebms_code/sourcecode/javasource/"
  "ebms_code/sourcecode/jsp/"
  "ebms_code/sourcecode/sp/"
  "ebms_gsm/"
  "README.md"
  "SECURITY.md"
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
  change_rows=$(git diff --name-status HEAD~1 HEAD | awk -F'\t' 'n<40 { printf "| %s | `%s` |\n", $1, $2; n++ }')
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
  drift_summary=$(printf '%s\n' "$drift" | sed -n '1p')
  # 用 awk 内部计数限制 50 行，避免 head 提前关闭管道在 pipefail 下触发 SIGPIPE(141)
  drift_rows=$(printf '%s\n' "$drift" | awk -F'\t' 'NR > 1 && n < 50 { printf "| %s | `%s` |\n", $1, $2; n++ }')
  [ -n "$drift_rows" ] || drift_rows="| — | 与基线一致，无漂移 |"
  added_n=$(printf '%s\n' "$drift_summary" | sed -n 's/.*added=\([0-9]*\).*/\1/p')
  modified_n=$(printf '%s\n' "$drift_summary" | sed -n 's/.*modified=\([0-9]*\).*/\1/p')
  removed_n=$(printf '%s\n' "$drift_summary" | sed -n 's/.*removed=\([0-9]*\).*/\1/p')
  if [ "${added_n:-0}" -gt 0 ] || [ "${modified_n:-0}" -gt 0 ] || [ "${removed_n:-0}" -gt 0 ]; then
    drift_flag=1
  fi
fi

# ---------------------------- 资产策略检查 ---------------------------------
policy_rows=$(awk -F'\t' 'NR>1 { low=tolower($1); if (low ~ /\.(class|jar|war|ear|exe|dll|log|tmp|out)$/ && n<30) { printf "| `%s` |\n", $1; n++ } }' "$MANIFEST")
[ -n "$policy_rows" ] || policy_rows="| — | 未发现编译产物/运行日志被误跟踪 |"

# 仅统计疑似明文凭据的文件数量，绝不输出匹配内容或密码值。
cred_count=$( (git grep -Il -i -E '(password|passwd|pwd|secret|token)[[:space:]]*[:=]' HEAD -- '*.java' '*.jsp' '*.ini' '*.sql' '*.xml' '*.inc' '*.md' '*.txt' 2>/dev/null || true) | wc -l | tr -d '[:space:]')

# ---------------------------- 组装报告 -------------------------------------
{
  echo "# eBMS 归档跟踪报告"
  echo
  echo "> 本仓库为 J2EE / WebLogic / Oracle 业务系统归档，非可构建工程。以下结果由 \`scripts/track_archive.sh\` 自动生成，用于持续跟踪归档资产的完整性与变更。"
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
  echo "| 必需路径（按当前磁盘目录名） | 状态 |"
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
  echo "疑似含凭据形态的文本文件数量（仅计数，不输出内容）：**$cred_count**"
  echo
  echo "> 凭据与内网地址已按 \`SECURITY.md\` 完成脱敏；发布前请复核 \`python scripts/sanitize_credentials.py\` 与 \`python scripts/sanitize_internal_ips.py\`，两者均应报告 0 问题。"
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
