Unicode true
Name "SHAWARMA +213 Java — J001 (TEST)"
OutFile "../Setup-SHAWARMA213-Java-FoodGlass-J001-R4-x64.exe"
InstallDir "$PROGRAMFILES64\SHAWARMA +213 Java Test"
RequestExecutionLevel admin
SetCompressor /SOLID lzma
Icon "../src/main/resources/assets/logo.ico"
UninstallIcon "../src/main/resources/assets/logo.ico"
VIProductVersion "0.1.0.4"
VIAddVersionKey "ProductName" "SHAWARMA +213 Java"
VIAddVersionKey "FileDescription" "Version Java de validation hors ligne"
VIAddVersionKey "CompanyName" "SHAWARMA +213"
VIAddVersionKey "LegalCopyright" "Copyright (C) SHAWARMA +213"
VIAddVersionKey "FileVersion" "0.1.0.4"
!include "MUI2.nsh"
!include "x64.nsh"
Function .onInit
 ${IfNot} ${RunningX64}
   MessageBox MB_OK|MB_ICONSTOP "Cette version nécessite Windows 64 bits. Utilisez l'ancienne version C++ sur Windows 7 32 bits."
   Abort
 ${EndIf}
FunctionEnd
!insertmacro MUI_PAGE_WELCOME
!insertmacro MUI_PAGE_DIRECTORY
!insertmacro MUI_PAGE_INSTFILES
!insertmacro MUI_PAGE_FINISH
!insertmacro MUI_UNPAGE_CONFIRM
!insertmacro MUI_UNPAGE_INSTFILES
!insertmacro MUI_LANGUAGE "French"
Section "SHAWARMA Java"
 SetShellVarContext current
 SetRegView 64
 SetOutPath "$INSTDIR"
 File /r "../dist/*"
 WriteUninstaller "$INSTDIR\Desinstaller.exe"
 CreateDirectory "$SMPROGRAMS\SHAWARMA +213 Java Test"
 CreateShortCut "$DESKTOP\SHAWARMA +213 Java (Test).lnk" "$INSTDIR\Shawarma213Java.exe"
 CreateShortCut "$SMPROGRAMS\SHAWARMA +213 Java Test\Caisse.lnk" "$INSTDIR\Shawarma213Java.exe"
 CreateShortCut "$SMPROGRAMS\SHAWARMA +213 Java Test\Désinstaller.lnk" "$INSTDIR\Desinstaller.exe"
 WriteRegStr HKLM "Software\Microsoft\Windows\CurrentVersion\Uninstall\Shawarma213JavaJ001" "DisplayName" "SHAWARMA +213 Java J001 (Test)"
 WriteRegStr HKLM "Software\Microsoft\Windows\CurrentVersion\Uninstall\Shawarma213JavaJ001" "UninstallString" '"$INSTDIR\Desinstaller.exe"'
 WriteRegStr HKLM "Software\Microsoft\Windows\CurrentVersion\Uninstall\Shawarma213JavaJ001" "DisplayVersion" "0.1 J001 FoodGlass"
SectionEnd
Section "Uninstall"
 SetShellVarContext current
 SetRegView 64
 Delete "$DESKTOP\SHAWARMA +213 Java (Test).lnk"
 Delete "$SMPROGRAMS\SHAWARMA +213 Java Test\Caisse.lnk"
 Delete "$SMPROGRAMS\SHAWARMA +213 Java Test\Désinstaller.lnk"
 RMDir "$SMPROGRAMS\SHAWARMA +213 Java Test"
 ReadRegStr $0 HKCU "Software\Microsoft\Windows\CurrentVersion\Run" "Shawarma213JavaJ001"
 DeleteRegValue HKCU "Software\Microsoft\Windows\CurrentVersion\Run" "Shawarma213JavaJ001"
 DeleteRegKey HKLM "Software\Microsoft\Windows\CurrentVersion\Uninstall\Shawarma213JavaJ001"
 ; Données utilisateur dans LOCALAPPDATA, jamais supprimées.
 RMDir /r "$INSTDIR\runtime"
 RMDir /r "$INSTDIR\lib"
 Delete "$INSTDIR\shawarma213-java.jar"
 Delete "$INSTDIR\Shawarma213Java.exe"
 Delete "$INSTDIR\README.txt"
 Delete "$INSTDIR\Desinstaller.exe"
 RMDir "$INSTDIR"
SectionEnd
