package ru.pyclan.exercises.presentation.ui.exercise

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import ru.pyclan.exercises.domain.models.ExerciseMode
import ru.pyclan.exercises.presentation.ui.exercise.timer.ExerciseTimer
import ru.pyclan.exercises.presentation.ui.exercise.timer.ExerciseTimerViewModel
import ru.pyclan.exercises.presentation.ui.exercise.timer.TimerControls
import ru.pyclan.exercises.presentation.ui.theme.StrengthGradientEnd
import ru.pyclan.exercises.presentation.ui.theme.StrengthGradientStart
import ru.pyclan.exercises.presentation.ui.theme.toUiStyle

@Composable
fun ExerciseScreen(modifier: Modifier = Modifier) {
    val timerViewModel: ExerciseTimerViewModel = viewModel()

    val timerUiState by timerViewModel.timerState.collectAsStateWithLifecycle()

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

        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center,
        ) {
            ExerciseTimer(
                timerUiState = timerUiState,
            )

            TimerControls(
                status = timerUiState.status,
                onStartOrPauseClick = timerViewModel::startOrPause,
                onResetClick = timerViewModel::reset,
                modifier = Modifier.offset(x = 150.dp)
            )
        }
    }
}