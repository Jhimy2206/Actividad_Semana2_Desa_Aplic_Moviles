package com.example.actividad_sem2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.actividad_sem2.ui.theme.ACTIVIDAD_SEM2Theme


data class Movimiento(
    val titulo: String,
    val fecha: String,
    val tipo: String,
    val monto: Double
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ACTIVIDAD_SEM2Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ListaMovimientos()
                }
            }
        }
    }
}

@Composable
fun ListaMovimientos() {
    val movimientos = listOf(
        Movimiento("Pago de luz", "25/08/2025", "Gasto", 120.50),
        Movimiento("Venta producto", "26/08/2025", "Egreso", 300.00),
        Movimiento("Compra víveres", "27/08/2025", "Gasto", 85.75),
        Movimiento("Reembolso", "28/08/2025", "Egreso", 150.00),
        Movimiento("Servicio de internet", "29/08/2025", "Egreso", 200.00) // Nuevo egreso
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        items(movimientos) { movimiento ->
            MovimientoCard(movimiento)
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun MovimientoCard(movimiento: Movimiento) {
    val colorTexto = if (movimiento.tipo == "Gasto") Color.Red else Color.Blue

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(6.dp),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = movimiento.titulo,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))


            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = movimiento.fecha,
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Text(
                    text = "${movimiento.tipo} - S/ ${movimiento.monto}",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorTexto
                )
            }
        }
    }
}


