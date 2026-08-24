package com.example.second_proyect.ui.screen

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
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
fun ReservationsScreen(
    navController: NavController,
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
            text = "Mis Reservas",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        // ENCABEZADO

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = Icons.Default.MenuBook,
                contentDescription = "Reservas",
                tint = Color(0xFF4B35C8),
                modifier = Modifier.size(26.dp)
            )

            Text(
                text = "Lista de reservas activas",
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(start = 10.dp)
            )
        }

        Spacer(
            modifier = Modifier.height(18.dp)
        )

        // TARJETA DE RESERVA

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 4.dp
            )
        ) {

            Column(
                modifier = Modifier.padding(18.dp)
            ) {

                Text(
                    text = "Libro: ${reservation.nombreLibro}",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(
                    modifier = Modifier.height(10.dp)
                )

                Text(
                    text = "Fecha: ${reservation.fechaReserva}",
                    fontSize = 16.sp
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(
                    text = "Estado: ${reservation.estado}",
                    fontSize = 16.sp,
                    color = Color(0xFF159447),
                    fontWeight = FontWeight.Bold
                )

                Spacer(
                    modifier = Modifier.height(18.dp)
                )

                // BOTÓN VER RESERVA

                Button(
                    onClick = {
                        val libroEncoded = Uri.encode(reservation.nombreLibro)
                        val fechaEncoded = Uri.encode(reservation.fechaReserva)
                        val codigoEncoded = Uri.encode(reservation.codigoReserva)

                        navController.navigate("reservationDetail/$libroEncoded/$fechaEncoded/$codigoEncoded")
                    },

                    modifier = Modifier.fillMaxWidth(),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF5738D4)
                    ),

                    shape = RoundedCornerShape(8.dp)
                ) {

                    Icon(
                        imageVector = Icons.Default.Visibility,
                        contentDescription = "Ver reserva"
                    )

                    Text(
                        text = "  Ver Reserva",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        // MENSAJE INFORMATIVO

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFF0EDFF)
            )
        ) {

            Text(
                text = "Aquí verás todas tus reservas activas.",
                modifier = Modifier.padding(16.dp),
                fontSize = 14.sp,
                color = Color(0xFF4B35C8)
            )
        }
    }
}