#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
JAVA_BIN="${JAVA_HOME:-/home/fedor/Android/jdk-21}/bin"
if [ ! -x "$JAVA_BIN/javac" ]; then JAVA_BIN="$(dirname "$(command -v javac)")"; fi
CP="$(printf '%s:' libs/*.jar)"
mkdir -p out
"$JAVA_BIN/javac" -encoding UTF-8 -J-Xmx1024m -d out -cp "$CP" $(find src/main/java -name '*.java')
echo "BUILD OK"
