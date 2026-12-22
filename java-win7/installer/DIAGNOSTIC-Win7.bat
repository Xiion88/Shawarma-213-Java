@echo off
cd /d "%~dp0"
echo === Verification Java x86 ===
runtime\bin\java.exe -version
echo === Modules JavaFX ===
runtime\bin\java.exe --list-modules | findstr /i javafx
echo === Demarrage de la caisse (base test uniquement) ===
runtime\bin\java.exe -Xms32m -Xmx320m -XX:+UseSerialGC -Dprism.order=sw --add-modules javafx.controls,javafx.fxml -cp "shawarma213-java.jar;lib\common\*" dz.shawarma.Launcher
pause
