package com.example.pr5_taztdinova.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.pr5_taztdinova.ui.screens.CatalogScreen
import com.example.pr5_taztdinova.ui.screens.ItemDetailsScreen

object StoreRoutes {
    const val CATALOG = "catalog"
    const val DETAILS_PATTERN = "item/{itemId}"

    fun detailsFor(itemId: Int): String {
        return "item/$itemId"
    }
}

@Composable
fun StoreNavGraph(
    navController: NavHostController,
    darkModeEnabled: Boolean,
    onDarkModeChange: (Boolean) -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = StoreRoutes.CATALOG
    ) {
        composable(route = StoreRoutes.CATALOG) {
            CatalogScreen(
                darkModeEnabled = darkModeEnabled,
                onDarkModeChange = onDarkModeChange,
                onSelectItem = { selectedId ->
                    navController.navigate(StoreRoutes.detailsFor(selectedId))
                }
            )
        }
        composable(
            route = StoreRoutes.DETAILS_PATTERN,
            arguments = listOf(
                navArgument("itemId") {
                    type = NavType.IntType
                }
            )
        ) { entry ->
            val targetId = entry.arguments?.getInt("itemId") ?: 101
            ItemDetailsScreen(
                itemId = targetId,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
