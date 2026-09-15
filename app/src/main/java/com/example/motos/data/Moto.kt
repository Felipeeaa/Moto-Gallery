package com.example.motos.data
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import com.example.motos.R

data class Moto(
    val id: Int,
    val nombre: String,
    val imagen: Int,
    val descripcion: String,
    val detalles: String,
    val precio: Double
)
object RepositorioMotos {
    val listaMotos = listOf(
        Moto(
            1,
            "Honda",
            R.drawable.honda,
            "CBR-Fireblade",
            "La Honda CBR1000RR-R Fireblade SP es una máquina nacida para la pista. Cuenta con un motor de 4 cilindros en línea, suspensión electrónica Öhlins y frenos Brembo Stylema. Aerodinámica derivada directamente de MotoGP para un rendimiento máximo.",
            20000.0
        ),
        Moto(
            2,
            "BMW",
            R.drawable.bmw,
            "S1000RR",
            "La superbike alemana por excelencia. Destaca por su tecnología ShiftCam que ofrece potencia en todo el rango de revoluciones. Incluye modos de conducción Pro, control de tracción dinámico y un diseño asimétrico icónico que la hace inconfundible.",
            30000.0
        ),
        Moto(
            3,
            "Yamaha",
            R.drawable.yamaha,
            "YZF-R1",
            "Famosa por su motor Crossplane (CP4) que ofrece un sonido único y una entrega de par lineal y agresiva. Equipada con toda la electrónica de competición: control de deslizamiento, anti-wheelie y sistema de cambio rápido (QSS).",
            15000.0
        ),
        Moto(
            4,
            "Ducati",
            R.drawable.ducati,
            "Panigale V4",
            "Pura pasión italiana. Monta el motor Desmosedici Stradale V4 derivado de MotoGP. Es una obra de arte con alas aerodinámicas, chasis monocasco de aluminio y una estética agresiva en el clásico rojo Ducati.",
            40000.0
        )
    )
    /*fun remember {
        mutableStateOf()
    }*/
    //funcion que devuelva la moto por id, si no encuentra la moto devuelva null
    /*fun getMotoById(id: Int): Moto? {
        for (moto in listaMotos) {
            if (moto.id == id) {
                return moto
            }
        }
        return null
    }*/
    var cestaDeCompra = mutableStateListOf<Moto>()
    fun getMotoById(id: Int):Moto?{
        return listaMotos.find { it.id == id }
    }



}