package com.iesvirreymorcillo.appdam2627.Ejercicios.Bloque03
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.iesvirreymorcillo.appdam2627.ui.theme.AppDAM2627Theme

// Ejercicio 4 · Tres cantidades

// CON ESTADO: tres cantidades independientes = tres estados, uno por fila
@Composable
fun Elevacion04(modifier: Modifier = Modifier) {
    var manzanas by rememberSaveable { mutableStateOf(0) }
    var pan by rememberSaveable { mutableStateOf(0) }
    var leche by rememberSaveable { mutableStateOf(0) }

    // Valor derivado: el total se calcula, no es un cuarto estado
    val total = manzanas + pan + leche

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // El mismo composable, escrito una vez, usado tres veces con estados distintos
        FilaCantidad("Manzanas", manzanas, onRestar = { manzanas-- }, onSumar = { manzanas++ })
        FilaCantidad("Pan", pan, onRestar = { pan-- }, onSumar = { pan++ })
        FilaCantidad("Leche", leche, onRestar = { leche-- }, onSumar = { leche++ })
        Text("Total de artículos: $total")
    }
}

// SIN ESTADO
@Composable
fun FilaCantidad(
    nombre: String,
    cantidad: Int,
    onRestar: () -> Unit,
    onSumar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(nombre, modifier = Modifier.width(90.dp))   // mismo ancho para alinear las filas
        Button(onClick = onRestar, enabled = cantidad > 0) { Text("-") }
        Text("$cantidad", textAlign = TextAlign.Center, modifier = Modifier.width(32.dp))
        Button(onClick = onSumar) { Text("+") }
    }
}

@Preview(showBackground = true, name = "Cantidad 0 (− desactivado)")
@Composable
fun FilaCantidad0Preview() {
    AppDAM2627Theme {
        FilaCantidad(nombre = "Manzanas", cantidad = 0, onRestar = { }, onSumar = { })
    }
}

@Preview(showBackground = true, name = "Cantidad 3")
@Composable
fun FilaCantidad3Preview() {
    AppDAM2627Theme{
        FilaCantidad(nombre = "Pan", cantidad = 3, onRestar = { }, onSumar = { })
    }
}
