#!/usr/bin/env python3
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# -*- coding: utf-8 -*-
"""Unify the copyright statement across the eBMS archive.

The archive stores most sources in GBK with CRLF/LF endings preserved.
This tool therefore works on raw bytes: it never decodes or re-encodes
business content, and inserts only ASCII header lines using the file's
own newline convention.

Behaviour
---------
1. Files already containing the target statement are left untouched.
2. Legacy China-Motion copyright phrases are replaced in place, keeping
   the surrounding comment markers / HTML markup and spacing.
3. Files with no China-Motion statement receive a header appropriate to
   their file type at the top (after a shebang or XML declaration).
4. Third-party notices (BEA / WebLogic / Sun) are never removed.
5. Re-running the script produces zero changes (idempotent).

Usage:
    python scripts/unify_copyright.py [--dry-run] [--root PATH]
"""

import argparse
import os
import re
import sys

TARGET = b"Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved."

SKIP_DIRS = {".git", "snap", "dist", "reports", "__pycache__", ".workbuddy"}

# file extension -> header style
STYLES = {
    ".java": "block",
    ".js": "block",
    ".css": "block",
    ".jsp": "jsp",
    ".inc": "jsp",
    ".dtd": "xml",
    ".xml": "xml",
    ".html": "xml",
    ".htm": "xml",
    ".sql": "dash",
    ".ddl": "dash",
    ".sl": "dash",
    ".ini": "semi",
    ".sh": "hash",
    ".py": "hash",
    ".properties": "hash",
    ".bat": "rem",
    ".cmd": "rem",
    ".j": "slash",
}

# Matches legacy China-Motion copyright phrases (case-insensitive).
LEGACY_PHRASE_RE = re.compile(
    rb"(?is)(?:copyright|&copy;)\s*(?:\(c\))?\s*"
    rb"(?:\d{4}(?:\s*-\s*\d{4})?\s+)?"
    rb"(?:shenzhen\s+)?china[ -]?motion"
    rb"(?:\s+(?:co\.?\s*)?(?:ltd\.?|limited|it\s+ltd\.?))?"
    rb"(?:\s*[,.]?\s*all\s+right[s]?\s+reserved\.?)?"
)


def newline_of(data):
    """Return b'\\r\\n' if the file uses CRLF, else b'\\n'."""
    return b"\r\n" if b"\r\n" in data else b"\n"


def header_bytes(style, nl):
    t = TARGET
    if style == "block":
        return b"/*" + nl + b" * " + t + nl + b" */" + nl
    if style == "jsp":
        return b"<%--" + nl + b"  " + t + nl + b"--%>" + nl
    if style == "xml":
        return b"<!-- " + t + b" -->" + nl
    if style == "dash":
        return b"-- " + t + nl
    if style == "semi":
        return b"; " + t + nl
    if style == "hash":
        return b"# " + t + nl
    if style == "rem":
        return b"REM " + t + nl
    if style == "slash":
        return b"// " + t + nl
    raise ValueError("unknown style: " + style)


def insert_position(data, style, nl):
    """0, or after a shebang / XML declaration line."""
    first_end = data.find(nl)
    if first_end < 0:
        return 0
    first = data[:first_end]
    if style in ("xml", "jsp") and first.lstrip().startswith(b"<?xml"):
        return first_end + len(nl)
    if style == "hash" and first.startswith(b"#!"):
        return first_end + len(nl)
    return 0


def unify(data, style):
    """Return (new_data, changed)."""
    if TARGET in data:
        return data, False

    nl = newline_of(data)
    # Replace legacy phrases line by line so byte boundaries stay intact.
    parts = data.splitlines(keepends=True)
    replaced = False
    out = []
    for part in parts:
        if LEGACY_PHRASE_RE.search(part):
            new_part = LEGACY_PHRASE_RE.sub(TARGET, part, count=0)
            if new_part != part:
                replaced = True
                part = new_part
        out.append(part)

    if replaced:
        return b"".join(out), True

    hdr = header_bytes(style, nl)
    pos = insert_position(data, style, nl)
    return data[:pos] + hdr + data[pos:], True


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--dry-run", action="store_true")
    ap.add_argument("--root", default=".")
    args = ap.parse_args()

    total = 0
    already = 0
    changed = 0
    by_ext = {}
    errors = []

    for dirpath, dirnames, filenames in os.walk(args.root):
        dirnames[:] = [d for d in dirnames if d not in SKIP_DIRS]
        for name in filenames:
            ext = os.path.splitext(name)[1].lower()
            style = STYLES.get(ext)
            if not style:
                continue
            path = os.path.join(dirpath, name)
            total += 1
            try:
                with open(path, "rb") as fh:
                    data = fh.read()
                new, mod = unify(data, style)
                if mod:
                    changed += 1
                    by_ext[ext] = by_ext.get(ext, 0) + 1
                    if not args.dry_run:
                        with open(path, "wb") as fh:
                            fh.write(new)
                else:
                    already += 1
            except Exception as exc:  # pragma: no cover
                errors.append((path, str(exc)))

    print("scanned=%d already_unified=%d changed=%d errors=%d"
          % (total, already, changed, len(errors)))
    for ext, n in sorted(by_ext.items(), key=lambda x: -x[1]):
        print("  %-12s %d" % (ext, n))
    for path, err in errors[:20]:
        print("ERROR", path, err, file=sys.stderr)
    return 1 if errors else 0


if __name__ == "__main__":
    sys.exit(main())
