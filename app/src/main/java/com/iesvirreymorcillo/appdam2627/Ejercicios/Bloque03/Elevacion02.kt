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
fun Elevacion02(modifier: Modifier = Modifier) {
    var modoOscuro by rememberSaveable { mutableStateOf(true) }

    // Valor derivado: no es un segundo estado, se calcula a partir de modoOscuro
    val texto = if (modoOscuro) "El modo oscuro está ACTIVADO" else "El modo oscuro está DESACTIVADO"

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        FilaModoOscuro(
            activado = modoOscuro,
            onActivadoChange = { modoOscuro = it },   // it es el NUEVO valor del interruptor
        )
        Text(texto)
    }


}

// SIN ESTADO
// checked es el valor que baja; onCheckedChange es el evento que sube (con el nuevo Boolean)
@Composable
fun FilaModoOscuro(
    activado: Boolean,
    onActivadoChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Modo oscuro")
        Switch(checked = activado, onCheckedChange = onActivadoChange)
    }
}

@Preview(showBackground = true, name = "Activado")
@Composable
fun FilaModoOscuroActivadoPreview() {
    AppDAM2627Theme {
        FilaModoOscuro(activado = true, onActivadoChange = { })
    }
}

@Preview(showBackground = true, name = "Desactivado")
@Composable
fun FilaModoOscuroDesactivadoPreview() {
    AppDAM2627Theme {
        FilaModoOscuro(activado = false, onActivadoChange = { })
    }
}
