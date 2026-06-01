package ru.pyclan.exercises.presentation.ui.exercise.timer

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ru.pyclan.exercises.R

@Composable
fun TimerControls(
    status: TimerStatus,
    onStartOrPauseClick: () -> Unit,
    onResetClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val startOrPauseIconRes =
        if (status == TimerStatus.RUNNING) {
            R.drawable.ic_pause
        } else {
            R.drawable.ic_play
        }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        TimerButton(
            onButtonClick = onStartOrPauseClick,
            iconRes = startOrPauseIconRes,
            iconDesc = R.string.timer_start_or_pause_ic_desc,
        )

        TimerButton(
            onButtonClick = onResetClick,
            iconRes = R.drawable.ic_close,
            iconDesc = R.string.timer_reset_ic_desc,
        )
    }
}

@Composable
private fun TimerButton(
    onButtonClick: () -> Unit,
    @DrawableRes iconRes: Int,
    @StringRes iconDesc: Int
) {
    val interactionSource = remember { MutableInteractionSource() }

    val isPressed by interactionSource.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.9f else 1f,
        animationSpec = tween(durationMillis = 100),
        label = "timerButtonScale",
    )

    FilledIconButton(
        modifier = Modifier
            .size(48.dp)
            .scale(scale),
        interactionSource = interactionSource,
        colors = IconButtonDefaults.filledIconButtonColors(
            containerColor = Color.White.copy(alpha = 0.18f),
            contentColor = Color.White
        ),
        onClick = onButtonClick,
    ) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = stringResource(iconDesc),
        )
    }

}