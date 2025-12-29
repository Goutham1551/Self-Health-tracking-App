package com.example.healthrecordingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.healthrecordingapp.data.DatabaseProvider
import com.example.healthrecordingapp.data.HealthRepository
import com.example.healthrecordingapp.ui.navigation.AppNavigation
import com.example.healthrecordingapp.ui.theme.HealthRecordingAppTheme
import com.example.healthrecordingapp.viewmodel.HealthViewModel
import com.example.healthrecordingapp.viewmodel.HealthViewModelFactory

class MainActivity : ComponentActivity() {

    private val viewModel: HealthViewModel by viewModels {
        val database = DatabaseProvider.getDatabase(applicationContext)
        val repo = HealthRepository(database.healthDao())
        HealthViewModelFactory(repo)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            HealthRecordingAppTheme {
                AppNavigation(viewModel)
            }
        }
    }
}
