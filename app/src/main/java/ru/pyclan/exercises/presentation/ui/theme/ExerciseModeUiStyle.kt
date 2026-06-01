package ru.pyclan.exercises.presentation.ui.theme

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import ru.pyclan.exercises.R
import ru.pyclan.exercises.domain.models.ExerciseMode

data class ExerciseModeUiStyle(
    @param:StringRes val titleRes: Int,
    @param:DrawableRes val iconRes: Int,
    @param:StringRes val iconDescription: Int,
    val gradientStart: Color,
    val gradientEnd: Color,
)

@Composable
fun ExerciseMode.toUiStyle(): ExerciseModeUiStyle =
    when (this) {
        ExerciseMode.STRENGTH -> ExerciseModeUiStyle(
            titleRes = R.string.strength,
            iconRes = R.drawable.ic_strength,
            iconDescription = R.string.strength_ic_desc,
            gradientStart = StrengthGradientStart,
            gradientEnd = StrengthGradientEnd,
        )

        ExerciseMode.CARDIO -> ExerciseModeUiStyle(
            titleRes = R.string.cardio,
            iconRes = R.drawable.ic_cardio,
            iconDescription = R.string.cardio_ic_desc,
            gradientStart = CardioGradientStart,
            gradientEnd = CardioGradientEnd,
        )

        ExerciseMode.YOGA -> ExerciseModeUiStyle(
            titleRes = R.string.yoga,
            iconRes = R.drawable.ic_yoga,
            iconDescription = R.string.yoga_ic_desc,
            gradientStart = YogaGradientStart,
            gradientEnd = YogaGradientEnd,
        )
    }