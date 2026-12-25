#!/usr/bin/env bash
set -euo pipefail
DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$DIR"
JAVA_BIN="${JAVA_HOME:-/home/fedor/Android/jdk-21}/bin"
if [ ! -x "$JAVA_BIN/java" ]; then JAVA_BIN="$(dirname "$(command -v java)")"; fi
exec "$JAVA_BIN/java" -Xmx1024m -Dcelllab.home="$DIR" -cp "out:libs/*" pc.CellLabPC "$@"
