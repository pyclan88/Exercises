package ru.pyclan.exercises.presentation.ui.exercise.list

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun SetIndicators(
    totalSets: Int,
    completedSets: Int,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        repeat(totalSets) { index ->
            SetIndicator(isCompleted = index < completedSets)
        }
    }
}

@Composable
private fun SetIndicator(
    isCompleted: Boolean,
    modifier: Modifier = Modifier,
) {
    val fillProgress by animateFloatAsState(
        targetValue = if (isCompleted) 1f else 0f,
        animationSpec = tween(durationMillis = 300),
        label = "setIndicatorFill",
    )

    Canvas(
        modifier = modifier.size(14.dp),
    ) {
        drawCircle(
            color = Color.White,
            style = Stroke(
                width = 1.dp.toPx(),
            ),
        )

        drawArc(
            color = Color.White,
            startAngle = -90f,
            sweepAngle = 360f * fillProgress,
            useCenter = true,
        )
    }
}