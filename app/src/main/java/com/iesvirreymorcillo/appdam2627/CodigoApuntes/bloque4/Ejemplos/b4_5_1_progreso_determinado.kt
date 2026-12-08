package com.iesvirreymorcillo.appdam2627.CodigoApuntes.bloque4.Ejemplos

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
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

// 4.5 Progreso determinado: la barra muestra un estado entre 0f y 1f
// - progress es una LAMBDA: progress = { progress }
// - coerceAtMost(1f) detiene el valor en 1 (0.9f + 0.1f puede dar 1.0000001f)
@Composable
fun DownloadSimulator() {
    var progress by rememberSaveable { mutableStateOf(0f) }

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier.fillMaxWidth()
        )
        Text("${(progress * 100).roundToInt()} %")
        Button(
            onClick = { progress = (progress + 0.1f).coerceAtMost(1f) },
            enabled = progress < 1f
        ) { Text("Download 10 % more") }
    }
}

@Preview(showBackground = true)
@Composable
fun DownloadSimulatorPreview() {
    MaterialTheme {
        DownloadSimulator()
    }
}
