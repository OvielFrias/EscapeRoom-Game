#!/usr/bin/env sh
# Builds and runs Escape the Room on macOS / Linux.
# Needs a JDK 17+ and the JavaFX SDK for your platform (https://gluonhq.com/products/javafx/).
# Usage: JAVAFX_LIB=/path/to/javafx-sdk-21/lib ./run.sh
set -e
cd "$(dirname "$0")"

if [ -z "$JAVAFX_LIB" ]; then
    echo "Set JAVAFX_LIB to the lib folder of the JavaFX SDK for your platform, e.g.:"
    echo "  JAVAFX_LIB=~/javafx-sdk-21.0.4/lib ./run.sh"
    exit 1
fi

MODS=javafx.controls,javafx.media
mkdir -p bin
javac --release 17 -d bin --module-path "$JAVAFX_LIB" --add-modules "$MODS" -cp "lib/*" ./*.java
java --module-path "$JAVAFX_LIB" --add-modules "$MODS" -cp "bin:lib/*" EscapeRoomJFX
