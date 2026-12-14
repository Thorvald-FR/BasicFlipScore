import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}

// Clé de release : lue depuis key.properties (hors dépôt, voir key.properties.example)
// avec repli sur des variables d'environnement pour la CI (voir .github/workflows/release.yml).
// Si ni l'un ni l'autre n'est disponible, releaseSigningConfig reste non signée : F-Droid et
// IzzyOnDroid compilent depuis les sources et signent eux-mêmes l'APK avec leur propre clé,
// donc l'absence de signature locale ne doit jamais faire échouer le build.
val keystoreProperties = Properties().apply {
    val file = rootProject.file("key.properties")
    if (file.exists()) {
        file.inputStream().use { load(it) }
    }
}

fun releaseSigningProp(propertyKey: String, envVar: String): String? =
    keystoreProperties.getProperty(propertyKey) ?: System.getenv(envVar)

android {
    namespace = "io.github.thorvald_fr.basicflipscore"
    compileSdk = 37

    defaultConfig {
        applicationId = "io.github.thorvald_fr.basicflipscore"
        minSdk = 26
        targetSdk = 37
        versionCode = 3
        versionName = "1.0.2"
    }

    // Bloc de métadonnées chiffré que Google Play ajoute à l'APK/AAB (ex. identifiant d'installation
    // de la console). F-Droid le signale (dépendance non-FOSS/non vérifiable) et il casse la
    // reproductibilité du build (contenu chiffré différent à chaque build). Désactivé pour les deux
    // flavors : foss n'en a de toute façon pas besoin, et play n'en dépend pas non plus.
    dependenciesInfo {
        includeInApk = false
        includeInBundle = false
    }

    // Google Play interdit tout lien de don/paiement externe direct vers le développeur
    // (ce n'est pas une exception de sa politique de paiement) — "foss" (GitHub Releases,
    // F-Droid, IzzyOnDroid, Obtainium) montre le lien de don, "play" ne le montre jamais.
    // Voir BuildConfig.SHOW_DONATE, utilisé par OverflowMenu dans ScoreScreen.kt.
    flavorDimensions += "distribution"
    productFlavors {
        create("foss") {
            dimension = "distribution"
            buildConfigField("boolean", "SHOW_DONATE", "true")
        }
        create("play") {
            dimension = "distribution"
            buildConfigField("boolean", "SHOW_DONATE", "false")
        }
    }

    signingConfigs {
        create("release") {
            val storeFilePath = releaseSigningProp("storeFile", "RELEASE_STORE_FILE")
            if (storeFilePath != null) {
                storeFile = rootProject.file(storeFilePath)
                storePassword = releaseSigningProp("storePassword", "RELEASE_STORE_PASSWORD")
                keyAlias = releaseSigningProp("keyAlias", "RELEASE_KEY_ALIAS")
                keyPassword = releaseSigningProp("keyPassword", "RELEASE_KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            // Signée uniquement si key.properties ou les variables d'environnement
            // RELEASE_* ci-dessus sont renseignées ; sinon APK release non signée (cf.
            // commentaire au-dessus de keystoreProperties).
            signingConfig = signingConfigs.getByName("release")
                .takeIf { it.storeFile != null }
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {
    implementation("com.google.android.material:material:1.13.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.10.0")
    implementation("androidx.activity:activity-compose:1.13.0")
    implementation("androidx.datastore:datastore-preferences:1.2.1")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.11.0")

    implementation(platform("androidx.compose:compose-bom:2026.05.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.material3:material3")
    // Only Add/Close/MoreVert are used — the "core" icon set has them; "extended" (thousands of
    // icons across 5 styles) was pulled in for nothing and was the single biggest APK size cost
    // in this project.
    implementation("androidx.compose.material:material-icons-core")

    debugImplementation("androidx.compose.ui:ui-tooling")

    testImplementation("junit:junit:4.13.2")
}
