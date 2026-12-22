package com.devilai.app.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.devilai.app.config.AutonomyMode
import com.devilai.app.config.DisciplineMode
import com.devilai.app.config.ResourceProfile
import com.devilai.app.config.ExecutionProfile

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(viewModel: HomeViewModel, onBack: () -> Unit) {
    val cfg by viewModel.config.collectAsState()
    var modeExpanded by remember { mutableStateOf(false) }
    var resExpanded by remember { mutableStateOf(false) }
    var disExpanded by remember { mutableStateOf(false) }
    var execExpanded by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("Settings") },
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                }
            }
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            SectionTitle("Owner Schedule")
            DetailRow("Timezone", cfg.ownerTimezone)
            DetailRow("Work Start", cfg.workStart)
            DetailRow("Personal Time", cfg.personalTime)
            DetailRow("Work Prep", cfg.workPreparationTime)
            DetailRow("Focus Review", cfg.focusReviewTime)
            DetailRow("Upload Cadence", "${cfg.uploadCadenceDays} days")

            Spacer(Modifier.height(20.dp))
            SectionTitle("System Modes")

            Dropdown("Autonomy Mode", cfg.autonomyMode.name, modeExpanded,
                { modeExpanded = it }
            ) {
                AutonomyMode.entries.forEach {
                    DropdownMenuItem(it.name, { viewModel.updateConfig { c -> c.copy(autonomyMode = it) }; modeExpanded = false })
                }
            }

            Dropdown("Resource Profile", cfg.resourceProfile.name, resExpanded,
                { resExpanded = it }
            ) {
                ResourceProfile.entries.forEach {
                    DropdownMenuItem(it.name, { viewModel.updateConfig { c -> c.copy(resourceProfile = it) }; resExpanded = false })
                }
            }

            Dropdown("Discipline Mode", cfg.disciplineMode.name, disExpanded,
                { disExpanded = it }
            ) {
                DisciplineMode.entries.forEach {
                    DropdownMenuItem(it.name, { viewModel.updateConfig { c -> c.copy(disciplineMode = it) }; disExpanded = false })
                }
            }

            Dropdown("Execution Profile", cfg.executionProfile.name, execExpanded,
                { execExpanded = it }
            ) {
                ExecutionProfile.entries.forEach {
                    DropdownMenuItem(it.name, { viewModel.updateConfig { c -> c.copy(executionProfile = it) }; execExpanded = false })
                }
            }

            Spacer(Modifier.height(20.dp))
            SectionTitle("Spending")
            DetailRow("Additional Limit (INR)", cfg.additionalSpendingLimitInr.toString())
        }
    }
}

@Composable private fun SectionTitle(t: String) {
    Text(t, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
    Spacer(Modifier.height(6.dp))
}

@Composable private fun DetailRow(label: String, value: String) {
    Text("$label: $value", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable private fun Dropdown(
    label: String, value: String, expanded: Boolean,
    onExpandChange: (Boolean) -> Unit,
    content: @Composable ExposedDropdownMenuBoxScope.() -> Unit
) {
    ExposedDropdownMenuBox(expanded = expanded, onExpandChange = onExpandChange) {
        OutlinedTextField(
            value = value, onValueChange = {}, readOnly = true,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
            modifier = Modifier.fillMaxWidth().menuAnchor()
        )
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { onExpandChange(false) }, content = content)
    }
    Spacer(Modifier.height(8.dp))
}
