package com.iesvirreymorcillo.appdam2627.CodigoApuntes.bloque4
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// 4.1 Varias casillas: elevación de estado
// CheckboxRow no tiene estado; total es un valor derivado, no un estado nuevo

@Composable
fun Toppings() {
    var queso by rememberSaveable { mutableStateOf(false) }
    var bacon by rememberSaveable { mutableStateOf(false) }
    var cebolla by rememberSaveable { mutableStateOf(false) }
    val total = listOf(queso, bacon, cebolla).count { it }

    Column(modifier = Modifier.padding(16.dp)) {
        // La lambda final es onCheckedChange
        CheckboxRow("Queso", queso) { queso = it }
        CheckboxRow("Bacón", bacon) { bacon = it }
        CheckboxRow("Cebolla", cebolla) { cebolla = it }
        Text("Ingredientes seleccionados: $total")
    }
}

@Composable
fun CheckboxRow(
    text: String,
    checked: Boolean,
    modifier: Modifier = Modifier,
    onCheckedChange: (Boolean) -> Unit

) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked = checked, onCheckedChange = onCheckedChange)
        Text(text)
    }
}



@Preview(showBackground = true, name = "Toppings (Interactivo)")
@Composable
fun ToppingsPreview() {
    MaterialTheme {
        Toppings()
    }
}

@Preview(showBackground = true, name = "CheckboxRow marcada")
@Composable
fun CheckboxRowPreview() {
    MaterialTheme {
        CheckboxRow(text = "Queso", checked = true, onCheckedChange = { })
    }
}
