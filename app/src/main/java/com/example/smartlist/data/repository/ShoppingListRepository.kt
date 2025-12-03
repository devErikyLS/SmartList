package com.example.smartlist.data.repository

import com.example.smartlist.data.local.dao.ShoppingListDao
import com.example.smartlist.data.local.entity.ShoppingListEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ShoppingListRepository @Inject constructor(
    private val dao: ShoppingListDao
) {
    fun getAllLists(): Flow<List<ShoppingListEntity>> = dao.getAllLists()

    suspend fun insertList(list: ShoppingListEntity) = dao.insertList(list)

    suspend fun insertListAndReturnId(list: ShoppingListEntity): Long =
        dao.insertAndReturnId(list) // retorna o ID

    suspend fun updateList(list: ShoppingListEntity) = dao.updateList(list)

    suspend fun deleteList(list: ShoppingListEntity) = dao.deleteList(list)

    suspend fun nameExists(name: String): Boolean = dao.countListsByName(name) > 0
}