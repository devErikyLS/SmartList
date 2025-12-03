package com.example.smartlist.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.smartlist.data.local.dao.ShoppingItemDao
import com.example.smartlist.data.local.dao.ShoppingListDao
import com.example.smartlist.data.local.entity.ShoppingItemEntity
import com.example.smartlist.data.local.entity.ShoppingListEntity

@Database(
    entities = [ShoppingListEntity::class, ShoppingItemEntity::class],
    version = 2,
    exportSchema = false
)
abstract class SmartListDatabase : RoomDatabase() {
    abstract fun shoppingListDao(): ShoppingListDao
    abstract fun shoppingItemDao(): ShoppingItemDao
}

