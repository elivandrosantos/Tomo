package br.ordnavile.tomo.ui.timer

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import br.ordnavile.tomo.data.TimerSettings

@Composable
fun SettingsDialog(
    currentSettings: TimerSettings,
    onDismiss: () -> Unit,
    onConfirm: (Int, Int, Int) -> Unit
) {
    var focusDuration by remember { mutableStateOf(currentSettings.focusDuration.toString()) }
    var shortBreakDuration by remember { mutableStateOf(currentSettings.shortBreakDuration.toString()) }
    var longBreakDuration by remember { mutableStateOf(currentSettings.longBreakDuration.toString()) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = "Timer Settings") },
        text = {
            Column {
                OutlinedTextField(
                    value = focusDuration,
                    onValueChange = { if (it.all { char -> char.isDigit() }) focusDuration = it },
                    label = { Text("Focus Duration (min)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = shortBreakDuration,
                    onValueChange = { if (it.all { char -> char.isDigit() }) shortBreakDuration = it },
                    label = { Text("Short Break Duration (min)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = longBreakDuration,
                    onValueChange = { if (it.all { char -> char.isDigit() }) longBreakDuration = it },
                    label = { Text("Long Break Duration (min)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val f = focusDuration.toIntOrNull() ?: currentSettings.focusDuration
                    val s = shortBreakDuration.toIntOrNull() ?: currentSettings.shortBreakDuration
                    val l = longBreakDuration.toIntOrNull() ?: currentSettings.longBreakDuration
                    onConfirm(f, s, l)
                }
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
