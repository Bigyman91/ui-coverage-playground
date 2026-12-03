#!/usr/bin/env bash
# Fetches the react-admin e-commerce demo ("Posters Galore") and installs it, no Docker, no backend:
# the data is generated in the browser and served by a fake REST server (MSW service worker).
# Only examples/demo is taken from the monorepo; its dependencies are the published npm packages.
# The tag is pinned so the UI under test doesn't change between runs.
set -euo pipefail
cd "$(dirname "$0")"

REPO=https://github.com/marmelab/react-admin.git
TAG=v5.15.7
SHA=9f6c4766dbbb37f7c0cec55838d1dbeb52cd8718

WORK=.work
SRC=$WORK/src
APP=$WORK/demo
mkdir -p "$WORK"

echo "==> fetch react-admin $TAG (examples/demo only)"
if [ ! -d "$SRC/.git" ]; then
  git init -q "$SRC"
  git -C "$SRC" remote add origin "$REPO"
  git -C "$SRC" config core.sparseCheckout true
  git -C "$SRC" sparse-checkout set --no-cone /examples/demo/
fi
git -C "$SRC" fetch -q --depth 1 --filter=blob:none origin "$SHA"
git -C "$SRC" checkout -q --force FETCH_HEAD

# a standalone copy: outside the monorepo vite.config.ts doesn't alias packages/*/src
rm -rf "$APP.tmp" && cp -R "$SRC/examples/demo" "$APP.tmp"
[ -d "$APP/node_modules" ] && mv "$APP/node_modules" "$APP.tmp/node_modules"
rm -rf "$APP" && mv "$APP.tmp" "$APP"

echo "==> patch"
# dev server: fixed port, no browser window, no bundle visualizer popping up
sed -i.bak -e 's/port: 8000,/port: 5173, strictPort: true,/' -e 's/open: true,/open: false,/' "$APP/vite.config.ts"
# react-admin uses a HashRouter by default (/#/customers/1). UrlNormalizer drops the fragment, so every
# route would collapse into "/" (FINDINGS: React-1). Wrap the admin in a BrowserRouter — react-admin
# reuses an outer router — so routes are real paths: /customers/1, /orders/5, ...
python3 - "$APP/src/index.tsx" <<'PY'
import sys, pathlib
p = pathlib.Path(sys.argv[1]); s = p.read_text()
s = s.replace("import App from './App';", "import { BrowserRouter } from 'react-router-dom';\nimport App from './App';", 1)
s = s.replace("root.render(<App />);", "root.render(<BrowserRouter><App /></BrowserRouter>);", 1)
p.write_text(s)
PY
grep -q '<BrowserRouter><App' "$APP/src/index.tsx" || { echo "router patch failed"; exit 1; }

echo "==> npm install"
(cd "$APP" && npm install -q --no-audit --no-fund --ignore-scripts --legacy-peer-deps)

echo "==> done. Start with: apps/react-admin/start.sh"
