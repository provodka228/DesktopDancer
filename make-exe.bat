@echo off
chcp 65001 >nul
echo 🛠️ Создание EXE файла...

:: Проверяем что Launch4j установлен
set LAUNCH4J="C:\Program Files (x86)\Launch4j\launch4j.exe"

if not exist %LAUNCH4J% (
    echo ❌ Launch4j не найден!
    echo Установи его в C:\Program Files (x86)\Launch4j\
    pause
    exit /b 1
)

:: Проверяем что JAR существует
if not exist "dist\DesktopDancer.jar" (
    echo ❌ JAR файл не найден! Сначала запусти build.bat
    pause
    exit /b 1
)

echo Запуск Launch4j...
%LAUNCH4J% build-exe.xml

if exist DesktopDancer.exe (
    echo ✅ УСПЕХ! EXE создан: DesktopDancer.exe
    echo 📁 Размер файла:
    dir DesktopDancer.exe
    echo.
    echo 🚀 Можно запускать DesktopDancer.exe напрямую!
) else (
    echo ❌ ОШИБКА: EXE не создан
    echo Попробуй другой способ
)

pause