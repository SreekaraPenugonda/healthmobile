package com.example.idp.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [SymptomRecord::class], version = 4, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun symptomDao(): SymptomDao
}