package com.iesvirreymorcillo.appdam2627.Ejercicios.Bloque03

import android.R
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import com.iesvirreymorcillo.appdam2627.ui.theme.AppDAM2627Theme

// Ejercicio 2 · Interruptor de modo oscuro

// CON ESTADO
@Composable
fun Elevacion02_3(modifier: Modifier = Modifier) {
    var dni by rememberSaveable { mutableStateOf(true) }
    var mayorEdad by rememberSaveable { mutableStateOf(false) }
    var empadronado by rememberSaveable { mutableStateOf(false) }
    var todo = (dni && mayorEdad && empadronado)

    // Valor derivado: no es un segundo estado, se calcula a partir de modoOscuro
    val textoDNI = if (dni) "Tienes DNI español" else "No tienes DNI español"
    val textoMayorEdad = if (mayorEdad) "Eres mayor de edad" else "No eres mayor de edad"
    val textoEmpadronado = if (empadronado) "Estás empadronado en Villarrobledo" else "No estás empadronado en Villarrobledo"

    var textoDniS = "COMPROBACIÓN DE DNI"
    var textoMayorEdadS = "MAYORÍA DE EDAD"
    var textoEmpadronadoS = "EMPADRONAMIENTO"
    var textoTodoS =  if (todo) "DESACTIVAR TODO" else "ACTIVAR TODO"

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        FilaElecciones(
            activado = dni,
            texto = textoDniS,
            onActivadoChange = { dni= it },   // it es el NUEVO valor del interruptor
        )
        Text(textoDNI, Modifier.padding(start = 16.dp))

        FilaElecciones(
            activado = mayorEdad,
            texto = textoMayorEdadS,
            onActivadoChange = { mayorEdad = it },   // it es el NUEVO valor del interruptor
        )
        Text(textoMayorEdad,Modifier.padding(start = 16.dp))

        FilaElecciones(
            activado = empadronado,
            texto = textoEmpadronadoS,
            onActivadoChange = { empadronado = it },   // it es el NUEVO valor del interruptor
        )
        Text(textoEmpadronado,Modifier.padding(start = 16.dp))

        FilaElecciones(
            activado = todo,
            texto = textoTodoS,
            onActivadoChange = {
                dni = it
                mayorEdad = it
                empadronado = it },   // it es el NUEVO valor del interruptor
        )
    }


}

@Composable
fun FilaElecciones(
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
        Text(texto, color = Color(0xFF4CAF50), fontWeight = FontWeight.Bold)
        Switch(checked = activado, onCheckedChange = onActivadoChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = Color(0xFF4CAF50),   // verde
                uncheckedThumbColor = Color.Gray,
                uncheckedTrackColor = Color.LightGray,
                uncheckedBorderColor = Color.Gray))
    }
}

