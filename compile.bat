@echo off
setlocal enabledelayedexpansion
if not exist bin mkdir bin
set "SOURCES="
for /r "src" %%f in (*.java) do (
    set "SOURCES=!SOURCES! "%%f""
)
javac -d bin -encoding UTF-8 !SOURCES!
if %errorlevel% neq 0 (
    echo [ERROR] Compilation failed.
    exit /b 1
)
echo [OK] Compilation successful.
