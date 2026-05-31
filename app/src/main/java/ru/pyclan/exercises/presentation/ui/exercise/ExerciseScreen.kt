package ru.pyclan.exercises.presentation.ui.exercise

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import ru.pyclan.exercises.domain.models.ExerciseMode
import ru.pyclan.exercises.presentation.ui.theme.StrengthGradientEnd
import ru.pyclan.exercises.presentation.ui.theme.StrengthGradientStart
import ru.pyclan.exercises.presentation.ui.theme.toUiStyle

@Composable
fun ExerciseScreen(modifier: Modifier = Modifier) {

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
            )
    ) {

        Header(
            exerciseMode = ExerciseMode.STRENGTH.toUiStyle(),
            dateAndTime = "12 марта, 09:30"
        )
    }
}