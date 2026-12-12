@echo off
if not exist lib\junit-platform-console-standalone.jar (
    echo [SKIP] JUnit jar not found in lib\
    exit /b 0
)
if not exist bin mkdir bin
if not exist bin-test mkdir bin-test
dir /s /B src\*.java > sources.txt
dir /s /B test\*.java >> sources.txt
javac -d bin -cp "lib\junit-platform-console-standalone.jar" -encoding UTF-8 @sources.txt
if %errorlevel% neq 0 (
    echo [ERROR] Test compilation failed.
    del sources.txt
    exit /b 1
)
del sources.txt
java -jar lib\junit-platform-console-standalone.jar --class-path bin --scan-class-path
