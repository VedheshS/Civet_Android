plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    id("com.google.gms.google-services") // Add Google Services plugin here
}

android { // <-- ADD THIS BLOCK
    namespace = "com.example.civet" // Replace with your actual application ID/namespace
    compileSdk = 35 // Or the latest stable API level (e.g., 34)

    defaultConfig {
        applicationId = "com.example.civet" // Replace with your actual application ID
        minSdk = 24 // Choose your desired minimum API level
        targetSdk = 35 // Should ideally match compileSdk
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false // Set to true for release builds to shrink and obfuscate
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8 // Or higher like VERSION_11 or VERSION_17 if your project requires
        targetCompatibility = JavaVersion.VERSION_1_8 // Or higher
    }
    kotlinOptions {
        jvmTarget = "1.8" // Or higher, matching compileOptions
    }
    buildFeatures {
        compose = true // Since you have compose dependencies
    }
    composeOptions {
        // You might need to specify your Kotlin Compiler Extension version for Compose.
        // If you have it in your version catalog (libs.versions.toml):
        //kotlinCompilerExtensionVersion = libs.versions.compose.compiler.get()
        // Otherwise, specify the version directly, e.g.:
        // kotlinCompilerExtensionVersion = "1.5.1" // Use the version compatible with your Kotlin and Compose versions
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
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity) // This might be redundant if you have activity-compose
    implementation(libs.androidx.constraintlayout)
    implementation(libs.play.services.location)

    // Firebase BOM to manage Firebase versions consistently
    implementation(platform("com.google.firebase:firebase-bom:32.2.3"))

    // Firebase dependencies
    implementation("com.google.firebase:firebase-analytics-ktx")   // Analytics
    implementation("com.google.firebase:firebase-auth-ktx")        // Auth (optional, add if you use it)
    implementation("com.google.firebase:firebase-firestore-ktx")   // Firestore (optional)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}