@echo off
chcp 65001 >nul
echo 🛠️ Создание EXE файла с помощью Launch4j...

:: Проверяем что JAR существует
if not exist "dist\DesktopDancer.jar" (
    echo ❌ JAR файл не найден! Сначала запусти build.bat
    pause
    exit /b 1
)

:: Путь к Launch4j (измени если нужно)
set LAUNCH4J_PATH="C:\Program Files (x86)\Launch4j"

if not exist %LAUNCH4J_PATH% (
    echo.
    echo ❌ Launch4j не найден по пути: %LAUNCH4J_PATH%
    echo Скачай с: http://launch4j.sourceforge.net/
    echo И укажи правильный путь в скрипте
    pause
    exit /b 1
)

echo Создание конфига для Launch4j...
echo ^<?xml version="1.0" encoding="UTF-8"?^> > launch4j-config.xml
echo ^<launch4j^> >> launch4j-config.xml
echo   ^<headerType>gui^</headerType^> >> launch4j-config.xml
echo   ^<outfile^>DesktopDancer.exe^</outfile^> >> launch4j-config.xml
echo   ^<jar^>dist\DesktopDancer.jar^</jar^> >> launch4j-config.xml
echo   ^<classPath^> >> launch4j-config.xml
echo     ^<mainClass^>DesktopDancer^</mainClass^> >> launch4j-config.xml
echo   ^</classPath^> >> launch4j-config.xml
echo   ^<jre^> >> launch4j-config.xml
echo     ^<minVersion^>1.8.0^</minVersion^> >> launch4j-config.xml
echo     ^<jdkPreference^>preferJre^</jdkPreference^> >> launch4j-config.xml
echo   ^</jre^> >> launch4j-config.xml
echo ^</launch4j^> >> launch4j-config.xml

echo Запуск Launch4j...
"%LAUNCH4J_PATH%\launch4j.exe" launch4j-config.xml

if exist DesktopDancer.exe (
    echo.
    echo ✅ УСПЕХ! EXE файл создан: DesktopDancer.exe
    echo 📁 Размер:
    dir DesktopDancer.exe
    echo.
    echo 🚀 Можно запускать DesktopDancer.exe напрямую!
) else (
    echo ❌ ОШИБКА: EXE файл не создан
    echo Попробуй настроить Launch4j вручную
)

:: Очистка
del launch4j-config.xml 2>nul

pause