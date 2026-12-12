#!/usr/bin/env python3
# -*- coding: utf-8 -*-
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
"""ERS 归档跟踪：只读扫描 Git 跟踪资产，生成清单与报告，校验基线漂移。

用法：
  python scripts/track_archive.py
  python scripts/track_archive.py --init-baseline   # 用当前资产重写基线
"""
import os, subprocess, argparse, hashlib
from collections import Counter

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
REPORT_DIR = os.path.join(ROOT, "reports")
BASELINE = os.path.join(ROOT, "tracking", "baseline.tsv")
MANIFEST = os.path.join(REPORT_DIR, "archive-manifest.tsv")
REPORT = os.path.join(REPORT_DIR, "tracking-report.md")

EXCLUDE_PREFIX = (".github/", "scripts/", "tracking/", "reports/", "dist/")
EXCLUDE_NAME = {
    "README.md", "LICENSE", "NOTICE", "SECURITY.md", "CHANGELOG.md",
    "CONTRIBUTING.md", "CODE_OF_CONDUCT.md",
    ".gitignore", ".gitattributes", ".editorconfig",
}

def sha(p):
    h = hashlib.sha256()
    with open(p, "rb") as f:
        for b in iter(lambda: f.read(1 << 20), b""):
            h.update(b)
    return h.hexdigest()

def git_files():
    out = subprocess.check_output(["git", "-C", ROOT, "ls-files", "-z"])
    return [x.decode("utf-8", "replace") for x in out.split(b"\x00") if x]

def assets():
    rows = []
    for rel in git_files():
        if rel.startswith(EXCLUDE_PREFIX) or rel in EXCLUDE_NAME:
            continue
        p = os.path.join(ROOT, rel)
        if os.path.isfile(p):
            rows.append((rel, os.path.getsize(p), sha(p)))
    return sorted(rows)

def load_baseline():
    if not os.path.exists(BASELINE):
        return None
    with open(BASELINE, encoding="utf-8") as f:
        lines = [x.rstrip("\n") for x in f if x.strip()]
    d = {}
    for line in lines[1:]:
        parts = line.split("\t")
        if len(parts) == 3:
            d[parts[0]] = (int(parts[1]), parts[2])
    return d

def write_tsv(path, rows):
    with open(path, "w", encoding="utf-8", newline="\n") as f:
        f.write("path\tsize_bytes\tsha256\n")
        for rel, size, h in rows:
            f.write("%s\t%d\t%s\n" % (rel, size, h))

def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--init-baseline", action="store_true")
    args = ap.parse_args()
    os.makedirs(REPORT_DIR, exist_ok=True)
    os.makedirs(os.path.dirname(BASELINE), exist_ok=True)

    rows = assets()
    write_tsv(MANIFEST, rows)

    cur = {rel: (size, h) for rel, size, h in rows}
    base = load_baseline()
    if args.init_baseline or base is None:
        write_tsv(BASELINE, rows)
        drift = "基线已初始化（当前资产 %d 项）" % len(rows)
        added = removed = changed = 0
    else:
        added = len(set(cur) - set(base))
        removed = len(set(base) - set(cur))
        changed = sum(1 for k in set(cur) & set(base) if cur[k][1] != base[k][1])
        drift = "新增 %d / 移除 %d / 变更 %d" % (added, removed, changed)

    total = sum(r[1] for r in rows)
    ext = Counter(os.path.splitext(rel)[1].lower() or "(无扩展名)" for rel, _, _ in rows)
    top = Counter(rel.split("/")[0] for rel, _, _ in rows)

    lines = [
        "# 归档跟踪报告", "",
        "自动生成，请勿手工编辑。基线：`tracking/baseline.tsv`。", "",
        "## 摘要", "", "| 指标 | 值 |", "|---|---|",
        "| 归档资产数 | %d |" % len(rows),
        "| 总字节数 | %d（%.2f MiB） |" % (total, total / 1048576),
        "| 基线漂移 | %s |" % drift, "",
        "## 顶层目录", "", "| 目录 | 文件数 |", "|---|---:|",
    ]
    for d, c in sorted(top.items()):
        lines.append("| `%s` | %d |" % (d, c))
    lines += ["", "## 扩展名分布", "", "| 扩展名 | 文件数 |", "|---|---:|"]
    for e, c in sorted(ext.items(), key=lambda x: -x[1]):
        lines.append("| `%s` | %d |" % (e, c))
    lines += ["", "## 校验", ""]
    if base is not None and not args.init_baseline:
        lines.append("- %s" % ("DRIFT_OK" if (added == removed == changed == 0) else "DRIFT_DETECTED"))
    with open(REPORT, "w", encoding="utf-8", newline="\n") as f:
        f.write("\n".join(lines) + "\n")

    print("ASSETS=%d BYTES=%d" % (len(rows), total))
    print("DRIFT=%s" % drift)
    print("REPORT=%s" % REPORT)
    if base is not None and not args.init_baseline:
        print("DRIFT_OK=%d" % (added == removed == changed == 0))

if __name__ == "__main__":
    main()
