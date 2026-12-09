package com.iesvirreymorcillo.appdam2627.CodigoApuntes.bloque4.Ejemplos

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TriStateCheckbox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.iesvirreymorcillo.appdam2627.CodigoApuntes.bloque4.CheckboxRow

// 4.1 Para ir más allá (opcional): TriStateCheckbox «Seleccionar todo»
// Usa CheckboxRow del archivo b4_1_2_varias_casillas.kt
@Composable
fun ToppingsSelectAll() {
    var queso by rememberSaveable { mutableStateOf(false) }
    var bacon by rememberSaveable { mutableStateOf(false) }
    var cebolla by rememberSaveable { mutableStateOf(false) }

    // El estado de la casilla «Seleccionar todos» se calcula a partir de las tres
    val all = listOf(queso, bacon, cebolla)
    val parentState = when {
        all.all { it } -> ToggleableState.On
        all.none { it } -> ToggleableState.Off
        else -> ToggleableState.Indeterminate
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TriStateCheckbox(
                state = parentState,
                onClick = {
                    val newValue = parentState != ToggleableState.On
                    queso = newValue; bacon = newValue; cebolla = newValue
                }
            )
            Text("Seleccionar todos")
        }
        CheckboxRow("Cheese", queso, Modifier.padding(start = 24.dp)) {queso = it }
        CheckboxRow("Bacon", bacon, Modifier.padding(start = 24.dp)) {bacon = it }
        CheckboxRow("Onion", cebolla, Modifier.padding(start = 24.dp)) { cebolla = it }
    }
}

@Preview(showBackground = true)
@Composable
fun ToppingsSelectAllPreview() {
    MaterialTheme {
        ToppingsSelectAll()
    }
}
