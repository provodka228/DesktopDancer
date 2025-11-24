@echo off
chcp 65001 >nul
echo Сборка Desktop Dancer...

echo Очистка старых файлов...
if exist build rmdir /s /q build
if exist dist rmdir /s /q dist
mkdir build >nul 2>&1
mkdir dist >nul 2>&1

echo Компиляция Java кода...
javac -d build -encoding UTF-8 src\*.java

if errorlevel 1 (
    echo ОШИБКА компиляции!
    pause
    exit /b 1
)

echo Создание JAR файла...
cd build
echo Manifest-Version: 1.0 > MANIFEST.MF
echo Main-Class: DesktopDancer >> MANIFEST.MF
echo Created-By: Kona >> MANIFEST.MF

jar cfm ..\dist\DesktopDancer.jar MANIFEST.MF *
cd ..

if exist dist\DesktopDancer.jar (
    echo.
    echo ✅ УСПЕХ! JAR создан: dist\DesktopDancer.jar
    echo.
    echo 📁 Размер файла:
    dir dist\DesktopDancer.jar
    echo.
    echo 🚀 Для запуска: java -jar dist\DesktopDancer.jar
) else (
    echo ❌ ОШИБКА: JAR не создан
)

pause