# Basic Flip Score

[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](LICENSE)

Petite application Android mono-écran pour compter les points du jeu de cartes **Flip 7**.

*A small single-screen Android app for scoring the **Flip 7** card game (English below).*

## Fonctionnalités

- Objectif de points éditable.
- Liste de joueurs (nom éditable, score total, historique des manches saisi et corrigeable manche par manche).
- Détection automatique de la victoire (joueur atteignant l'objectif), avec animation de paillettes et podium.
- Redémarrage de partie en conservant les mêmes joueurs.
- Sauvegarde automatique des joueurs et de l'objectif (aucune autre donnée) — reprise au prochain démarrage.
- Thème clair/sombre suivant le thème système.
- Interface traduite en 9 langues : anglais, français, espagnol, portugais, hindi, indonésien, russe, allemand, italien.
- 100 % hors ligne : aucune collecte de données, aucun compte, aucune publicité, aucun achat intégré, aucune dépendance Google Play Services.

## Build

Projet Gradle Kotlin/Compose, un seul module `:app`.

```powershell
.\gradlew.bat assembleDebug     # APK debug
.\gradlew.bat assembleRelease   # APK release (R8 minify + shrink resources)
.\gradlew.bat test              # tests unitaires
.\gradlew.bat lint              # Android Lint
```

Prérequis : JDK 17 (aucun téléchargement automatique de toolchain — compatible avec un environnement de build sans accès réseau, comme F-Droid), Android SDK (`compileSdk`/`targetSdk` 37, `minSdk` 26).

La signature de release lit `key.properties` (voir `key.properties.example`, à copier et compléter) ou, en CI, les variables d'environnement `RELEASE_STORE_FILE`/`RELEASE_STORE_PASSWORD`/`RELEASE_KEY_ALIAS`/`RELEASE_KEY_PASSWORD` ; en leur absence, l'APK release est simplement produite non signée (F-Droid et IzzyOnDroid compilent depuis les sources et signent eux-mêmes l'APK publié, donc ce point ne les concerne pas). Un tag `vX.Y` poussé sur GitHub déclenche `.github/workflows/release.yml`, qui construit l'APK release signée et l'attache à la *release* GitHub correspondante.

## Confidentialité

Voir [`PRIVACY.md`](PRIVACY.md) — en résumé : aucune donnée collectée, aucune permission réseau.

## Licence

Ce projet est distribué sous licence **GNU GPL v3.0 ou ultérieure** — voir [`LICENSE`](LICENSE).

Basic Flip Score est un outil non officiel, sans lien avec l'éditeur ou le détenteur des droits du jeu Flip 7. Politique de confidentialité : https://github.com/Thorvald-FR/BasicFlipScore/blob/master/PRIVACY.md

## Contribuer

Les *issues* et *pull requests* sont bienvenues. Le projet reste volontairement simple (pas de Hilt, pas de Room, pas de multi-module) — merci de garder cet esprit dans vos contributions.

## Soutenir le développeur

[paypal.me/bertrandlaine](https://paypal.me/bertrandlaine)

---

## English

A small single-screen Android app for scoring the **Flip 7** card game: editable target score, player list (editable name, running total, round-by-round history that can be corrected after entry), automatic win detection (first player to reach the target) with a sparkle animation and podium, and "new game" that keeps the same players. Players and target score are saved automatically (no other data) and restored on next launch. Light/dark theme follows the system setting. Translated into 9 languages (English, French, Spanish, Portuguese, Hindi, Indonesian, Russian, German, Italian). Fully offline: no data collection, no account, no ads, no in-app purchases, no Google Play Services dependency.

Built with Kotlin and Jetpack Compose (Material3), single Gradle module `:app`.

Licensed under **GNU GPL v3.0 or later** — see [`LICENSE`](LICENSE). Privacy policy: [`PRIVACY.md`](PRIVACY.md) — no data collected, no network permission.

Basic Flip Score is an unofficial tool, not produced, endorsed, or affiliated with the publisher or rights holder of the Flip 7 card game. Privacy policy: https://github.com/Thorvald-FR/BasicFlipScore/blob/master/PRIVACY.md
