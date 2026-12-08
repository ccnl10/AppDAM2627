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

// 4.2 RadioButton: un estado (selected) para todo el grupo; las opciones están en una lista
@Composable
fun SizeSelector() {
    val options = listOf("Corto", "Medio", "Largo")
    var selected by rememberSaveable { mutableStateOf("Medio") }

    Column(modifier = Modifier.selectableGroup().padding(16.dp)) {
        options.forEach { option ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectable(                       // toda la fila es clicable
                        selected = (option == selected),
                        onClick = { selected = option },
                        role = Role.RadioButton
                    ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = (option == selected),
                    onClick = null                     // la fila gestiona el clic
                )
                Text(option, modifier = Modifier.padding(start = 8.dp))
            }
        }
        Text("Has seleccionado: $selected")
    }
}

@Preview(showBackground = true)
@Composable
fun SizeSelectorPreview() {
    MaterialTheme {
        SizeSelector()
    }
}
