@echo off
REM Compila e roda a versao Java (OO) usando o Java portatil do pen drive
cd /d "%~dp0java-oo"
echo Compilando...
"%~dp0portateis\jdk\bin\javac.exe" -encoding UTF-8 -d out App.java classe\Medicamento.java classe\VendaLivre.java classe\Antibiotico.java classe\Controlado.java classe\Receita.java classe\Farmacia.java
if errorlevel 1 goto fim
echo Compilado sem erros.
echo.
"%~dp0portateis\jdk\bin\java.exe" -cp out App
:fim
pause
