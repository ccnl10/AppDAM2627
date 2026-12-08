package com.iesvirreymorcillo.appdam2627.CodigoApuntes.bloque4.Ejemplos

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// 4.7 AlertDialog: el diálogo existe solo mientras showDialog es true
// El icono necesita la dependencia material-icons-core (ver b4_4_2_icon.kt)
@Composable
fun DeleteScreen() {
    var showDialog by rememberSaveable { mutableStateOf(false) }
    var deleted by rememberSaveable { mutableStateOf(false) }

    Column(modifier = Modifier.padding(16.dp)) {
        Button(onClick = { showDialog = true }) { Text("Delete file") }
        if (deleted) Text("The file was deleted")
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },   // tocar fuera o pulsar Atrás
            icon = { Icon(Icons.Default.Delete, contentDescription = null) },
            title = { Text("Delete file") },
            text = { Text("This action cannot be undone. Do you want to continue?") },
            confirmButton = {
                TextButton(onClick = {
                    deleted = true
                    showDialog = false
                }) { Text("Delete") }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) { Text("Cancel") }
            }
        )
    }
}

// Los diálogos se prueban mejor en el emulador
@Preview(showBackground = true)
@Composable
fun DeleteScreenPreview() {
    MaterialTheme {
        DeleteScreen()
    }
}
