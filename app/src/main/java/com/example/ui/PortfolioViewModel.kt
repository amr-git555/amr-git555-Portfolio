package com.example.ui

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import com.example.data.PortfolioRepository
import com.example.model.AluOperation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

@Immutable
data class AluLabState(
    val inputA: Int = 6,
    val inputB: Int = 3,
    val operation: AluOperation = AluOperation.ADD,
) {
    private val rawResult: Int
        get() = when (operation) {
            AluOperation.ADD -> inputA + inputB
            AluOperation.SUB -> inputA - inputB
            AluOperation.AND -> inputA and inputB
            AluOperation.OR -> inputA or inputB
            AluOperation.XOR -> inputA xor inputB
            AluOperation.NOT_A -> inputA.inv() and 0xF
            AluOperation.SHL_A -> (inputA shl 1)
            AluOperation.CMP -> if (inputA > inputB) 1 else 0
        }

    val result4Bit: Int
        get() = rawResult and 0xF

    val carryFlag: Boolean
        get() = when (operation) {
            AluOperation.ADD -> rawResult > 0xF
            AluOperation.SUB -> inputA < inputB
            AluOperation.SHL_A -> (inputA and 0x8) != 0
            else -> false
        }

    val zeroFlag: Boolean
        get() = result4Bit == 0
}

@Immutable
data class SmartDustbinLabState(
    val humanDistanceCm: Float = 28f,
    val obstacleAhead: Boolean = false,
    val driveEnabled: Boolean = true,
) {
    val lidOpen: Boolean
        get() = humanDistanceCm <= 35f

    val servoAngleDeg: Int
        get() = if (lidOpen) 90 else 0

    val motorMode: String
        get() = when {
            !driveEnabled -> "STANDBY (H-Bridge Idle)"
            lidOpen -> "HOLDING (Lid Open for Waste)"
            obstacleAhead -> "AVOIDANCE TURN (Right Wheel Reverse)"
            else -> "CRUISE FORWARD (Dual DC Active)"
        }

    val l298nPins: String
        get() = when {
            !driveEnabled || lidOpen -> "IN1=0 IN2=0 | IN3=0 IN4=0"
            obstacleAhead -> "IN1=1 IN2=0 | IN3=0 IN4=1"
            else -> "IN1=1 IN2=0 | IN3=1 IN4=0"
        }
}

@Immutable
data class PortfolioUiState(
    val isDarkTheme: Boolean = true,
    val selectedSkillCategoryId: String = "all",
    val selectedCertFilter: String = "All",
    val activeLabId: String = "alu_4bit",
    val openLabSheetProjectId: String? = null,
    val aluLab: AluLabState = AluLabState(),
    val dustbinLab: SmartDustbinLabState = SmartDustbinLabState(),
)

class PortfolioViewModel : ViewModel() {

    val profile = PortfolioRepository.profile
    val skillCategories = PortfolioRepository.skillCategories
    val experiences = PortfolioRepository.experiences
    val projects = PortfolioRepository.projects
    val education = PortfolioRepository.education
    val achievements = PortfolioRepository.achievements
    val leadership = PortfolioRepository.leadership
    val certifications = PortfolioRepository.certifications

    private val _uiState = MutableStateFlow(PortfolioUiState())
    val uiState: StateFlow<PortfolioUiState> = _uiState.asStateFlow()

    fun toggleTheme() {
        _uiState.update { it.copy(isDarkTheme = !it.isDarkTheme) }
    }

    fun selectSkillCategory(categoryId: String) {
        _uiState.update { it.copy(selectedSkillCategoryId = categoryId) }
    }

    fun selectCertFilter(filter: String) {
        _uiState.update { it.copy(selectedCertFilter = filter) }
    }

    fun selectActiveLab(projectId: String) {
        _uiState.update { it.copy(activeLabId = projectId) }
    }

    fun openLabSheet(projectId: String) {
        _uiState.update { it.copy(openLabSheetProjectId = projectId, activeLabId = projectId) }
    }

    fun closeLabSheet() {
        _uiState.update { it.copy(openLabSheetProjectId = null) }
    }

    fun toggleAluBitA(bitIndex: Int) {
        _uiState.update { state ->
            val updated = state.aluLab.inputA xor (1 shl bitIndex)
            state.copy(aluLab = state.aluLab.copy(inputA = updated and 0xF))
        }
    }

    fun toggleAluBitB(bitIndex: Int) {
        _uiState.update { state ->
            val updated = state.aluLab.inputB xor (1 shl bitIndex)
            state.copy(aluLab = state.aluLab.copy(inputB = updated and 0xF))
        }
    }

    fun selectAluOperation(operation: AluOperation) {
        _uiState.update { state ->
            state.copy(aluLab = state.aluLab.copy(operation = operation))
        }
    }

    fun updateHumanDistance(distanceCm: Float) {
        _uiState.update { state ->
            state.copy(dustbinLab = state.dustbinLab.copy(humanDistanceCm = distanceCm))
        }
    }

    fun toggleObstacleAhead() {
        _uiState.update { state ->
            state.copy(dustbinLab = state.dustbinLab.copy(obstacleAhead = !state.dustbinLab.obstacleAhead))
        }
    }

    fun toggleDriveEnabled() {
        _uiState.update { state ->
            state.copy(dustbinLab = state.dustbinLab.copy(driveEnabled = !state.dustbinLab.driveEnabled))
        }
    }
}
