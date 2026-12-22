@echo off
cd /d "%~dp0.."
runtime\bin\java.exe -Xms32m -Xmx768m --module-path lib\fx --add-modules javafx.controls,javafx.fxml -cp "shawarma213-java.jar;lib\common\*" dz.shawarma.Launcher
