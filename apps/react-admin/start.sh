#!/usr/bin/env bash
# Starts the react-admin demo on :5173 (fake REST server inside the page, fresh data on every page load).
set -euo pipefail
cd "$(dirname "$0")"
WORK=$(pwd)/.work
[ -d "$WORK/demo/node_modules" ] || { echo "run apps/react-admin/setup.sh first"; exit 1; }

"$(pwd)/stop.sh" >/dev/null 2>&1 || true
mkdir -p "$WORK/logs"

(cd "$WORK/demo" && REACT_APP_DATA_PROVIDER=rest nohup npx vite --port 5173 --strictPort \
    > "$WORK/logs/vite.log" 2>&1 & echo $! > "$WORK/vite.pid")
for _ in $(seq 1 90); do
  curl -sf -o /dev/null http://localhost:5173/ && { echo "    react-admin is up: http://localhost:5173"; exit 0; }
  sleep 1
done
echo "    react-admin did not start, see $WORK/logs/vite.log"; exit 1
