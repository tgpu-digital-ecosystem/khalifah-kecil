plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

// Release signing is opt-in, using an existing authorized upload key in a private environment.
val uploadKeyNames = listOf("KHALIFA_UPLOAD_KEYSTORE", "KHALIFA_UPLOAD_STORE_PASSWORD", "KHALIFA_UPLOAD_KEY_ALIAS", "KHALIFA_UPLOAD_KEY_PASSWORD")
val uploadKeyValues = uploadKeyNames.associateWith { System.getenv(it) }
val uploadKeyPresent = uploadKeyValues.values.any { !it.isNullOrBlank() }
val uploadKeyComplete = uploadKeyValues.values.all { !it.isNullOrBlank() }
require(!uploadKeyPresent || uploadKeyComplete) { "Incomplete Khalifa release signing configuration" }

android {
    namespace = "com.example"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.aistudio.khalifaworld.khtgpu"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "4.0.0-alpha"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        if (uploadKeyComplete) {
            create("uploadRelease") {
                storeFile = file(requireNotNull(uploadKeyValues["KHALIFA_UPLOAD_KEYSTORE"]))
                storePassword = uploadKeyValues["KHALIFA_UPLOAD_STORE_PASSWORD"]
                keyAlias = uploadKeyValues["KHALIFA_UPLOAD_KEY_ALIAS"]
                keyPassword = uploadKeyValues["KHALIFA_UPLOAD_KEY_PASSWORD"]
            }
        }
        create("debugConfig") {
            storeFile = file("${rootDir}/debug.keystore")
            storePassword = "android"
            keyAlias = "androiddebugkey"
            keyPassword = "android"
        }
    }

    buildTypes {
        debug {
            signingConfig = signingConfigs.getByName("debugConfig")
        }
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            // An unsigned build is suitable only for isolated release-candidate QA, not publication.
            signingConfig = if (uploadKeyComplete) signingConfigs.getByName("uploadRelease") else null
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

    testOptions {
        unitTests.isReturnDefaultValues = true
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.extended)

    testImplementation("junit:junit:4.13.2")
    testImplementation("org.json:json:20240303")
}

// Use current cached compatible AndroidX and coroutine dependencies; no network image SDK.
configurations.configureEach {
    resolutionStrategy.force("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2", "org.jetbrains.kotlinx:kotlinx-coroutines-core-jvm:1.10.2", "org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2", "androidx.tracing:tracing:1.2.0", "androidx.core:core:1.16.0", "org.jetbrains.kotlinx:kotlinx-serialization-core-jvm:1.8.1")
}
