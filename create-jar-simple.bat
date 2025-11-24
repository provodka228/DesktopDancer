@echo off
chcp 65001
echo Создание JAR файла для Kona Desktop Dancer...

set JAVA_PATH="C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2025.2.4\jbr\bin"

echo Используем Java из: %JAVA_PATH%

echo Очистка старых файлов...
if exist build rmdir /s /q build
if exist dist rmdir /s /q dist
if exist temp rmdir /s /q temp

echo Создание папок...
mkdir build
mkdir dist
mkdir temp

echo Компиляция Java кода...
%JAVA_PATH%\javac -d build -encoding UTF-8 src\DesktopDancer.java

if errorlevel 1 (
    echo ОШИБКА компиляции!
    pause
    exit /b 1
)

echo Копирование файлов в temp...
xcopy build\*.class temp\ /Y
xcopy images temp\images\ /E /I /Y
copy MANIFEST.MF temp\ /Y

echo Создание JAR с помощью альтернативного метода...
cd temp
%JAVA_PATH%\jar cf ..\dist\DesktopDancer.jar *
cd ..

if errorlevel 1 (
    echo Попробуем другой метод...
    cd temp
    echo Создание JAR вручную...
    "%JAVA_PATH%\java" -jar "C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2025.2.4\plugins\java\lib\jar.exe" cf ..\dist\DesktopDancer.jar *
    cd ..
)

echo.
echo ===============================================
if exist dist\DesktopDancer.jar (
    echo УСПЕХ! JAR создан: dist\DesktopDancer.jar
    echo Размер файла:
    dir dist\DesktopDancer.jar
) else (
    echo JAR не создан, пробуем последний способ...
    call :createJarManually
)

echo ===============================================
pause
exit /b

:createJarManually
echo Создание JAR вручную...
cd build
echo Создание манифеста...
echo Manifest-Version: 1.0 > MANIFEST.MF
echo Main-Class: DesktopDancer >> MANIFEST.MF
echo Created-By: 1.8 >> MANIFEST.MF

echo Упаковка в JAR...
"%JAVA_PATH%\java" -cp "C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2025.2.4\lib\tools.jar" com.sun.tools.javac.Main -jar ../dist/DesktopDancer.jar *

cd ..
if exist dist\DesktopDancer.jar (
    echo УСПЕХ! JAR создан вручную
) else (
    echo Не удалось создать JAR
)
exit /b