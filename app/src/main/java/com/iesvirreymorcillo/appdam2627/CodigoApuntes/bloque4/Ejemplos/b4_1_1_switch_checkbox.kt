package com.iesvirreymorcillo.appdam2627.CodigoApuntes.bloque4.Ejemplos

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// 4.1 Switch y Checkbox: un Switch y un Checkbox, cada uno con su estado
// checked = el estado baja · onCheckedChange = el evento sube (con el nuevo valor)
@Composable
fun SwitchAndCheckbox() {
    var notifications by rememberSaveable { mutableStateOf(true) }
    var accepted by rememberSaveable { mutableStateOf(false) }

    Column(modifier = Modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Switch(
                checked = notifications,
                onCheckedChange = { notifications = it }
            )
            Text(if (notifications) "Notificación ON" else "Notificación OFF")
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = accepted,
                onCheckedChange = { accepted = it }
            )
            Text("aceptar terminos y condiciones")   // el texto es un Text aparte: tocarlo no hace nada
        }
    }
}

// Pulsa Interactive en la Preview para probarlo
@Preview(showBackground = true)
@Composable
fun SwitchAndCheckboxPreview() {
    MaterialTheme {
        SwitchAndCheckbox()
    }
}
