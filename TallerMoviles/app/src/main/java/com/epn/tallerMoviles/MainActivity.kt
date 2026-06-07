package com.epn.tallerMoviles

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Carga la vista nativa de la actividad
        setContentView(R.layout.activity_main)
    }
}