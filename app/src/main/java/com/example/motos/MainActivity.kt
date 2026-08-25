package com.example.motos

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.motos.ui.pantallas.PantallaCesta
import com.example.motos.ui.pantallas.PantallaDetalle
import com.example.motos.ui.pantallas.PantallaGaleria
import com.example.motos.ui.pantallas.PantallaInfo
import com.example.motos.ui.pantallas.PantallaInicio
import com.example.motos.ui.theme.MotosTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MotosTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                  MotosApp()
                }
            }
        }
    }
}
@Composable
fun MotosApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "inicio") {
        composable("inicio") { PantallaInicio(navController) }
        composable("info") { PantallaInfo(navController) }

        // Ruta Galería
        composable("galeria") { PantallaGaleria(navController) }

        // Ruta Cesta (Llama a la función que pusimos en PantallaGaleria.kt)
        composable("cesta") { PantallaCesta(navController) }

        // Ruta Detalle con argumento ID
        composable(
            route = "detalle/{motoId}",
            arguments = listOf(androidx.navigation.navArgument("motoId") {
                type = androidx.navigation.NavType.IntType
            })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("motoId") ?: 0
            // Llama a la función que pusimos en PantallaGaleria.kt
            PantallaDetalle(navController, id)
        }
    }
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MotosTheme {
        Greeting("Android")
    }
}