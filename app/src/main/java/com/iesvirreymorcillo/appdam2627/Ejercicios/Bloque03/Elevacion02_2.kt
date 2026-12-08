package com.iesvirreymorcillo.appdam2627.Ejercicios.Bloque03

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Switch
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
import com.iesvirreymorcillo.appdam2627.ui.theme.AppDAM2627Theme

// Ejercicio 2 · Interruptor de modo oscuro

// CON ESTADO
@Composable
fun Elevacion02_2(modifier: Modifier = Modifier) {
    var modoOscuro by rememberSaveable { mutableStateOf(true) }
    var mayorEdad by rememberSaveable { mutableStateOf(false) }
    var seguimiento by rememberSaveable { mutableStateOf(true) }

    // Valor derivado: no es un segundo estado, se calcula a partir de modoOscuro
    val textoModoOscuro = if (modoOscuro) "El modo oscuro está ACTIVADO" else "El modo oscuro está DESACTIVADO"
    val textoMayorEdad = if (mayorEdad) "Eres MAYOR de edad" else "Eres MENOR de edad"
    val textoSeguimiento = if (seguimiento) "Dejar de seguir (true)" else "Seguir(false)"

    var texto1 = "Modo oscuro"
    var texto2 = "Edad"
    var texto3 = "Seguir"

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        FilaModoOpcion(
            activado = modoOscuro,
            texto = texto1,
            onActivadoChange = { modoOscuro = it },   // it es el NUEVO valor del interruptor
        )
        Text(textoModoOscuro)

        FilaModoOpcion(
            activado = mayorEdad,
            texto = texto2,
            onActivadoChange = { mayorEdad = it },   // it es el NUEVO valor del interruptor
        )
        Text(textoMayorEdad)

        FilaModoOpcion(
            activado = !seguimiento,
            texto = texto3,
            onActivadoChange = { seguimiento = !it },   // it es el NUEVO valor del interruptor
        )
        Text(textoSeguimiento)
    }

}


@Composable
fun FilaModoOpcion(
    activado: Boolean,
    texto: String,
    onActivadoChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(texto)
        Switch(checked = activado, onCheckedChange = onActivadoChange)
    }
}