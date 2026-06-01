package ru.pyclan.exercises.presentation.ui.exercise

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import ru.pyclan.exercises.R
import ru.pyclan.exercises.domain.models.ExerciseMode
import ru.pyclan.exercises.presentation.models.ExerciseItemUiState
import ru.pyclan.exercises.presentation.models.ExerciseListUiState
import ru.pyclan.exercises.presentation.ui.exercise.list.ExerciseList
import ru.pyclan.exercises.presentation.ui.exercise.list.ExercisePreview
import ru.pyclan.exercises.presentation.ui.exercise.timer.ExerciseTimer
import ru.pyclan.exercises.presentation.ui.exercise.timer.ExerciseTimerViewModel
import ru.pyclan.exercises.presentation.ui.exercise.timer.TimerControls
import ru.pyclan.exercises.presentation.ui.theme.toUiStyle

@Composable
fun ExerciseScreen(modifier: Modifier = Modifier) {
    val timerViewModel: ExerciseTimerViewModel = viewModel()
    val timerUiState by timerViewModel.timerState.collectAsStateWithLifecycle()

    val modeUiStyle = ExerciseMode.STRENGTH.toUiStyle()

    var selectedExercise by remember { mutableStateOf<ExerciseItemUiState?>(null) }

    val gradientStart by animateColorAsState(
        targetValue = modeUiStyle.gradientStart,
        animationSpec = tween(durationMillis = 600),
        label = "gradientStart",
    )

    val gradientEnd by animateColorAsState(
        targetValue = modeUiStyle.gradientEnd,
        animationSpec = tween(durationMillis = 600),
        label = "gradientEnd",
    )

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            gradientStart,
                            gradientEnd
                        )
                    )
                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Header(
                exerciseMode = modeUiStyle,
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

            HorizontalDivider(
                modifier = Modifier.padding(
                    horizontal = 16.dp,
                    vertical = 12.dp,
                ),
                color = Color.White.copy(alpha = 0.25f),
            )

            ExerciseList(
                uiState = ExerciseListUiState(
                    exercises = listOf(
                        ExerciseItemUiState(
                            id = 1L,
                            title = "Отжимания",
                            sets = 3,
                            repetitions = 10,
                            completedSets = 1,
                            thumbnailRes = R.drawable.exercise_push_ups,
                        ),
                        ExerciseItemUiState(
                            id = 2L,
                            title = "Приседания",
                            sets = 4,
                            repetitions = 12,
                            completedSets = 2,
                            thumbnailRes = R.drawable.exercise_squats,
                        ),
                    ),
                ),
                onThumbnailClick = { exercise ->
                    selectedExercise = exercise
                },
                modifier = Modifier.weight(1f),
            )
        }

        selectedExercise?.let { exercise ->
            ExercisePreview(
                exercise = exercise,
                onDismiss = {
                    selectedExercise = null
                },
            )
        }
    }
}