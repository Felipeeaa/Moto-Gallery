package com.example.motos.ui.pantallas

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.motos.data.RepositorioMotos

@Composable
fun PantallaCesta(navController: NavHostController) {
    // Calculamos el total sumando el precio de todas las motos en la cesta
    val total = RepositorioMotos.cestaDeCompra.sumOf { it.precio }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Tu Cesta de Compra", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        if (RepositorioMotos.cestaDeCompra.isEmpty()) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                Text("La cesta está vacía")
            }
        } else {
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(RepositorioMotos.cestaDeCompra) { moto ->
                    Card(
                        modifier = Modifier.padding(vertical = 4.dp).fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFE0E0E0))
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp).fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(moto.nombre, fontWeight = FontWeight.Bold)
                                Text("${moto.precio} €")
                            }
                            // Botón para eliminar item
                            IconButton(onClick = { RepositorioMotos.cestaDeCompra.remove(moto) }) {
                                Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = Color.Red)
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text("Total a Pagar: $total €", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Seguir Comprando")
        }
    }
}