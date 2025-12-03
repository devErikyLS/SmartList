package com.example.smartlist.data.local.dao

import androidx.room.*
import com.example.smartlist.data.local.entity.ShoppingItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ShoppingItemDao {

    @Query("SELECT * FROM shopping_items WHERE listId = :listId ORDER BY createdAt DESC")
    fun getItemsByListId(listId: Long): Flow<List<ShoppingItemEntity>>

    @Query("SELECT COUNT(*) FROM shopping_items WHERE listId = :listId AND LOWER(name) = LOWER(:name)")
    suspend fun countItemsByName(listId: Long, name: String): Int

    @Query("SELECT * FROM shopping_items WHERE listId = :listId")
    suspend fun getItemsOnceByListId(listId: Long): List<ShoppingItemEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: ShoppingItemEntity): Long // retorna o ID

    @Insert
    suspend fun insertItems(items: List<ShoppingItemEntity>): List<Long> // retorna IDs se quiser usar

    @Update
    suspend fun updateItem(item: ShoppingItemEntity)

    @Delete
    suspend fun deleteItem(item: ShoppingItemEntity)
}