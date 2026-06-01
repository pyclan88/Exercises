package ru.pyclan.exercises.presentation.ui.exercise.list

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import ru.pyclan.exercises.presentation.models.ExerciseItemUiState
import kotlin.math.roundToInt

@Composable
fun ExercisePreview(
    exercise: ExerciseItemUiState,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var dragOffsetY by remember { mutableFloatStateOf(0f) }

    val dismissThreshold = with(LocalDensity.current) {
        120.dp.toPx()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.9f))
            .pointerInput(dismissThreshold) {
                detectVerticalDragGestures(
                    onVerticalDrag = { _, dragAmount ->
                        dragOffsetY = (dragOffsetY + dragAmount)
                            .coerceAtLeast(0f)
                    },
                    onDragCancel = {
                        dragOffsetY = 0f
                    },
                    onDragEnd = {
                        if (dragOffsetY > dismissThreshold) {
                            onDismiss()
                        } else {
                            dragOffsetY = 0f
                        }
                    }
                )
            },
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(exercise.thumbnailRes),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp)
                .offset {
                    IntOffset(
                        x = 0,
                        y = dragOffsetY.roundToInt(),
                    )
                },
        )
    }
}