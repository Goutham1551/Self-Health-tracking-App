package com.example.healthrecordingapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Notes
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.healthrecordingapp.data.HealthEntry
import com.example.healthrecordingapp.viewmodel.HealthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditHealthScreen(
    viewModel: HealthViewModel,
    entry: HealthEntry? = null,
    onSave: () -> Unit,
    onNavigateBack: () -> Unit // Add a callback for back navigation
) {
    // State for each text field
    var weight by remember { mutableStateOf(entry?.weight?.toString() ?: "") }
    var heartRate by remember { mutableStateOf(entry?.heartRate?.toString() ?: "") }
    var systolic by remember { mutableStateOf(entry?.systolic?.toString() ?: "") }
    var diastolic by remember { mutableStateOf(entry?.diastolic?.toString() ?: "") }
    var sleepHours by remember { mutableStateOf(entry?.sleepHours?.toString() ?: "") }
    var notes by remember { mutableStateOf(entry?.notes ?: "") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = if (entry == null) "Add Health Entry" else "Edit Health Entry") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()), // Makes the column scrollable
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // --- General Stats ---
            HealthTextField(
                value = weight,
                onValueChange = { weight = it },
                label = "Weight (kg)",
                icon = Icons.Default.MonitorWeight
            )

            HealthTextField(
                value = heartRate,
                onValueChange = { heartRate = it },
                label = "Heart Rate (bpm)",
                icon = Icons.Default.Favorite
            )

            // --- Blood Pressure Group ---
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Thermostat,
                    contentDescription = "Blood Pressure",
                    modifier = Modifier.size(32.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                HealthTextField(
                    value = systolic,
                    onValueChange = { systolic = it },
                    label = "Systolic",
                    modifier = Modifier.weight(1f)
                )
                Text("/", style = MaterialTheme.typography.headlineMedium)
                HealthTextField(
                    value = diastolic,
                    onValueChange = { diastolic = it },
                    label = "Diastolic",
                    modifier = Modifier.weight(1f)
                )
            }

            HealthTextField(
                value = sleepHours,
                onValueChange = { sleepHours = it },
                label = "Sleep Hours",
                icon = Icons.Default.Snooze
            )

            // --- Notes Field ---
            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                label = { Text("Notes") },
                leadingIcon = { Icon(Icons.AutoMirrored.Filled.Notes, contentDescription = "Notes") },
                modifier = Modifier.fillMaxWidth().height(120.dp),
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Done // A "done" checkmark on the keyboard
                )
            )

            Spacer(modifier = Modifier.weight(1f)) // Pushes the button to the bottom

            // --- Save Button ---
            Button(
                onClick = {
                    val now = System.currentTimeMillis()
                    if (entry == null) {
                        // Correctly call addEntry with destructured arguments
                        viewModel.addEntry(
                            date = now,
                            weight = weight.toFloatOrNull(),
                            heartRate = heartRate.toIntOrNull(),
                            systolic = systolic.toIntOrNull(),
                            diastolic = diastolic.toIntOrNull(),
                            sleepHours = sleepHours.toFloatOrNull(),
                            notes = notes.takeIf { it.isNotBlank() }
                        )
                    } else {
                        // The update logic is likely correct, as it uses the existing entry's ID
                        val updatedEntry = entry.copy(
                            weight = weight.toFloatOrNull(),
                            heartRate = heartRate.toIntOrNull(),
                            systolic = systolic.toIntOrNull(),
                            diastolic = diastolic.toIntOrNull(),
                            sleepHours = sleepHours.toFloatOrNull(),
                            notes = notes.takeIf { it.isNotBlank() }
                        )
                        viewModel.updateEntry(updatedEntry)
                    }
                    onSave()
                },
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text("Save Entry", style = MaterialTheme.typography.titleMedium)
            }

        }
    }
}

// A reusable TextField for health stats to reduce code duplication
@Composable
fun HealthTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    icon: androidx.compose.ui.graphics.vector.ImageVector? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = icon?.let { { Icon(it, contentDescription = label) } },
        singleLine = true,
        keyboardOptions = KeyboardOptions.Default.copy(
            keyboardType = KeyboardType.Number,
            imeAction = ImeAction.Next // A "next" arrow on the keyboard
        ),
        modifier = modifier.fillMaxWidth()
    )
}
