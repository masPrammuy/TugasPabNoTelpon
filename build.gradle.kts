// file: root/build.gradle.kts
plugins {
    alias(libs.plugins.android.application) apply false

    // Pastikan di sini menggunakan 2.0.0
    id("org.jetbrains.kotlin.android") version "2.0.0" apply false

    alias(libs.plugins.kotlin.compose) apply false
    id("com.google.devtools.ksp") version "2.0.0-1.0.21" apply false
}