package com.example.tallerwebviewepn

import android.app.Activity
import android.app.AlertDialog
import android.content.res.Configuration
import android.os.Bundle
import android.webkit.JavascriptInterface
import android.webkit.WebView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    // Cambiamos 'private' por 'internal' para que WebInterface pueda verlo
    internal lateinit var myWebView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)        // ← layout XML
        myWebView = findViewById(R.id.myWebView)      // ← busca el WebView por ID

        myWebView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
        }

        myWebView.addJavascriptInterface(WebInterface(this), "AndroidBridge")
        myWebView.loadUrl("file:///android_asset/index.html")
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        // En tu HTML actual no tienes 'actualizarInterfaz',
        // pero puedes llamar a 'renderList()' para refrescar visualmente
        myWebView.evaluateJavascript("renderList()", null)
    }
}

class WebInterface(private val activity: Activity) {

    @JavascriptInterface
    fun showToast(mensaje: String) {
        activity.runOnUiThread {
            Toast.makeText(activity, mensaje, Toast.LENGTH_SHORT).show()
        }
    }

    @JavascriptInterface
    fun confirmDelete(id: String, nombre: String) {
        activity.runOnUiThread {
            val mainActivity = activity as? MainActivity

            AlertDialog.Builder(activity)
                .setTitle("Confirmar eliminación")
                .setMessage("¿Deseas eliminar a $nombre?")
                .setPositiveButton("Eliminar") { _, _ ->
                    // Ejecutamos la eliminación en el JS
                    mainActivity?.myWebView?.evaluateJavascript("finalizarEliminacion('$id')", null)
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }
    }
}