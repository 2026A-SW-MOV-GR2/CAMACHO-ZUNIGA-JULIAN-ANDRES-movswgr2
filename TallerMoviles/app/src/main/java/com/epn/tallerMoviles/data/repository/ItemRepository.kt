package com.epn.tallerMoviles.data.repository

import com.epn.tallerMoviles.data.local.sql.entity.ItemEntity

interface ItemRepository {
    suspend fun getAllItems(): List<ItemEntity>
    suspend fun insertItem(item: ItemEntity)
    suspend fun deleteItem(item: ItemEntity)
}