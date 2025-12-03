package com.example.smartlist.data.repository

import com.example.smartlist.data.local.dao.ShoppingItemDao
import com.example.smartlist.data.local.entity.ShoppingItemEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ShoppingItemRepository @Inject constructor(
    private val dao: ShoppingItemDao
) {

    fun getItemsByListId(listId: Long): Flow<List<ShoppingItemEntity>> =
        dao.getItemsByListId(listId)

    suspend fun getItemsOnceByListId(listId: Long): List<ShoppingItemEntity> =
        dao.getItemsOnceByListId(listId)

    suspend fun insertItem(item: ShoppingItemEntity): Long = dao.insertItem(item) // ✅ retorna Long

    suspend fun insertItems(items: List<ShoppingItemEntity>): List<Long> = dao.insertItems(items)

    suspend fun updateItem(item: ShoppingItemEntity) = dao.updateItem(item)

    suspend fun deleteItem(item: ShoppingItemEntity) = dao.deleteItem(item)

    suspend fun nameExistsInList(listId: Long, name: String): Boolean =
        dao.countItemsByName(listId, name) > 0
}
