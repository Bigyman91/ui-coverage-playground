#!/usr/bin/env bash
# Serves the small hand-written React page (lab.html) on :5174: things react-admin does not have —
# an iframe with its own url, an iframe without one (srcdoc), a shadow-DOM web component,
# a dialog that is always in the DOM and just hidden, and a dialog opened from inside a dialog.
set -euo pipefail
cd "$(dirname "$0")"
WORK=$(pwd)/.work
[ -f "$WORK/lab.html" ] || { echo "run apps/react-lab/setup.sh first"; exit 1; }

"$(pwd)/stop.sh" >/dev/null 2>&1 || true
mkdir -p "$WORK/logs"

(cd "$WORK" && nohup python3 -m http.server 5174 --bind 127.0.0.1 \
    > "$WORK/logs/http.log" 2>&1 & echo $! > "$WORK/http.pid")
for _ in $(seq 1 30); do
  curl -sf -o /dev/null http://localhost:5174/lab.html && { echo "    react-lab is up: http://localhost:5174/lab.html"; exit 0; }
  sleep 1
done
echo "    react-lab did not start, see $WORK/logs/http.log"; exit 1
