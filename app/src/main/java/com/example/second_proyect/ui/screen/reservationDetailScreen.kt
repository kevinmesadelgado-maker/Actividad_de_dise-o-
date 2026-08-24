package com.example.second_proyect.ui.screen

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Autorenew
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.second_proyect.ui.viewmodel.ReservationViewModel

@Composable
fun ReservationDetailScreen(
    navController: NavController,
    nombreLibro: String,
    fechaReserva: String,
    codigoReserva: String,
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
            text = "Detalle de Reserva",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        // TARJETA DE ARGUMENTOS RECIBIDOS
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFEAF8F0)
            )
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Confirmado",
                    tint = Color(0xFF159447)
                )
                Text(
                    text = " Argumentos recibidos correctamente",
                    fontSize = 14.sp,
                    color = Color(0xFF159447),
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // TARJETA DE INFORMACIÓN DE LA RESERVA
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
                    text = nombreLibro,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Autor: ${reservation.autor}",
                    fontSize = 15.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "Fecha de Reserva:",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Text(
                    text = fechaReserva,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Código de Reserva:",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Text(
                    text = codigoReserva,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Estado:",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Text(
                    text = reservation.estado,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (reservation.estado == "Activa") Color(0xFF159447) else Color.Red
                )

                Spacer(modifier = Modifier.height(24.dp))

                // BOTÓN RENOVAR RESERVA (CODIFICADO)
                Button(
                    onClick = {
                        val fechaEncoded = Uri.encode(fechaReserva)
                        navController.navigate("renewReservation/$fechaEncoded")
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF5738D4)
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Autorenew,
                        contentDescription = "Renovar"
                    )
                    Text(
                        text = "  Renovar Reserva",
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // BOTÓN CANCELAR RESERVA
                OutlinedButton(
                    onClick = {
                        viewModel.cancelarReserva()
                        navController.popBackStack()
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color(0xFFD32F2F)
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Cancel,
                        contentDescription = "Cancelar"
                    )
                    Text(
                        text = "  Cancelar Reserva",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}