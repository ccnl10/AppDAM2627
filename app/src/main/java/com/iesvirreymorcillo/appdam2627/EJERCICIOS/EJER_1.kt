package com.iesvirreymorcillo.appdam2627.EJERCICIOS_CLASE

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.iesvirreymorcillo.appdam2627.ui.theme.AppDAM2627Theme

@Composable
fun Elevacion01(modifier: Modifier = Modifier) {
    var meGusta by remember { mutableStateOf(0) }

    BotonMeGusta(
        meGusta = meGusta,
        onMeGusta = { meGusta++ },
        modifier = modifier
    )
}

@Composable
fun BotonMeGusta(
    meGusta: Int,
    onMeGusta: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(onClick = onMeGusta, modifier = modifier) {
        Text("Me gusta: $meGusta")
    }
}

@Preview(showBackground = true)
@Composable
fun BotonMeGustaPreviewCero() {
    AppDAM2627Theme {
        BotonMeGusta(meGusta = 0, onMeGusta = { })
    }
}

@Preview(showBackground = true)
@Composable
fun BotonMeGustaPreviewVeinticinco() {
    AppDAM2627Theme {
        BotonMeGusta(meGusta = 25, onMeGusta = { })
    }
}
