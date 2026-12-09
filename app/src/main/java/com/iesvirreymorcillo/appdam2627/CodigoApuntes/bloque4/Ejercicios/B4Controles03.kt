package com.iesvirreymorcillo.appdam2627.CodigoApuntes.bloque4.Ejercicios

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.iesvirreymorcillo.appdam2627.ui.theme.AppDAM2627Theme
import kotlin.math.roundToInt

// Ejercicio 4.3 · Ajustador de tamaño de texto

// CON ESTADO
@Composable
fun B4Controles03(modifier: Modifier = Modifier) {
    var tamano by rememberSaveable { mutableStateOf(20f) }
    B4Controles03Content(
        tamano = tamano,
        onTamanoChange = { tamano = it },
        onRestablecer = { tamano = 20f },
        modifier = modifier
    )
}

// SIN ESTADO
@Composable
fun B4Controles03Content(
    tamano: Float,
    onTamanoChange: (Float) -> Unit,
    onRestablecer: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Hola, Compose", fontSize = tamano.sp)
        Slider(
            value = tamano,
            onValueChange = onTamanoChange,
            valueRange = 12f..40f,
            steps = 27            // 28 valores enteros (12..40) → 27 paradas entre los extremos
        )
        Text("Tamaño: ${tamano.roundToInt()} sp")
        Button(onClick = onRestablecer) { Text("Restablecer") }
    }
}

@Preview(showBackground = true)
@Composable
fun Controles03Preview() {
    AppDAM2627Theme {
        B4Controles03Content(tamano = 30f, onTamanoChange = { }, onRestablecer = { })
    }
}
