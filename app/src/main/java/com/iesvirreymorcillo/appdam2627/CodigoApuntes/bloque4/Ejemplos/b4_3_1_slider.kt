package com.iesvirreymorcillo.appdam2627.CodigoApuntes.bloque4.Ejemplos

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

// 4.3 Slider: un volumen de 0 a 10 en pasos enteros
// El valor es un Float: escribe los literales con f (5f, 0f..10f)
// steps = paradas ENTRE los extremos: con 0f..10f y steps = 9 → 0, 1, 2... 10
@Composable
fun VolumeSlider() {
    var volume by rememberSaveable { mutableStateOf(5f) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Volume: ${volume.roundToInt()}")
        Slider(
            value = volume,
            onValueChange = { volume = it },
            valueRange = 0f..10f,
            steps = 9
        )
    }
}

@Preview(showBackground = true)
@Composable
fun VolumeSliderPreview() {
    MaterialTheme {
        VolumeSlider()
    }
}
