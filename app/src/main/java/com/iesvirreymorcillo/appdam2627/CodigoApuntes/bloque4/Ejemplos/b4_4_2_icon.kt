package com.iesvirreymorcillo.appdam2627.CodigoApuntes.bloque4.Ejemplos

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// 4.4 Icon: para símbolos pequeños; se pinta con tint (o con el color del tema)
// Necesita en build.gradle.kts (Module :app):
//   implementation("androidx.compose.material:material-icons-core")
@Composable
fun FavouriteIcon() {
    Icon(
        imageVector = Icons.Default.Favorite,
        contentDescription = "Favourite",
        tint = Color.Red,
        modifier = Modifier.size(32.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun FavouriteIconPreview() {
    MaterialTheme {
        FavouriteIcon()
    }
}
