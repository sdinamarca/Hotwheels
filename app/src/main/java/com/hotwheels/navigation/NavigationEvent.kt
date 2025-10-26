package com.hotwheels.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.hotwheels.domain.data.AutosRepository
import com.hotwheels.domain.model.HotwheelsDb
import com.hotwheels.ui.screens.FormScreen
import com.hotwheels.ui.screens.HomeScreen
import com.hotwheels.ui.screens.ListScreen
import com.hotwheels.ui.viewmodel.AutosViewModel
import com.hotwheels.ui.viewmodel.AutosViewModelFactory

@Composable
fun NavigationEvent() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val repository = AutosRepository(HotwheelsDb.getDatabase(context).autoDao())
    val autosViewModel: AutosViewModel = viewModel(factory = AutosViewModelFactory(repository))

    NavHost(navController = navController, startDestination = Screen.HomeScreen.route) {
        composable(route = Screen.FormScreen.route) {
            FormScreen(navController = navController, autosViewModel = autosViewModel)
        }
        composable(route = Screen.ListScreen.route) {
            val listaDeAutos by autosViewModel.autos.collectAsState()
            ListScreen(navController = navController, autos = listaDeAutos) // Pasamos la lista al ListScreen

        }

        composable(route = Screen.HomeScreen.route) {
            HomeScreen(navController = navController)
        }
    }
}

