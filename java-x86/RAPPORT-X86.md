# Food Glass J001 R4 — x86
- Source R4 identique pour les fonctions et le design. Compilation Java 17, classe majeure 61.
- JRE Windows x86: Azul Zulu 17.0.21.1 CA avec son OpenJFX, téléchargé depuis le fournisseur officiel : https://cdn.azul.com/zulu/bin/zulu17.70.201-ca-fx-jre17.0.21.1-win_i686.zip
- Lanceur, JVM, Glass JavaFX et SQLite JDBC pour Windows x86 vérifiés comme PE32 Intel i386. Runtime fourni intégralement avec licences.
- Java 17 Linux : tests Smoke, FoodVisualSmoke et KeyboardSmoke passés (Monocle 17 pour le rendu sans écran, avec JavaFX 21 de développement). L'installation et l'impression physique sur Windows x86 ne sont pas testées.
- Windows 10 32 bits cible de validation. Windows 7 non certifié; conserver C++ pour WavePOS Windows 7.
- Dossier de données indépendant et clé de démarrage Windows distincte. Pas de migration automatique.
