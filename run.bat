@echo off
if not exist bin (
    echo [ERROR] Run compile.bat first.
    exit /b 1
)
java -cp bin com.hospital.Main
