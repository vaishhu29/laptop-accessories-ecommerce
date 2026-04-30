@echo off
setlocal
set "BASE_PATH=%~dp0"
set "LIB_PATH=%BASE_PATH%WEB-INF\lib"
set "CLASSES_PATH=%BASE_PATH%WEB-INF\classes"

title TechGear Pro Build Utility

echo ============================================================
echo [1/3] Validating Environment and Dependencies...
echo ============================================================

if not exist "%LIB_PATH%" mkdir "%LIB_PATH%"
if not exist "%CLASSES_PATH%" mkdir "%CLASSES_PATH%"

:: Download MySQL Connector if missing
if not exist "%LIB_PATH%\mysql-connector-j-8.0.33.jar" (
    echo Downloading MySQL Connector J...
    powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.0.33/mysql-connector-j-8.0.33.jar' -OutFile '%LIB_PATH%\mysql-connector-j-8.0.33.jar'"
)

:: Download Gson if missing
if not exist "%LIB_PATH%\gson-2.10.1.jar" (
    echo Downloading Google Gson...
    powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar' -OutFile '%LIB_PATH%\gson-2.10.1.jar'"
)

:: Sync Servlet API from local Tomcat install
if not exist "%LIB_PATH%\servlet-api.jar" (
    echo Linking Servlet API from local Tomcat...
    copy "%BASE_PATH%..\..\lib\servlet-api.jar" "%LIB_PATH%\" > nul
)

echo.
echo ============================================================
echo [2/3] Executing Java Compilation...
echo ============================================================
echo Target: com.ecommerce.*

javac -cp "%LIB_PATH%\*" -d "%CLASSES_PATH%" "%BASE_PATH%src\com\ecommerce\*.java"

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ERROR: Compilation failed. Please check the source code for syntax errors.
    pause
    exit /b %ERRORLEVEL%
)

echo.
echo ============================================================
echo [3/3] Build Complete!
echo ============================================================
echo All artifacts are synchronized. Please restart your Tomcat server.
echo Visit: http://localhost:8080/laptop_accessories/
echo.
pause
