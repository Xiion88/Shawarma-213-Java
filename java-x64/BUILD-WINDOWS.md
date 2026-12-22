# Construction Windows x64 (J001)

Prérequis développeur : JDK 21 x64, Maven 3.9+, compilateur MinGW-w64 x64 avec windres, NSIS 3.x. Les utilisateurs du Setup n'ont pas besoin de ces outils.

1. Exécuter `mvn clean package` et `mvn javafx:run` pour démarrer l'interface.
2. Préparer `dist/runtime` avec un JRE Temurin 21 Windows x64 complet (le dossier doit contenir `bin/javaw.exe`).
3. Copier le JAR applicatif compilé dans `dist/shawarma213-java.jar`. Copier les JAR Windows de JavaFX 21.0.13 (base, graphics, controls, fxml, classifier win) dans `dist/lib/fx`. Copier SQLite JDBC 3.53.4.0, slf4j-api et slf4j-nop 2.0.17 dans `dist/lib/common`. Ces dépendances sont disponibles dans Maven Central.
4. Depuis `installer`, compiler les ressources et le lanceur :
   ```sh
   windres -i app.rc -o app-res.o
   g++ -std=c++17 -O2 -municode -mwindows -static launcher.cpp app-res.o -o ../dist/Shawarma213Java.exe
   makensis setup.nsi
   ```
5. Vérifier sur Windows 10/11 x64 hors ligne. L'installeur est non signé. Ne pas déployer en production avant les essais sur le matériel réel.

Tests : `Smoke.java` teste les services, `VisualSmoke.java` démarre JavaFX et capture l'interface. Les deux sont des programmes de test autonomes; exécuter avec un dossier de données temporaire et les dépendances indiquées. Monocle TestFX 21.0.2 est facultatif pour l'affichage headless sous Linux.
