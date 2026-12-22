package com.devilai.app.ui.screens

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(viewModel: HomeViewModel, onBack: () -> Unit) {
    val config by viewModel.config.collectAsState()

    Column(Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("Settings") },
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                }
            }
        )
        Column(
            Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Label("Owner Schedule")
            RowField("Timezone", config.ownerTimezone)
            RowField("Work Start", config.workStart)
            RowField("Personal Time", config.personalTime)
            RowField("Work Prep", config.workPreparationTime)
            RowField("Focus Review", config.focusReviewTime)
            RowField("Upload Cadence", "${config.uploadCadenceDays} days")
            Spacer(Modifier.height(16.dp))

            Label("System Modes")
            CycleRow("Autonomy Mode", config.autonomyMode.name) { viewModel.updateConfig { it.copy(autonomyMode = com.devilai.app.config.AutonomyMode.entries[(it.autonomyMode.ordinal + 1) % com.devilai.app.config.AutonomyMode.entries.size]) } }
            CycleRow("Resource Profile", config.resourceProfile.name) { viewModel.updateConfig { it.copy(resourceProfile = com.devilai.app.config.ResourceProfile.entries[(it.resourceProfile.ordinal + 1) % com.devilai.app.config.ResourceProfile.entries.size]) } }
            CycleRow("Discipline Mode", config.disciplineMode.name) { viewModel.updateConfig { it.copy(disciplineMode = com.devilai.app.config.DisciplineMode.entries[(it.disciplineMode.ordinal + 1) % com.devilai.app.config.DisciplineMode.entries.size]) } }
            CycleRow("Execution Profile", config.executionProfile.name) { viewModel.updateConfig { it.copy(executionProfile = com.devilai.app.config.ExecutionProfile.entries[(it.executionProfile.ordinal + 1) % com.devilai.app.config.ExecutionProfile.entries.size]) } }
            Spacer(Modifier.height(16.dp))

            Label("Spending")
            RowField("Additional Limit (INR)", config.additionalSpendingLimitInr.toString())
        }
    }
}

@Composable private fun Label(t: String) {
    Text(t, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
    Spacer(Modifier.height(4.dp))
}

@Composable private fun RowField(label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(label, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
        Text(value, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable private fun CycleRow(label: String, value: String, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().clickable(onClick = onClick).padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
        Text(value, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
    }
}
