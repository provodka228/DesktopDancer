@echo off
chcp 65001
echo Создание JAR файла для Kona Desktop Dancer...

set JAVA_PATH="C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2025.2.4\jbr\bin"

echo Используем Java из: %JAVA_PATH%

echo Очистка старых файлов...
if exist build rmdir /s /q build
if exist dist rmdir /s /q dist

echo Создание папок...
mkdir build
mkdir dist

echo Компиляция Java кода...
%JAVA_PATH%\javac -d build -encoding UTF-8 src\DesktopDancer.java

if errorlevel 1 (
    echo.
    echo ОШИБКА компиляции!
    pause
    exit /b 1
)

echo Копирование ресурсов...
if exist images (
    xcopy images build\images /E /I /Y
    echo Ресурсы скопированы
) else (
    echo Папка images не найдена, создаем пустую...
    mkdir build\images
)

echo Создание JAR файла...
cd build
%JAVA_PATH%\jar cfm ..\dist\DesktopDancer.jar ..\MANIFEST.MF *
cd ..

if errorlevel 1 (
    echo.
    echo ОШИБКА создания JAR!
    pause
    exit /b 1
)

echo.
echo ===============================================
echo УСПЕХ! JAR файл создан: dist\DesktopDancer.jar
echo ===============================================
echo.
echo Содержимое папки dist:
dir dist
echo.
echo Теперь можно создать EXE в Launch4j!
echo.
pause