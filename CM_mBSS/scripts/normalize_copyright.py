#!/usr/bin/env python3
"""Byte-level copyright header normalizer for the mBSS archival tree.

- Replaces legacy China Motion statements with the canonical one.
- Prepends a comment-style header to source files that lack any China Motion statement.
- Preserves third-party (Sun / Apache / RSA / Oracle) statements verbatim.
- Preserves original encoding (GBK) and line endings (CRLF/LF) byte-for-byte.
- Idempotent: a second run makes zero changes.
"""
import os
import sys

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
CANON = b"Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved."

# Legacy in-house statements -> canonical (byte exact, case sensitive)
LEGACY = [
    b"Copyright 2002-2003 China Motion Telecom, Inc. All Rights Reserved.",
    b"Copyright 2002-2003 China Motion Telecom Inc. All Rights Reserved.",
    b"Copyright (c) 2002-2003 China Motion Telecom, Inc. All Rights Reserved.",
    b"Copyright 2001-2002 China Motion Telecom, Inc. All Rights Reserved.",
    b"Copyright 2002 China Motion Telecom, Inc. All Rights Reserved.",
    b"Copyright 1995-2004 China Motion IT Ltd. All rights reserved.",
    b"Copyright (c) 1995-2004 China Motion IT Ltd. All rights reserved.",
    b"Copyright 2002-2004 China Motion IT Ltd. All rights reserved.",
    b"Copyright (c) 2002-2004 China Motion IT Ltd. All rights reserved.",
]

# extension -> (style, header lines template using {line} ending)
STYLES = {
    "java": "c", "js": "c", "css": "c",
    "jsp": "jsp",
    "xml": "xml", "tld": "xml", "schema": "xml",
    "html": "html", "htm": "html", "inc": "html",
    "properties": "hash", "ini": "hash", "bat": "bat",
}
EXTS = set(STYLES)


def make_header(style, nl):
    if style == "c":
        return nl.join([b"/*", b" * " + CANON, b" */", b""]) 
    if style == "jsp":
        return nl.join([b"<%--", b"  " + CANON, b"--%>", b""])
    if style == "xml":
        return nl.join([b"<!--", b"  " + CANON, b"-->", b""])
    if style == "html":
        return nl.join([b"<!--", b"  " + CANON, b"-->", b""])
    if style == "hash":
        return nl.join([b"# " + CANON, b""])
    if style == "bat":
        return nl.join([b"@REM " + CANON, b""])
    raise ValueError(style)


def split_bom(data):
    if data.startswith(b"\xef\xbb\xbf"):
        return b"\xef\xbb\xbf", data[3:]
    return b"", data


def detect_nl(body):
    i = body.find(b"\n")
    if i == -1:
        return b"\r\n"
    return b"\r\n" if i > 0 and body[i-1:i] == b"\r" else b"\n"


def insert_after_xml_decl(body, header, nl):
    """XML declaration (and doctype) must stay at the very top."""
    pos = 0
    if body.startswith(b"<?xml"):
        e = body.find(b"?>")
        if e != -1:
            pos = e + 2
            # consume the immediately following newline
            if body[pos:pos+2] == b"\r\n":
                pos += 2
            elif body[pos:pos+1] == b"\n":
                pos += 1
    return body[:pos] + header + body[pos:]


def process(path):
    with open(path, "rb") as f:
        data = f.read()
    original = data
    bom, body = split_bom(data)
    nl = detect_nl(body)

    # 1) replace legacy in-house statements in place (preserves comment structure)
    n_rep = 0
    for old in LEGACY:
        c = body.count(old)
        if c:
            body = body.replace(old, CANON)
            n_rep += c

    # 2) if canonical already present anywhere, done (except we may still have replaced legacy)
    if CANON in body:
        new = bom + body
        if new != original:
            with open(path, "wb") as f:
                f.write(new)
            return ("replaced", n_rep, 0)
        return ("unchanged", 0, 0)

    # 3) prepend header per style
    ext = path.rsplit(".", 1)[-1].lower() if "." in path else ""
    style = STYLES.get(ext)
    if style is None:
        return ("skipped-ext", 0, 0)
    header = make_header(style, nl)
    if style == "xml" and body.startswith(b"<?xml"):
        body = insert_after_xml_decl(body, header, nl)
    else:
        body = header + body
    new = bom + body
    with open(path, "wb") as f:
        f.write(new)
    return ("added", 0, 1)


def main():
    dry = "--dry" in sys.argv
    stats = {}
    changed = []
    for dirpath, dirnames, filenames in os.walk(ROOT):
        dirnames[:] = [d for d in dirnames if d not in (".git", ".workbuddy")]
        for fn in filenames:
            ext = fn.rsplit(".", 1)[-1].lower() if "." in fn else ""
            if ext not in EXTS:
                continue
            p = os.path.join(dirpath, fn)
            rel = os.path.relpath(p, ROOT)
            if dry:
                with open(p, "rb") as f:
                    d = f.read()
                _, b = split_bom(d)
                has = CANON in b
                legacy = sum(b.count(x) for x in LEGACY)
                stats[ext] = stats.get(ext, [0, 0, 0])
                stats[ext][0] += 1
                if has: stats[ext][1] += 1
                if legacy: stats[ext][2] += 1
            else:
                r = process(p)
                stats[r[0]] = stats.get(r[0], 0) + 1
                if r[0] in ("added", "replaced"):
                    changed.append((rel, r))
    if dry:
        print("DRY RUN  ext: [total, has_canonical, has_legacy]")
        for k in sorted(stats): print(f"  {k:12s} {stats[k]}")
    else:
        print("RESULT:", stats)
        for rel, r in changed[:12]:
            print(f"  {r[0]:9s} {rel}")
        print(f"  ... total changed files: {len(changed)}")


if __name__ == "__main__":
    main()
