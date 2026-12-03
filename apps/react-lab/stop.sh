#!/usr/bin/env bash
set -uo pipefail
cd "$(dirname "$0")"
WORK=.work
if [ -f "$WORK/http.pid" ]; then
  kill "$(cat "$WORK/http.pid")" 2>/dev/null
  rm -f "$WORK/http.pid"
fi
lsof -ti tcp:5174 | xargs kill 2>/dev/null
echo "react-lab stopped"
