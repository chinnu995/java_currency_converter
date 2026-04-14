@echo off
TITLE Currency Converter Launcher
CLS

ECHO ==========================================
ECHO   Advanced Currency Converter Launcher
ECHO ==========================================
ECHO.

:: Check for Java
java -version >nul 2>&1
IF %ERRORLEVEL% NEQ 0 (
    ECHO [ERROR] Java is not installed or not in your PATH.
    ECHO Please install JDK 17+ and try again.
    PAUSE
    EXIT /B
)
ECHO [OK] Java found.

:: Check for Maven
call mvn -version >nul 2>&1
IF %ERRORLEVEL% NEQ 0 (
    ECHO.
    ECHO [ERROR] Maven ^(mvn^) is not detected in your system PATH.
    ECHO.
    ECHO To run this project, you have two options:
    ECHO.
    ECHO   Option 1: Open this folder in an IDE like IntelliJ IDEA or Eclipse.
    ECHO             ^(They handle Maven automatically!^)
    ECHO.
    ECHO   Option 2: Install Apache Maven manually.
    ECHO             1. Download from https://maven.apache.org/download.cgi
    ECHO             2. Add 'bin' folder to your System PATH variables.
    ECHO             3. Restart this script.
    ECHO.
    PAUSE
    EXIT /B
)
ECHO [OK] Maven found.

ECHO.
ECHO Starting the application...
ECHO The first run may take some time to download dependencies.
ECHO.
ECHO Output will appear below:
ECHO ------------------------------------------
mvn spring-boot:run
PAUSE
