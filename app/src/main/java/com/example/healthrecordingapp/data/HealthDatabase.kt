package com.example.healthrecordingapp.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [HealthEntry::class], version = 1, exportSchema = false)
abstract class HealthDatabase: RoomDatabase() {
    abstract fun healthDao(): HealthDao
}

