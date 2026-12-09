package com.iesvirreymorcillo.appdam2627

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.iesvirreymorcillo.appdam2627.Ejercicios.Bloque04.B4Ejercicio01
import com.iesvirreymorcillo.appdam2627.Ejercicios.Bloque04.B4Ejercicio02
import com.iesvirreymorcillo.appdam2627.Ejercicios.Bloque04.B4Ejercicio03
import com.iesvirreymorcillo.appdam2627.Ejercicios.Bloque04.B4Ejercicio04
import com.iesvirreymorcillo.appdam2627.Ejercicios.Bloque04.B4Ejercicio05
import com.iesvirreymorcillo.appdam2627.Ejercicios.Bloque04.B4Ejercicio06
import com.iesvirreymorcillo.appdam2627.Ejercicios.Bloque04.B4Ejercicio07
import com.iesvirreymorcillo.appdam2627.Ejercicios.Bloque04.B4Ejercicio08
import com.iesvirreymorcillo.appdam2627.ui.theme.AppDAM2627Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppDAM2627Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    B4Ejercicio08(modifier = Modifier.padding(innerPadding))

                }
            }
        }
    }
}

