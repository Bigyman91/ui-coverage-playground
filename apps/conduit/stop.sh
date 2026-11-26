#!/usr/bin/env bash
cd "$(dirname "$0")/.work" 2>/dev/null || exit 0
for app in frontend backend; do
  if [ -f "$app.pid" ]; then
    pkill -P "$(cat "$app.pid")" 2>/dev/null || true   # npx → ng serve
    kill "$(cat "$app.pid")" 2>/dev/null || true
    rm -f "$app.pid"
    echo "stopped $app"
  fi
done
