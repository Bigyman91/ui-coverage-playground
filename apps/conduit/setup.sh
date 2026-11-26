#!/usr/bin/env bash
# Fetches and builds Conduit (RealWorld) locally, no Docker:
#   backend  — gothinkster/spring-boot-realworld-example-app (Java 17 + SQLite, port 8080)
#   frontend — gothinkster/angular-realworld-example-app     (Angular dev server, port 4200)
# Commits are pinned so the UI under test doesn't change between runs.
set -euo pipefail
cd "$(dirname "$0")"

BACKEND_REPO=https://github.com/gothinkster/spring-boot-realworld-example-app.git
BACKEND_SHA=ee17e31aafe733d98c4853c8b9a74d7f2f6c924a
FRONTEND_REPO=https://github.com/gothinkster/angular-realworld-example-app.git
FRONTEND_SHA=a7a19c511b0b25aab1d929a4c0fe6ba55aaeff5c

WORK=.work
mkdir -p "$WORK"

fetch() { # dir repo sha
  local dir="$WORK/$1"
  if [ ! -d "$dir/.git" ]; then
    git init -q "$dir"
    git -C "$dir" remote add origin "$2"
  fi
  git -C "$dir" fetch -q --depth 1 origin "$3"
  git -C "$dir" checkout -q --force FETCH_HEAD
}

echo "==> backend"
fetch backend "$BACKEND_REPO" "$BACKEND_SHA"
(cd "$WORK/backend" && ./gradlew -q bootJar -x test)

echo "==> frontend"
fetch frontend "$FRONTEND_REPO" "$FRONTEND_SHA"
git -C "$WORK/frontend" submodule update -q --init --depth 1 realworld   # theme styles
# the app talks to the public demo API; point it at our local backend (via the dev-server proxy)
sed -i.bak 's#https://api.realworld.show/api#/api#' "$WORK/frontend/src/app/core/interceptors/api.interceptor.ts"
# code.ionicframework.com answers 403 now: without the icon font the clickable × / trash icons are 0×0
sed -i.bak 's#//code.ionicframework.com/ionicons/2.0.1/css/ionicons.min.css#https://cdnjs.cloudflare.com/ajax/libs/ionicons/2.0.1/css/ionicons.min.css#' "$WORK/frontend/src/index.html"
(cd "$WORK/frontend" && npm install -q --no-audit --no-fund --ignore-scripts)

echo "==> done. Start with: apps/conduit/start.sh"
