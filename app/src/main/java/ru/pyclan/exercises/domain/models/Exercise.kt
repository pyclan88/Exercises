package ru.pyclan.exercises.domain.models

import java.time.LocalDateTime

data class Exercise(
    val mode: ExerciseMode,
    val startTime: LocalDateTime,
    val isFavorite: Boolean
)
