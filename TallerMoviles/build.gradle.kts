// build.gradle.kts (TallerMoviles) - NIVEL DE PROYECTO
plugins {
    id("com.android.application") version "8.13.2" apply false // Deja la versión a la que te subió el asistente
    id("org.jetbrains.kotlin.android") version "1.9.22" apply false
    id("org.jetbrains.kotlin.kapt") version "1.9.22" apply false

    // Añadimos el plugin nativo de Realm NoSQL (Compatible con Kotlin 1.9.22)
    id("io.realm.kotlin") version "1.13.0" apply false
}