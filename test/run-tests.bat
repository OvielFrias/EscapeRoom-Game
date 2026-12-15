@echo off
rem Runs the automated playthrough test on Windows (uses the bundled JavaFX SDK).
cd /d "%~dp0\.."
set FX=javafx-sdk-21.0.4\lib
set MODS=javafx.controls,javafx.media,javafx.swing
if not exist build\test mkdir build\test
javac --release 17 -d build\test --module-path "%FX%" --add-modules %MODS% -cp "lib/*" *.java test\PlaythroughTest.java || exit /b 1
java --module-path "%FX%" --add-modules %MODS% -cp "build\test;lib/*" PlaythroughTest %*
