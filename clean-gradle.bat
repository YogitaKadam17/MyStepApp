@echo off
echo ============================================
echo Cleaning Gradle cache and build folders...
echo ============================================

echo.
echo Step 1: Stopping all Gradle daemons...
call gradlew.bat --stop 2>nul

echo.
echo Step 2: Deleting project build folders...
if exist .gradle (
    echo   Deleting .gradle folder...
    rmdir /s /q .gradle
)
if exist build (
    echo   Deleting build folder...
    rmdir /s /q build
)
if exist app\build (
    echo   Deleting app\build folder...
    rmdir /s /q app\build
)

echo.
echo Step 3: Deleting global Gradle caches (transforms and modules)...
if exist "%USERPROFILE%\.gradle\caches\transforms-3" (
    echo   Deleting transforms-3 cache...
    rmdir /s /q "%USERPROFILE%\.gradle\caches\transforms-3"
)
if exist "%USERPROFILE%\.gradle\caches\transforms-4" (
    echo   Deleting transforms-4 cache...
    rmdir /s /q "%USERPROFILE%\.gradle\caches\transforms-4"
)

echo.
echo ============================================
echo DONE! 
echo ============================================
echo.
echo Now do the following:
echo 1. Open Android Studio
echo 2. Click "Sync Project with Gradle Files"
echo 3. Wait for sync to complete
echo.
pause
