package com.example.smartlist.data.local.dao

import androidx.room.*
import com.example.smartlist.data.local.entity.ShoppingListEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface ShoppingListDao {

    @Query("SELECT * FROM shopping_lists ORDER BY createdAt DESC")
    fun getAllLists(): Flow<List<ShoppingListEntity>>

    @Query("SELECT COUNT(*) FROM shopping_lists WHERE name = :name")
    suspend fun countListsByName(name: String): Int

    @Insert
    suspend fun insertAndReturnId(list: ShoppingListEntity): Long // retorna o ID

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertList(list: ShoppingListEntity)

    @Update
    suspend fun updateList(list: ShoppingListEntity)

    @Delete
    suspend fun deleteList(list: ShoppingListEntity)
}