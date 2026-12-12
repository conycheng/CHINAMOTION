#!/usr/bin/env bash
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# ESS 归档跟踪脚本（包装器，调用 Python 实现）
set -euo pipefail
cd "$(dirname "$0")/.."
python scripts/track_archive.py "$@"
