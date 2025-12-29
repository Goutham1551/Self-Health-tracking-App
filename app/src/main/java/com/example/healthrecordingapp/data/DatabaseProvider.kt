package com.example.healthrecordingapp.data

import android.content.Context
import androidx.room.Room

object DatabaseProvider {
    @Volatile
    private var INSTANCE: HealthDatabase? = null

    fun getDatabase(context: Context): HealthDatabase {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                HealthDatabase::class.java,
                "health_db"
            ).build()
            INSTANCE = instance
            instance
        }
    }
}