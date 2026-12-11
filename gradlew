#!/usr/bin/env sh
GRADLE_URL="https://services.gradle.org/distributions/gradle-7.6.4-bin.zip"
GRADLE_DIR="$HOME/.gradle/wrapper/dists/gradle-7.6.4-bin"
mkdir -p "$GRADLE_DIR"
ZIP_FILE="$GRADLE_DIR/gradle.zip"
if [ ! -d "$GRADLE_DIR/gradle-7.6.4" ]; then
  curl -fsSL "$GRADLE_URL" -o "$ZIP_FILE"
  unzip -qo "$ZIP_FILE" -d "$GRADLE_DIR"
fi
exec "$GRADLE_DIR/gradle-7.6.4/bin/gradle" "$@"
