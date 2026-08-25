package com.example.motos.ui.pantallas

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.motos.data.RepositorioMotos

@Composable
fun PantallaDetalleMoto( navController: NavHostController, id: Int) {
    //creamos una variable moto donde almacenamos el objeto moto que se tiene que cargar segun el id que nos mande
    //la moto esta en el fichero de datos en un objeto Moto en el objeto RepositorioMotos
    //para evitar errorewa de id no válidos usamos el operador elvis ?: return
    val moto = RepositorioMotos.getMotoById(id)?:return

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Spacer(modifier = Modifier.height(10.dp))
        Button(onClick = {navController.popBackStack()}, modifier = Modifier.align(Alignment.Start)
        ){
            Text("Go Back")

        }
        Spacer(modifier = Modifier.height(15.dp))
        Text(moto.nombre,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally))
        Spacer(modifier = Modifier.height(12.dp))
        //para poner animaciones a la imagen se mete en un Box
        Box(modifier = Modifier.fillMaxWidth().height(320.dp),
            contentAlignment = Alignment.Center) {
            Image(
                painter = painterResource(id = moto.imagen),
                contentDescription = moto.nombre,
                modifier = Modifier.fillMaxSize()
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick ={}) {
            Text("Cambiar Fondo")
        }
        }
    }

