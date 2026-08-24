package com.example.second_proyect.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.second_proyect.ui.viewmodel.ReservationViewModel

@Composable
fun RenewReservationScreen(
    navController: NavController,
    fechaActual: String,
    viewModel: ReservationViewModel = viewModel()
) {
    val reservation by viewModel.reservation.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F7FC))
            .padding(20.dp)
    ) {
        // TÍTULO
        Text(
            text = "Renovar Reserva",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        // TARJETA DE FORMULARIO
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                Text(
                    text = "Seleccionar Nueva Fecha",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "Fecha actual de devolución:",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Text(
                    text = fechaActual,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(16.dp))

                // CAMPO PARA INGRESAR NUEVA FECHA
                OutlinedTextField(
                    value = reservation.fechaNueva,
                    onValueChange = { nuevaFecha ->
                        viewModel.actualizarFechaNueva(nuevaFecha)
                    },
                    label = { Text("Nueva fecha (ej. 30/06/2026)") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(24.dp))

                // BOTÓN CONFIRMAR RENOVACIÓN
                Button(
                    onClick = {
                        if (reservation.fechaNueva.isNotBlank()) {
                            viewModel.renovarReserva()
                            navController.navigate("renewalSuccess")
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF5738D4)
                    ),
                    shape = RoundedCornerShape(8.dp),
                    enabled = reservation.fechaNueva.isNotBlank()
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Confirmar"
                    )
                    Text(
                        text = "  Confirmar Renovación",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}