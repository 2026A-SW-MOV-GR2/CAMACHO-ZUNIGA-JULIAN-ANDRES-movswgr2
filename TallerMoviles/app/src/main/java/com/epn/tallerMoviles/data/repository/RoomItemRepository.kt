package com.epn.tallerMoviles.data.repository

import android.content.Context
import android.util.Log
import com.epn.tallerMoviles.data.local.sql.AppDatabase
import com.epn.tallerMoviles.data.local.sql.entity.ItemEntity
import kotlinx.coroutines.flow.first

class RoomItemRepository(context: Context) : ItemRepository {

    private val db = AppDatabase.getInstance(context)
    private val dao = db.itemDao()

    override suspend fun getAllItems(): List<ItemEntity> {
        Log.d("SQL_DATASOURCE", "[DEBUG] Consultando todos los ítems desde Room")
        return dao.getAllItems().first()
    }

    override suspend fun insertItem(item: ItemEntity) {
        dao.insert(item)
        Log.i("SQL_DATASOURCE", "[INFO] Item guardado exitosamente vía SQL: ${item.nombre}")
    }

    override suspend fun deleteItem(item: ItemEntity) {
        dao.delete(item)
        Log.i("SQL_DATASOURCE", "[INFO] Item eliminado vía SQL con ID: ${item.id}")
    }
}