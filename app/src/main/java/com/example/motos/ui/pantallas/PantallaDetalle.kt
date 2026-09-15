package com.example.motos.ui.pantallas

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.motos.data.RepositorioMotos

@Composable
fun PantallaDetalle(navController: NavHostController, motoId: Int) {
    val context = LocalContext.current
    val moto = RepositorioMotos.getMotoById(motoId)

    if (moto == null) return

    // Estados para el Zoom
    var scale by remember { mutableFloatStateOf(1f) }
    var offsetX by remember { mutableFloatStateOf(0f) }
    var offsetY by remember { mutableFloatStateOf(0f) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // ZONA DE IMAGEN
        Box(
            modifier = Modifier
                .weight(1f) // Ocupa la mitad superior
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .background(Color.White)
                .pointerInput(Unit) {
                    detectTransformGestures { _, pan, zoom, _ ->
                        // Calculamos la nueva escala
                        scale = (scale * zoom).coerceIn(1f, 4f) // Zoom máximo de 4x


                        if (scale > 1f) {
                            val maxTranslateX = (size.width * (scale - 1)) / 2
                            val maxTranslateY = (size.height * (scale - 1)) / 2

                            offsetX = (offsetX + pan.x).coerceIn(-maxTranslateX, maxTranslateX)
                            offsetY = (offsetY + pan.y).coerceIn(-maxTranslateY, maxTranslateY)
                        } else {
                            // Si volvemos al tamaño normal, centramos todo
                            offsetX = 0f
                            offsetY = 0f
                        }
                    }
                }
        ) {
            Image(
                painter = painterResource(id = moto.imagen),
                contentDescription = moto.nombre,
                contentScale = ContentScale.Fit, // Fit asegura que se vea entera al principio
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer(
                        scaleX = scale,
                        scaleY = scale,
                        translationX = offsetX,
                        translationY = offsetY
                    )
            )
        }

        Spacer(modifier = Modifier.height(16.dp))


        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.Top // Todo pegado arriba
        ) {
            // Título
            Text(
                text = moto.nombre,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )

            // Precio
            Text(
                text = "Precio: ${moto.precio} €",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary, // Rojo Racing
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp)) // Separación estética

            // Descripción Larga
            Text(
                text = moto.detalles,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Justify // Justificado
            )
        }


        Spacer(modifier = Modifier.weight(0.5f))

        // BOTONES
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            OutlinedButton(onClick = { navController.popBackStack() }) {
                Text("Volver")
            }
            Button(
                onClick = {
                    if (RepositorioMotos.cestaDeCompra.size < 10) {
                        RepositorioMotos.cestaDeCompra.add(moto)
                        Toast.makeText(context, "${moto.nombre} añadida", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(context,"No se pueden añadir más productos", Toast.LENGTH_SHORT).show()
                    }

                }
            ) {
                Text("Añadir a Cesta")
            }
        }
    }
}