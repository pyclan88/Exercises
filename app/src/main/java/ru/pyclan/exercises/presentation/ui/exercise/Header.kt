package ru.pyclan.exercises.presentation.ui.exercise

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import ru.pyclan.exercises.R
import ru.pyclan.exercises.presentation.ui.icons.favoriteFilled
import ru.pyclan.exercises.presentation.ui.icons.favoriteOutlined
import ru.pyclan.exercises.presentation.ui.theme.ExerciseModeUiStyle

@Composable
fun Header(
    exerciseMode: ExerciseModeUiStyle,
    dateAndTime: String,
    modifier: Modifier = Modifier
) {
    CompositionLocalProvider(
        LocalContentColor provides Color.White
    ) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                painter = painterResource(exerciseMode.iconRes),
                contentDescription = stringResource(exerciseMode.iconDescription)
            )
            Title(
                title = stringResource(exerciseMode.titleRes),
                dateAndTime = dateAndTime,
            )

            var isFavorite by rememberSaveable { mutableStateOf(false) }

            Favorite(
                isFavorite = isFavorite,
                onFavoriteClick = {
                    isFavorite = !isFavorite
                }
            )
        }
    }
}

@Composable
private fun Title(
    title: String,
    dateAndTime: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = dateAndTime
        )

    }
}

@Composable
private fun Favorite(
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scale = remember {
        Animatable(initialValue = 1f)
    }

    val coroutineScope = rememberCoroutineScope()

    val icon = if (isFavorite) {
        favoriteFilled
    } else {
        favoriteOutlined
    }

    IconButton(
        onClick = {
            coroutineScope.launch {
                scale.snapTo(1f)

                if (!isFavorite) {
                    onFavoriteClick()

                    scale.animateTo(
                        targetValue = 1.3f,
                        animationSpec = tween(durationMillis = 150)
                    )

                    scale.animateTo(
                        targetValue = 1f,
                        animationSpec = tween(durationMillis = 150)
                    )
                } else {
                    scale.animateTo(
                        targetValue = 0.7f,
                        animationSpec = tween(durationMillis = 150)
                    )

                    onFavoriteClick()

                    scale.animateTo(
                        targetValue = 1f,
                        animationSpec = tween(durationMillis = 150)
                    )

                }
            }
        },
        modifier = modifier
    ) {
        Icon(
            imageVector = icon,
            contentDescription = stringResource(R.string.favorite_ic_desc),
            tint = Color.Red,
            modifier = Modifier.scale(scale.value)
        )
    }
}