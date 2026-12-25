#!/usr/bin/env bash
# Downloads LWJGL 3.3.6 + Dear ImGui Java 1.92.7.1 jars (including natives for target OS) into libs/
set -euo pipefail
OS_TARGET="${1:-linux}"
DIR="$(cd "$(dirname "$0")/.." && pwd)"
LIBS="$DIR/libs"
mkdir -p "$LIBS"
VERSION="3.3.6"
ARTIFACTS=(lwjgl lwjgl-glfw lwjgl-opengl lwjgl-opengles lwjgl-openal lwjgl-stb)
for a in "${ARTIFACTS[@]}"; do
  for suffix in "" "-natives-${OS_TARGET}"; do
    url="https://repo1.maven.org/maven2/org/lwjgl/${a}/${VERSION}/${a}-${VERSION}${suffix}.jar"
    out="$LIBS/${a}-${VERSION}${suffix}.jar"
    if [ ! -s "$out" ]; then
      echo "Downloading $url"
      curl -fL --retry 3 -o "$out" "$url"
    fi
  done
done
for url in \
  "https://repo1.maven.org/maven2/io/imgui/imgui-java-binding/1.92.7.1/imgui-java-binding-1.92.7.1.jar" \
  "https://repo1.maven.org/maven2/io/imgui/imgui-java-lwjgl3/1.92.7.1/imgui-java-lwjgl3-1.92.7.1.jar" \
  "https://repo1.maven.org/maven2/io/imgui/imgui-java-natives-linux/1.92.7.1/imgui-java-natives-linux-1.92.7.1.jar"; do
  out="$LIBS/$(basename "$url")"
  if [ "$OS_TARGET" != "linux" ] && [[ "$url" == *natives-linux* ]]; then continue; fi
  [ -s "$out" ] || curl -fL --retry 3 -o "$out" "$url"
done
if [ "$OS_TARGET" != "linux" ]; then
  curl -fL --retry 3 -o "$LIBS/imgui-natives-${OS_TARGET}.jar" "https://repo1.maven.org/maven2/io/imgui/imgui-java-natives-${OS_TARGET}/1.92.7.1/imgui-java-natives-${OS_TARGET}-1.92.7.1.jar"
fi
echo "Done. Jars in $LIBS"
