package com.epn.tallerMoviles.data.local.sql.dao
import androidx.room.*
import com.epn.tallerMoviles.data.local.sql.entity.ItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ItemDao {

    // Flow emite automáticamente cuando cambia la tabla
    @Query("SELECT * FROM items ORDER BY id DESC")
    fun getAllItems(): Flow<List<ItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: ItemEntity)

    @Delete
    suspend fun delete(item: ItemEntity)
}