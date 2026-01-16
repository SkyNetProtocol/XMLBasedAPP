package com.project.d2.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [ProductsEntity::class], version = 1)
abstract class AppDatabase: RoomDatabase() {

    abstract fun productsDao() : ProductsDao

}