package com.iesvirreymorcillo.appdam2627.Componentes.Estados

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
// Estados
fun MyStateHoisting5(modifier: Modifier) {
    var numero1 by rememberSaveable { mutableIntStateOf(10) }
    var numero2 by rememberSaveable { mutableStateOf(5) }

    var resulSuma by rememberSaveable { mutableIntStateOf(0) }
    var resulResta by rememberSaveable { mutableIntStateOf(0) }
    var resulMult by rememberSaveable { mutableIntStateOf(0) }
    var resulDiv by rememberSaveable { mutableIntStateOf(0) }

    Column(modifier = modifier) {
        Text(text = "Numero 1: $numero1", fontSize = 32.sp)
        Text(text = "Numero 2: $numero2", fontSize = 32.sp)

        Operar(numero1, numero2, "sumar", resulSuma) { resulSuma = numero1 + numero2 }
        Operar(numero1, numero2, "restar", resulResta) { resulResta = numero1 - numero2 }
        Operar(numero1, numero2, "multiplicar", resulMult) { resulMult = numero1 * numero2 }
        Operar(numero1, numero2, "dividir", resulDiv) {
            resulDiv = if (numero2 != 0) numero1 / numero2 else 0
        }

        imprimirResultados(resulSuma, "suma")
        imprimirResultados(resulResta, "resta")
        imprimirResultados(resulMult, "multiplicación")
        imprimirResultados(resulDiv, "división")
    }
}

@Composable
fun Operar(
    numero1: Int,
    numero2: Int,
    operacion: String,
    resultado: Int,
    onClick: () -> Unit
) {
    Text(
        text = "Púlsame para $operacion $numero1 y $numero2",
        fontSize = 32.sp,
        modifier = Modifier.clickable { onClick() }
    )
}

@Composable
fun imprimirResultados(numero: Int, operacion: String) {
    Text(
        text = "El resultado de la $operacion es: $numero",
        fontSize = 32.sp
    )
}

@Preview(showBackground = true)
@Composable
fun MyStateHoisting5Preview() {
    MyStateHoisting5(modifier = Modifier.padding(top = 32.dp))
}