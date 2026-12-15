@echo off
rem Builds and runs Escape the Room on Windows. Needs a JDK (17 or newer) on the PATH.
rem Uses the JavaFX SDK included in this folder, so Ant is not required.
cd /d "%~dp0"

set FX=javafx-sdk-21.0.4\lib
set MODS=javafx.controls,javafx.media

if not exist bin mkdir bin
javac --release 17 -d bin --module-path "%FX%" --add-modules %MODS% -cp "lib/*" *.java
if errorlevel 1 (
    echo.
    echo Build failed. Make sure a JDK 17+ is installed and javac is on your PATH.
    pause
    exit /b 1
)

java --module-path "%FX%" --add-modules %MODS% -cp "bin;lib/*" EscapeRoomJFX
