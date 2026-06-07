package com.epn.tallerMoviles.ui.crud

import android.app.Application // Importación corregida de la plataforma nativa
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.epn.tallerMoviles.data.local.sql.entity.ItemEntity
import com.epn.tallerMoviles.data.repository.ItemRepository
import com.epn.tallerMoviles.data.repository.ObjectBoxItemRepository
import com.epn.tallerMoviles.data.repository.RoomItemRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class CrudViewModel(application: Application) : AndroidViewModel(application) {

    private val roomRepo: ItemRepository = RoomItemRepository(application)
    private val objectBoxRepo: ItemRepository = ObjectBoxItemRepository()

    private val _useSql = MutableStateFlow(true)
    val useSql: StateFlow<Boolean> = _useSql

    // Mediante flowOf() y map, creamos un canal reactivo limpio basado en el switch
    @OptIn(ExperimentalCoroutinesApi::class)
    val items: StateFlow<List<ItemEntity>> = _useSql
        .flatMapLatest { usingSql ->
            flow {
                val data = if (usingSql) roomRepo.getAllItems() else objectBoxRepo.getAllItems()
                emit(data)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun setStorageMode(usingSql: Boolean) {
        _useSql.value = usingSql
    }

    fun insertItem(nombre: String, description: String) {
        viewModelScope.launch {
            val currentRepo = if (_useSql.value) roomRepo else objectBoxRepo
            currentRepo.insertItem(ItemEntity(nombre = nombre, descripcion = description))
            // Forzamos la actualización del flujo reactivo para refrescar la UI
            _useSql.value = _useSql.value
        }
    }

    fun deleteItem(item: ItemEntity) {
        viewModelScope.launch {
            val currentRepo = if (_useSql.value) roomRepo else objectBoxRepo
            currentRepo.deleteItem(item)
            // Forzamos la actualización del flujo reactivo para refrescar la UI
            _useSql.value = _useSql.value
        }
    }
}