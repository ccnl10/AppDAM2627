package com.iesvirreymorcillo.appdam2627.CodigoApuntes.bloque4.Ejemplos

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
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

// 4.7 Elevar el diálogo: recibe datos y envía eventos, así se puede reutilizar y previsualizar
@Composable
fun ConfirmDialog(
    title: String,
    message: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = { Text(message) },
        confirmButton = { TextButton(onClick = onConfirm) { Text("Accept") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

// En la pantalla que posee el estado
@Composable
fun DeleteWithConfirmScreen() {
    var showDialog by rememberSaveable { mutableStateOf(false) }
    var deleted by rememberSaveable { mutableStateOf(false) }

    Column(modifier = Modifier.padding(16.dp)) {
        Button(onClick = { showDialog = true }) { Text("Delete file") }
        if (deleted) Text("The file was deleted")
    }

    if (showDialog) {
        ConfirmDialog(
            title = "Delete file",
            message = "This action cannot be undone.",
            onConfirm = { deleted = true; showDialog = false },
            onDismiss = { showDialog = false }
        )
    }
}

@Preview(showBackground = true, name = "Pantalla")
@Composable
fun DeleteWithConfirmScreenPreview() {
    MaterialTheme {
        DeleteWithConfirmScreen()
    }
}

@Preview(showBackground = true, name = "ConfirmDialog")
@Composable
fun ConfirmDialogPreview() {
    MaterialTheme {
        ConfirmDialog(
            title = "Delete file",
            message = "This action cannot be undone.",
            onConfirm = { },
            onDismiss = { }
        )
    }
}
