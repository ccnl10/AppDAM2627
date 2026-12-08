package com.iesvirreymorcillo.appdam2627.Ejercicios.Bloque03
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.iesvirreymorcillo.appdam2627.ui.theme.AppDAM2627Theme

// Ejercicio 5 · Encuentra el error
//
// 1. ¿Qué pasa al escribir un nombre y pulsar «Borrar»?
//    El saludo se vacía y dice «¡Hola, !», pero el campo de texto SIGUE mostrando el nombre.
//    Si después escribes otra letra, el saludo vuelve a mostrar el nombre antiguo más la letra.
//
// 2. ¿Por qué ocurre?
//    El nombre se guardaba en DOS sitios: en nombre (Elevacion05) y en texto (CampoNombre).
//    «Borrar» vacía nombre, pero el campo mostraba texto, su propia copia, que nadie vaciaba.
//    remember { mutableStateOf(nombre) } solo copia el valor la primera vez; después ya
//    no se entera de los cambios. Hay dos fuentes de verdad y acaban sin coincidir.
//
// 3. Corrección: CampoNombre no tiene estado; muestra lo que recibe (value = nombre)
//    y avisa de los cambios con onNombreChange. El único estado es el de Elevacion05.

// CON ESTADO (no cambia)
@Composable
fun Elevacion05(modifier: Modifier = Modifier) {
    var nombre by rememberSaveable { mutableStateOf("") }
    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        CampoNombre(nombre = nombre, onNombreChange = { nombre = it })
        Text("¡Hola, $nombre!")
        TextButton(onClick = { nombre = "" }) { Text("Borrar") }
    }
}

// SIN ESTADO (corregido): ya no tiene ningún var dentro
@Composable
fun CampoNombre(nombre: String, onNombreChange: (String) -> Unit, modifier: Modifier = Modifier) {
    OutlinedTextField(
        value = nombre,
        onValueChange = onNombreChange,
        label = { Text("Nombre") },
        modifier = modifier
    )
}

/* VERSIÓN CON EL ERROR (para comparar):

@Composable
fun CampoNombre(nombre: String, onNombreChange: (String) -> Unit) {
    var texto by remember { mutableStateOf(nombre) }      // segunda copia del nombre
    OutlinedTextField(
        value = texto,                                     // muestra la copia, no lo que recibe
        onValueChange = { texto = it; onNombreChange(it) },
        label = { Text("Nombre") }
    )
}
*/

@Preview(showBackground = true)
@Composable
fun CampoNombrePreview() {
    AppDAM2627Theme {
        CampoNombre(nombre = "Ana", onNombreChange = { })
    }
}
