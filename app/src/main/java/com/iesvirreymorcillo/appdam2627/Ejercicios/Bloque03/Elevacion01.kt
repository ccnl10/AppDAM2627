package com.iesvirreymorcillo.appdam2627.Ejercicios.Bloque03

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.iesvirreymorcillo.appdam2627.ui.theme.AppDAM2627Theme

// Ejercicio 1 · Botón «Me gusta»

// CON ESTADO: solo ha subido la línea del estado
@Composable
fun Elevacion01(modifier: Modifier = Modifier) {
    var meGusta by remember { mutableStateOf(0) }
    BotonMeGusta(
        meGusta = meGusta,            // el valor baja
        onMeGusta = { meGusta++ },    // el evento sube
        modifier = modifier
    )
}

// SIN ESTADO: el Button y el Text se quedan aquí
@Composable
fun BotonMeGusta(meGusta: Int, onMeGusta: () -> Unit, modifier: Modifier = Modifier) {
    Button(onClick = onMeGusta, modifier = modifier) {
        Text("Me gusta: $meGusta")
    }
}

@Preview(showBackground = true, name = "0 me gusta")
@Composable
fun BotonMeGusta0Preview() {
    AppDAM2627Theme {
        BotonMeGusta(meGusta = 0, onMeGusta = { })
    }
}

// Sin elevar el estado habría que pulsar 25 veces; ahora basta con pasar el valor
@Preview(showBackground = true, name = "25 me gusta")
@Composable
fun BotonMeGusta25Preview() {
    AppDAM2627Theme {
        BotonMeGusta(meGusta = 25, onMeGusta = { })
    }
}
