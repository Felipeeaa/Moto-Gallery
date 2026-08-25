package com.example.motos.ui.pantallas

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.motos.data.RepositorioMotos

@Composable
fun PantallaGaleria(navController: NavHostController) {
    LazyColumn(modifier = Modifier.fillMaxSize().padding(10.dp)) {

        // --- ÍTEM 1: BOTÓN DE CESTA (Al principio, estilo "item") ---
        item {
            Button(
                onClick = { navController.navigate("cesta") },
                modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp)
            ) {
                Text("Ver Cesta (${RepositorioMotos.cestaDeCompra.size})")
            }
        }

        // LISTA DE MOTOS
        items(RepositorioMotos.listaMotos.size) { index ->
            val moto = RepositorioMotos.listaMotos[index]

            Card(
                modifier = Modifier
                    .padding(5.dp)
                    .fillMaxWidth()
                    .clickable {
                        navController.navigate("detalle/${moto.id}")
                    },
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ){
                Row(modifier = Modifier.padding(8.dp)) {
                    Image(
                        painter = painterResource(id = moto.imagen),
                        contentDescription = moto.nombre,
                        modifier = Modifier.size(100.dp)
                    )
                    Spacer(modifier = Modifier.width(18.dp))
                    Column(modifier = Modifier.weight(1f).padding(10.dp)) { // Añadí un poco de padding aquí para que se vea mejor
                        Text(moto.nombre, style = MaterialTheme.typography.titleLarge)
                        Text(moto.descripcion, style = MaterialTheme.typography.headlineMedium) // Tu estilo original
                        Text("${moto.precio} €", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }

        // BOTÓN VOLVER
        item {
            Spacer(modifier = Modifier.height(32.dp))
            OutlinedButton(
                onClick = { navController.popBackStack() },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
            ) {
                Text("Volver al Inicio")
            }
        }
    }
}