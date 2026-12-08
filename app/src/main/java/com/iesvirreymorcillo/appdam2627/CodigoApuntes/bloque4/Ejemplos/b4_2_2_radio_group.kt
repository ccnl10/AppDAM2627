package com.iesvirreymorcillo.appdam2627.CodigoApuntes.bloque4.Ejemplos

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// 4.2 Elevar el grupo: RadioGroup no tiene estado y sirve para cualquier lista de opciones
@Composable
fun RadioGroup(
    options: List<String>,
    selected: String,
    modifier: Modifier = Modifier,
    onSelect: (String) -> Unit
) {
    Column(modifier = modifier.selectableGroup()) {
        options.forEach { option ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectable(
                        selected = (option == selected),
                        onClick = { onSelect(option) },
                        role = Role.RadioButton
                    ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(selected = (option == selected), onClick = null)
                Text(option, modifier = Modifier.padding(start = 8.dp))
            }
        }
    }
}

@Composable
fun SizeScreen() {
    var size by rememberSaveable { mutableStateOf("Medio") }
    var color by rememberSaveable { mutableStateOf("Negro") }
    Column(modifier = Modifier.padding(16.dp)) {
        RadioGroup(listOf("corto", "Medio", "Largo"), size) { size = it }
        Text("Has seleccionado: $size")

        RadioGroup(listOf("Rojo", "Verde", "Negro"), color) { color = it }
        Text("Has seleccionad el color $color en la talla $size")
    }
}

@Preview(showBackground = true, name = "SizeScreen (Interactive)")
@Composable
fun SizeScreenPreview() {
    MaterialTheme {
        SizeScreen()
    }
}

@Preview(showBackground = true, name = "RadioGroup con Large")
@Composable
fun RadioGroupPreview() {
    MaterialTheme {
        RadioGroup(options = listOf("Corto", "Medio", "Largo"), selected = "Large", onSelect = { })
    }
}
