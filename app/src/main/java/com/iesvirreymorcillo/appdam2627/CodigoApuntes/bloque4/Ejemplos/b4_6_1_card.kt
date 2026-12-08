package com.iesvirreymorcillo.appdam2627.CodigoApuntes.bloque4.Ejemplos

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// 4.6 Card: una tarjeta con dos partes separadas por una línea
// Un Card no tiene margen interior: el padding va en el Column de dentro
@Composable
fun ProfileCard() {
    Card(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Ana García", style = MaterialTheme.typography.titleLarge)
            Text("2nd DAM student")
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            Text("ana@example.com")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileCardPreview() {
    MaterialTheme {
        ProfileCard()
    }
}
