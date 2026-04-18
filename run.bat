@echo off
setlocal

:: Define project paths
set "SRC_DIR=src\main\java"
set "BIN_DIR=bin"
set "LIB_DIR=lib"
set "JAR_NAME=mysql-connector-j-8.0.33.jar"
set "JAR_URL=https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.0.33/mysql-connector-j-8.0.33.jar"

echo ===== FEEDBACK MANAGEMENT SYSTEM - RUN SCRIPT =====

:: 1. Create necessary folders
if not exist "%BIN_DIR%" mkdir "%BIN_DIR%"
if not exist "%LIB_DIR%" mkdir "%LIB_DIR%"

:: 2. Download MySQL JDBC Driver if not present
if not exist "%LIB_DIR%\%JAR_NAME%" (
    echo [INFO] Downloading MySQL Connector JAR...
    curl -L -o "%LIB_DIR%\%JAR_NAME%" "%JAR_URL%"
) else (
    echo [INFO] MySQL Connector found in /lib.
)

:: 3. Compile Java source files
echo [INFO] Compiling source files...
javac -d "%BIN_DIR%" -cp "%LIB_DIR%\%JAR_NAME%" "%SRC_DIR%\com\feedback\model\Feedback.java" "%SRC_DIR%\com\feedback\dao\DBConnection.java" "%SRC_DIR%\com\feedback\dao\FeedbackDAO.java" "%SRC_DIR%\com\feedback\controller\FeedbackController.java" "%SRC_DIR%\com\feedback\view\FeedbackView.java" "%SRC_DIR%\com\feedback\Main.java"

if %ERRORLEVEL% NEQ 0 (
    echo [ERROR] Compilation failed. Please check for errors in Java files.
    pause
    exit /b %ERRORLEVEL%
)

echo [INFO] Compilation successful.

:: 4. Run the application
echo [INFO] Launching application...
java -cp "%BIN_DIR%;%LIB_DIR%\%JAR_NAME%" com.feedback.Main

pause
endlocal
