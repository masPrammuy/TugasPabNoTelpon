// file: C:\Users\Lenovo\tugasKelompokNew\app\build.gradle.kts (Module-Level)

// file: C:\Users\Lenovo\tugasKelompokNew\app\build.gradle.kts
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android) // <-- HANYA alias/id, TIDAK ADA versi
    alias(libs.plugins.kotlin.compose)

    id("com.google.devtools.ksp")
}

// ... (Blok android dan dependencies di bawahnya)

android {
    namespace = "com.example.tugaskelompoknew"

    // Perbaikan: Gunakan angka bulat untuk compileSdk
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.tugaskelompoknew"
        minSdk = 24

        // targetSdk harus cocok dengan compileSdk (gunakan 34)
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }

    // Konfigurasi Compose untuk mengizinkan Compiler Extension Version
    composeOptions {
        // Asumsi Kotlin 2.0.0 digunakan, versi compiler mungkin 1.5.1
        // Jika menggunakan Kotlin 2.0.0, cek versi compiler yang kompatibel.
        // Biasanya tidak perlu didefinisikan jika menggunakan Compose BOM terbaru.
    }
}

dependencies {
    // Definisi Versi
    val room_version = "2.6.1"
    val lifecycle_version = "2.7.0"
    val coroutines_version = "1.7.3"

    // --- Room & KSP ---
    implementation("androidx.room:room-runtime:$room_version")
    implementation("androidx.room:room-ktx:$room_version")
    // PENTING: DEPENDENSI COMPILER (Pastikan ini TEPAT)
    ksp("androidx.room:room-compiler:$room_version")

    // --- Lifecycle components ---
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:$lifecycle_version")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:$lifecycle_version")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:$lifecycle_version")

    // --- Kotlin Coroutines ---
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:$coroutines_version")

    // --- Compose & Core ---
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)

    // Menggunakan Compose BOM untuk manajemen versi terpusat
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)

    // --- Testing ---
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}