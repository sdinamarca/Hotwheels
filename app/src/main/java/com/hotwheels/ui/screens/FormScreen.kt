package com.hotwheels.ui.screens

import android.Manifest
import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.hotwheels.ui.viewmodel.AutosViewModel
import java.io.File
import java.io.FileOutputStream

@Composable
fun FormScreen(navController: NavController, autosViewModel: AutosViewModel) {
    var nombre by remember { mutableStateOf("") }
    var imagenUri by remember { mutableStateOf<Uri?>(null) }
    val context = LocalContext.current
    var tempImageUri by remember { mutableStateOf<Uri?>(null) }

    val tomarFotoLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { fueExitoso ->
        if (fueExitoso) {
            tempImageUri?.let { uri ->
                imagenUri = context.copyUriToInternalStorage(uri)
            }
        }
    }

    val permisoLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            val newTempUri = context.createImageUri()
            tempImageUri = newTempUri
            newTempUri?.let { tomarFotoLauncher.launch(it) }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "Agregar Auto", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre del auto") },
            modifier = Modifier.fillMaxWidth()
        )

        AnimatedVisibility(
            visible = imagenUri != null,
            enter = fadeIn(animationSpec = tween(500)) + slideInVertically(initialOffsetY = { -40 }),
            exit = fadeOut(animationSpec = tween(500)) + slideOutVertically(targetOffsetY = { -40 })
        ) {
            Image(
                painter = rememberAsyncImagePainter(model = imagenUri),
                contentDescription = "Foto del auto",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
        }

        Button(
            onClick = { permisoLauncher.launch(Manifest.permission.CAMERA) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (imagenUri == null) "Tomar Foto" else "Tomar Otra Foto")
        }

        Button(
            onClick = {
                autosViewModel.agregarAuto(nombre, imagenUri?.toString() ?: "")
                navController.popBackStack()
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = nombre.isNotBlank() && imagenUri != null
        ) {
            Text("Guardar Auto")
        }
    }
}

private fun Context.createImageUri(): Uri? {
    return try {
        val imageFile = File.createTempFile(
            "temp_image_${System.currentTimeMillis()}",
            ".jpg",
            cacheDir
        )
        FileProvider.getUriForFile(
            this,
            "${applicationContext.packageName}.provider",
            imageFile
        )
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}

private fun Context.copyUriToInternalStorage(uri: Uri): Uri? {
    return try {
        val permanentFileName = "IMG_${System.currentTimeMillis()}.jpg"
        val imagesDir = File(filesDir, "images").apply { mkdirs() }
        val permanentFile = File(imagesDir, permanentFileName)

        contentResolver.openInputStream(uri)?.use { input ->
            FileOutputStream(permanentFile).use { output ->
                input.copyTo(output)
            }
        } ?: return null

        // Clean up the temporary file
        try {
            val tempFile = File(uri.path!!) // This might not always work depending on the URI
            if (tempFile.exists()) {
                tempFile.delete()
            }
        } catch (e: Exception) {
            e.printStackTrace() // Log error but continue
        }

        FileProvider.getUriForFile(
            this,
            "${applicationContext.packageName}.provider",
            permanentFile
        )
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}

