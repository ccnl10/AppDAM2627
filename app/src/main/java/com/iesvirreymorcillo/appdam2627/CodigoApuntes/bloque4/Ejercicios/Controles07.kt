package com.iesvirreymorcillo.appdam2627.CodigoApuntes.bloque4.Ejercicios

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.iesvirreymorcillo.appdam2627.ui.theme.AppDAM2627Theme

// Ejercicio 4.7 · Lista de la compra con confirmación (usa ConfirmDialog de Components.kt)

private val elementos = listOf("Leche", "Pan", "Huevos")

@Composable
fun Controles07(modifier: Modifier = Modifier) {
    // Qué elemento espera confirmación (null = ninguno). Sustituye al Boolean showDialog.
    var pendiente by rememberSaveable { mutableStateOf<String?>(null) }
    var eliminado by rememberSaveable { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text("Lista de la compra", style = MaterialTheme.typography.titleLarge)
        elementos.forEach { elemento ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(elemento)
                TextButton(onClick = { pendiente = elemento }) { Text("Eliminar") }
            }
        }
        eliminado?.let { Text("Eliminado: $it", fontWeight = FontWeight.Bold) }
    }

    // El diálogo se muestra mientras haya un elemento pendiente
    pendiente?.let { elemento ->
        ConfirmDialog(
            title = "Eliminar",
            message = "¿Eliminar $elemento?",
            onConfirm = {
                eliminado = elemento
                pendiente = null
            },
            onDismiss = { pendiente = null }     // si cancela, no cambia nada más
        )
    }
}

// Preview del diálogo solo
@Preview(showBackground = true)
@Composable
fun Controles07Preview() {
    AppDAM2627Theme {
        ConfirmDialog(title = "Eliminar", message = "¿Eliminar Pan?", onConfirm = { }, onDismiss = { })
    }
}
