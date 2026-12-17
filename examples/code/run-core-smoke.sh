#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/../.."
OUT=$(mktemp -d); trap 'rm -rf "$OUT"' EXIT
mapfile -t SRC < <(find src/main/java/edu/caams/domain src/main/java/edu/caams/application src/main/java/edu/caams/infrastructure/persistence/memory -name '*.java')
javac --release 21 -encoding UTF-8 -d "$OUT" "${SRC[@]}" examples/code/CoreSmoke.java
java -cp "$OUT" CoreSmoke
