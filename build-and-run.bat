@echo off
chcp 65001 >nul
echo 🔨 Сборка и запуск Desktop Dancer...

call build.bat

if exist dist\DesktopDancer.jar (
    echo.
    echo 🚀 Запускаем программу...
    java -jar dist\DesktopDancer.jar
) else (
    echo ❌ Не удалось запустить - JAR не создан
)

pause