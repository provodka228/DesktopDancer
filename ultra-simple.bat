@echo off
echo Упрощенная сборка...

set JAVA_PATH="C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2025.2.4\jbr\bin"

echo Компиляция...
%JAVA_PATH%\javac -encoding UTF-8 src\DesktopDancer.java

echo Создание папок...
mkdir dist 2>nul

echo Создание JAR...
echo Manifest-Version: 1.0 > manifest.txt
echo Main-Class: DesktopDancer >> manifest.txt

%JAVA_PATH%\jar cfm dist\DesktopDancer.jar manifest.txt *.class
if exist images %JAVA_PATH%\jar uf dist\DesktopDancer.jar images/

echo Очистка...
del *.class 2>nul
del manifest.txt 2>nul

if exist dist\DesktopDancer.jar (
    echo УСПЕХ! JAR создан: dist\DesktopDancer.jar
    dir dist\DesktopDancer.jar
) else (
    echo ОШИБКА! JAR не создан
)

pause