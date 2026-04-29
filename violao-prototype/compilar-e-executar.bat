@echo off
chcp 65001 > nul
echo =====================================================
echo  FABRICA DE VIOLOES - Padrao Prototype
echo =====================================================

REM Cria pasta de saida
if not exist "out" mkdir out

echo.
echo [1/2] Compilando todos os arquivos Java...
javac -encoding UTF-8 -d out -sourcepath src\main\java src\main\java\model\*.java src\main\java\factory\*.java src\main\java\Main*.java

if %errorlevel% neq 0 (
    echo ERRO na compilacao! Verifique o JDK instalado.
    pause
    exit /b 1
)
echo     OK - Compilacao concluida!

echo.
echo =====================================================
echo  Escolha qual aplicacao executar:
echo  [1] Clonagem Rasa   (Shallow Clone)
echo  [2] Clonagem Profunda (Deep Clone)
echo =====================================================
set /p escolha="Opcao: "

if "%escolha%"=="1" (
    echo.
    echo Executando: Clonagem Rasa...
    echo.
    java -cp out MainRasa
) else if "%escolha%"=="2" (
    echo.
    echo Executando: Clonagem Profunda...
    echo.
    java -cp out MainProfunda
) else (
    echo Opcao invalida.
)

echo.
pause
