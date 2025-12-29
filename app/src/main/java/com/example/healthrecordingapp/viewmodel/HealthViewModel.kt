package com.example.healthrecordingapp.viewmodel

import androidx.lifecycle.asLiveData
import com.example.healthrecordingapp.data.HealthEntry
import com.example.healthrecordingapp.data.HealthRepository
import kotlinx.coroutines.launch
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers

class HealthViewModel(private val repo: HealthRepository): ViewModel() {
    val healthEntries = repo.allEntries.asLiveData()

    fun addEntry(
        date: Long,
        weight: Float?,
        heartRate: Int?,
        systolic: Int?,
        diastolic: Int?,
        sleepHours: Float?,
        notes: String?
    ){
        viewModelScope.launch {
            val entry= HealthEntry(
                date = date,
                weight = weight,
                heartRate = heartRate,
                systolic = systolic,
                diastolic = diastolic,
                sleepHours = sleepHours,
                notes = notes
            )
            repo.insertEntry(entry)
        }
    }

    fun updateEntry(entry: HealthEntry){
        viewModelScope.launch {
            repo.updateEntry(entry)
        }
    }

    fun deleteEntry(entry: HealthEntry){
        viewModelScope.launch(Dispatchers.IO) {
            repo.deleteEntry(entry)
        }
    }
}