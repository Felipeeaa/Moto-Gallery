package com.example.motos.ui.pantallas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.NotificationCompat
import androidx.navigation.NavHostController

@Composable
fun PantallaInfo(navController: NavHostController){
    val fondoGradient = Brush.verticalGradient(
        colors = listOf(Color(0xFF263238), Color(0xFF000000))
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = fondoGradient),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Título superior
            Text(
                text = "INFO APP",
                style = MaterialTheme.typography.headlineLarge,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(30.dp))

            // INFORMACIÓN
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(10.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF37474F)) // Gris azulado
            ) {
                Column(
                    modifier = Modifier.padding(30.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Moto Gallery v1.0",
                        color = MaterialTheme.colorScheme.primary, // Rojo Racing
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 20.sp
                    )

                    Divider(
                        color = Color.Gray,
                        thickness = 1.dp,
                        modifier = Modifier.padding(vertical = 15.dp)
                    )

                    Text(
                        text = buildAnnotatedString {
                            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                                append("¡Libera tu pasión y encuentra tu moto perfecta!")
                            }
                            append (" Ya sea que anheles la velocidad de una deportiva, la libertad de una trail o el estilo de una cafe racer, Moto Gallery escanea todo el mercado oficial para ofrecerte todas las opciones al mejor precio garantizado.\n\n" +
                                    "¡Tu próxima gran aventura comienza aquí!")
                        } ,
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(text = "Desarrollado por:", color = Color.Gray, fontSize = 12.sp)

                    Text(
                        text = "Luis Felipe Acosta Osorno",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        modifier = Modifier.padding(top = 5.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = { navController.popBackStack() },
                modifier = Modifier.fillMaxWidth(0.5f) // Botón más pequeño
            ) {
                Text("Volver")
            }
        }
    }
}

