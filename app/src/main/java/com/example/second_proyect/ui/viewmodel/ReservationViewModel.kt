package com.example.second_proyect.ui.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class Reservation(
    val nombreLibro: String,
    val autor: String,
    val fechaReserva: String,
    val codigoReserva: String,
    val fechaNueva: String = "",
    val estado: String = "Activa"
)

class ReservationViewModel : ViewModel() {

    private val _reservation = MutableStateFlow(
        Reservation(
            nombreLibro = "Clean Code",
            autor = "Robert C. Martin",
            fechaReserva = "15/06/2026",
            codigoReserva = "RES-2026-001"
        )
    )

    val reservation: StateFlow<Reservation> =
        _reservation.asStateFlow()

    fun actualizarFechaNueva(fecha: String) {

        _reservation.value =
            _reservation.value.copy(
                fechaNueva = fecha
            )
    }

    fun renovarReserva() {

        _reservation.value =
            _reservation.value.copy(
                fechaReserva = _reservation.value.fechaNueva,
                estado = "Activa"
            )
    }

    fun cancelarReserva() {

        _reservation.value =
            _reservation.value.copy(
                estado = "Cancelada"
            )
    }
}