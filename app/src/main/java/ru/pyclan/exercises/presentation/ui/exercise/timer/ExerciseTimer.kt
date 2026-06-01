package ru.pyclan.exercises.presentation.ui.exercise.timer

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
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

    var isFlashing by remember {
        mutableStateOf(false)
    }

    var isPulsing by remember {
        mutableStateOf(false)
    }

    val hapticFeedback = LocalHapticFeedback.current

    LaunchedEffect(timerUiState.status) {
        if (timerUiState.status == TimerStatus.FINISHED) {
            hapticFeedback.performHapticFeedback(
                HapticFeedbackType.LongPress
            )

            isFlashing = true
            isPulsing = false

            delay(200L)

            isFlashing = false
            isPulsing = true
        } else {
            isFlashing = false
            isPulsing = false
        }
    }

    val infiniteAnimation = rememberInfiniteTransition(label = "timerCompletionPulse")

    val pulsingStrokeWidth by infiniteAnimation.animateFloat(
        initialValue = 6f,
        targetValue = 10f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 400),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "timerCompletionStrokeWidth"
    )

    val activeStrokeWidth =
        if (isPulsing) {
            pulsingStrokeWidth.dp
        } else {
            6.dp
        }

    Box(
        modifier = modifier.size(220.dp),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(
            modifier = Modifier.fillMaxSize(),
        ) {
            if (isFlashing) {
                drawCircle(
                    color = Color.White.copy(alpha = 0.35f)
                )
            }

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
                    width = activeStrokeWidth.toPx(),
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