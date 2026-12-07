@echo off
setlocal
set "LAUNCHER=%~dp0launcher\publish\VigoriaLauncher.exe"
if not exist "%LAUNCHER%" (
  echo Le launcher Vigoria n'est pas publie.
  echo Lancez launcher\BuildLauncher.cmd pour generer l'executable.
  pause
  exit /b 1
)
start "" "%LAUNCHER%"
endlocal
