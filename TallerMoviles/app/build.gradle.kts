// build.gradle.kts (:app) - NIVEL DE MÓDULO

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.kapt") // Habilita KAPT para Room y ObjectBox
    id("io.realm.kotlin") // <-- Aplica el plugin de Realm NoSQL aquí
}

android {
    namespace = "com.epn.tallerMoviles"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.epn.tallerMoviles"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        viewBinding = true // Activado correctamente para tus vistas
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    // ── Android Core ──────────────────────────────────────
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.activity:activity-ktx:1.8.2")
    implementation("androidx.fragment:fragment-ktx:1.6.2")

    // ── Navigation Component ───────────────────────────────
    implementation("androidx.navigation:navigation-fragment-ktx:2.7.6")
    implementation("androidx.navigation:navigation-ui-ktx:2.7.6")

    // ── ViewModel + LiveData ───────────────────────────────
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")

    // ── Coroutines ─────────────────────────────────────────
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")

    // ── Retrofit + Gson (Módulo 1) ─────────────────────────
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

    // ── Room - SQL (Módulo 2) ──────────────────────────────
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    kapt("androidx.room:room-compiler:2.6.1")

    // ── Realm - NoSQL (Reemplazo del Módulo 2) ───────────────────────
    implementation("io.realm.kotlin:library-base:1.13.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3") // Requerido por Realm para flujos asíncronos

    // ── DataStore + EncryptedSharedPreferences (Módulo 3) ──
    implementation("androidx.datastore:datastore-preferences:1.0.0")
    implementation("androidx.security:security-crypto:1.1.0-alpha06")

    // ── RecyclerView ───────────────────────────────────────
    implementation("androidx.recyclerview:recyclerview:1.3.2")

    // Esta línea le da vida a JUnit en la carpeta test
    testImplementation("junit:junit:4.13.2")
}