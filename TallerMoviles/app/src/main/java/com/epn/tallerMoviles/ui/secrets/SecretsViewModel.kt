package com.epn.tallerMoviles.ui.secrets
import android.app.Application
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

// Extensión para DataStore (declarar a nivel de archivo, fuera de la clase)
val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "taller_secrets")

enum class StorageMechanism { SHARED_PREFERENCES, DATA_STORE, ENCRYPTED_SHARED_PREFERENCES }

class SecretsViewModel(application: Application) : AndroidViewModel(application) {

    private val context = application.applicationContext

    private val _result = MutableStateFlow<String?>(null)
    val result: StateFlow<String?> = _result

    // ── EncryptedSharedPreferences (se inicializa lazy para rendimiento) ──
    private val masterKey by lazy {
        MasterKey.Builder(context)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()
    }

    private val encryptedPrefs by lazy {
        EncryptedSharedPreferences.create(
            context,
            "encrypted_secrets",
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    }

    fun saveSecret(key: String, value: String, mechanism: StorageMechanism) {
        viewModelScope.launch {
            when (mechanism) {
                StorageMechanism.SHARED_PREFERENCES -> {
                    val prefs = context.getSharedPreferences("plain_prefs", Context.MODE_PRIVATE)
                    prefs.edit().putString(key, value).apply()
                    _result.value = "✅ Guardado en SharedPreferences"
                }
                StorageMechanism.DATA_STORE -> {
                    val dsKey = stringPreferencesKey(key)
                    context.dataStore.edit { prefs -> prefs[dsKey] = value }
                    _result.value = "✅ Guardado en DataStore"
                }
                StorageMechanism.ENCRYPTED_SHARED_PREFERENCES -> {
                    encryptedPrefs.edit().putString(key, value).apply()
                    _result.value = "✅ Guardado en EncryptedSharedPreferences"
                }
            }
        }
    }

    fun getSecret(key: String, mechanism: StorageMechanism) {
        viewModelScope.launch {
            val foundValue = when (mechanism) {
                StorageMechanism.SHARED_PREFERENCES -> {
                    val prefs = context.getSharedPreferences("plain_prefs", Context.MODE_PRIVATE)
                    prefs.getString(key, null)
                }
                StorageMechanism.DATA_STORE -> {
                    val dsKey = stringPreferencesKey(key)
                    context.dataStore.data.first()[dsKey]
                }
                StorageMechanism.ENCRYPTED_SHARED_PREFERENCES -> {
                    encryptedPrefs.getString(key, null)
                }
            }
            _result.value = if (foundValue != null) {
                "🔍 Encontrado: $foundValue"
            } else {
                "⚠️ No encontrado para la clave: $key"
            }
        }
    }
}