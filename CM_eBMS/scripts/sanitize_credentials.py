#!/usr/bin/env python3
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# -*- coding: utf-8 -*-
"""Verify credential sanitization per SECURITY.md.

The historical plaintext values are intentionally NOT stored in this script
(or anywhere in the repository). This tool only checks that the audited
locations carry the deployment placeholder / binary mask, and that no
credential-shaped literal remains in those locations.

Usage:
    python scripts/sanitize_credentials.py [--root PATH]
"""

import argparse
import os
import re
import sys

PLACEHOLDER = b"__SET_AT_DEPLOY__"
MASK = b"______"          # equal-length mask used in the binary file

# Audited text locations: (path, expected placeholder count)
TEXT_TARGETS = {
    "CMS/source/etc/CMC.ini": 2,
    "CMS/source/src/ejbserver/CMCStartup.java": 2,
    "CMS/source/src/ejbserver/DBParams.java": 2,
    "ebms_code/ebms_update/ebms/ebms_sale/DBParam.java": 2,
}

# Audited binary location: (path, expected masked values)
BINARY_TARGETS = {
    "CMS/smallClient/smallclient.exe": 2,
}

# Generic credential-shaped assignment that must NOT remain in text targets.
UNSANITIZED = re.compile(
    rb'(?i)(?:DB_USER|DB_PSWD|USER_ID|PASSWORD)\s*=\s*[\"\x27](?!__SET_AT_DEPLOY__)[A-Za-z0-9_]{2,}'
)


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--root", default=".")
    args = ap.parse_args()

    problems = []
    ok = 0

    for rel, expected in sorted(TEXT_TARGETS.items()):
        path = os.path.join(args.root, rel.replace("/", os.sep))
        if not os.path.isfile(path):
            problems.append("%s: file not found" % rel)
            continue
        data = open(path, "rb").read()
        n = data.count(PLACEHOLDER)
        if n != expected:
            problems.append("%s: expected %d placeholders, found %d" % (rel, expected, n))
            continue
        bad = [m.group(0)[:40].decode("latin1") for m in UNSANITIZED.finditer(data)]
        if bad:
            problems.append("%s: %d unsanitized assignment(s) e.g. %s"
                            % (rel, len(bad), bad[0]))
            continue
        ok += 1
        print("OK   %s :: %d placeholders" % (rel, n))

    for rel, expected in sorted(BINARY_TARGETS.items()):
        path = os.path.join(args.root, rel.replace("/", os.sep))
        if not os.path.isfile(path):
            problems.append("%s: file not found" % rel)
            continue
        data = open(path, "rb").read()
        n = data.count(b"UID=" + MASK + b";") + data.count(b"PWD=" + MASK + b"_;")
        if n < expected:
            problems.append("%s: expected %d masked values, found %d" % (rel, expected, n))
            continue
        ok += 1
        print("OK   %s :: %d masked values (size=%d)" % (rel, n, len(data)))

    for p in problems:
        print("FAIL", p)
    print("verified=%d problems=%d" % (ok, len(problems)))
    return 1 if problems else 0


if __name__ == "__main__":
    sys.exit(main())
