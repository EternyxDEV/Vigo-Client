@echo off
setlocal
dotnet publish "%~dp0VigoriaLauncher\VigoriaLauncher.csproj" -c Release -r win-x64 --self-contained true -p:PublishSingleFile=true -p:IncludeNativeLibrariesForSelfExtract=true -p:EnableCompressionInSingleFile=true -o "%~dp0publish"
if errorlevel 1 exit /b %errorlevel%
echo.
echo Launcher genere : %~dp0publish\VigoriaLauncher.exe
endlocal
