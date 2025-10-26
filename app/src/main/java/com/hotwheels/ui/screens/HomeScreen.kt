package com.hotwheels.ui.screens


import android.annotation.SuppressLint
import android.app.Activity
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.hotwheels.navigation.Screen // Asumiendo que tu sealed class está en ese paquete
import androidx.compose.material3.Text


@SuppressLint("ContextCastToActivity")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    val activity = (LocalContext.current as? Activity)

    Column(
        // Ocupa todo el espacio disponible
        modifier = Modifier.fillMaxSize(),
        // Centra los elementos vertical y horizontalmente
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Bienvenido")
        // Botón para "Entrar"
        Button(
            onClick = { navController.navigate(Screen.ListScreen.route) },
            modifier = Modifier
                .width(200.dp) // Ancho fijo
                .padding(bottom = 16.dp), // Espacio debajo
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50)) // Color verde
        ) {
            Text(text = "Entrar", color = Color.White)
        }
        Button(
            onClick = {
                activity?.finish()
            },
            modifier = Modifier.width(200.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF44336))
        ) {
            Text(text = "Salir", color = Color.White)
        }
    }

}