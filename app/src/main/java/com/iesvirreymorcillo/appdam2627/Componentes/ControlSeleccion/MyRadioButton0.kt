package com.iesvirreymorcillo.appdam2627.Componentes.ControlSeleccion

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.iesvirreymorcillo.appdam2627.CodigoApuntes.bloque4.Badge

@Composable
fun MyRadioButton0(modifier: Modifier = Modifier) {

    var state by remember { mutableStateOf(false) }

    Row(
        modifier = modifier. background(Color.Black).fillMaxSize(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        RadioButton(
            selected = state,
            onClick = { state = !state },
            enabled = true,
            colors = RadioButtonDefaults.colors(
                selectedColor = Color.Red,
                unselectedColor = Color.Yellow,
                disabledSelectedColor = Color.Green,
                disabledUnselectedColor = Color.Magenta
            )
        )

        Spacer(modifier = Modifier.width(12.dp))

        Text(text = "Opción seleccionada", color = White)
    }
}

@Preview(showBackground = true)
@Composable
fun MyRadioButtonPreview() {
    MaterialTheme {
        MyRadioButton0()
    }
}