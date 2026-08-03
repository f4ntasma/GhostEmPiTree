@echo off
echo =========================================
echo   Instalador de GhostEmPiTree
echo =========================================
echo.
set "RUTA=%~dp0"
set "RUTA=%RUTA:~0,-1%"
echo %PATH% | find /i "%RUTA%" > nul
if %errorlevel% equ 0 (
    echo [INFO] El comando 'gpt' ya se encuentra instalado en tu sistema.
) else (
    echo [PROCESANDO] Agregando GhostEmPiTree a las Variables de Entorno...
    setx PATH "%PATH%;%RUTA%" > nul
    echo [EXITO] Paquete instalado correctamente.
)
echo.
echo ===============================================================================
echo IMPORTANTE: Cierra esta ventana y abre una terminal nueva para usar el comando.
echo ===============================================================================
pause