package com.example.healthrecordingapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.healthrecordingapp.data.HealthRepository

class HealthViewModelFactory(private val repo: HealthRepository) : ViewModelProvider.Factory {
    override fun <T: ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HealthViewModel::class.java)) {
            return HealthViewModel(repo) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")

    }
}