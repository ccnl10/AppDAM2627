package com.iesvirreymorcillo.appdam2627.Ejercicios.Bloque03
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.iesvirreymorcillo.appdam2627.ui.theme.AppDAM2627Theme

// Ejercicio 3 · Termostato

// CON ESTADO: el estado vive en el padre común de los dos hermanos
//
// ¿Por qué ControlesTemperatura no puede tener su propio var temperatura?
// Porque IndicadorTemperatura también necesita ese valor. Si cada uno tuviera su copia,
// los botones cambiarían la suya y el indicador seguiría mostrando la otra.
// Los hermanos solo pueden compartir un estado a través de su padre.
@Composable
fun Elevacion03(modifier: Modifier = Modifier) {
    var temperatura by rememberSaveable { mutableStateOf(20) }

    Column(
        modifier = modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        IndicadorTemperatura(temperatura = temperatura)
        ControlesTemperatura(
            onBajar = { temperatura-- },
            onSubir = { temperatura++ }
        )
    }
}

// SIN ESTADO: solo muestra el valor que recibe
@Composable
fun IndicadorTemperatura(temperatura: Int, modifier: Modifier = Modifier) {
    val color = if (temperatura < 18) Color.Blue
                else if (temperatura >= 24) Color.Red
                else Color.Black
    Text(
        text = "$temperatura °C",
        fontSize = 40.sp,
        color = color,
        modifier = modifier
    )
}

// SIN ESTADO: solo avisa de los eventos
@Composable
fun ControlesTemperatura(onBajar: () -> Unit, onSubir: () -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(onClick = onBajar) { Text("-") }
        Button(onClick = onSubir) { Text("+") }
    }
}

@Preview(showBackground = true, name = "15 °C (azul)")
@Composable
fun IndicadorTemperatura15Preview() {
    AppDAM2627Theme {
        IndicadorTemperatura(temperatura = 15)
    }
}

@Preview(showBackground = true, name = "20 °C (por defecto)")
@Composable
fun IndicadorTemperatura20Preview() {
    AppDAM2627Theme {
        IndicadorTemperatura(temperatura = 20)
    }
}

@Preview(showBackground = true, name = "26 °C (rojo)")
@Composable
fun IndicadorTemperatura26Preview() {
    AppDAM2627Theme{
        IndicadorTemperatura(temperatura = 26)
    }
}
