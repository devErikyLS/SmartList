package com.example.smartlist.data.di

import android.content.Context
import androidx.room.Room
import com.example.smartlist.data.local.SmartListDatabase
import com.example.smartlist.data.local.dao.ShoppingItemDao
import com.example.smartlist.data.local.dao.ShoppingListDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    // --- Banco de Dados ---
    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): SmartListDatabase {
        return Room.databaseBuilder(
            context,
            SmartListDatabase::class.java,
            "smartlist_db"
        )
            .fallbackToDestructiveMigration() // 👈 ESSA LINHA É ESSENCIAL
            .build()
    }

    // --- DAOs ---
    @Provides
    fun provideShoppingListDao(database: SmartListDatabase): ShoppingListDao =
        database.shoppingListDao()

    @Provides
    fun provideShoppingItemDao(database: SmartListDatabase): ShoppingItemDao =
        database.shoppingItemDao()
}

