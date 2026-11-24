@echo off
setlocal
cd /d "%~dp0"
set "JAR=lib\mysql-connector-j.jar"
if not exist "%JAR%" (
    echo MySQL Connector/J not found.
    echo Copy the connector JAR into the lib folder and rename it to mysql-connector-j.jar.
    pause
    exit /b 1
)
if not exist "build" mkdir build
javac -cp ".;%JAR%" -d build src\*.java
if errorlevel 1 (
    echo Compilation failed. Check the errors above.
    pause
    exit /b 1
)
java -cp "build;%JAR%" MainLEMS
pause
