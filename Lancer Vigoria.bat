@echo off
setlocal
start "" powershell.exe -NoProfile -ExecutionPolicy Bypass -File "%~dp0Launcher.ps1"
endlocal
