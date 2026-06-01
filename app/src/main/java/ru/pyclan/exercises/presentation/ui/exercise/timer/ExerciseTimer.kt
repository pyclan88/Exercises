package ru.pyclan.exercises.presentation.ui.exercise.timer

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.pyclan.exercises.R

@Composable
fun ExerciseTimer(
    timerUiState: TimerUiState,
    modifier: Modifier = Modifier
) {
    val progress =
        if (timerUiState.totalMillis > 0L) {
            1f - timerUiState.remainingMillis.toFloat() /
                    timerUiState.totalMillis.toFloat()
        } else {
            0f
        }

    val totalSeconds = timerUiState.remainingMillis / 1_000L
    val minutes = totalSeconds / 60L
    val seconds = totalSeconds % 60L

    val formattedTime = "%02d:%02d".format(minutes, seconds)

    val statusTextRes = when (timerUiState.status) {
        TimerStatus.READY -> R.string.timer_ready
        TimerStatus.RUNNING -> R.string.timer_remaining
        TimerStatus.PAUSED -> R.string.timer_paused
        TimerStatus.FINISHED -> R.string.timer_finished
    }

    Box(
        modifier = modifier.size(220.dp),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(
            modifier = Modifier.fillMaxSize(),
        ) {
            drawCircle(
                color = Color.White.copy(alpha = 0.25f),
                style = Stroke(
                    width = 6.dp.toPx(),
                ),
            )

            drawArc(
                color = Color.White,
                startAngle = -90f,
                sweepAngle = 360f * progress,
                useCenter = false,
                style = Stroke(
                    width = 6.dp.toPx(),
                    cap = StrokeCap.Round,
                ),
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = formattedTime,
                color = Color.White,
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold,
            )

            Text(
                text = stringResource(statusTextRes),
                color = Color.White.copy(alpha = 0.75f),
            )
        }

    }
}