# J001 — Validation
- Compilation Java 21 : réussie.
- Smoke : catalogue 21 produits (11 300 DA), restriction vendeur, panier 1550 DA, mise en attente, encaissement 2000 DA / monnaie 450 DA, idempotence, journal, achat 4 x 5 L = 20 L, dette réglée 200 DA, sauvegarde, changement de mot de passe et persistance.
- VisualSmoke : lancement JavaFX réel sous Linux (Monocle), huit cartes, clic article enregistré, jour/nuit, écrans Admin, Réglages et Stock.
- Windows : exécutable et installateur x64 compilés, mais installation et impression physique non testées sur le PC i5.
- Ce build est indépendant de C++ B020 et réservé aux essais.
- Révision Food Glass : aucune teinte bleue dans le thème, fond Food Doodle, interrupteur lampe/lune; trois atlas de photographie générative à fond transparent, 21 cartes de catalogue. FoodVisualSmoke a vérifié les quatre catégories (8 + 2 + 6 + 5) et le bouton jour/nuit. Illustrations indicatives, remplaçables avec une photo réelle depuis Produits.
- Boutons prix : le bouton 350 DA réel a ajouté une seule ligne à 350 DA; toutes les catégories sont toujours disponibles.

- Navigation testée sur JavaFX : F1 à F12, Tab, Shift+Tab, flèches haut/bas, Entrée, Échap, icônes, accès vendeur refusé à Journal. Encaissement et annulation simulés dans une base temporaire. Validation matérielle Windows i5 encore à réaliser.
