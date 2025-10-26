package com.hotwheels.navigation

sealed class Screen(val route: String) {
    object HomeScreen : Screen("home_screen")
    object FormScreen : Screen("form_screen")
    object ListScreen : Screen("list_screen")
}
