package com.example.pr5_1_taztdinova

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
import com.example.pr5_1_taztdinova.ui.navigation.ProgramNavGraph
import com.example.pr5_1_taztdinova.ui.theme.CollegeTheme

private const val THEME_STORE = "college_ui_prefs"
private const val KEY_DARK_UI = "dark_ui_state"

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val storage = getSharedPreferences(THEME_STORE, Context.MODE_PRIVATE)
        val initialDark = storage.getBoolean(KEY_DARK_UI, false)

        setContent {
            CollegeProgramsApp(
                savedDarkMode = initialDark,
                onThemePersist = { dark ->
                    storage.edit().putBoolean(KEY_DARK_UI, dark).apply()
                    applyBarTheme(dark)
                }
            )
        }
    }

    private fun applyBarTheme(dark: Boolean) {
        val style = if (dark) {
            SystemBarStyle.dark(Color.TRANSPARENT)
        } else {
            SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        }
        enableEdgeToEdge(
            statusBarStyle = style,
            navigationBarStyle = style
        )
    }
}

@Composable
fun CollegeProgramsApp(
    savedDarkMode: Boolean,
    onThemePersist: (Boolean) -> Unit
) {
    var darkModeEnabled by rememberSaveable { mutableStateOf(savedDarkMode) }
    val navController = rememberNavController()

    SideEffect {
        onThemePersist(darkModeEnabled)
    }

    CollegeTheme(darkMode = darkModeEnabled) {
        ProgramNavGraph(
            navController = navController,
            darkModeEnabled = darkModeEnabled,
            onDarkModeChange = { enabled ->
                darkModeEnabled = enabled
            }
        )
    }
}
