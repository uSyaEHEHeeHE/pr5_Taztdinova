package com.example.pr5_1_taztdinova.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.pr5_1_taztdinova.ui.screens.ProgramInfoScreen
import com.example.pr5_1_taztdinova.ui.screens.ProgramsListScreen

object ProgramRoutes {
    const val LIST = "programs"
    const val INFO_PATTERN = "program/{programId}"

    fun infoRoute(programId: Int): String {
        return "program/$programId"
    }
}

@Composable
fun ProgramNavGraph(
    navController: NavHostController,
    darkModeEnabled: Boolean,
    onDarkModeChange: (Boolean) -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = ProgramRoutes.LIST
    ) {
        composable(route = ProgramRoutes.LIST) {
            ProgramsListScreen(
                darkModeEnabled = darkModeEnabled,
                onDarkModeChange = onDarkModeChange,
                onOpenProgram = { selectedId ->
                    navController.navigate(ProgramRoutes.infoRoute(selectedId))
                }
            )
        }
        composable(
            route = ProgramRoutes.INFO_PATTERN,
            arguments = listOf(
                navArgument("programId") {
                    type = NavType.IntType
                }
            )
        ) { entry ->
            val targetId = entry.arguments?.getInt("programId") ?: 10
            ProgramInfoScreen(
                programId = targetId,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
