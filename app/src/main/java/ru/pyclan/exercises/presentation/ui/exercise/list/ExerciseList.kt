package ru.pyclan.exercises.presentation.ui.exercise.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.pyclan.exercises.presentation.models.ExerciseItemUiState
import ru.pyclan.exercises.presentation.models.ExerciseListUiState

@Composable
fun ExerciseList(
    uiState: ExerciseListUiState,
    onThumbnailClick: (ExerciseItemUiState) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(
            horizontal = 16.dp,
            vertical = 12.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(
            items = uiState.exercises,
            key = { exercise -> exercise.id },
        ) { exercise ->
            ExerciseCard(
                exercise = exercise,
                onThumbnailClick = {
                    onThumbnailClick(exercise)
                },
            )
        }
    }
}