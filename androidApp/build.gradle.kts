import java.io.FileInputStream
import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "de.westnordost.streetcomplete.app"
    compileSdk {
        version = release(37) {
            minorApiLevel = 2
        }
    }

    defaultConfig {
        applicationId = "co.org.ac3.callecompleta"
        minSdk = 25
        targetSdk = 37
        versionCode = 6501
        versionName = "65.1"
        // Calle Completa: own version code and version suffix, see gradle.properties
        versionCode = (project.findProperty("callecompleta.versionCode") as String).toInt()
        versionName += project.findProperty("callecompleta.versionSuffix") as String

        // no x86: the MapLibre Compose runtime has no x86 build, and other native libraries must
        // not make the app installable where the map cannot run
        ndk { abiFilters += listOf("armeabi-v7a", "arm64-v8a", "x86_64") }
    }

    signingConfigs {
        create("release") {
        }
    }

    buildTypes {
        all {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            testProguardFile("test-proguard-rules.pro")
        }
        getByName("debug") {
            applicationIdSuffix = ".debug"
        }
        getByName("release") {
            signingConfig = signingConfigs.getByName("release")
        }
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
        isCoreLibraryDesugaringEnabled = true
    }

    bundle {
        language {
            enableSplit = false
        }
    }
}

dependencies {
    implementation(project(":app"))

    // Android / UI
    implementation(libs.androidx.activity.compose)

    // Compose
    implementation(libs.compose.runtime)
    implementation(libs.compose.ui)
    debugImplementation(libs.androidx.compose.uiTooling)

    // Dependency Injection
    implementation(platform(libs.koin.bom))
    implementation(libs.koin.android)
    implementation(libs.koin.androidxCompose)
    implementation(libs.koin.androidxWorkmanager)

    coreLibraryDesugaring(libs.desugar.jdkLibs)
}

val keystorePropertiesFile = rootProject.file("keystore.properties")
if (keystorePropertiesFile.exists()) {
    val props = Properties()
    props.load(FileInputStream(keystorePropertiesFile))
    val releaseSigningConfig = android.signingConfigs.getByName("release")
    releaseSigningConfig.storeFile = file(props.getProperty("storeFile"))
    releaseSigningConfig.storePassword = props.getProperty("storePassword")
    releaseSigningConfig.keyAlias = props.getProperty("keyAlias")
    releaseSigningConfig.keyPassword = props.getProperty("keyPassword")
    // Calle Completa: test builds are signed with the same key, so that they can be installed over
    // each other. Without keystore.properties, they get the default debug signature.
    android.buildTypes.getByName("debug").signingConfig = releaseSigningConfig
}

// Calle Completa: the version shown inside the app (app/build.gradle.kts) and the one Android sees
// (this file) are set in two places. The build fails if they are not based on the same version.
run {
    val appBuildScript = rootDir.resolve("app/build.gradle.kts").readText()
    val appVersionName = Regex("""val appVersionName = "([^"]*)"""").find(appBuildScript)?.groupValues?.get(1)
    val suffix = project.findProperty("callecompleta.versionSuffix") as String
    val androidVersionName = android.defaultConfig.versionName
    check(appVersionName != null && appVersionName + suffix == androidVersionName) {
        "Version mismatch: app/build.gradle.kts has \"$appVersionName\" + \"$suffix\" " +
        "but androidApp/build.gradle.kts results in \"$androidVersionName\""
    }
}
