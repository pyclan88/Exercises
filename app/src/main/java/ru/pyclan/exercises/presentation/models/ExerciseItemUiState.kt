package ru.pyclan.exercises.presentation.models

import androidx.annotation.DrawableRes

data class ExerciseItemUiState(
    val id: Long,
    val title: String,
    val sets: Int,
    val repetitions: Int,
    val completedSets: Int,
    @param:DrawableRes val thumbnailRes: Int,
)
