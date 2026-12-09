package com.iesvirreymorcillo.appdam2627.CodigoApuntes.bloque4.Ejercicios

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.iesvirreymorcillo.appdam2627.CodigoApuntes.bloque4.CheckboxRow
import com.iesvirreymorcillo.appdam2627.ui.theme.AppDAM2627Theme

// Ejercicio 4.2 · Pedido de café (usa RadioGroup y CheckboxRow)
// Las dos llevan la lambda como último parámetro, así que se llaman con lambda final

// CON ESTADO
@Composable
fun B4Controles02(modifier: Modifier = Modifier) {
    var tamano by rememberSaveable { mutableStateOf("Mediano") }
    var leche by rememberSaveable { mutableStateOf("Entera") }
    var azucar by rememberSaveable { mutableStateOf(false) }
    var dobleCafe by rememberSaveable { mutableStateOf(false) }

    B4Controles02Content(
        tamano = tamano,
        leche = leche,
        azucar = azucar,
        dobleCafe = dobleCafe,
        onTamanoChange = { tamano = it },
        onLecheChange = { leche = it },
        onAzucarChange = { azucar = it },
        onDobleCafeChange = { dobleCafe = it },
        modifier = modifier
    )
}

// SIN ESTADO
@Composable
fun B4Controles02Content(
    tamano: String,
    leche: String,
    azucar: Boolean,
    dobleCafe: Boolean,
    onTamanoChange: (String) -> Unit,
    onLecheChange: (String) -> Unit,
    onAzucarChange: (Boolean) -> Unit,
    onDobleCafeChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    // El resumen es un valor derivado: se calcula a partir de los estados
    val textoLeche = when (leche) {
        "Entera" -> "leche entera"
        "Desnatada" -> "leche desnatada"
        else -> "leche de avena"
    }
    val textoAzucar = if (azucar) "con azúcar" else "sin azúcar"
    val textoDoble = if (dobleCafe) ", doble de café" else ""
    val resumen = "Café ${tamano.lowercase()}, $textoLeche, $textoAzucar$textoDoble"

    Column(
        modifier = modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Tamaño", fontWeight = FontWeight.Bold)
        B4RadioGroup(listOf("Pequeño", "Mediano", "Grande"), tamano) { onTamanoChange(it) }

        Text("Leche", fontWeight = FontWeight.Bold)
        B4RadioGroup(listOf("Entera", "Desnatada", "Avena"), leche) { onLecheChange(it) }

        Text("Extras", fontWeight = FontWeight.Bold)
        CheckboxRow("Azúcar", azucar) { onAzucarChange(it) }
        CheckboxRow("Doble de café", dobleCafe) { onDobleCafeChange(it) }

        HorizontalDivider()
        Text(resumen, fontWeight = FontWeight.Bold)
    }
}

@Preview(showBackground = true)
@Composable
fun Controles02Preview() {
    AppDAM2627Theme {
        B4Controles02Content(
            tamano = "Mediano", leche = "Avena", azucar = true, dobleCafe = false,
            onTamanoChange = { }, onLecheChange = { }, onAzucarChange = { }, onDobleCafeChange = { }
        )
    }
}
