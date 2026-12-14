# Basic Flip Score

[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](LICENSE)

<p align="center"><img src="fastlane/metadata/android/fr-FR/images/phoneScreenshots/1.png" alt="Basic Flip Score" width="250"></p>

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

## Installation / Téléchargement

- [GitHub Releases](https://github.com/Thorvald-FR/BasicFlipScore/releases) — APK signé, publié automatiquement à chaque tag `vX.Y.Z` (`BasicFlipScore-vX.Y.Z.apk`, variante `foss`, avec le lien de don). La release contient aussi `BasicFlipScore-vX.Y.Z-play.apk` (variante `play`, sans aucun lien de paiement externe — voir « Variantes (flavors) » ci-dessous), signée avec la même clé.
- [<img src="https://raw.githubusercontent.com/ImranR98/Obtainium/main/assets/graphics/badge_obtainium.png" alt="Get it on Obtainium" height="80">](https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/Thorvald-FR/BasicFlipScore)

<!-- Badges à ajouter une fois publié sur ces stores :
[<img src="https://gitlab.com/IzzyOnDroid/repo/-/raw/master/assets/IzzyOnDroid.png" alt="Get it on IzzyOnDroid" height="80">](https://apt.izzysoft.de/fdroid/index/apk/io.github.thorvald_fr.basicflipscore)
[<img src="https://fdroid.gitlab.io/artwork/badge/get-it-on.png" alt="Get it on F-Droid" height="80">](https://f-droid.org/packages/io.github.thorvald_fr.basicflipscore)
[<img src="https://play.google.com/intl/en_us/badges/static/images/badges/en_badge_web_generic.png" alt="Get it on Google Play" height="80">](https://play.google.com/store/apps/details?id=io.github.thorvald_fr.basicflipscore)
-->

Empreinte SHA-256 du certificat de signature, pour vérifier l'APK téléchargé :

```
2a51e5addf7fb326ab74a92a38f2268de996a0a90241018b85d5fe03b123b687
```

Vérification : `apksigner verify --print-certs BasicFlipScore-vX.Y.Z.apk` (ligne « certificate SHA-256 digest »).

## Build

Projet Gradle Kotlin/Compose, un seul module `:app`.

```powershell
.\gradlew.bat assembleDebug     # APK debug
.\gradlew.bat assembleRelease   # APK release (R8 minify + shrink resources)
.\gradlew.bat test              # tests unitaires
.\gradlew.bat lint              # Android Lint
```

Prérequis : JDK 17 (aucun téléchargement automatique de toolchain — compatible avec un environnement de build sans accès réseau, comme F-Droid), Android SDK (`compileSdk`/`targetSdk` 37, `minSdk` 26).

La signature de release lit `key.properties` (voir `key.properties.example`, à copier et compléter) ou, en CI, les variables d'environnement `RELEASE_STORE_FILE`/`RELEASE_STORE_PASSWORD`/`RELEASE_KEY_ALIAS`/`RELEASE_KEY_PASSWORD` ; en leur absence, l'APK release est simplement produite non signée (F-Droid compile depuis les sources et signe lui-même l'APK qu'il publie, donc ce point ne le concerne pas ; IzzyOnDroid, en revanche, distribue tel quel l'APK signé publié sur GitHub Releases). Un tag `vX.Y.Z` poussé sur GitHub déclenche `.github/workflows/release.yml`, qui construit l'APK release signée et l'attache à la *release* GitHub correspondante.

### Variantes (flavors)

Deux variantes (`productFlavors`, dimension `distribution`), même `applicationId` :

- **`foss`** — GitHub Releases, F-Droid, IzzyOnDroid, Obtainium. Affiche le lien de don (Liberapay/GitHub Sponsors).
- **`play`** — pour Google Play et tout autre store dont la politique interdit les liens de paiement externes. Ne contient **aucun** lien de don ni de paiement externe.

L'APK `-play` (`BasicFlipScore-vX.Y.Z-play.apk`) est aussi attachée aux GitHub Releases, signée avec la même clé que l'APK `foss` — utile pour un store autre que Google Play qui interdirait lui aussi ces liens, sans avoir à passer par la Play Console.

```powershell
.\gradlew.bat assembleFossRelease   # APK release foss, publiée par .github/workflows/release.yml
.\gradlew.bat assemblePlayRelease   # APK release play, aussi publiée par .github/workflows/release.yml
.\gradlew.bat bundlePlayRelease     # AAB release play, à envoyer manuellement sur la Play Console
```

## Confidentialité

Voir [`PRIVACY.md`](PRIVACY.md) — en résumé : aucune donnée collectée, aucune permission réseau.

## Licence

Ce projet est distribué sous licence **GNU GPL v3.0 ou ultérieure** — voir [`LICENSE`](LICENSE).

Basic Flip Score est un outil non officiel, sans lien avec l'éditeur ou le détenteur des droits du jeu Flip 7.

## Développement assisté par IA

Le code de cette application a été écrit avec l'assistance de Claude (Anthropic), via Claude Code. Chaque modification a été relue, testée manuellement sur appareil et validée par le développeur, qui en assume l'entière responsabilité.

## Contribuer

Les *issues* et *pull requests* sont bienvenues. Le projet reste volontairement simple (pas de Hilt, pas de Room, pas de multi-module) — merci de garder cet esprit dans vos contributions.

## Soutenir le développeur

[Liberapay](https://liberapay.com/Thorvald-FR) · [GitHub Sponsors](https://github.com/sponsors/Thorvald-FR)

Ces liens n'apparaissent que dans la variante **foss** de l'app (GitHub Releases, F-Droid, IzzyOnDroid, Obtainium) — la politique de paiement de Google Play interdit tout lien de don externe direct, donc la variante **play** (Google Play) n'en contient aucun. Voir « Variantes (flavors) » ci-dessus.

---

## English

<p align="center"><img src="fastlane/metadata/android/en-US/images/phoneScreenshots/1.png" alt="Basic Flip Score" width="250"></p>

A small single-screen Android app for scoring the **Flip 7** card game: editable target score, player list (editable name, running total, round-by-round history that can be corrected after entry), automatic win detection (first player to reach the target) with a sparkle animation and podium, and "new game" that keeps the same players. Players and target score are saved automatically (no other data) and restored on next launch. Light/dark theme follows the system setting. Translated into 9 languages (English, French, Spanish, Portuguese, Hindi, Indonesian, Russian, German, Italian). Fully offline: no data collection, no account, no ads, no in-app purchases, no Google Play Services dependency.

Built with Kotlin and Jetpack Compose (Material3), single Gradle module `:app`.

### Installation / Download

- [GitHub Releases](https://github.com/Thorvald-FR/BasicFlipScore/releases) — signed APK, published automatically on every `vX.Y.Z` tag (`BasicFlipScore-vX.Y.Z.apk`, `foss` flavor, with the donation link). The release also includes `BasicFlipScore-vX.Y.Z-play.apk` (`play` flavor, with no external payment link at all — see "Flavors" below), signed with the same key.
- [<img src="https://raw.githubusercontent.com/ImranR98/Obtainium/main/assets/graphics/badge_obtainium.png" alt="Get it on Obtainium" height="80">](https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/Thorvald-FR/BasicFlipScore)

<!-- Badges to add once published on these stores:
[<img src="https://gitlab.com/IzzyOnDroid/repo/-/raw/master/assets/IzzyOnDroid.png" alt="Get it on IzzyOnDroid" height="80">](https://apt.izzysoft.de/fdroid/index/apk/io.github.thorvald_fr.basicflipscore)
[<img src="https://fdroid.gitlab.io/artwork/badge/get-it-on.png" alt="Get it on F-Droid" height="80">](https://f-droid.org/packages/io.github.thorvald_fr.basicflipscore)
[<img src="https://play.google.com/intl/en_us/badges/static/images/badges/en_badge_web_generic.png" alt="Get it on Google Play" height="80">](https://play.google.com/store/apps/details?id=io.github.thorvald_fr.basicflipscore)
-->

Signing certificate SHA-256 fingerprint, to verify the downloaded APK:

```
2a51e5addf7fb326ab74a92a38f2268de996a0a90241018b85d5fe03b123b687
```

Verification: `apksigner verify --print-certs BasicFlipScore-vX.Y.Z.apk` (the "certificate SHA-256 digest" line).

### Flavors

Two product flavors (`distribution` dimension), same `applicationId`:

- **`foss`** — GitHub Releases, F-Droid, IzzyOnDroid, Obtainium. Shows the donation link (Liberapay/GitHub Sponsors).
- **`play`** — for Google Play and any other store whose policy forbids external payment links. Contains **no** donation or external payment link at all.

The `-play` APK (`BasicFlipScore-vX.Y.Z-play.apk`) is also attached to GitHub Releases, signed with the same key as the `foss` APK — useful for a store other than Google Play that also forbids these links, without going through the Play Console.

```powershell
.\gradlew.bat assembleFossRelease   # foss release APK, published by .github/workflows/release.yml
.\gradlew.bat assemblePlayRelease   # play release APK, also published by .github/workflows/release.yml
.\gradlew.bat bundlePlayRelease     # play release AAB, uploaded manually to the Play Console
```

### Support the developer

[Liberapay](https://liberapay.com/Thorvald-FR) · [GitHub Sponsors](https://github.com/sponsors/Thorvald-FR)

These links only appear in the **foss** flavor (GitHub Releases, F-Droid, IzzyOnDroid, Obtainium) — Google Play's payment policy forbids direct external donation links, so the **play** flavor (Google Play) has none. See "Flavors" above.

### AI-assisted development

The code of this app was written with the assistance of Claude (Anthropic), using Claude Code. Every change was reviewed, manually tested on a device and approved by the developer, who takes full responsibility for it.

### Contributing

Issues and pull requests are welcome. The project stays deliberately simple (no Hilt, no Room, no multi-module) — please keep that spirit in your contributions.

Licensed under **GNU GPL v3.0 or later** — see [`LICENSE`](LICENSE). Privacy policy: [`PRIVACY.md`](PRIVACY.md) — no data collected, no network permission.

Basic Flip Score is an unofficial tool, not produced, endorsed, or affiliated with the publisher or rights holder of the Flip 7 card game.
