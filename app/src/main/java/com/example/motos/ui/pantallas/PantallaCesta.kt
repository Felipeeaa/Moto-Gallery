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
import androidx.compose.foundation.Image
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import com.example.motos.data.Moto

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
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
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
                            Image(
                                painter = painterResource(id = moto.imagen),
                                contentDescription = moto.nombre,
                                modifier = Modifier.size(100.dp)
                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Column (
                                modifier = Modifier.weight(1f)
                            ) {

                                Text(
                                    text = moto.nombre.uppercase(),
                                    fontSize = 12.sp,
                                    color = Color.Gray,
                                    letterSpacing = 1.sp
                                )
                                Text(
                                    text = moto.descripcion,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.width(8.dp))

                                Text(
                                    text = String.format("%,.2f €", moto.precio),
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFFD32F2F)
                                )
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

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Text("Total a Pagar: ${String.format("%,.2f €", total)}",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Seguir Comprando")
        }
        Button(
            onClick = { RepositorioMotos.cestaDeCompra.clear() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Vaciar cesta")
        }
    }
}