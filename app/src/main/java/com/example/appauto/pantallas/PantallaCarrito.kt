package com.example.appauto.pantallas

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.appauto.model.Producto

@Composable
fun PantallaCarrito(
    carrito: List<Producto>,
    onEliminar: (Producto) -> Unit,
    onVolver: () -> Unit
) {
    val subtotal = carrito.sumOf { it.precio.toIntOrNull() ?: 0 }
    val envio = if (carrito.isNotEmpty()) 5000 else 0
    val total = subtotal + envio

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Button(onClick = onVolver) { Text("Volver") }
            Text("Carrito (${carrito.size})", style = MaterialTheme.typography.h6)
            Spacer(modifier = Modifier.width(48.dp))
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (carrito.isEmpty()) {
            Text("Tu carrito está vacío.")
        } else {
            LazyColumn(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(carrito) { producto ->
                    Card(modifier = Modifier.fillMaxWidth(), elevation = 4.dp) {
                        Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                            Column {
                                Text(producto.nombre, style = MaterialTheme.typography.subtitle1)
                                Text("Precio: ${producto.precio}")
                            }
                            Row {
                                Button(onClick = { onEliminar(producto) }) { Text("Eliminar") }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Text("Subtotal: $$subtotal")
            Text("Envío: $$envio")
            Text("Total: $$total", style = MaterialTheme.typography.h6)
            Spacer(modifier = Modifier.height(12.dp))
            Button(onClick = { /* pagar */ }, modifier = Modifier.fillMaxWidth()) {
                Text("Pagar")
            }
        }
    }
}
