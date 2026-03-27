package br.ordnavile.tomo.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

data class TimerSettings(
    val focusDuration: Int,
    val shortBreakDuration: Int,
    val longBreakDuration: Int
)

class SettingsRepository(private val context: Context) {

    private object PreferencesKeys {
        val FOCUS_DURATION = intPreferencesKey("focus_duration")
        val SHORT_BREAK_DURATION = intPreferencesKey("short_break_duration")
        val LONG_BREAK_DURATION = intPreferencesKey("long_break_duration")
    }

    val timerSettingsFlow: Flow<TimerSettings> = context.dataStore.data
        .map { preferences ->
            TimerSettings(
                focusDuration = preferences[PreferencesKeys.FOCUS_DURATION] ?: 25,
                shortBreakDuration = preferences[PreferencesKeys.SHORT_BREAK_DURATION] ?: 5,
                longBreakDuration = preferences[PreferencesKeys.LONG_BREAK_DURATION] ?: 15
            )
        }

    suspend fun updateFocusDuration(duration: Int) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.FOCUS_DURATION] = duration
        }
    }

    suspend fun updateShortBreakDuration(duration: Int) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.SHORT_BREAK_DURATION] = duration
        }
    }

    suspend fun updateLongBreakDuration(duration: Int) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.LONG_BREAK_DURATION] = duration
        }
    }
}
