#!/usr/bin/env sh
GRADLE_URL="https://services.gradle.org/distributions/gradle-6.8.3-bin.zip"
GRADLE_DIR="$HOME/.gradle/wrapper/dists/gradle-6.8.3-bin"
mkdir -p "$GRADLE_DIR"
ZIP_FILE="$GRADLE_DIR/gradle.zip"
if [ ! -d "$GRADLE_DIR/gradle-6.8.3" ]; then
  curl -fsSL "$GRADLE_URL" -o "$ZIP_FILE"
  unzip -qo "$ZIP_FILE" -d "$GRADLE_DIR"
fi
exec "$GRADLE_DIR/gradle-6.8.3/bin/gradle" "$@"
