#include <windows.h>
#include <string>
int WINAPI wWinMain(HINSTANCE,HINSTANCE,LPWSTR,int){
 wchar_t buf[MAX_PATH];DWORD n=GetModuleFileNameW(nullptr,buf,MAX_PATH);if(!n||n>=MAX_PATH)return 1;
 std::wstring exe(buf,n),dir=exe.substr(0,exe.find_last_of(L"\\/")),java=dir+L"\\runtime\\bin\\javaw.exe";
 std::wstring cmd=L"\""+java+L"\" -Xms32m -Xmx768m -Dshawarma.launcher=\""+exe+L"\" --module-path \""+dir+L"\\lib\\fx\" --add-modules javafx.controls,javafx.fxml -cp \""+dir+L"\\shawarma213-java.jar;"+dir+L"\\lib\\common\\*\" dz.shawarma.Launcher";
 STARTUPINFOW si{sizeof(si)};PROCESS_INFORMATION pi{};
 if(!CreateProcessW(java.c_str(),cmd.data(),nullptr,nullptr,FALSE,0,nullptr,dir.c_str(),&si,&pi)){
 MessageBoxW(nullptr,L"Impossible de lancer l’environnement Java intégré. Réinstallez le logiciel.",L"SHAWARMA +213 Java",MB_ICONERROR);return 1;}
 CloseHandle(pi.hThread);CloseHandle(pi.hProcess);return 0;
}
