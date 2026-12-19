@echo off
setlocal
cd /d "%~dp0"
echo ==========================================
echo          PvP Item Scale - Build
echo ==========================================
where java >nul 2>nul
if errorlevel 1 (
  echo ERROR: Java wurde nicht gefunden. Installiere Java 21.
  pause
  exit /b 1
)
where gradle >nul 2>nul
if errorlevel 1 (
  echo ERROR: Gradle wurde nicht gefunden.
  echo Installiere Gradle oder oeffne dieses Projekt in IntelliJ IDEA.
  pause
  exit /b 1
)
for /f tokens^=2-5^ delims^=.-_^" %%a in ('java -version 2^>^&1 ^| findstr /i "version"') do set JAVA_MAJOR=%%a
echo Starte Gradle-Build. Beim ersten Lauf muessen Fabric/Minecraft-Abhaengigkeiten geladen werden.
call gradle --no-daemon clean build
if errorlevel 1 (
  echo.
  echo BUILD FEHLGESCHLAGEN. Siehe Fehlermeldung oben.
  pause
  exit /b 1
)
if not exist "dist" mkdir dist
copy /Y "build\libs\pvp-item-scale-1.0.0.jar" "dist\PvP-Item-Scale-1.21.11.jar" >nul
if errorlevel 1 (
  echo Build lief durch, aber die erwartete JAR wurde nicht gefunden.
  dir build\libs
  pause
  exit /b 1
)
echo.
echo ERFOLG: dist\PvP-Item-Scale-1.21.11.jar
pause
