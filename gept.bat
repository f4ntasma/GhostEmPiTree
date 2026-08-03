@echo off
echo Inicializando GhostEmPiTree...
cd /d "%~dp0"
mvn exec:java "-Dexec.mainClass=org.example.ReproductorCli"