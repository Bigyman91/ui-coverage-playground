#!/usr/bin/env bash
set -uo pipefail
cd "$(dirname "$0")"
WORK=.work
if [ -f "$WORK/vite.pid" ]; then
  pkill -P "$(cat "$WORK/vite.pid")" 2>/dev/null; kill "$(cat "$WORK/vite.pid")" 2>/dev/null
  rm -f "$WORK/vite.pid"
fi
lsof -ti tcp:5173 | xargs kill 2>/dev/null
echo "react-admin stopped"
