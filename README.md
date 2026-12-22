# SHAWARMA +213 Java — Food Glass

Application de caisse 100 % hors connexion, indépendante de la version native C++.

## J001 R4 – version de validation
- Interface JavaFX/CSS Food Glass, 21 illustrations de produits, commandes rapides, mode jour/nuit avec interrupteur lampe/lune.
- Catalogue, paiement, commandes en attente, journal, recettes, achats, stock, bilan, sauvegardes et accès vendeur/admin.
- Deux éditions : x64 (Java 21) pour Windows 10/11 x64; x86 (Azul Zulu 17 / JavaFX x86) pour Windows 10 32 bits. Une troisième édition de validation Windows 7 SP1 x86, basée sur BellSoft Liberica 17 Full, est disponible séparément. L’installation physique sur Windows 7 reste à confirmer; garder C++ opérationnel.
- Code, ressources, installateurs et tests d'application sont séparés des bases de données utilisateur.
- Les exécutables de validation sont publiés dans **Releases**. Ils incluent leur environnement Java et ne nécessitent pas Internet. Installateurs non signés; tester sur le matériel réel avant production.

## Code
- [java-x64/](java-x64) : code Java 21, outils de construction et sources NSIS.
- [java-x86/](java-x86) : adaptation Java 17 x86, code et sources NSIS.
- [java-win7/](java-win7) : édition Win7 SP1 x86, JavaFX 17, interface 1024×768 et diagnostic hors ligne.
- [docs/](docs) : cahier des charges et rapports de tests.
- Les tests logiciels sont exécutés sur des bases temporaires. Impression, installation et performance sur le poste Windows réel restent à valider.

## Données
Chaque édition Java possède son propre répertoire local. Aucune base réelle, mot de passe utilisateur, ni historique de vente n'est joint. Aucun changement de la version C++ existante.
