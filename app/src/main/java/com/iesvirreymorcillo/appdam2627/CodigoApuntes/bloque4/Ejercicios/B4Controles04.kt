package com.iesvirreymorcillo.appdam2627.CodigoApuntes.bloque4.Ejercicios

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.iesvirreymorcillo.appdam2627.R
import com.iesvirreymorcillo.appdam2627.ui.theme.AppDAM2627Theme

// Ejercicio 4.4 · La misma imagen con tres ContentScale
//
// IMPORTANTE: usa una imagen que NO sea cuadrada (por ejemplo, una foto apaisada).
// Cópiala en res/drawable como paisaje.jpg y cambia la línea de abajo por R.drawable.paisaje.
// Con ic_launcher_foreground (cuadrada) apenas se nota la diferencia.
private val IMAGEN = R.drawable.ic_launcher_foreground

// Qué hace cada modo (con una foto apaisada en una caja cuadrada de 120 × 120):
// - Crop: llena toda la caja manteniendo las proporciones y RECORTA los lados que no caben.
// - Fit: muestra la imagen ENTERA manteniendo las proporciones; quedan bandas vacías arriba y abajo.
// - FillBounds: llena toda la caja DEFORMANDO la imagen (se ve estrechada).

@Composable
fun B4Controles04(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        B4ImagenConModo("Crop", ContentScale.Crop)
        B4ImagenConModo("Fit", ContentScale.Fit)
        B4ImagenConModo("FillBounds", ContentScale.FillBounds)
    }
}

@Composable
fun B4ImagenConModo(nombreModo: String, modo: ContentScale, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = IMAGEN),
            contentDescription = "Imagen con $nombreModo",
            contentScale = modo,
            modifier = Modifier
                .size(width = 120.dp, height = 120.dp)
                .background(Color.LightGray)   // el fondo deja ver el espacio vacío de Fit
        )
        Text(nombreModo)
    }
}

@Preview(showBackground = true)
@Composable
fun B4Controles04Preview() {
    AppDAM2627Theme {
        B4Controles04()
    }
}
