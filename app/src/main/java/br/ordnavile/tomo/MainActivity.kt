package br.ordnavile.tomo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import br.ordnavile.tomo.data.SettingsRepository
import br.ordnavile.tomo.ui.theme.TomoTheme
import br.ordnavile.tomo.ui.timer.MainScreen
import br.ordnavile.tomo.ui.timer.TimerViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val repository = remember { SettingsRepository(applicationContext) }
            val factory = remember { TimerViewModel.Factory(repository) }
            val viewModel: TimerViewModel = viewModel(factory = factory)

            TomoTheme(dynamicColor = true) {
                MainScreen(viewModel = viewModel)
            }
        }
    }
}
