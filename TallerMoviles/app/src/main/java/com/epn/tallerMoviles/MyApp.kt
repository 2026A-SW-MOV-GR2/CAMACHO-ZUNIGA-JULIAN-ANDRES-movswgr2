package com.epn.tallerMoviles

import android.app.Application
import com.epn.tallerMoviles.data.local.nosql.ObjectBoxManager

class MyApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // Inicializa Realm de forma directa
        ObjectBoxManager.init()
    }
}