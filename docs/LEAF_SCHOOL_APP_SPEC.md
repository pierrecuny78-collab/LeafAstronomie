# LeafAstronomie

- **Couleur Leaf :** Bleu cosmique (`#1D4ED8`)
- **Mission :** Univers, système solaire, planètes, étoiles, galaxies, observation du ciel, missions spatiales, glossaire et quiz.

# Architecture commune des applications scolaires Leaf

Ce dépôt doit reprendre le socle éprouvé de LeafMath et LeafPhysique-chimie, sans repartir sur une architecture ad hoc.

## Socle technique obligatoire
- Android natif en Kotlin.
- Jetpack Compose et Material 3.
- Gradle Wrapper et versions de dépendances cohérentes avec les dépôts modèles.
- Stockage local hors connexion (DataStore pour les préférences; Room si les collections structurées le nécessitent).
- GitHub Actions : compilation APK debug, tests et publication d'artefacts téléchargeables.
- Icône Android adaptative et icône dédiée à l'application.
- Identité visuelle pilotée par LeafColour et couleur principale propre à ce Leaf.

## Structure pédagogique commune
1. Accueil : recherche, reprise de lecture, progression et accès rapide aux collections.
2. Bibliothèque : matières, thèmes, chapitres, sous-chapitres et fiches.
3. Dictionnaire / encyclopédie : recherche de notions et définitions accessibles.
4. Fiche de connaissance : définition simple, explication détaillée, exemples, illustration/schéma, mots associés, sources et date de mise à jour.
5. Apprentissage : cartes mémoire, quiz, exercices corrigés et répétition espacée.
6. Notes personnelles : annotations, favoris, collections personnelles et liens entre notions.
7. Progression : notions vues, maîtrisées, à revoir et objectifs.
8. Import/export : JSON, partage Android et sauvegarde locale.
9. Accessibilité : taille du texte, contraste, navigation claire et mode sombre.

## Qualité et contenu
- Pas de publicité ni de dépendance à un service payant pour les fonctions essentielles.
- Contenus pédagogiques rédigés et structurés en interne, avec références fiables pour les faits vérifiables.
- Ne pas copier des articles encyclopédiques protégés. Construire des explications originales, sourcées et datées.
- Distinguer clairement faits établis, hypothèses, modèles, interprétations et croyances.
- Aucun écran vide : fournir un exemple, une aide et une action claire dans chaque état vide.
- Tester recherche, navigation, sauvegarde, restauration, partage, rotation et petits écrans.

## Étapes de réalisation
1. Comparer les sources Gradle, manifestes, composants et workflows de LeafMath et LeafPhysique-chimie.
2. Porter le socle commun dans ce dépôt.
3. Appliquer le thème et l'icône propres à cette matière.
4. Ajouter les premiers contenus structurés.
5. Ajouter tests et workflow APK.
6. Compiler, contrôler les logs et publier l'artefact.
7. Tester l'APK sur Android avant de déclarer la version prête.

## Périmètre spécifique
Univers, système solaire, planètes, étoiles, galaxies, observation du ciel, missions spatiales, glossaire et quiz.
