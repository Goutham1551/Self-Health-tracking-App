package com.example.healthrecordingapp.data

import kotlinx.coroutines.flow.Flow

class HealthRepository(private val dao: HealthDao) {
    val allEntries: Flow<List<HealthEntry>> = dao.getAllEntries()

    suspend fun insertEntry(entry: HealthEntry) {
        dao.insertEntry(entry)
    }
    suspend fun updateEntry(entry: HealthEntry){
        dao.updateEntry(entry)
    }
    suspend fun deleteEntry(entry: HealthEntry){
        dao.deleteEntry(entry)
    }

}