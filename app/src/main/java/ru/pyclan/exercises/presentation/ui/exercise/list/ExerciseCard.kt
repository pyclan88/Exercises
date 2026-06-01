package ru.pyclan.exercises.presentation.ui.exercise.list

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import ru.pyclan.exercises.R
import ru.pyclan.exercises.presentation.models.ExerciseItemUiState

@Composable
fun ExerciseCard(
    exercise: ExerciseItemUiState,
    onThumbnailClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.14f),
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp,
        ),
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Image(
                painter = painterResource(exercise.thumbnailRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .clickable(onClick = onThumbnailClick),
            )

            Column(
                modifier = Modifier.weight(1f),
            ) {
                Text(
                    text = exercise.title,
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold,
                )

                val setsText = pluralStringResource(
                    R.plurals.exercise_sets,
                    exercise.sets,
                    exercise.sets,
                )

                val repetitionsText = pluralStringResource(
                    R.plurals.exercise_repetitions,
                    exercise.repetitions,
                    exercise.repetitions,
                )

                Text(
                    text = stringResource(
                        R.string.exercise_sets_repetitions,
                        setsText,
                        repetitionsText
                    ),
                    color = Color.White.copy(alpha = 0.75f),
                )

                Spacer(modifier = Modifier.height(8.dp))

                SetIndicators(
                    totalSets = exercise.sets,
                    completedSets = exercise.completedSets,
                    modifier = Modifier.align(Alignment.End),
                )
            }
        }
    }
}