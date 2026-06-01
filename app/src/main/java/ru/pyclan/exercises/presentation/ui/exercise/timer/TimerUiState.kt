package ru.pyclan.exercises.presentation.ui.exercise.timer

data class TimerUiState(
    val totalMillis: Long,
    val remainingMillis: Long,
    val status: TimerStatus,
)
