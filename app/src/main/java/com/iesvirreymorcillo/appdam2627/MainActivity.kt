package com.iesvirreymorcillo.appdam2627

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.iesvirreymorcillo.appdam2627.Componentes.Estados.MyEstado0
import com.iesvirreymorcillo.appdam2627.Componentes.Estados.MyEstado1
import com.iesvirreymorcillo.appdam2627.Componentes.Estados.MyEstado2
import com.iesvirreymorcillo.appdam2627.Componentes.Estados.MyEstado3
import com.iesvirreymorcillo.appdam2627.Componentes.Estados.MyStateHoisting0
import com.iesvirreymorcillo.appdam2627.Componentes.Estados.MyStateHoisting1
import com.iesvirreymorcillo.appdam2627.Componentes.layouts.Spacer.MySpacer0
import com.iesvirreymorcillo.appdam2627.Componentes.layouts.Spacer.MySpacer1
import com.iesvirreymorcillo.appdam2627.Ejercicios.Bloque04.Controles01
import com.iesvirreymorcillo.appdam2627.Ejercicios.Bloque04.Controles01_1
import com.iesvirreymorcillo.appdam2627.Ejercicios.Bloque04.Controles02
import com.iesvirreymorcillo.appdam2627.Ejercicios.Elevacion01
import com.iesvirreymorcillo.appdam2627.Ejercicios.Elevacion02
import com.iesvirreymorcillo.appdam2627.Ejercicios.Elevacion02_2
import com.iesvirreymorcillo.appdam2627.Ejercicios.Elevacion02_3
import com.iesvirreymorcillo.appdam2627.Ejercicios.Elevacion03
import com.iesvirreymorcillo.appdam2627.Ejercicios.Elevacion04
import com.iesvirreymorcillo.appdam2627.Ejercicios.Elevacion05
import com.iesvirreymorcillo.appdam2627.ui.theme.AppDAM2627Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppDAM2627Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                   // MyStateHoisting0(modifier = Modifier.padding(innerPadding).background(color = Color.Cyan))
                    Controles01_1(modifier = Modifier.padding(innerPadding))


                }
            }
        }
    }
}

