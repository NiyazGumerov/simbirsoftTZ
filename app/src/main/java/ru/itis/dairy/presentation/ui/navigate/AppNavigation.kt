package ru.itis.dairy.presentation.ui.navigate

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import ru.itis.dairy.presentation.ui.AddScreen
import ru.itis.dairy.presentation.ui.DayScreen
import ru.itis.dairy.presentation.ui.InfoScreen


@Composable
fun AppNavigation() {
    val startDestination = Route.DAY_ROUTE.destination
    val navController = rememberNavController()

    NavHost(
        navController,
        startDestination = startDestination,
    ) {
        composable(Route.DAY_ROUTE.destination) { DayScreen(navController) }
        composable(Route.ADD_ROUTE.destination) { AddScreen(navController) }
        composable(
            "${Route.INFO_ROUTE.destination}/{planId}",
            arguments = listOf(navArgument("planId") { type = NavType.LongType })
        ){
            InfoScreen(navController)
        }
    }


}

enum class Route(val destination: String) {
    DAY_ROUTE("day"),
    INFO_ROUTE("info"),
    ADD_ROUTE("add"),
}