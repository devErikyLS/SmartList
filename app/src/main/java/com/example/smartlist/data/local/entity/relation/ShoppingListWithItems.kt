package com.example.smartlist.data.local.entity.relation

import androidx.room.Embedded
import androidx.room.Relation
import com.example.smartlist.data.local.entity.ShoppingItemEntity
import com.example.smartlist.data.local.entity.ShoppingListEntity

data class ShoppingListWithItems(
    @Embedded val shoppingList: ShoppingListEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "listId"
    )
    val items: List<ShoppingItemEntity>
)