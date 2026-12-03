#!/usr/bin/env bash
# Copies the harness pages into .work (they are served as-is, no build step).
set -euo pipefail
cd "$(dirname "$0")"
WORK=$(pwd)/.work
mkdir -p "$WORK"
cp lab.html payment.html "$WORK"/
echo "==> done. Start with: apps/react-lab/start.sh"
