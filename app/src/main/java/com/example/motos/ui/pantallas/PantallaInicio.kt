package com.example.motos.ui.pantallas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController


@Composable
fun PantallaInicio(navController: NavHostController){
    val fondoGradient = Brush.verticalGradient(
        colors = listOf(Color(0xFF455A64), Color(0xFF000000))
    )

    // Definimos un degradado "Fuego" para el texto
    val textoFuego = Brush.linearGradient(
        colors = listOf(Color(0xFFFFD700), Color(0xFFD50000)) // Dorado a Rojo
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = fondoGradient) // Aplicamos el fondo
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // TÍTULO
            Text(
                text = "MOTO\nGALLERY",
                style = TextStyle(
                    brush = textoFuego, // Texto con color degradado
                    fontSize = 60.sp,   // Tamaño gigante
                    fontWeight = FontWeight.ExtraBold,
                    fontStyle = FontStyle.Italic, // Cursiva para dar velocidad
                    textAlign = TextAlign.Center,
                    shadow = Shadow(
                        color = Color.Black,
                        offset = Offset(5f, 5f),
                        blurRadius = 10f
                    )
                )
            )

            Text(
                text = "Velocidad & Pasión",
                color = Color.LightGray,
                fontSize = 20.sp,
                letterSpacing = 4.sp, // Letras separadas estilo cinematográfico
                modifier = Modifier.padding(top = 10.dp)
            )

            Spacer(modifier = Modifier.height(60.dp))

            // BOTÓN GALERÍA
            Button(
                onClick = { navController.navigate("galeria") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                elevation = ButtonDefaults.buttonElevation(8.dp)
            ) {
                Icon(Icons.Default.ShoppingCart, contentDescription = null)
                Spacer(modifier = Modifier.width(10.dp))
                Text("VER MOTOS", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(20.dp))

            // BOTÓN CESTA
            Button(
                onClick = { navController.navigate("cesta") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
            ) {
                Text("MI CESTA", fontSize = 18.sp)
            }

            Spacer(modifier = Modifier.height(20.dp))

            // BOTÓN INFO
            OutlinedButton(
                onClick = { navController.navigate("info") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Info, contentDescription = null)
                Spacer(modifier = Modifier.width(10.dp))
                Text("Acerca de")
            }
        }
    }
}
