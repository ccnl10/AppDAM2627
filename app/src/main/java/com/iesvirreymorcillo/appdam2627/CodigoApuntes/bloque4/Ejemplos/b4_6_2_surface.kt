package com.iesvirreymorcillo.appdam2627.CodigoApuntes.bloque4.Ejemplos

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// 4.6 Surface usado como etiqueta pequeña
// Surface da al texto el color adecuado para su fondo (aquí, blanco sobre primary)
@Composable
fun Badge() {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.primary,
        tonalElevation = 4.dp
    ) {
        Text("NEW", modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun BadgePreview() {
    MaterialTheme {
        Badge()
    }
}
