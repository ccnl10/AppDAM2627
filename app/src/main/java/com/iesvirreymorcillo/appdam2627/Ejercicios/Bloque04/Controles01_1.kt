package com.iesvirreymorcillo.appdam2627.Ejercicios.Bloque04

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.iesvirreymorcillo.appdam2627.ui.theme.AppDAM2627Theme


// Ejercicio 4.1 · Modificación para hacer clicable todo el row del CheckBox

// CON ESTADO
@Composable
fun Controles01_1(modifier: Modifier = Modifier) {
    var notificaciones by rememberSaveable { mutableStateOf(true) }
    var aceptadas by rememberSaveable { mutableStateOf(false) }
    var bienvenida by rememberSaveable { mutableStateOf(false) }

    Controles01_1Content(
        notificaciones = notificaciones,
        aceptadas = aceptadas,
        bienvenida = bienvenida,
        onNotificacionesChange = { notificaciones = it },
        onAceptadasChange = { aceptadas = it },
        onContinuar = { bienvenida = true },
        modifier = modifier
    )
}

// SIN ESTADO
@Composable
fun Controles01_1Content(
    notificaciones: Boolean,
    aceptadas: Boolean,
    bienvenida: Boolean,
    onNotificacionesChange: (Boolean) -> Unit,
    onAceptadasChange: (Boolean) -> Unit,
    onContinuar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Notificaciones")
            Switch(checked = notificaciones, onCheckedChange = onNotificacionesChange)
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .toggleable(                            //añadimos en el modifier del row
                    value = aceptadas,
                    onValueChange = onAceptadasChange,
                    role = Role.Checkbox
                )
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = aceptadas, onCheckedChange = null)     // onCheckedChange es obligatorio pero puede ser null (?)
            Text("Acepto las condiciones")
        }
        Button(
            onClick = onContinuar,
            enabled = aceptadas,            // activado solo si se aceptan las condiciones
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Continuar")
        }
        Text(if (notificaciones) "Notificaciones: ACTIVADAS" else "Notificaciones: DESACTIVADAS")
        if (bienvenida) {
            Text("¡Bienvenido!", fontWeight = FontWeight.Bold)
        }
    }
}

@Preview(showBackground = true, name = "Condiciones sin aceptar")
@Composable
fun Controles01_1Preview() {
    AppDAM2627Theme {
        Controles01_1Content(
            notificaciones = true, aceptadas = false, bienvenida = false,
            onNotificacionesChange = { }, onAceptadasChange = { }, onContinuar = { }
        )
    }
}

@Preview(showBackground = true, name = "Condiciones aceptadas y bienvenida")
@Composable
fun Controles01_01BienvenidaPreview() {
    AppDAM2627Theme {
        Controles01_1Content(
            notificaciones = false, aceptadas = true, bienvenida = true,
            onNotificacionesChange = { }, onAceptadasChange = { }, onContinuar = { }
        )
    }
}
