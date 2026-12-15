#!/usr/bin/env sh
# Runs the automated playthrough test. Usage: JAVAFX_LIB=/path/to/javafx-sdk/lib test/run-tests.sh [screenshot-folder]
set -e
cd "$(dirname "$0")/.."
: "${JAVAFX_LIB:?Set JAVAFX_LIB to the lib folder of your JavaFX SDK}"
MODS=javafx.controls,javafx.media,javafx.swing
mkdir -p build/test
javac --release 17 -d build/test --module-path "$JAVAFX_LIB" --add-modules "$MODS" -cp "lib/*" ./*.java test/PlaythroughTest.java
java --module-path "$JAVAFX_LIB" --add-modules "$MODS" -cp "build/test:lib/*" PlaythroughTest "$@"
