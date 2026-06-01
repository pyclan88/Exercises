package ru.pyclan.exercises.presentation.ui.exercise.timer

import android.os.SystemClock
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ExerciseTimerViewModel : ViewModel() {

    private var endTimeMillis: Long = 0L

    private val _timerState: MutableStateFlow<TimerUiState> = MutableStateFlow(
        TimerUiState(
            totalMillis = DEFAULT_DURATION_MILLIS,
            remainingMillis = DEFAULT_DURATION_MILLIS,
            status = TimerStatus.READY,
        )
    )
    val timerState: StateFlow<TimerUiState> = _timerState.asStateFlow()

    fun startOrPause() {
        when (_timerState.value.status) {
            TimerStatus.READY,
            TimerStatus.PAUSED -> {
                endTimeMillis =
                    SystemClock.elapsedRealtime() + _timerState.value.remainingMillis

                _timerState.value = _timerState.value.copy(
                    status = TimerStatus.RUNNING
                )

                startCountdown()
            }

            TimerStatus.RUNNING -> {
                _timerState.value = _timerState.value.copy(
                    status = TimerStatus.PAUSED
                )
            }

            TimerStatus.FINISHED -> Unit
        }
    }

    fun reset() {
        _timerState.value = _timerState.value.copy(
            remainingMillis = _timerState.value.totalMillis,
            status = TimerStatus.READY
        )
    }

    private fun startCountdown() {
        viewModelScope.launch {
            while (_timerState.value.status == TimerStatus.RUNNING) {
                val remainingMillis =
                    (endTimeMillis - SystemClock.elapsedRealtime())
                        .coerceAtLeast(0L)

                _timerState.value = _timerState.value.copy(
                    remainingMillis = remainingMillis
                )

                if (remainingMillis == 0L) {
                    _timerState.value = _timerState.value.copy(
                        status = TimerStatus.FINISHED
                    )
                    break
                }

                delay(100L)
            }
        }
    }

    private companion object {
        const val DEFAULT_DURATION_MILLIS = 60_000L
    }
}