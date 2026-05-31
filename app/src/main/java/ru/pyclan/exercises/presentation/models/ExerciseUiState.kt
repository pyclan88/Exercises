package ru.pyclan.exercises.presentation.models

import ru.pyclan.exercises.presentation.ui.theme.ExerciseModeUiStyle

data class ExerciseUiState(
    val modeUiStyle: ExerciseModeUiStyle,
    val formattedStartTime: String,
    val isFavorite: Boolean,
)
