package com.iesvirreymorcillo.appdam2627.CodigoApuntes.bloque4.Ejercicios

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.iesvirreymorcillo.appdam2627.R
import com.iesvirreymorcillo.appdam2627.ui.theme.AppDAM2627Theme

// Ejercicio 4.6 · Tarjeta de producto
// Puedes cambiar ic_launcher_foreground por una imagen tuya de res/drawable

// CON ESTADO: un estado independiente por producto
@Composable
fun B4Controles06(modifier: Modifier = Modifier) {
    var auricularesEnStock by rememberSaveable { mutableStateOf(true) }
    var tecladoEnStock by rememberSaveable { mutableStateOf(false) }

    Column(modifier = modifier) {
        B4ProductCard(
            name = "Auriculares inalámbricos",
            price = "59,99 €",
            inStock = auricularesEnStock,
            onStockChange = { auricularesEnStock = it }
        )
        B4ProductCard(
            name = "Teclado mecánico",
            price = "89,90 €",
            inStock = tecladoEnStock,
            onStockChange = { tecladoEnStock = it }
        )
    }
}

// SIN ESTADO
@Composable
fun B4ProductCard(
    name: String,
    price: String,
    inStock: Boolean,
    onStockChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.fillMaxWidth().padding(16.dp)) {
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_foreground),
            contentDescription = name,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxWidth().height(150.dp)
        )
        Column(modifier = Modifier.padding(16.dp)) {     // el Card no tiene margen interior
            Text(name, style = MaterialTheme.typography.titleLarge)
            Text(price)
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (inStock) "Disponible" else "Agotado",
                    color = if (inStock) Color(0xFF2E7D32) else Color.Red
                )
                Switch(checked = inStock, onCheckedChange = onStockChange)
            }
        }
    }
}

@Preview(showBackground = true, heightDp = 800)
@Composable
fun B4Controles06Preview() {
    AppDAM2627Theme {
        Column {
            B4ProductCard("Auriculares inalámbricos", "59,99 €", inStock = true, onStockChange = { })
            B4ProductCard("Teclado mecánico", "89,90 €", inStock = false, onStockChange = { })
        }
    }
}
