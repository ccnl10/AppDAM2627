package com.iesvirreymorcillo.appdam2627.CodigoApuntes.bloque4.Ejercicios

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.iesvirreymorcillo.appdam2627.ui.theme.AppDAM2627Theme
import kotlin.math.roundToInt

// Ejercicio 4.5 · Pantalla de batería

// CON ESTADO: el único estado es la carga del slider
@Composable
fun B4Controles05(modifier: Modifier = Modifier) {
    var carga by rememberSaveable { mutableStateOf(50f) }
    B4Controles05Content(carga = carga, onCargaChange = { carga = it }, modifier = modifier)
}

// SIN ESTADO
@Composable
fun B4Controles05Content(
    carga: Float,
    onCargaChange: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    val porcentaje = carga.roundToInt()
    // Color derivado del valor
    val color = if (porcentaje >= 50) Color(0xFF2E7D32)        // verde
                else if (porcentaje >= 20) Color(0xFFEF6C00)   // naranja
                else Color.Red

    Column(
        modifier = modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Carga", fontWeight = FontWeight.Bold, modifier = Modifier.fillMaxWidth())
        Slider(
            value = carga,
            onValueChange = onCargaChange,
            valueRange = 0f..100f,
            steps = 99
        )
        // La barra no tiene estado propio: usa el valor del slider dividido entre 100
        LinearProgressIndicator(
            progress = { carga / 100f },
            modifier = Modifier.fillMaxWidth()
        )
        Text("$porcentaje %", color = color, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        if (porcentaje < 100) {
            CircularProgressIndicator()     // solo mientras se está cargando
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Controles05Preview() {
    AppDAM2627Theme {
        B4Controles05Content(carga = 15f, onCargaChange = { })
    }
}
