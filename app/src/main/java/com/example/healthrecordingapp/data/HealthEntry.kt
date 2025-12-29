package com.example.healthrecordingapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "health_entries")
data class HealthEntry(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,

    val date: Long,

    val weight: Float? = null,
    val heartRate: Int? = null,
    // Blood pressure
    val systolic: Int? = null,
    val diastolic: Int? = null,

    val sleepHours: Float? = null,
    val notes: String? = null
)
