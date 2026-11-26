#!/usr/bin/env bash
# Starts Conduit with an empty database: backend :8080, frontend :4200 (proxies /api → backend).
set -euo pipefail
cd "$(dirname "$0")"
HERE=$(pwd)
WORK=$HERE/.work
[ -d "$WORK/frontend/node_modules" ] || { echo "run apps/conduit/setup.sh first"; exit 1; }

"$HERE/stop.sh" >/dev/null 2>&1 || true
mkdir -p "$WORK/logs"

wait_for() { # url name
  for _ in $(seq 1 90); do
    curl -sf -o /dev/null "$1" && { echo "    $2 is up: $1"; return 0; }
    sleep 1
  done
  echo "    $2 did not start, see $WORK/logs"; exit 1
}

echo "==> backend"
rm -f "$WORK/backend/dev.db"          # fresh data on every start
(cd "$WORK/backend" && nohup java -jar build/libs/*.jar > "$WORK/logs/backend.log" 2>&1 & echo $! > "$WORK/backend.pid")
wait_for http://localhost:8080/tags backend

echo "==> frontend"
(cd "$WORK/frontend" && nohup npx ng serve --port 4200 --proxy-config "$HERE/proxy.conf.json" \
    > "$WORK/logs/frontend.log" 2>&1 & echo $! > "$WORK/frontend.pid")
wait_for http://localhost:4200/api/tags frontend
