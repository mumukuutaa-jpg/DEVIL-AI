package com.devilai.app.config

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.serialization.Serializable

/**
 * Central validated configuration (spec §03). Every value is editable and owner-controlled.
 * Defaults here are initial values only; never treated as permanent facts.
 */
@Serializable
data class DevilConfig(
    val ownerTimezone: String = "Asia/Kolkata",
    val workStart: String = "15:00",
    val personalTime: String = "13:00-15:00",
    val workPreparationTime: String = "14:50",
    val focusReviewTime: String = "15:10",
    val uploadCadenceDays: Int = 3,
    val additionalSpendingLimitInr: Int = 0,
    val autonomyMode: AutonomyMode = AutonomyMode.OBSERVER,
    val disciplineMode: DisciplineMode = DisciplineMode.DISABLED,
    val resourceProfile: ResourceProfile = ResourceProfile.BALANCED,
    val executionProfile: ExecutionProfile = ExecutionProfile.INTERACTIVE,
    val shutdownAfterOvernight: Boolean = false,
)

enum class AutonomyMode { OBSERVER, BALANCED, AUTONOMOUS }
enum class DisciplineMode { DISABLED, GENTLE, CONTEXTUAL, AUTHORIZED_ENFORCEMENT }
enum class ResourceProfile { ECO, BALANCED, PERFORMANCE, GAMING, RECORDING, HEAVY_AI }
enum class ExecutionProfile { INTERACTIVE, OVERNIGHT }

/** Single owner of runtime configuration. UI edits flow back through [update]. */
class ConfigStore {
    private val _config = MutableStateFlow(DevilConfig())
    val config = _config.asStateFlow()

    fun update(transform: (DevilConfig) -> DevilConfig) {
        _config.value = transform(_config.value)
    }
}
