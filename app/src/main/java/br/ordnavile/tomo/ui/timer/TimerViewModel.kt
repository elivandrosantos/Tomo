package br.ordnavile.tomo.ui.timer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import br.ordnavile.tomo.data.SettingsRepository
import br.ordnavile.tomo.data.TimerSettings
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class SessionType {
    FOCUS,
    SHORT_BREAK,
    LONG_BREAK
}

data class TimerUiState(
    val remainingSeconds: Long = 25 * 60L,
    val totalSeconds: Long = 25 * 60L,
    val isRunning: Boolean = false,
    val currentSession: SessionType = SessionType.FOCUS,
    val progress: Float = 1.0f,
    val settings: TimerSettings = TimerSettings(25, 5, 15)
)

sealed class TimerEvent {
    object TimerFinished : TimerEvent()
}

class TimerViewModel(private val repository: SettingsRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(TimerUiState())
    val uiState: StateFlow<TimerUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<TimerEvent>()
    val events: SharedFlow<TimerEvent> = _events.asSharedFlow()

    private var timerJob: Job? = null

    init {
        viewModelScope.launch {
            repository.timerSettingsFlow.collectLatest { settings ->
                _uiState.update { it.copy(settings = settings) }
                // If timer is not running, update durations based on current session
                if (!_uiState.value.isRunning) {
                    val newTotal = getDurationForSession(_uiState.value.currentSession, settings) * 60L
                    _uiState.update {
                        it.copy(
                            totalSeconds = newTotal,
                            remainingSeconds = newTotal,
                            progress = 1.0f
                        )
                    }
                }
            }
        }
    }

    fun toggleTimer() {
        if (_uiState.value.isRunning) {
            pauseTimer()
        } else {
            startTimer()
        }
    }

    private fun startTimer() {
        if (timerJob?.isActive == true) return

        _uiState.update { it.copy(isRunning = true) }
        timerJob = viewModelScope.launch {
            while (_uiState.value.remainingSeconds > 0) {
                delay(1000L)
                _uiState.update { state ->
                    val newRemaining = state.remainingSeconds - 1
                    state.copy(
                        remainingSeconds = newRemaining,
                        progress = if (state.totalSeconds > 0) newRemaining.toFloat() / state.totalSeconds else 0f
                    )
                }
            }
            onTimerFinished()
        }
    }

    private fun pauseTimer() {
        timerJob?.cancel()
        _uiState.update { it.copy(isRunning = false) }
    }

    fun resetTimer() {
        pauseTimer()
        val total = getDurationForSession(_uiState.value.currentSession, _uiState.value.settings) * 60L
        _uiState.update {
            it.copy(
                remainingSeconds = total,
                totalSeconds = total,
                progress = 1.0f,
                isRunning = false
            )
        }
    }

    fun setSessionType(sessionType: SessionType) {
        pauseTimer()
        val total = getDurationForSession(sessionType, _uiState.value.settings) * 60L
        _uiState.update {
            it.copy(
                currentSession = sessionType,
                remainingSeconds = total,
                totalSeconds = total,
                progress = 1.0f,
                isRunning = false
            )
        }
    }

    private fun getDurationForSession(sessionType: SessionType, settings: TimerSettings): Int {
        return when (sessionType) {
            SessionType.FOCUS -> settings.focusDuration
            SessionType.SHORT_BREAK -> settings.shortBreakDuration
            SessionType.LONG_BREAK -> settings.longBreakDuration
        }
    }

    fun updateSettings(focus: Int, short: Int, long: Int) {
        viewModelScope.launch {
            repository.updateFocusDuration(focus)
            repository.updateShortBreakDuration(short)
            repository.updateLongBreakDuration(long)
        }
    }

    private fun onTimerFinished() {
        _uiState.update { it.copy(isRunning = false, progress = 0f, remainingSeconds = 0) }
        viewModelScope.launch {
            _events.emit(TimerEvent.TimerFinished)
        }
    }

    class Factory(private val repository: SettingsRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(TimerViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return TimerViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
