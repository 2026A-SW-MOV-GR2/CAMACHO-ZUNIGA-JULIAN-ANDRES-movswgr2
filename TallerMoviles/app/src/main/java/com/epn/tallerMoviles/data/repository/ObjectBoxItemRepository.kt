package com.epn.tallerMoviles.data.repository

import android.util.Log
import com.epn.tallerMoviles.data.local.nosql.ObjectBoxManager
import com.epn.tallerMoviles.data.local.nosql.entity.ItemBox
import com.epn.tallerMoviles.data.local.sql.entity.ItemEntity
import io.realm.kotlin.ext.query
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ObjectBoxItemRepository : ItemRepository {

    private val realm = ObjectBoxManager.getRealm()

    override suspend fun getAllItems(): List<ItemEntity> = withContext(Dispatchers.IO) {
        Log.d("NOSQL_DATASOURCE", "[DEBUG] Consultando todos los ítems desde Realm NoSQL")
        realm.query<ItemBox>().find().map { itemBox ->
            ItemEntity(id = itemBox.id.toInt(), nombre = itemBox.nombre, descripcion = itemBox.descripcion)
        }
    }

    override suspend fun insertItem(item: ItemEntity): Unit = withContext(Dispatchers.IO) {
        realm.write {
            val maxId = query<ItemBox>().find().maxOfOrNull { it.id } ?: 0L
            copyToRealm(ItemBox().apply {
                this.id = maxId + 1L
                this.nombre = item.nombre
                this.descripcion = item.descripcion
            })
        }
        Log.i("NOSQL_DATASOURCE", "[INFO] Item guardado exitosamente vía NoSQL (Realm): ${item.nombre}")
    }

    override suspend fun deleteItem(item: ItemEntity): Unit = withContext(Dispatchers.IO) {
        realm.write {
            val itemToDelete = query<ItemBox>("id == $0", item.id.toLong()).first().find()
            itemToDelete?.let { delete(it) }
        }
        Log.i("NOSQL_DATASOURCE", "[INFO] Item eliminado vía NoSQL (Realm) con ID: ${item.id}")
    }
}