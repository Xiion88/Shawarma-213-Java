Unicode true
Name "SHAWARMA +213 Java — J001 x86 (TEST)"
OutFile "../Setup-SHAWARMA213-Java-FoodGlass-J001-R4-x86.exe"
InstallDir "$PROGRAMFILES32\SHAWARMA +213 Java Test x86"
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
!include "WinVer.nsh"
Function .onInit
 ${IfNot} ${AtLeastWin10}
   MessageBox MB_OK|MB_ICONSTOP "Cette version Java x86 cible Windows 10 ou ultérieur. Pour Windows 7, conservez la version C++."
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
 SetRegView 32
 SetOutPath "$INSTDIR"
 File /r "../dist/*"
 WriteUninstaller "$INSTDIR\Desinstaller.exe"
 CreateDirectory "$SMPROGRAMS\SHAWARMA +213 Java Test x86"
 CreateShortCut "$DESKTOP\SHAWARMA +213 Java x86 (Test).lnk" "$INSTDIR\Shawarma213Java.exe"
 CreateShortCut "$SMPROGRAMS\SHAWARMA +213 Java Test x86\Caisse.lnk" "$INSTDIR\Shawarma213Java.exe"
 CreateShortCut "$SMPROGRAMS\SHAWARMA +213 Java Test x86\Désinstaller.lnk" "$INSTDIR\Desinstaller.exe"
 WriteRegStr HKLM "Software\Microsoft\Windows\CurrentVersion\Uninstall\Shawarma213JavaJ001x86" "DisplayName" "SHAWARMA +213 Java J001 x86 (Test)"
 WriteRegStr HKLM "Software\Microsoft\Windows\CurrentVersion\Uninstall\Shawarma213JavaJ001x86" "UninstallString" '"$INSTDIR\Desinstaller.exe"'
 WriteRegStr HKLM "Software\Microsoft\Windows\CurrentVersion\Uninstall\Shawarma213JavaJ001x86" "DisplayVersion" "0.1 J001 FoodGlass x86"
SectionEnd
Section "Uninstall"
 SetShellVarContext current
 SetRegView 32
 Delete "$DESKTOP\SHAWARMA +213 Java x86 (Test).lnk"
 Delete "$SMPROGRAMS\SHAWARMA +213 Java Test x86\Caisse.lnk"
 Delete "$SMPROGRAMS\SHAWARMA +213 Java Test x86\Désinstaller.lnk"
 RMDir "$SMPROGRAMS\SHAWARMA +213 Java Test x86"
 ReadRegStr $0 HKCU "Software\Microsoft\Windows\CurrentVersion\Run" "Shawarma213JavaJ001x86"
 DeleteRegValue HKCU "Software\Microsoft\Windows\CurrentVersion\Run" "Shawarma213JavaJ001x86"
 DeleteRegKey HKLM "Software\Microsoft\Windows\CurrentVersion\Uninstall\Shawarma213JavaJ001x86"
 ; Données utilisateur dans LOCALAPPDATA, jamais supprimées.
 RMDir /r "$INSTDIR\runtime"
 RMDir /r "$INSTDIR\lib"
 Delete "$INSTDIR\shawarma213-java.jar"
 Delete "$INSTDIR\Shawarma213Java.exe"
 Delete "$INSTDIR\README.txt"
 Delete "$INSTDIR\Desinstaller.exe"
 RMDir "$INSTDIR"
SectionEnd
