package com.example.healthrecordingapp.ui.screens


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Notes
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MonitorWeight
import androidx.compose.material.icons.filled.Snooze
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.healthrecordingapp.data.HealthEntry
import com.example.healthrecordingapp.viewmodel.HealthViewModel
import java.text.SimpleDateFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HealthListScreen(
    viewModel: HealthViewModel,
    onAddClick: () -> Unit,
    onItemClicked: (Long) -> Unit
) {
    val entries = viewModel.healthEntries.observeAsState(emptyList())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Health Journal") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Icon(Icons.Filled.Add, contentDescription = "Add new health entry")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(entries.value, key = { it.id }) { entry ->
                // Pass the ViewModel down to the list item
                HealthListItem(
                    viewModel = viewModel,
                    entry = entry,
                    onClick = { onItemClicked(entry.id) }
                )
            }
        }
    }
}

@Composable
fun HealthListItem(
    // Accept the viewModel as a parameter
    viewModel: HealthViewModel,
    entry: HealthEntry,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // --- Header: Date and Delete Button ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = SimpleDateFormat("EEEE, MMM d, yyyy", Locale.getDefault()).format(entry.date),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    // Give the text less space so the button fits
                    modifier = Modifier.weight(1f, fill = false)
                )
                // --- DELETE BUTTON ---
                IconButton(onClick = { viewModel.deleteEntry(entry) }) {
                    Icon(
                        imageVector = Icons.Default.DeleteOutline,
                        contentDescription = "Delete Entry",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }

            HorizontalDivider()

            // --- Body: Health Stats in a Grid-like structure ---
            // (This part remains the same)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                entry.weight?.let {
                    HealthStat(icon = Icons.Default.MonitorWeight, label = "Weight", value = "$it kg")
                }
                entry.heartRate?.let {
                    HealthStat(icon = Icons.Default.Favorite, label = "Heart Rate", value = "$it bpm")
                }
                if (entry.systolic != null && entry.diastolic != null) {
                    HealthStat(
                        icon = Icons.Default.Thermostat,
                        label = "Blood Pressure",
                        value = "${entry.systolic}/${entry.diastolic}"
                    )
                }
                entry.sleepHours?.let {
                    HealthStat(icon = Icons.Default.Snooze, label = "Sleep", value = "$it hrs")
                }
            }

            // --- Footer: Notes ---
            // (This part remains the same)
            entry.notes?.takeIf { it.isNotBlank() }?.let {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Notes,
                        contentDescription = "Notes",
                        tint = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}


@Composable
fun HealthStat(
    icon: ImageVector,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(32.dp)
        )
        Spacer(Modifier.height(4.dp))
        Text(text = value, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
        Text(text = label, style = MaterialTheme.typography.bodySmall)
    }
}
