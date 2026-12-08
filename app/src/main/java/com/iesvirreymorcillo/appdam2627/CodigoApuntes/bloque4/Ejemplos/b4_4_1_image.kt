package com.iesvirreymorcillo.appdam2627.CodigoApuntes.bloque4.Ejemplos

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.iesvirreymorcillo.appdam2627.R

// 4.4 Image: una imagen con altura fija, recortada para llenar su caja
// Para usar tu propia imagen:
//   1. Copia mountain.jpg (minúsculas, números y _) en app/src/main/res/drawable
//   2. Cambia R.drawable.ic_launcher_foreground por R.drawable.mountain
@Composable
fun MountainImage() {
    Image(
        painter = painterResource(R.drawable.ic_launcher_foreground),
        contentDescription = "A snowy mountain at sunrise",
        contentScale = ContentScale.Crop,     // llena la caja y recorta lo que no cabe
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun MountainImagePreview() {
    MaterialTheme {
        MountainImage()
    }
}
