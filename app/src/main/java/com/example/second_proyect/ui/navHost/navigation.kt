package com.example.second_proyect.ui.navHost

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.second_proyect.ui.screen.RenewReservationScreen
import com.example.second_proyect.ui.screen.RenewalSuccessScreen
import com.example.second_proyect.ui.screen.ReservationDetailScreen
import com.example.second_proyect.ui.screen.ReservationsScreen
import com.example.second_proyect.ui.viewmodel.ReservationViewModel

@Composable
fun Navigation() {
    val navController = rememberNavController()
    // Instancia compartida para mantener el estado entre pantallas
    val reservationViewModel: ReservationViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "reservations"
    ) {
        // 1. MIS RESERVAS
        composable("reservations") {
            ReservationsScreen(
                navController = navController,
                viewModel = reservationViewModel
            )
        }

        // 2. DETALLE DE RESERVA (Con argumentos)
        composable(
            route = "reservationDetail/{nombreLibro}/{fechaReserva}/{codigoReserva}",
            arguments = listOf(
                navArgument("nombreLibro") { type = NavType.StringType },
                navArgument("fechaReserva") { type = NavType.StringType },
                navArgument("codigoReserva") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val nombreLibro = backStackEntry.arguments?.getString("nombreLibro") ?: ""
            val fechaReserva = backStackEntry.arguments?.getString("fechaReserva") ?: ""
            val codigoReserva = backStackEntry.arguments?.getString("codigoReserva") ?: ""

            ReservationDetailScreen(
                navController = navController,
                nombreLibro = nombreLibro,
                fechaReserva = fechaReserva,
                codigoReserva = codigoReserva,
                viewModel = reservationViewModel
            )
        }

        // 3. RENOVAR RESERVA
        composable(
            route = "renewReservation/{fechaActual}",
            arguments = listOf(
                navArgument("fechaActual") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val fechaActual = backStackEntry.arguments?.getString("fechaActual") ?: ""

            RenewReservationScreen(
                navController = navController,
                fechaActual = fechaActual,
                viewModel = reservationViewModel
            )
        }

        // 4. RENOVACIÓN EXITOSA
        composable("renewalSuccess") {
            RenewalSuccessScreen(
                navController = navController,
                viewModel = reservationViewModel
            )
        }
    }
}