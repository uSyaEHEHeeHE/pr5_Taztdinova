package com.example.pr5_taztdinova

import android.content.Context
import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation.compose.rememberNavController
import com.example.pr5_taztdinova.ui.navigation.StoreNavGraph
import com.example.pr5_taztdinova.ui.theme.StoreTheme

private const val SETTINGS_STORAGE = "store_ui_settings"
private const val DARK_MODE_KEY = "dark_mode_flag"

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val storage = getSharedPreferences(SETTINGS_STORAGE, Context.MODE_PRIVATE)
        val savedDarkMode = storage.getBoolean(DARK_MODE_KEY, false)

        setContent {
            OnlineStoreRoot(
                savedDarkMode = savedDarkMode,
                onPersistTheme = { darkEnabled ->
                    storage.edit().putBoolean(DARK_MODE_KEY, darkEnabled).apply()
                    updateSystemBars(darkEnabled)
                }
            )
        }
    }

    private fun updateSystemBars(darkEnabled: Boolean) {
        val barStyle = if (darkEnabled) {
            SystemBarStyle.dark(Color.TRANSPARENT)
        } else {
            SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        }
        enableEdgeToEdge(
            statusBarStyle = barStyle,
            navigationBarStyle = barStyle
        )
    }
}

@Composable
fun OnlineStoreRoot(
    savedDarkMode: Boolean,
    onPersistTheme: (Boolean) -> Unit
) {
    var darkModeEnabled by rememberSaveable { mutableStateOf(savedDarkMode) }
    val navController = rememberNavController()

    SideEffect {
        onPersistTheme(darkModeEnabled)
    }

    StoreTheme(darkMode = darkModeEnabled) {
        StoreNavGraph(
            navController = navController,
            darkModeEnabled = darkModeEnabled,
            onDarkModeChange = { enabled ->
                darkModeEnabled = enabled
            }
        )
    }
}
