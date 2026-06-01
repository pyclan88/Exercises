package ru.pyclan.exercises.presentation.ui.exercise

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import ru.pyclan.exercises.domain.models.ExerciseMode
import ru.pyclan.exercises.presentation.ui.exercise.timer.ExerciseTimer
import ru.pyclan.exercises.presentation.ui.exercise.timer.ExerciseTimerViewModel
import ru.pyclan.exercises.presentation.ui.theme.StrengthGradientEnd
import ru.pyclan.exercises.presentation.ui.theme.StrengthGradientStart
import ru.pyclan.exercises.presentation.ui.theme.toUiStyle

@Composable
fun ExerciseScreen(modifier: Modifier = Modifier) {
    val timerViewModel = remember { ExerciseTimerViewModel() }

    val timerUiState by timerViewModel.timerState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        StrengthGradientStart,
                        StrengthGradientEnd
                    )
                )
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Header(
            exerciseMode = ExerciseMode.STRENGTH.toUiStyle(),
            dateAndTime = "12 марта, 09:30"
        )
        ExerciseTimer(
            timerUiState = timerUiState
        )
    }
}