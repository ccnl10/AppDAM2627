package com.iesvirreymorcillo.appdam2627.CodigoApuntes.bloque4.Ejercicios

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.iesvirreymorcillo.appdam2627.ui.theme.AppDAM2627Theme
import kotlin.math.roundToInt

// Ejercicio 4.8 · Pantalla de ajustes ampliada
// (usa RadioGroup, CheckboxRow y ConfirmDialog de Components.kt)

// CON ESTADO
@Composable
fun Controles08(modifier: Modifier = Modifier) {
    var notificaciones by rememberSaveable { mutableStateOf(true) }
    var tema by rememberSaveable { mutableStateOf("Automático") }
    var volumen by rememberSaveable { mutableStateOf(5f) }
    var mostrarConsejos by rememberSaveable { mutableStateOf(true) }      // (1) nuevo ajuste
    var mostrarRestablecer by rememberSaveable { mutableStateOf(false) }

    Controles08Content(
        notificaciones = notificaciones,
        tema = tema,
        volumen = volumen,
        mostrarConsejos = mostrarConsejos,
        onNotificacionesChange = { notificaciones = it },
        onTemaChange = { tema = it },
        onVolumenChange = { volumen = it },
        onMostrarConsejosChange = { mostrarConsejos = it },
        onRestablecerClick = { mostrarRestablecer = true },
        modifier = modifier
    )

    if (mostrarRestablecer) {
        ConfirmDialog(
            title = "Restablecer ajustes",
            message = "Todos los ajustes volverán a sus valores por defecto.",
            onConfirm = {
                notificaciones = true
                tema = "Automático"
                volumen = 5f
                mostrarConsejos = true          // (4) también el ajuste nuevo
                mostrarRestablecer = false
            },
            onDismiss = { mostrarRestablecer = false }
        )
    }
}

// SIN ESTADO
@Composable
fun Controles08Content(
    notificaciones: Boolean,
    tema: String,
    volumen: Float,
    mostrarConsejos: Boolean,
    onNotificacionesChange: (Boolean) -> Unit,
    onTemaChange: (String) -> Unit,
    onVolumenChange: (Float) -> Unit,
    onMostrarConsejosChange: (Boolean) -> Unit,
    onRestablecerClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // (3) Resumen calculado a partir de los estados
    val resumen = "Notificaciones " + (if (notificaciones) "activadas" else "desactivadas") +
        ", tema ${tema.lowercase()}, volumen ${volumen.roundToInt()}, " +
        (if (mostrarConsejos) "con consejos" else "sin consejos")

    Card(modifier = modifier.fillMaxWidth().padding(16.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Ajustes", style = MaterialTheme.typography.headlineMedium)
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Notificaciones")
                Switch(checked = notificaciones, onCheckedChange = onNotificacionesChange)
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            Text("Tema", fontWeight = FontWeight.Bold)
            RadioGroup(listOf("Claro", "Oscuro", "Automático"), tema) { onTemaChange(it) }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            Text("Volumen: ${volumen.roundToInt()}", fontWeight = FontWeight.Bold)
            Slider(
                value = volumen,
                onValueChange = onVolumenChange,
                valueRange = 0f..10f,
                steps = 9,
                enabled = notificaciones          // (2) desactivado si no hay notificaciones
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            CheckboxRow("Mostrar consejos", mostrarConsejos) { onMostrarConsejosChange(it) }

            Button(onClick = onRestablecerClick, modifier = Modifier.fillMaxWidth()) {
                Text("Restablecer")
            }

            Text(resumen, fontStyle = FontStyle.Italic, modifier = Modifier.padding(top = 8.dp))
        }
    }
}

@Preview(showBackground = true, name = "Notificaciones activadas")
@Composable
fun Controles08Preview() {
    AppDAM2627Theme {
        Controles08Content(
            notificaciones = true, tema = "Oscuro", volumen = 7f, mostrarConsejos = true,
            onNotificacionesChange = { }, onTemaChange = { }, onVolumenChange = { },
            onMostrarConsejosChange = { }, onRestablecerClick = { }
        )
    }
}

@Preview(showBackground = true, name = "Notificaciones desactivadas (volumen bloqueado)")
@Composable
fun Controles08DesactivadoPreview() {
    AppDAM2627Theme {
        Controles08Content(
            notificaciones = false, tema = "Claro", volumen = 3f, mostrarConsejos = false,
            onNotificacionesChange = { }, onTemaChange = { }, onVolumenChange = { },
            onMostrarConsejosChange = { }, onRestablecerClick = { }
        )
    }
}
