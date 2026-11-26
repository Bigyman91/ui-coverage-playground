#!/usr/bin/env bash
# Do the inspector's generated PageObjects work on the live app?
#   1. ./mvnw test -Dui-coverage.inspector.enabled=true -Dforks=1 -DreuseForks=true
#   2. tools/check-inspector.sh
# Compiles target/ui-coverage/inspector/pageobjects/**, opens every page with fresh test data
# and counts what each generated field finds: ok / AMBIGUOUS (single field, several matches) / NOT FOUND.
set -euo pipefail
cd "$(dirname "$0")/.."
GEN=target/ui-coverage/inspector/pageobjects
[ -d "$GEN" ] || { echo "no $GEN — run the suite with -Dui-coverage.inspector.enabled=true first"; exit 1; }
OUT=target/inspector-check
rm -rf "$OUT" && mkdir -p "$OUT/classes"
./mvnw -q test-compile dependency:build-classpath -Dmdep.outputFile="$OUT/cp.txt" -Dmdep.includeScope=test
CP="$(cat "$OUT/cp.txt"):target/test-classes:$OUT/classes"
javac -nowarn -d "$OUT/classes" -cp "$CP" $(find "$GEN" -name '*.java') tools/inspector-check/Check.java
java -Dui-coverage.enabled=false -cp "$CP" Check 2>/dev/null | grep -v '^\[main\]' | tee "$OUT/result.txt"
