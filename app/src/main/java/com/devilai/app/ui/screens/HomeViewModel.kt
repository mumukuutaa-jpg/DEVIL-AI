package com.devilai.app.ui.screens

import androidx.lifecycle.ViewModel
import com.devilai.app.config.ConfigStore
import com.devilai.app.config.DevilConfig
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor() : ViewModel() {

    // ConfigStore created directly — no Hilt module classpath needed.
    private val _configStore = ConfigStore()
    val config = _configStore.config

    private val _statusMessage = MutableStateFlow("Systems online. Awaiting your command.")
    val statusMessage = _statusMessage.asStateFlow()

    private val _activeTasks = MutableStateFlow<List<String>>(emptyList())
    val activeTasks = _activeTasks.asStateFlow()

    private val _memoryCount = MutableStateFlow(0)
    val memoryCount = _memoryCount.asStateFlow()

    fun updateConfig(transform: (DevilConfig) -> DevilConfig) {
        _configStore.update(transform)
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
