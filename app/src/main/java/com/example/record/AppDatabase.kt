package com.example.record

import androidx.room.AutoMigration
import androidx.room.Database
import androidx.room.RoomDatabase


@Database(entities = [Order::class],exportSchema=false,version = 5)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): OrderDao
}