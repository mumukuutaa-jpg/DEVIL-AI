package com.devilai.app.ui.screens

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModel
import com.devilai.app.config.ConfigStore
import com.devilai.app.config.DevilConfig
import com.devilai.app.config.DisciplineMode
import com.devilai.app.config.ResourceProfile
import com.devilai.app.config.AutonomyMode
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewModel @Inject constructor(
    val configStore: ConfigStore,
) : ViewModel() {

    val config = configStore.config

    private val _statusMessage = MutableStateFlow("Systems online. Awaiting your command.")
    val statusMessage = _statusMessage.asStateFlow()

    private val _activeTasks = MutableStateFlow<List<String>>(emptyList())
    val activeTasks = _activeTasks.asStateFlow()

    private val _memoryCount = MutableStateFlow(0)
    val memoryCount = _memoryCount.asStateFlow()

    fun updateConfig(transform: (DevilConfig) -> DevilConfig) {
        configStore.update(transform)
    }

    fun setStatus(msg: String) {
        _statusMessage.value = msg
    }

    fun addTask(task: String) {
        _activeTasks.value = _activeTasks.value + task
    }

    fun removeTask(task: String) {
        _activeTasks.value = _activeTasks.value.filter { it != task }
    }

    fun clearTasks() {
        _activeTasks.value = emptyList()
    }
}
