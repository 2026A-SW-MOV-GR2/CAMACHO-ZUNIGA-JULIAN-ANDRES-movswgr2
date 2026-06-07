package com.epn.tallerMoviles

import com.epn.tallerMoviles.data.local.sql.entity.ItemEntity
import com.epn.tallerMoviles.data.repository.ItemRepository

class FakeRepository : ItemRepository {

    // Simula una tabla o caja NoSQL en memoria RAM para pruebas rápidas
    val memoryDb = mutableListOf<ItemEntity>()

    override suspend fun getAllItems(): List<ItemEntity> {
        println("[DEBUG] [TEST] Consultando datos del motor simulado")
        return memoryDb
    }

    override suspend fun insertItem(item: ItemEntity) {
        memoryDb.add(item)
        println("[INFO] [TEST] Guardado en base de datos de prueba: ${item.nombre}")
    }

    override suspend fun deleteItem(item: ItemEntity) {
        memoryDb.removeIf { it.id == item.id }
        println("[INFO] [TEST] Eliminado de la base de datos de prueba ID: ${item.id}")
    }
}