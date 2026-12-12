#!/usr/bin/env python3
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# -*- coding: utf-8 -*-
"""Sanitize RFC1918 private IPv4 literals in the eBMS archive.

The historical configuration and source snapshots contain hard-coded private
network addresses. SECURITY.md forbids publishing real internal addresses, so
this tool replaces every private IPv4 literal with a distinct deployment
placeholder:

    __SET_AT_DEPLOY_IP__

Design notes
------------
* Works on raw bytes so GB2312/GBK content and CRLF/LF endings are preserved.
* Only private address ranges are replaced; loopback and public addresses are
  left untouched.
* Text files are patched in place without decoding.
* Java class files are patched by rewriting constant-pool UTF8 entries, so the
  ignored compiled JAR can also be cleaned without recompilation.
* Idempotent: a second run reports zero replacements.

Usage:
    python scripts/sanitize_internal_ips.py              # dry run
    python scripts/sanitize_internal_ips.py --fix        # write changes
    python scripts/sanitize_internal_ips.py --root PATH --fix
"""

import argparse
import os
import re
import struct
import sys
import zipfile

PLACEHOLDER = b"__SET_AT_DEPLOY_IP__"
SKIP_DIRS = {".git", "snap", "dist", "reports", "__pycache__", ".workbuddy"}
IPV4_RE = re.compile(rb"(?<![0-9.])(?:\d{1,3}\.){3}\d{1,3}(?![0-9.])")


def is_private(raw):
    parts = raw.split(b".")
    if len(parts) != 4:
        return False
    try:
        a, b = int(parts[0]), int(parts[1])
    except ValueError:
        return False
    if any(int(p) > 255 for p in parts):
        return False
    return a == 10 or (a == 172 and 16 <= b <= 31) or (a == 192 and b == 168)


def replace_private(data):
    """Return (new_bytes, [(ip_text, line_no, count_in_line), ...])."""
    hits = []

    def sub(match):
        ip = match.group(0)
        if not is_private(ip):
            return ip
        line = data.count(b"\n", 0, match.start()) + 1
        hits.append((ip.decode("ascii"), line))
        return PLACEHOLDER

    return IPV4_RE.sub(sub, data), hits


def patch_class(data):
    """Rewrite private IPv4 literals inside Java class constant-pool UTF8 values."""
    if len(data) < 10 or data[:4] != b"\xca\xfe\xba\xbe":
        raise ValueError("not a class file")
    cp_count = struct.unpack_from(">H", data, 8)[0]
    pos = 10
    entries = []
    hits = []
    idx = 1
    while idx < cp_count:
        start = pos
        tag = data[pos]
        pos += 1
        if tag == 1:  # CONSTANT_Utf8
            length = struct.unpack_from(">H", data, pos)[0]
            pos += 2
            value = data[pos:pos + length]
            pos += length
            new_value, found = replace_private(value)
            for ip, _ in found:
                hits.append((ip, 0))
            entries.append(b"\x01" + struct.pack(">H", len(new_value)) + new_value)
        elif tag in (3, 4, 9, 10, 11, 12, 17, 18):
            pos += 4
            entries.append(data[start:pos])
        elif tag in (5, 6):  # long / double occupy two constant-pool slots
            pos += 8
            entries.append(data[start:pos])
            idx += 1
        elif tag in (7, 8, 16, 19, 20):
            pos += 2
            entries.append(data[start:pos])
        elif tag == 15:
            pos += 3
            entries.append(data[start:pos])
        else:
            raise ValueError("unknown constant-pool tag %d" % tag)
        idx += 1
    new_data = data[:8] + struct.pack(">H", cp_count) + b"".join(entries) + data[pos:]
    return new_data, hits


def patch_jar(path, dry_run, report):
    tmp = path + ".sanitizing"
    changed = False
    replacements = 0
    with zipfile.ZipFile(path, "r") as zin:
        items = [(info, zin.read(info.filename)) for info in zin.infolist()]
    new_items = []
    for info, data in items:
        hits = []
        error = None
        if info.filename.lower().endswith(".class"):
            try:
                new_data, hits = patch_class(data)
            except Exception as exc:
                error = str(exc)
                new_data = data
        elif b"\x00" not in data:
            new_data, hits = replace_private(data)
        else:
            new_data = data
            if any(is_private(ip) for ip in IPV4_RE.findall(data)):
                error = "private address in opaque binary entry"
        if error:
            report.append(("ERROR", path + "!" + info.filename, error))
        elif hits:
            for ip, _ in hits:
                report.append(("JAR", path + "!" + info.filename, ip))
            replacements += len(hits)
            changed = True
        new_items.append((info, new_data))
    if changed and not dry_run:
        with zipfile.ZipFile(tmp, "w") as zout:
            for info, data in new_items:
                zout.writestr(info, data)
        os.replace(tmp, path)
    elif os.path.exists(tmp):
        os.remove(tmp)
    return changed, replacements


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--root", default=".")
    ap.add_argument("--fix", action="store_true")
    args = ap.parse_args()

    report = []
    files_changed = 0
    replacements = 0

    for dirpath, dirnames, filenames in os.walk(args.root):
        dirnames[:] = sorted(d for d in dirnames if d not in SKIP_DIRS)
        for name in sorted(filenames):
            path = os.path.join(dirpath, name)
            rel = os.path.relpath(path, args.root).replace("\\", "/")
            ext = os.path.splitext(name)[1].lower()
            try:
                with open(path, "rb") as fh:
                    data = fh.read()
            except OSError as exc:
                report.append(("ERROR", rel, str(exc)))
                continue

            if ext == ".jar" and data[:2] == b"PK":
                changed, jar_replacements = patch_jar(path, not args.fix, report)
                if changed:
                    files_changed += 1
                replacements += jar_replacements
                continue

            private_hits = [ip for ip in IPV4_RE.findall(data) if is_private(ip)]
            if not private_hits:
                continue

            if ext == ".class":
                try:
                    new_data, hits = patch_class(data)
                except Exception as exc:
                    report.append(("ERROR", rel, str(exc)))
                    continue
            elif b"\x00" not in data:
                new_data, hits = replace_private(data)
            else:
                report.append(("ERROR", rel,
                               "private address in opaque binary file"))
                continue

            for ip, line in hits:
                report.append(("TEXT", rel + ((":%d" % line) if line else ""), ip))
            replacements += len(hits)
            files_changed += 1
            if args.fix and new_data != data:
                with open(path, "wb") as fh:
                    fh.write(new_data)

    for kind, where, value in report:
        print("%-5s %s %s" % (kind, where, value))
    mode = "FIX" if args.fix else "DRY-RUN"
    print("mode=%s files=%d replacements=%d problems=%d" % (
        mode, files_changed, replacements,
        len([r for r in report if r[0] == "ERROR"]),
    ))
    return 1 if any(r[0] == "ERROR" for r in report) else 0


if __name__ == "__main__":
    sys.exit(main())
